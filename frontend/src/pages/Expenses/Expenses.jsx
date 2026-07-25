import { useEffect, useState } from "react";
import Sidebar from "../../components/layout/Sidebar";
import api from "../../api/axios";
import AddExpenseModal from "../../components/expenses/AddExpenseModal";

function Expenses() {
  const [expenses, setExpenses] = useState([]);
  const [showModal, setShowModal] = useState(false);
  const [editingExpense, setEditingExpense] = useState(null);

  useEffect(() => {
    fetchExpenses();
  }, []);

  const fetchExpenses = async () => {
    try {
      const response = await api.get("/expenses");
      setExpenses(response.data);
    } catch (error) {
      console.error(error);
    }
  };

  const deleteExpense = async (id) => {
    const confirmDelete = window.confirm(
      "Are you sure you want to delete this expense?"
    );

    if (!confirmDelete) return;

    try {
      await api.delete(`/expenses/${id}`);
      alert("Expense deleted successfully!");
      fetchExpenses();
    } catch (error) {
      console.error(error);
      alert("Failed to delete expense.");
    }
  };

  return (
    <div className="flex bg-slate-100 min-h-screen">
      <Sidebar />

      <div className="flex-1 ml-64 p-10">

        <div className="flex justify-between items-center mb-8">
          <h1 className="text-4xl font-bold">
            Expenses
          </h1>

          <button
            onClick={() => {
              setEditingExpense(null);
              setShowModal(true);
            }}
            className="bg-blue-600 text-white px-5 py-3 rounded-lg hover:bg-blue-700 transition"
          >
            + Add Expense
          </button>
        </div>

        <div className="bg-white rounded-xl shadow-md overflow-hidden">

          <table className="w-full">

            <thead className="bg-slate-200">
              <tr>
                <th className="text-left p-4">Title</th>
                <th className="text-left p-4">Category</th>
                <th className="text-left p-4">Amount</th>
                <th className="text-left p-4">Date</th>
                <th className="text-left p-4">Actions</th>
              </tr>
            </thead>

            <tbody>

              {expenses.length === 0 ? (

                <tr>
                  <td
                    colSpan="5"
                    className="text-center p-8 text-gray-500"
                  >
                    No Expenses Found
                  </td>
                </tr>

              ) : (

                expenses.map((expense) => (

                  <tr
                    key={expense.id}
                    className="border-t hover:bg-slate-50"
                  >
                    <td className="p-4">
                      {expense.title}
                    </td>

                    <td className="p-4">
                      {expense.category}
                    </td>

                    <td className="p-4 font-semibold text-red-600">
                      ₹ {expense.amount}
                    </td>

                    <td className="p-4">
                      {expense.expenseDate}
                    </td>

                    <td className="p-4 space-x-2">

                      <button
                        onClick={() => {
                          setEditingExpense(expense);
                          setShowModal(true);
                        }}
                        className="bg-yellow-500 text-white px-3 py-1 rounded hover:bg-yellow-600"
                      >
                        Edit
                      </button>

                      <button
                        onClick={() => deleteExpense(expense.id)}
                        className="bg-red-600 text-white px-3 py-1 rounded hover:bg-red-700"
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
        <AddExpenseModal
          closeModal={() => {
            setShowModal(false);
            setEditingExpense(null);
          }}
          refreshExpenses={fetchExpenses}
          editingExpense={editingExpense}
        />
      )}

    </div>
  );
}

export default Expenses;