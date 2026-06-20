import { Link } from "react-router-dom";
import {
  Building2,
  DollarSign,
  LineChart,
  Users,
  type LucideIcon,
} from "lucide-react";

import { PageHeader } from "@/components/Layout";
import { Badge } from "@/components/ui/badge";
import { Card, CardContent } from "@/components/ui/card";
import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from "@/components/ui/table";
import { useApi } from "@/hooks/useApi";
import { api } from "@/lib/api";
import { formatDate } from "@/lib/format";
import type { StatCard } from "@/lib/types";
import { cn } from "@/lib/utils";

const iconMap: Record<string, { icon: LucideIcon; bg: string; fg: string }> = {
  users: { icon: Users, bg: "bg-blue-100", fg: "text-blue-600" },
  building: { icon: Building2, bg: "bg-orange-100", fg: "text-orange-600" },
  trending: { icon: LineChart, bg: "bg-purple-100", fg: "text-purple-600" },
  dollar: { icon: DollarSign, bg: "bg-emerald-100", fg: "text-emerald-600" },
};

function StatCardView({ stat }: { stat: StatCard }) {
  const config = iconMap[stat.icon] ?? iconMap.users;
  const Icon = config.icon;
  return (
    <Card>
      <CardContent className="p-5">
        <div className="flex items-start justify-between">
          <p className="text-sm text-muted-foreground">{stat.label}</p>
          <span
            className={cn(
              "flex h-9 w-9 items-center justify-center rounded-full",
              config.bg
            )}
          >
            <Icon className={cn("h-4 w-4", config.fg)} />
          </span>
        </div>
        <p className="mt-3 text-3xl font-bold tracking-tight">{stat.value}</p>
        <p className="mt-2 text-xs">
          <span
            className={cn(
              "font-medium",
              stat.trend === "up" ? "text-emerald-600" : "text-rose-600"
            )}
          >
            {stat.change}
          </span>{" "}
          <span className="text-muted-foreground">from last month</span>
        </p>
      </CardContent>
    </Card>
  );
}

function SectionCard({
  title,
  viewAllTo,
  children,
}: {
  title: string;
  viewAllTo?: string;
  children: React.ReactNode;
}) {
  return (
    <Card>
      <CardContent className="p-0">
        <h3 className="px-6 py-4 text-base font-semibold">{title}</h3>
        {children}
        {viewAllTo ? (
          <div className="border-t px-6 py-3">
            <Link
              to={viewAllTo}
              className="text-sm font-medium text-primary hover:underline"
            >
              View all
            </Link>
          </div>
        ) : null}
      </CardContent>
    </Card>
  );
}

function taskStatusVariant(status: string) {
  switch (status.toLowerCase()) {
    case "completed":
      return "success" as const;
    case "in progress":
      return "info" as const;
    default:
      return "warning" as const;
  }
}

export function DashboardPage() {
  const { data, loading, error } = useApi(api.dashboard);

  if (loading) {
    return <p className="text-sm text-muted-foreground">Loading dashboard…</p>;
  }
  if (error || !data) {
    return (
      <p className="text-sm text-rose-600">
        Could not load dashboard. Is the backend running on port 8080? ({error})
      </p>
    );
  }

  return (
    <div>
      <PageHeader
        title="Dashboard"
        description="Welcome back! Here's what's happening with your business"
      />

      <div className="grid grid-cols-2 gap-4 md:grid-cols-4">
        {data.stats.map((stat) => (
          <StatCardView key={stat.key} stat={stat} />
        ))}
      </div>

      <div className="mt-6 grid grid-cols-1 gap-6 md:grid-cols-2">
        <SectionCard title="Recent activity">
          <Table>
            <TableHeader>
              <TableRow>
                <TableHead>Type</TableHead>
                <TableHead>Activity</TableHead>
              </TableRow>
            </TableHeader>
            <TableBody>
              {data.recentActivity.map((activity) => (
                <TableRow key={activity.id}>
                  <TableCell className="font-medium">{activity.type}</TableCell>
                  <TableCell>{activity.description}</TableCell>
                </TableRow>
              ))}
            </TableBody>
          </Table>
        </SectionCard>

        <SectionCard title="Performance">
          <Table>
            <TableHeader>
              <TableRow>
                <TableHead>Full name</TableHead>
                <TableHead>Closed deals</TableHead>
                <TableHead>Revenue</TableHead>
              </TableRow>
            </TableHeader>
            <TableBody>
              {data.performance.map((row) => (
                <TableRow key={row.name}>
                  <TableCell className="font-medium">{row.name}</TableCell>
                  <TableCell>{row.closedDeals}</TableCell>
                  <TableCell>{row.revenue}</TableCell>
                </TableRow>
              ))}
            </TableBody>
          </Table>
        </SectionCard>
      </div>

      <div className="mt-6">
        <SectionCard title="Recently created contacts" viewAllTo="/contacts">
          <Table>
            <TableHeader>
              <TableRow>
                <TableHead>Full name</TableHead>
                <TableHead>Company</TableHead>
                <TableHead>Source</TableHead>
                <TableHead>Owner</TableHead>
                <TableHead>Created</TableHead>
              </TableRow>
            </TableHeader>
            <TableBody>
              {data.recentContacts.map((contact) => (
                <TableRow key={contact.id}>
                  <TableCell className="font-medium">
                    {contact.fullName}
                  </TableCell>
                  <TableCell>{contact.companyName}</TableCell>
                  <TableCell>{contact.source}</TableCell>
                  <TableCell>{contact.owner}</TableCell>
                  <TableCell>{formatDate(contact.createdAt)}</TableCell>
                </TableRow>
              ))}
            </TableBody>
          </Table>
        </SectionCard>
      </div>

      <div className="mt-6">
        <SectionCard title="Upcoming tasks" viewAllTo="/tasks">
          <Table>
            <TableHeader>
              <TableRow>
                <TableHead>Type</TableHead>
                <TableHead>Related to</TableHead>
                <TableHead>Assigned to</TableHead>
                <TableHead>Status</TableHead>
              </TableRow>
            </TableHeader>
            <TableBody>
              {data.upcomingTasks.map((task) => (
                <TableRow key={task.id}>
                  <TableCell className="font-medium">{task.type}</TableCell>
                  <TableCell>{task.relatedTo}</TableCell>
                  <TableCell>{task.assignedTo}</TableCell>
                  <TableCell>
                    <Badge variant={taskStatusVariant(task.status)}>
                      {task.status}
                    </Badge>
                  </TableCell>
                </TableRow>
              ))}
            </TableBody>
          </Table>
        </SectionCard>
      </div>
    </div>
  );
}
