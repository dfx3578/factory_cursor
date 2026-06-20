package com.crmpro.web.dto;

import com.crmpro.model.Activity;
import com.crmpro.model.Contact;
import com.crmpro.model.Task;

import java.util.List;

public record DashboardResponse(
        List<StatCard> stats,
        List<Activity> recentActivity,
        List<PerformanceRow> performance,
        List<Contact> recentContacts,
        List<Task> upcomingTasks
) {
}
