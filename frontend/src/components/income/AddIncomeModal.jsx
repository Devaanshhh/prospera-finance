import { useEffect, useState } from "react";
import api from "../../api/axios";

function AddIncomeModal({
closeModal,
refreshIncome,
editingIncome,
}) {
const [form, setForm] = useState({
title: "",
amount: "",
category: "SALARY",
incomeDate: "",
description: "",
});

useEffect(() => {
if (editingIncome) {
setForm({
title: editingIncome.title || "",
amount: editingIncome.amount || "",
category: editingIncome.category || "SALARY",
incomeDate: editingIncome.incomeDate || "",
description: editingIncome.description || "",
});
} else {
setForm({
title: "",
amount: "",
category: "SALARY",
incomeDate: "",
description: "",
});
}
}, [editingIncome]);

const handleChange = (e) => {
setForm((previousForm) => ({
...previousForm,
[e.target.name]: e.target.value,
}));
};

const handleSubmit = async (e) => {
e.preventDefault();

try {
  if (editingIncome) {
    await api.put(
      `/income/${editingIncome.id}`,
      form
    );

    alert("Income updated successfully!");
  } else {
    await api.post("/income", form);

    alert("Income added successfully!");
  }

  await refreshIncome();
  closeModal();
} catch (error) {
  console.error(error);

  alert(
    editingIncome
      ? "Failed to update income."
      : "Failed to add income."
  );
}


};

return ( <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/50"> <div className="w-[450px] rounded-xl bg-white p-6 shadow-xl">


    <h2 className="mb-6 text-2xl font-bold">
      {editingIncome
        ? "Edit Income"
        : "Add Income"}
    </h2>

    <form
      onSubmit={handleSubmit}
      className="space-y-4"
    >

      <input
        type="text"
        name="title"
        placeholder="Income title"
        value={form.title}
        onChange={handleChange}
        className="w-full rounded border p-3"
        required
      />

      <input
        type="number"
        name="amount"
        placeholder="Amount"
        value={form.amount}
        onChange={handleChange}
        min="0.01"
        step="0.01"
        className="w-full rounded border p-3"
        required
      />

      <select
        name="category"
        value={form.category}
        onChange={handleChange}
        className="w-full rounded border p-3"
      >
        <option value="SALARY">SALARY</option>
        <option value="FREELANCE">FREELANCE</option>
        <option value="BUSINESS">BUSINESS</option>
        <option value="INVESTMENT">INVESTMENT</option>
        <option value="RENTAL">RENTAL</option>
        <option value="BONUS">BONUS</option>
        <option value="GIFT">GIFT</option>
        <option value="OTHER">OTHER</option>
      </select>

      <input
        type="date"
        name="incomeDate"
        value={form.incomeDate}
        onChange={handleChange}
        className="w-full rounded border p-3"
        required
      />

      <textarea
        name="description"
        placeholder="Description (optional)"
        value={form.description}
        onChange={handleChange}
        rows={3}
        className="w-full rounded border p-3"
      />

      <div className="flex justify-end gap-3">

        <button
          type="button"
          onClick={closeModal}
          className="rounded bg-gray-300 px-4 py-2 hover:bg-gray-400"
        >
          Cancel
        </button>

        <button
          type="submit"
          className="rounded bg-green-600 px-5 py-2 text-white hover:bg-green-700"
        >
          {editingIncome
            ? "Update"
            : "Save"}
        </button>

      </div>

    </form>

  </div>
</div>


);
}

export default AddIncomeModal;
