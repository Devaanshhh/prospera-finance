import { useEffect, useState } from "react";
import Sidebar from "../../components/layout/Sidebar";
import api from "../../api/axios";

import {
  PieChart,
  Pie,
  Tooltip,
  Cell,
  ResponsiveContainer,
  Legend,
  BarChart,
  Bar,
  LineChart,
  Line,
  XAxis,
  YAxis,
  CartesianGrid,
} from "recharts";

const COLORS = [
  "#3B82F6",
  "#10B981",
  "#F59E0B",
  "#EF4444",
  "#8B5CF6",
  "#EC4899",
  "#14B8A6",
];

function Analytics() {
  const [data, setData] = useState([]);
  const [monthlyData, setMonthlyData] = useState([]);
  const [incomeExpenseData, setIncomeExpenseData] = useState([]);

  const [summary, setSummary] = useState({
    totalExpenses: 0,
    thisMonthExpenses: 0,
    expenseCount: 0,
    topCategory: "N/A",
  });

  useEffect(() => {
    fetchSummary();
    fetchBreakdown();
    fetchMonthlySpending();
    fetchIncomeVsExpense();
  }, []);

  const fetchSummary = async () => {
    try {
      const response = await api.get("/dashboard/summary");
      setSummary(response.data);
    } catch (err) {
      console.error(err);
    }
  };

  const fetchBreakdown = async () => {
    try {
      const response = await api.get(
        "/dashboard/category-breakdown"
      );

      setData(response.data);
    } catch (err) {
      console.error(err);
    }
  };

  const fetchMonthlySpending = async () => {
    try {
      const response = await api.get(
        "/expenses/monthly-spending"
      );

      setMonthlyData(response.data);
    } catch (err) {
      console.error(err);
    }
  };

  const fetchIncomeVsExpense = async () => {
    try {
      const response = await api.get(
        "/dashboard/income-vs-expense"
      );

      setIncomeExpenseData(response.data);
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <div className="flex min-h-screen bg-slate-100">
      <Sidebar />

      <div className="ml-64 flex-1 p-10">

        <h1 className="mb-8 text-4xl font-bold">
          Analytics
        </h1>

        {/* SUMMARY CARDS */}
        <div className="mb-8 grid grid-cols-1 gap-6 md:grid-cols-2 lg:grid-cols-4">

          <div className="rounded-xl bg-white p-6 shadow">
            <p className="text-gray-500">
              Total Expenses
            </p>

            <h2 className="text-3xl font-bold">
              ₹ {summary.totalExpenses}
            </h2>
          </div>

          <div className="rounded-xl bg-white p-6 shadow">
            <p className="text-gray-500">
              Monthly Expenses
            </p>

            <h2 className="text-3xl font-bold">
              ₹ {summary.thisMonthExpenses}
            </h2>
          </div>

          <div className="rounded-xl bg-white p-6 shadow">
            <p className="text-gray-500">
              Transactions
            </p>

            <h2 className="text-3xl font-bold">
              {summary.expenseCount}
            </h2>
          </div>

          <div className="rounded-xl bg-white p-6 shadow">
            <p className="text-gray-500">
              Top Category
            </p>

            <h2 className="text-3xl font-bold">
              {summary.topCategory}
            </h2>
          </div>

        </div>

        {/* PIE CHART */}
        <div className="rounded-xl bg-white p-8 shadow-md">

          <h2 className="mb-6 text-2xl font-semibold">
            Expense Breakdown
          </h2>

          {data.length === 0 ? (

            <p className="text-gray-500">
              No expense data available.
            </p>

          ) : (

            <ResponsiveContainer
              width="100%"
              height={400}
            >

              <PieChart>

                <Pie
                  data={data}
                  dataKey="totalAmount"
                  nameKey="category"
                  outerRadius={140}
                  label
                >

                  {data.map((entry, index) => (

                    <Cell
                      key={`${entry.category}-${index}`}
                      fill={
                        COLORS[
                          index % COLORS.length
                        ]
                      }
                    />

                  ))}

                </Pie>

                <Tooltip
                  formatter={(value) =>
                    `₹ ${value}`
                  }
                />

                <Legend />

              </PieChart>

            </ResponsiveContainer>

          )}

        </div>

        {/* MONTHLY SPENDING BAR CHART */}
        <div className="mt-8 rounded-xl bg-white p-8 shadow-md">

          <h2 className="mb-6 text-2xl font-semibold">
            Monthly Spending
          </h2>

          {monthlyData.length === 0 ? (

            <p className="text-gray-500">
              No monthly spending data available.
            </p>

          ) : (

            <ResponsiveContainer
              width="100%"
              height={400}
            >

              <BarChart
                data={monthlyData}
                margin={{
                  top: 20,
                  right: 30,
                  left: 10,
                  bottom: 5,
                }}
              >

                <CartesianGrid
                  strokeDasharray="3 3"
                />

                <XAxis
                  dataKey="month"
                />

                <YAxis />

                <Tooltip
                  formatter={(value) =>
                    `₹ ${value}`
                  }
                />

                <Legend />

                <Bar
                  dataKey="totalAmount"
                  name="Expenses"
                  fill="#8B5CF6"
                  radius={[8, 8, 0, 0]}
                />

              </BarChart>

            </ResponsiveContainer>

          )}

        </div>

        {/* SPENDING TREND LINE CHART */}
        <div className="mt-8 rounded-xl bg-white p-8 shadow-md">

          <h2 className="mb-6 text-2xl font-semibold">
            Spending Trend
          </h2>

          {monthlyData.length === 0 ? (

            <p className="text-gray-500">
              No spending trend data available.
            </p>

          ) : (

            <ResponsiveContainer
              width="100%"
              height={400}
            >

              <LineChart
                data={monthlyData}
                margin={{
                  top: 20,
                  right: 30,
                  left: 10,
                  bottom: 5,
                }}
              >

                <CartesianGrid
                  strokeDasharray="3 3"
                />

                <XAxis
                  dataKey="month"
                />

                <YAxis />

                <Tooltip
                  formatter={(value) =>
                    `₹ ${value}`
                  }
                />

                <Legend />

                <Line
                  type="monotone"
                  dataKey="totalAmount"
                  name="Expenses"
                  stroke="#2563EB"
                  strokeWidth={3}
                  dot={{ r: 6 }}
                  activeDot={{ r: 8 }}
                />

              </LineChart>

            </ResponsiveContainer>

          )}

        </div>

        {/* INCOME VS EXPENSE CHART */}
        <div className="mt-8 rounded-xl bg-white p-8 shadow-md">

          <h2 className="mb-6 text-2xl font-semibold">
            Income vs Expense
          </h2>

          {incomeExpenseData.length === 0 ? (

            <p className="text-gray-500">
              No income or expense data available.
            </p>

          ) : (

            <ResponsiveContainer
              width="100%"
              height={400}
            >

              <BarChart
                data={incomeExpenseData}
                margin={{
                  top: 20,
                  right: 30,
                  left: 10,
                  bottom: 5,
                }}
              >

                <CartesianGrid
                  strokeDasharray="3 3"
                />

                <XAxis
                  dataKey="month"
                />

                <YAxis />

                <Tooltip
                  formatter={(value) =>
                    `₹ ${value}`
                  }
                />

                <Legend />

                <Bar
                  dataKey="income"
                  name="Income"
                  fill="#10B981"
                  radius={[8, 8, 0, 0]}
                />

                <Bar
                  dataKey="expense"
                  name="Expense"
                  fill="#EF4444"
                  radius={[8, 8, 0, 0]}
                />

              </BarChart>

            </ResponsiveContainer>

          )}

        </div>

        {/* CATEGORY TABLE */}
        <div className="mt-8 rounded-xl bg-white p-8 shadow-md">

          <h2 className="mb-6 text-2xl font-semibold">
            Category Breakdown
          </h2>

          <table className="w-full">

            <thead className="border-b">

              <tr>

                <th className="py-3 text-left">
                  Category
                </th>

                <th className="py-3 text-right">
                  Amount
                </th>

              </tr>

            </thead>

            <tbody>

              {data.map((item) => (

                <tr
                  key={item.category}
                  className="border-b"
                >

                  <td className="py-3">
                    {item.category}
                  </td>

                  <td className="py-3 text-right font-semibold">
                    ₹ {item.totalAmount}
                  </td>

                </tr>

              ))}

            </tbody>

          </table>

        </div>

      </div>
    </div>
  );
}

export default Analytics;