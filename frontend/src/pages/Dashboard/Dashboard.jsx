import { useEffect, useState } from "react";
import Sidebar from "../../components/layout/Sidebar";
import api from "../../api/axios";

function Dashboard() {
  const [stats, setStats] = useState({
    totalExpenses: 0,
    thisMonthExpenses: 0,
    expenseCount: 0,
    topCategory: "N/A",
  });

  const [expenses, setExpenses] = useState([]);

  useEffect(() => {
    fetchDashboard();
    fetchExpenses();
  }, []);

  const fetchDashboard = async () => {
    try {
      const response = await api.get("/dashboard/summary");
      console.log(response.data);
      setStats(response.data);
    } catch (err) {
      console.error(err);
    }
  };

  const fetchExpenses = async () => {
    try {
      const response = await api.get("/expenses");
      console.log("Expenses:", response.data);
      setExpenses(response.data);
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <div className="flex bg-slate-100 min-h-screen">
      <Sidebar />

      <div className="flex-1 ml-64 p-10">
        <h1 className="text-4xl font-bold mb-8">
          Welcome Back 👋
        </h1>

        {/* Dashboard Cards */}
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">

          <div className="bg-white rounded-xl shadow-md p-6">
            <p className="text-gray-500">Total Expenses</p>
            <h2 className="text-3xl font-bold mt-2">
              ₹ {Number(stats.totalExpenses).toLocaleString("en-IN")}
            </h2>
          </div>

          <div className="bg-white rounded-xl shadow-md p-6">
            <p className="text-gray-500">Monthly Expenses</p>
            <h2 className="text-3xl font-bold mt-2">
              ₹ {Number(stats.thisMonthExpenses).toLocaleString("en-IN")}
            </h2>
          </div>

          <div className="bg-white rounded-xl shadow-md p-6">
            <p className="text-gray-500">Transactions</p>
            <h2 className="text-3xl font-bold mt-2">
              {stats.expenseCount}
            </h2>
          </div>

          <div className="bg-white rounded-xl shadow-md p-6">
            <p className="text-gray-500">Top Category</p>
            <h2 className="text-3xl font-bold mt-2">
              {stats.topCategory}
            </h2>
          </div>

        </div>

        {/* Bottom Section */}
        <div className="mt-10 grid grid-cols-1 lg:grid-cols-2 gap-6">

          {/* Recent Activity */}
          <div className="bg-white rounded-xl shadow-md p-6">
            <h2 className="text-xl font-semibold mb-4">
              Recent Activity
            </h2>

            {expenses.length === 0 ? (
              <p className="text-gray-500">
                No expenses added yet.
              </p>
            ) : (
              <div className="space-y-3">
                {expenses.slice(0, 5).map((expense) => (
                  <div
                    key={expense.id}
                    className="flex justify-between items-center border-b pb-2"
                  >
                    <div>
                      <p className="font-medium">{expense.title}</p>
                      <p className="text-sm text-gray-500">
                        {expense.category}
                      </p>
                    </div>

                    <p className="font-bold text-red-600">
                      ₹ {Number(expense.amount).toLocaleString("en-IN")}
                    </p>
                  </div>
                ))}
              </div>
            )}
          </div>

          {/* Expense Overview */}
          <div className="bg-white rounded-xl shadow-md p-6">
            <h2 className="text-xl font-semibold mb-4">
              Expense Overview
            </h2>

            <div className="space-y-3">

              <div className="flex justify-between">
                <span>Total Transactions</span>
                <span className="font-bold">
                  {stats.expenseCount}
                </span>
              </div>

              <div className="flex justify-between">
                <span>Top Category</span>
                <span className="font-bold">
                  {stats.topCategory}
                </span>
              </div>

              <div className="flex justify-between">
                <span>Monthly Spending</span>
                <span className="font-bold">
                  ₹ {Number(stats.thisMonthExpenses).toLocaleString("en-IN")}
                </span>
              </div>

            </div>
          </div>

        </div>
      </div>
    </div>
  );
}

export default Dashboard;