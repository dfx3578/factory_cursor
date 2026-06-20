import { NavLink } from "react-router-dom";
import {
  Building2,
  CheckSquare,
  LayoutGrid,
  PencilRuler,
  Users,
} from "lucide-react";

import { cn } from "@/lib/utils";

const navItems = [
  { to: "/", label: "Dashboard", icon: LayoutGrid, end: true },
  { to: "/contacts", label: "Contacts", icon: Users },
  { to: "/companies", label: "Companies", icon: Building2 },
  { to: "/deals", label: "Deals", icon: PencilRuler },
  { to: "/tasks", label: "Tasks", icon: CheckSquare },
];

export function Sidebar() {
  return (
    <aside className="flex h-screen w-64 shrink-0 flex-col border-r bg-card">
      <div className="px-6 py-5">
        <h1 className="text-xl font-bold text-primary">CRM Pro</h1>
        <p className="mt-1 text-xs leading-tight text-muted-foreground">
          Customer Relationship Management
        </p>
      </div>

      <nav className="flex-1 space-y-1 px-3">
        {navItems.map(({ to, label, icon: Icon, end }) => (
          <NavLink
            key={to}
            to={to}
            end={end}
            className={({ isActive }) =>
              cn(
                "flex items-center gap-3 rounded-md px-3 py-2 text-sm font-medium transition-colors",
                isActive
                  ? "bg-muted text-foreground"
                  : "text-muted-foreground hover:bg-muted/60 hover:text-foreground"
              )
            }
          >
            <Icon className="h-4 w-4" />
            {label}
          </NavLink>
        ))}
      </nav>

      <div className="p-4">
        <div className="flex h-9 w-9 items-center justify-center rounded-full bg-emerald-200 text-sm font-semibold text-emerald-800">
          CN
        </div>
      </div>
    </aside>
  );
}
