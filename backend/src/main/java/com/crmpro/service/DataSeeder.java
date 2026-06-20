package com.crmpro.service;

import com.crmpro.model.Activity;
import com.crmpro.model.Company;
import com.crmpro.model.Contact;
import com.crmpro.model.Deal;
import com.crmpro.model.Task;
import com.crmpro.repository.ActivityRepository;
import com.crmpro.repository.CompanyRepository;
import com.crmpro.repository.ContactRepository;
import com.crmpro.repository.DealRepository;
import com.crmpro.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Seeds the in-memory stores with representative sample data on startup so the
 * dashboard and list views have something meaningful to display.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final CompanyRepository companyRepository;
    private final ContactRepository contactRepository;
    private final DealRepository dealRepository;
    private final TaskRepository taskRepository;
    private final ActivityRepository activityRepository;

    private final Map<String, Company> companiesByName = new HashMap<>();

    public DataSeeder(CompanyRepository companyRepository,
                      ContactRepository contactRepository,
                      DealRepository dealRepository,
                      TaskRepository taskRepository,
                      ActivityRepository activityRepository) {
        this.companyRepository = companyRepository;
        this.contactRepository = contactRepository;
        this.dealRepository = dealRepository;
        this.taskRepository = taskRepository;
        this.activityRepository = activityRepository;
    }

    @Override
    public void run(String... args) {
        seedCompanies();
        seedContacts();
        seedDeals();
        seedTasks();
        seedActivities();
    }

    private void seedCompanies() {
        company("Acme Corp", "Software", "acme.io", 240, LocalDate.of(2024, 11, 2));
        company("Acme Inc.", "Manufacturing", "acmeinc.com", 1200, LocalDate.of(2024, 9, 18));
        company("Globex", "Energy", "globex.com", 530, LocalDate.of(2025, 1, 12));
        company("Initech", "Finance", "initech.com", 85, LocalDate.of(2025, 2, 27));
        company("Umbrella Co", "Healthcare", "umbrella.co", 4100, LocalDate.of(2024, 12, 5));
        company("Freelance", "Independent", "", 1, LocalDate.of(2025, 3, 8));
    }

    private void company(String name, String industry, String website, int employees, LocalDate createdAt) {
        Company company = companyRepository.save(
                new Company(null, name, industry, website, employees, createdAt));
        companiesByName.put(name, company);
    }

    private void seedContacts() {
        contact("Jane", "Smith", "jane.smith@acme.io", "+1 415 555 0112",
                "Acme Corp", "Website", "Sarah", "Customer", LocalDate.of(2025, 7, 8));
        contact("Mike", "Jordan", "mike.jordan@gmail.com", "+1 415 555 0190",
                "Freelance", "LinkedIn", "Daniel", "Lead", LocalDate.of(2025, 7, 7));
        contact("Julia", "Brown", "julia.brown@gmail.com", "+1 312 555 0177",
                "Freelance", "LinkedIn", "Alex", "Lead", LocalDate.of(2025, 7, 7));
        contact("Alice", "Jordan", "alice@globex.com", "+1 212 555 0143",
                "Globex", "Referral", "Sarah", "Customer", LocalDate.of(2025, 7, 5));
        contact("John", "Doe", "john.doe@initech.com", "+1 646 555 0125",
                "Initech", "Cold call", "Daniel", "Lead", LocalDate.of(2025, 7, 3));
        contact("Priya", "Patel", "priya@umbrella.co", "+1 503 555 0168",
                "Umbrella Co", "Event", "Alex", "Customer", LocalDate.of(2025, 6, 28));
        contact("Carlos", "Nguyen", "carlos@acmeinc.com", "+1 305 555 0151",
                "Acme Inc.", "Website", "Sarah", "Lead", LocalDate.of(2025, 6, 24));
    }

    private void contact(String first, String last, String email, String phone, String companyName,
                         String source, String owner, String status, LocalDate createdAt) {
        Company company = companiesByName.get(companyName);
        Long companyId = company == null ? null : company.getId();
        contactRepository.save(new Contact(null, first, last, email, phone,
                companyId, companyName, source, owner, status, createdAt));
    }

    private void seedDeals() {
        // Won deals shaping the "Performance" leaderboard on the dashboard.
        wonDeals("Alice Jordan", "Globex", 6, 75_000);   // 6 deals, $75,000
        wonDeals("Julia Brown", "Acme Corp", 5, 60_000);  // 5 deals, $60,000
        wonDeals("Jane Smith", "Acme Inc.", 3, 34_000);   // 3 deals, $34,000

        // Open pipeline deals.
        deal("CRM Redesign", "Proposal", 48_000, "Sarah", "Acme Corp", "Jane Smith",
                LocalDate.of(2025, 8, 15), LocalDate.of(2025, 6, 20));
        deal("Cloud Migration", "Qualified", 120_000, "Daniel", "Globex", "Alice Jordan",
                LocalDate.of(2025, 9, 1), LocalDate.of(2025, 6, 18));
        deal("Annual Support", "Negotiation", 36_000, "Alex", "Umbrella Co", "Priya Patel",
                LocalDate.of(2025, 7, 30), LocalDate.of(2025, 6, 12));
        deal("Pilot Program", "Lead", 15_000, "Daniel", "Initech", "John Doe",
                LocalDate.of(2025, 8, 22), LocalDate.of(2025, 6, 10));
        deal("Hardware Refresh", "Proposal", 72_000, "Sarah", "Acme Inc.", "Carlos Nguyen",
                LocalDate.of(2025, 8, 5), LocalDate.of(2025, 6, 6));
        deal("Lost Opportunity", "Lost", 9_000, "Alex", "Freelance", "Mike Jordan",
                LocalDate.of(2025, 6, 1), LocalDate.of(2025, 5, 20));
    }

    private void wonDeals(String owner, String companyName, int count, int total) {
        int base = total / count;
        int remainder = total - base * count;
        for (int i = 1; i <= count; i++) {
            int amount = base + (i == count ? remainder : 0);
            deal(owner.split(" ")[0] + " Deal #" + i, "Won", amount, owner, companyName,
                    owner, LocalDate.of(2025, 6, i), LocalDate.of(2025, 4, i));
        }
    }

    private void deal(String name, String stage, long amount, String owner, String companyName,
                      String contactName, LocalDate closeDate, LocalDate createdAt) {
        Company company = companiesByName.get(companyName);
        Long companyId = company == null ? null : company.getId();
        dealRepository.save(new Deal(null, name, stage, BigDecimal.valueOf(amount), owner,
                companyId, companyName, contactName, closeDate, createdAt));
    }

    private void seedTasks() {
        taskRepository.save(new Task(null, "Call client", "\"CRM Redesign\"", "Sarah",
                "Pending", LocalDate.of(2025, 7, 9)));
        taskRepository.save(new Task(null, "Prepare quote", "Acme Inc.", "Daniel",
                "In Progress", LocalDate.of(2025, 7, 10)));
        taskRepository.save(new Task(null, "Prepare quote", "Acme Inc.", "Daniel",
                "Completed", LocalDate.of(2025, 7, 11)));
        taskRepository.save(new Task(null, "Send follow-up email", "Globex", "Alex",
                "Pending", LocalDate.of(2025, 7, 14)));
        taskRepository.save(new Task(null, "Schedule demo", "Umbrella Co", "Sarah",
                "In Progress", LocalDate.of(2025, 7, 16)));
    }

    private void seedActivities() {
        activityRepository.save(new Activity(null, "Call", "Called John Doe",
                LocalDateTime.of(2025, 7, 8, 14, 30)));
        activityRepository.save(new Activity(null, "Email", "Replied to quote request",
                LocalDateTime.of(2025, 7, 8, 11, 5)));
        activityRepository.save(new Activity(null, "Meeting", "Demo scheduled",
                LocalDateTime.of(2025, 7, 7, 16, 45)));
        activityRepository.save(new Activity(null, "Note", "Updated deal stage to Proposal",
                LocalDateTime.of(2025, 7, 7, 9, 20)));
    }
}
