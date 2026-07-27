import { useEffect, useState } from "react";
import api from "../../api/axios";

function AddExpenseModal({
  closeModal,
  refreshExpenses,
  editingExpense,
}) {
  const [form, setForm] = useState({
    title: "",
    amount: "",
    category: "FOOD",
    expenseDate: "",
    description: "",
  });

  useEffect(() => {
    if (editingExpense) {
      setForm({
        title: editingExpense.title || "",
        amount: editingExpense.amount || "",
        category: editingExpense.category || "FOOD",
        expenseDate: editingExpense.expenseDate || "",
        description: editingExpense.description || "",
      });
    } else {
      setForm({
        title: "",
        amount: "",
        category: "FOOD",
        expenseDate: "",
        description: "",
      });
    }
  }, [editingExpense]);

  const handleChange = (e) => {
    setForm((prev) => ({
      ...prev,
      [e.target.name]: e.target.value,
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      if (editingExpense) {
        await api.put(`/expenses/${editingExpense.id}`, form);
        alert("Expense Updated Successfully!");
      } else {
        await api.post("/expenses", form);
        alert("Expense Added Successfully!");
      }

      await refreshExpenses();

      setForm({
        title: "",
        amount: "",
        category: "FOOD",
        expenseDate: "",
        description: "",
      });

closeModal();
    } catch (error) {
      console.error(error);
      alert(
        editingExpense
          ? "Failed to update expense."
          : "Failed to add expense."
      );
    }
  };

  return (
    <div className="fixed inset-0 bg-black/50 flex justify-center items-center z-50">
      <div className="bg-white rounded-xl w-[450px] p-6 shadow-xl">
        <h2 className="text-2xl font-bold mb-6">
          {editingExpense ? "Edit Expense" : "Add Expense"}
        </h2>

        <form onSubmit={handleSubmit} className="space-y-4">

          <input
            type="text"
            name="title"
            placeholder="Title"
            value={form.title}
            onChange={handleChange}
            className="w-full border rounded p-3"
            required
          />

          <input
            type="number"
            name="amount"
            placeholder="Amount"
            value={form.amount}
            onChange={handleChange}
            className="w-full border rounded p-3"
            required
          />

          <select
            name="category"
            value={form.category}
            onChange={handleChange}
            className="w-full border rounded p-3"
          >
            <option value="FOOD">FOOD</option>
            <option value="TRAVEL">TRAVEL</option>
            <option value="SHOPPING">SHOPPING</option>
            <option value="ENTERTAINMENT">ENTERTAINMENT</option>
            <option value="BILLS">BILLS</option>
            <option value="HEALTH">HEALTH</option>
            <option value="OTHER">OTHER</option>
          </select>

          <input
            type="date"
            name="expenseDate"
            value={form.expenseDate}
            onChange={handleChange}
            className="w-full border rounded p-3"
            required
          />

          <textarea
            name="description"
            placeholder="Description"
            value={form.description}
            onChange={handleChange}
            className="w-full border rounded p-3"
            rows={3}
          />

          <div className="flex justify-end gap-3">
            <button
              type="button"
              onClick={closeModal}
              className="px-4 py-2 bg-gray-300 rounded hover:bg-gray-400"
            >
              Cancel
            </button>

            <button
              type="submit"
              className="px-5 py-2 bg-blue-600 text-white rounded hover:bg-blue-700"
            >
              {editingExpense ? "Update" : "Save"}
            </button>
          </div>

        </form>
      </div>
    </div>
  );
}

export default AddExpenseModal;