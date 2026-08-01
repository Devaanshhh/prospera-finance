import { useEffect, useState } from "react";
import api from "../../api/axios";

function AddBudgetModal({
  closeModal,
  refreshBudgets,
  editingBudget,
}) {
  const [category, setCategory] = useState("");
  const [amount, setAmount] = useState("");
  const [budgetMonth, setBudgetMonth] = useState("");

  useEffect(() => {
    if (editingBudget) {
      setCategory(editingBudget.category);
      setAmount(editingBudget.amount);
      setBudgetMonth(editingBudget.budgetMonth);
    } else {
      setCategory("");
      setAmount("");
      setBudgetMonth("");
    }
  }, [editingBudget]);

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (!category || !amount || !budgetMonth) {
      alert("Please fill in all fields.");
      return;
    }

    const budgetData = {
      category,
      amount: Number(amount),
      budgetMonth,
    };

    try {
      if (editingBudget) {
        await api.put(
          `/budgets/${editingBudget.id}`,
          budgetData
        );

        alert("Budget updated successfully!");
      } else {
        await api.post(
          "/budgets",
          budgetData
        );

        alert("Budget added successfully!");
      }

      await refreshBudgets();
      closeModal();
    } catch (error) {
      console.error(error);

      const message =
        error.response?.data?.message ||
        error.response?.data ||
        "Failed to save budget.";

      alert(message);
    }
  };

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/50">
      <div className="w-full max-w-md rounded-xl bg-white p-6 shadow-xl">
        <div className="mb-6 flex items-center justify-between">
          <h2 className="text-2xl font-bold">
            {editingBudget
              ? "Edit Budget"
              : "Add Budget"}
          </h2>

          <button
            onClick={closeModal}
            className="text-2xl text-gray-500 hover:text-gray-800"
          >
            ×
          </button>
        </div>

        <form
          onSubmit={handleSubmit}
          className="space-y-4"
        >
          <div>
            <label className="mb-1 block font-medium">
              Category
            </label>

            <select
              value={category}
              onChange={(e) =>
                setCategory(e.target.value)
              }
              className="w-full rounded-lg border p-3"
            >
              <option value="">
                Select Category
              </option>

              <option value="FOOD">
                FOOD
              </option>

              <option value="TRAVEL">
                TRAVEL
              </option>

              <option value="SHOPPING">
                SHOPPING
              </option>

              <option value="ENTERTAINMENT">
                ENTERTAINMENT
              </option>

              <option value="BILLS">
                BILLS
              </option>

              <option value="HEALTH">
                HEALTH
              </option>

              <option value="OTHER">
                OTHER
              </option>
            </select>
          </div>

          <div>
            <label className="mb-1 block font-medium">
              Budget Amount
            </label>

            <input
              type="number"
              min="1"
              placeholder="Enter budget amount"
              value={amount}
              onChange={(e) =>
                setAmount(e.target.value)
              }
              className="w-full rounded-lg border p-3"
            />
          </div>

          <div>
            <label className="mb-1 block font-medium">
              Budget Month
            </label>

            <input
              type="date"
              value={budgetMonth}
              onChange={(e) =>
                setBudgetMonth(e.target.value)
              }
              className="w-full rounded-lg border p-3"
            />
          </div>

          <div className="flex justify-end gap-3 pt-3">
            <button
              type="button"
              onClick={closeModal}
              className="rounded-lg bg-gray-500 px-5 py-3 text-white hover:bg-gray-600"
            >
              Cancel
            </button>

            <button
              type="submit"
              className="rounded-lg bg-purple-600 px-5 py-3 text-white hover:bg-purple-700"
            >
              {editingBudget
                ? "Update Budget"
                : "Add Budget"}
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}

export default AddBudgetModal;