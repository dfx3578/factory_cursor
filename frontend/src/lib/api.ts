import type {
  Activity,
  Company,
  Contact,
  DashboardResponse,
  Deal,
  Task,
} from "./types";

const BASE = import.meta.env.VITE_API_BASE_URL ?? "/api";

async function request<T>(path: string, options?: RequestInit): Promise<T> {
  const res = await fetch(`${BASE}${path}`, {
    headers: { "Content-Type": "application/json" },
    ...options,
  });
  if (!res.ok) {
    throw new Error(`Request failed (${res.status}) for ${path}`);
  }
  if (res.status === 204) {
    return undefined as T;
  }
  return (await res.json()) as T;
}

export const api = {
  dashboard: () => request<DashboardResponse>("/dashboard"),

  contacts: {
    list: () => request<Contact[]>("/contacts"),
    create: (body: Partial<Contact>) =>
      request<Contact>("/contacts", {
        method: "POST",
        body: JSON.stringify(body),
      }),
    remove: (id: number) =>
      request<void>(`/contacts/${id}`, { method: "DELETE" }),
  },

  companies: {
    list: () => request<Company[]>("/companies"),
    create: (body: Partial<Company>) =>
      request<Company>("/companies", {
        method: "POST",
        body: JSON.stringify(body),
      }),
    remove: (id: number) =>
      request<void>(`/companies/${id}`, { method: "DELETE" }),
  },

  deals: {
    list: () => request<Deal[]>("/deals"),
    create: (body: Partial<Deal>) =>
      request<Deal>("/deals", {
        method: "POST",
        body: JSON.stringify(body),
      }),
    remove: (id: number) => request<void>(`/deals/${id}`, { method: "DELETE" }),
  },

  tasks: {
    list: () => request<Task[]>("/tasks"),
    create: (body: Partial<Task>) =>
      request<Task>("/tasks", {
        method: "POST",
        body: JSON.stringify(body),
      }),
    remove: (id: number) => request<void>(`/tasks/${id}`, { method: "DELETE" }),
  },

  activities: {
    list: () => request<Activity[]>("/activities"),
  },
};
