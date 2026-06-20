package com.crmpro.service;

import com.crmpro.model.Activity;
import com.crmpro.model.Contact;
import com.crmpro.model.Deal;
import com.crmpro.model.Task;
import com.crmpro.repository.ActivityRepository;
import com.crmpro.repository.CompanyRepository;
import com.crmpro.repository.ContactRepository;
import com.crmpro.repository.DealRepository;
import com.crmpro.repository.TaskRepository;
import com.crmpro.web.dto.DashboardResponse;
import com.crmpro.web.dto.PerformanceRow;
import com.crmpro.web.dto.StatCard;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {

    private static final List<String> OPEN_STAGES = List.of("Lead", "Qualified", "Proposal", "Negotiation");

    private final ContactRepository contactRepository;
    private final CompanyRepository companyRepository;
    private final DealRepository dealRepository;
    private final TaskRepository taskRepository;
    private final ActivityRepository activityRepository;

    public DashboardService(ContactRepository contactRepository,
                            CompanyRepository companyRepository,
                            DealRepository dealRepository,
                            TaskRepository taskRepository,
                            ActivityRepository activityRepository) {
        this.contactRepository = contactRepository;
        this.companyRepository = companyRepository;
        this.dealRepository = dealRepository;
        this.taskRepository = taskRepository;
        this.activityRepository = activityRepository;
    }

    public DashboardResponse build() {
        return new DashboardResponse(
                buildStats(),
                recentActivity(),
                performance(),
                recentContacts(),
                upcomingTasks()
        );
    }

    private List<StatCard> buildStats() {
        long contacts = contactRepository.count();
        long companies = companyRepository.count();
        long activeDeals = dealRepository.findAll().stream()
                .filter(d -> OPEN_STAGES.contains(d.getStage()))
                .count();
        BigDecimal revenue = dealRepository.findAll().stream()
                .filter(d -> "Won".equalsIgnoreCase(d.getStage()))
                .map(Deal::getAmount)
                .filter(java.util.Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return List.of(
                new StatCard("contacts", "Total contacts", String.valueOf(contacts), "+12%", "up", "users"),
                new StatCard("companies", "Companies", String.valueOf(companies), "+8%", "up", "building"),
                new StatCard("deals", "Active deals", String.valueOf(activeDeals), "-2%", "down", "trending"),
                new StatCard("revenue", "Revenue", formatCurrencyShort(revenue), "+25%", "up", "dollar")
        );
    }

    private List<Activity> recentActivity() {
        return activityRepository.findAll().stream()
                .sorted(Comparator.comparing(Activity::getTimestamp).reversed())
                .limit(3)
                .toList();
    }

    private List<PerformanceRow> performance() {
        Map<String, int[]> dealsByOwner = new LinkedHashMap<>();
        Map<String, BigDecimal> revenueByOwner = new LinkedHashMap<>();

        for (Deal deal : dealRepository.findAll()) {
            if (!"Won".equalsIgnoreCase(deal.getStage()) || deal.getOwner() == null) {
                continue;
            }
            dealsByOwner.computeIfAbsent(deal.getOwner(), k -> new int[1])[0]++;
            revenueByOwner.merge(deal.getOwner(),
                    deal.getAmount() == null ? BigDecimal.ZERO : deal.getAmount(),
                    BigDecimal::add);
        }

        return dealsByOwner.entrySet().stream()
                .map(e -> new PerformanceRow(
                        e.getKey(),
                        e.getValue()[0],
                        formatCurrency(revenueByOwner.getOrDefault(e.getKey(), BigDecimal.ZERO))))
                .sorted(Comparator.comparingInt(PerformanceRow::closedDeals).reversed())
                .limit(5)
                .toList();
    }

    private List<Contact> recentContacts() {
        return contactRepository.findAll().stream()
                .sorted(Comparator.comparing(Contact::getCreatedAt,
                        Comparator.nullsLast(Comparator.naturalOrder())).reversed())
                .limit(5)
                .toList();
    }

    private List<Task> upcomingTasks() {
        return taskRepository.findAll().stream()
                .sorted(Comparator.comparing(Task::getDueDate,
                        Comparator.nullsLast(Comparator.naturalOrder())))
                .limit(5)
                .toList();
    }

    private String formatCurrency(BigDecimal value) {
        if (value == null) {
            value = BigDecimal.ZERO;
        }
        return String.format("$%,d", value.setScale(0, RoundingMode.HALF_UP).longValueExact());
    }

    private String formatCurrencyShort(BigDecimal value) {
        if (value == null) {
            value = BigDecimal.ZERO;
        }
        double v = value.doubleValue();
        if (v >= 1_000_000) {
            return "$" + trimZero(v / 1_000_000) + "M";
        }
        if (v >= 1_000) {
            return "$" + trimZero(v / 1_000) + "K";
        }
        return "$" + value.setScale(0, RoundingMode.HALF_UP).toPlainString();
    }

    private String trimZero(double value) {
        BigDecimal bd = BigDecimal.valueOf(value).setScale(1, RoundingMode.HALF_UP);
        if (bd.stripTrailingZeros().scale() <= 0) {
            return bd.setScale(0, RoundingMode.HALF_UP).toPlainString();
        }
        return bd.toPlainString();
    }
}
