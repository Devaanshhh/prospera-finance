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

  const [summary, setSummary] = useState({
    totalExpenses: 0,
    thisMonthExpenses: 0,
    expenseCount: 0,
    topCategory: "N/A",
  });

  useEffect(() => {
    fetchSummary();
    fetchBreakdown();
  }, []);

  const fetchSummary = async () => {
  try {
    const response = await api.get("/dashboard/summary");

    console.log(response.data);

    setSummary(response.data);
  } catch (err) {
    console.error(err);
  }
};

  const fetchBreakdown = async () => {
    try {
      const response = await api.get("/dashboard/category-breakdown");
      setData(response.data);
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <div className="flex bg-slate-100 min-h-screen">
      <Sidebar />

      <div className="flex-1 ml-64 p-10">

        <h1 className="text-4xl font-bold mb-8">
          Analytics
        </h1>

        {/* Summary Cards */}
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6 mb-8">

          <div className="bg-white rounded-xl shadow p-6">
            <p className="text-gray-500">Total Expenses</p>
            <h2 className="text-3xl font-bold">
              ₹ {summary.totalExpenses}
            </h2>
          </div>

          <div className="bg-white rounded-xl shadow p-6">
            <p className="text-gray-500">Monthly Expenses</p>
            <h2 className="text-3xl font-bold">
              ₹ {summary.thisMonthExpenses}
            </h2>
          </div>

          <div className="bg-white rounded-xl shadow p-6">
            <p className="text-gray-500">Transactions</p>
            <h2 className="text-3xl font-bold">
              {summary.expenseCount}
            </h2>
          </div>

          <div className="bg-white rounded-xl shadow p-6">
            <p className="text-gray-500">Top Category</p>
            <h2 className="text-3xl font-bold">
              {summary.topCategory}
            </h2>
          </div>

        </div>

        {/* Pie Chart */}
        <div className="bg-white rounded-xl shadow-md p-8">

          <h2 className="text-2xl font-semibold mb-6">
            Expense Breakdown
          </h2>

          {data.length === 0 ? (
            <p>No data available.</p>
          ) : (
            <ResponsiveContainer width="100%" height={400}>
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
                      key={index}
                      fill={COLORS[index % COLORS.length]}
                    />
                  ))}
                </Pie>

                <Tooltip />
                <Legend />

              </PieChart>
            </ResponsiveContainer>
          )}

        </div>

        {/* Category Table */}
        <div className="bg-white rounded-xl shadow-md p-8 mt-8">

          <h2 className="text-2xl font-semibold mb-6">
            Category Breakdown
          </h2>

          <table className="w-full">

            <thead className="border-b">
              <tr>
                <th className="text-left py-3">Category</th>
                <th className="text-right py-3">Amount</th>
              </tr>
            </thead>

            <tbody>

              {data.map((item) => (

                <tr key={item.category} className="border-b">

                  <td className="py-3">
                    {item.category}
                  </td>

                  <td className="text-right font-semibold">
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