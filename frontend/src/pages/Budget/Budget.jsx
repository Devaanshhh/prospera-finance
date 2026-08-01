import { useEffect, useState } from "react";
import Sidebar from "../../components/layout/Sidebar";
import api from "../../api/axios";
import AddBudgetModal from "../../components/budget/AddBudgetModal";

function Budget() {
  const [budgets, setBudgets] = useState([]);
  const [showModal, setShowModal] = useState(false);
  const [editingBudget, setEditingBudget] = useState(null);

  const fetchBudgets = async () => {
    try {
      const response = await api.get("/budgets");
      setBudgets(response.data);
    } catch (error) {
      console.error(error);
      alert("Failed to load budgets.");
    }
  };

  const deleteBudget = async (id) => {
    const confirmDelete = window.confirm(
      "Are you sure you want to delete this budget?"
    );

    if (!confirmDelete) {
      return;
    }

    try {
      await api.delete(`/budgets/${id}`);

      alert("Budget deleted successfully!");

      await fetchBudgets();
    } catch (error) {
      console.error(error);

      alert("Failed to delete budget.");
    }
  };

  useEffect(() => {
    fetchBudgets();
  }, []);

  return (
    <div className="flex min-h-screen bg-slate-100">
      <Sidebar />

      <div className="ml-64 flex-1 p-10">
        <div className="mb-8 flex items-center justify-between">
          <h1 className="text-4xl font-bold">Budget</h1>

          <button
            onClick={() => {
              setEditingBudget(null);
              setShowModal(true);
            }}
            className="rounded-lg bg-purple-600 px-5 py-3 text-white hover:bg-purple-700"
          >
            + Add Budget
          </button>
        </div>

        <div className="overflow-hidden rounded-xl bg-white shadow-md">
          <table className="w-full">
            <thead className="bg-slate-200">
              <tr>
                <th className="p-4 text-left">Category</th>
                <th className="p-4 text-left">Budget</th>
                <th className="p-4 text-left">Spent</th>
                <th className="p-4 text-left">Remaining</th>
                <th className="p-4 text-left">Usage</th>
                <th className="p-4 text-left">Month</th>
                <th className="p-4 text-left">Actions</th>
              </tr>
            </thead>

            <tbody>
              {budgets.length === 0 ? (
                <tr>
                  <td
                    colSpan="7"
                    className="p-8 text-center text-gray-500"
                  >
                    No Budgets Found
                  </td>
                </tr>
              ) : (
                budgets.map((budget) => (
                  <tr
                    key={budget.id}
                    className="border-t hover:bg-slate-50"
                  >
                    <td className="p-4 font-medium">
                      {budget.category}
                    </td>

                    <td className="p-4">
                      ₹ {budget.budgetAmount}
                    </td>

                    <td className="p-4 text-red-600">
                      ₹ {budget.spentAmount}
                    </td>

                    <td className="p-4 text-green-600">
                      ₹ {budget.remainingAmount}
                    </td>

                    <td className="p-4">
                      {budget.percentageUsed}%
                    </td>

                    <td className="p-4">
                      {new Date(
                        `${budget.budgetMonth}T00:00:00`
                      ).toLocaleDateString("en-IN", {
                        month: "long",
                        year: "numeric",
                      })}
                    </td>

                    <td className="space-x-2 p-4">
                      <button
                        onClick={() => {
                          setEditingBudget(budget);
                          setShowModal(true);
                        }}
                        className="rounded bg-yellow-500 px-3 py-1 text-white hover:bg-yellow-600"
                      >
                        Edit
                      </button>

                      <button
                        onClick={() => deleteBudget(budget.id)}
                        className="rounded bg-red-600 px-3 py-1 text-white hover:bg-red-700"
                      >
                        Delete
                      </button>
                    </td>
                  </tr>
                ))
              )}
            </tbody>
          </table>
        </div>
      </div>

      {showModal && (
        <AddBudgetModal
          closeModal={() => {
            setShowModal(false);
            setEditingBudget(null);
          }}
          refreshBudgets={fetchBudgets}
          editingBudget={editingBudget}
        />
      )}
    </div>
  );
}

export default Budget;