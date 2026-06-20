export interface Company {
  id: number;
  name: string;
  industry: string;
  website: string;
  employees: number;
  createdAt: string;
}

export interface Contact {
  id: number;
  firstName: string;
  lastName: string;
  fullName: string;
  email: string;
  phone: string;
  companyId: number | null;
  companyName: string;
  source: string;
  owner: string;
  status: string;
  createdAt: string;
}

export interface Deal {
  id: number;
  name: string;
  stage: string;
  amount: number;
  owner: string;
  companyId: number | null;
  companyName: string;
  contactName: string;
  closeDate: string;
  createdAt: string;
}

export interface Task {
  id: number;
  type: string;
  relatedTo: string;
  assignedTo: string;
  status: string;
  dueDate: string;
}

export interface Activity {
  id: number;
  type: string;
  description: string;
  timestamp: string;
}

export interface StatCard {
  key: string;
  label: string;
  value: string;
  change: string;
  trend: "up" | "down";
  icon: string;
}

export interface PerformanceRow {
  name: string;
  closedDeals: number;
  revenue: string;
}

export interface DashboardResponse {
  stats: StatCard[];
  recentActivity: Activity[];
  performance: PerformanceRow[];
  recentContacts: Contact[];
  upcomingTasks: Task[];
}
