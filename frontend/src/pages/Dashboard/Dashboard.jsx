import DashboardLayout from "../../layouts/DashboardLayout";
import StatCard from "../../components/ui/StatCard";

const Dashboard = () => {
  return (
    <DashboardLayout>
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
        <StatCard
          title="Total Expenses"
          value="₹0"
        />

        <StatCard
          title="Monthly Expenses"
          value="₹0"
        />

        <StatCard
          title="Transactions"
          value="0"
        />

        <StatCard
          title="Top Category"
          value="-"
        />
      </div>
    </DashboardLayout>
  );
};

export default Dashboard;