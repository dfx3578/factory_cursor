package com.crmpro.web.dto;

/**
 * A single KPI card on the dashboard.
 *
 * @param key    stable identifier (e.g. "contacts")
 * @param label  human readable label (e.g. "Total contacts")
 * @param value  formatted value (e.g. "220" or "$2.4M")
 * @param change formatted change vs last month (e.g. "+12%")
 * @param trend  "up" or "down"
 * @param icon   icon hint for the frontend (e.g. "users")
 */
public record StatCard(String key, String label, String value, String change, String trend, String icon) {
}
