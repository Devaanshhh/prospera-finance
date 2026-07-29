import { useEffect, useState } from "react";
import Sidebar from "../../components/layout/Sidebar";
import api from "../../api/axios";
import AddIncomeModal from "../../components/income/AddIncomeModal";

function Income() {
const [incomes, setIncomes] = useState([]);
const [showModal, setShowModal] = useState(false);
const [editingIncome, setEditingIncome] = useState(null);

const [category, setCategory] = useState("");
const [incomeDate, setIncomeDate] = useState("");

useEffect(() => {
fetchIncome();
}, []);

const fetchIncome = async () => {
try {
const response = await api.get("/income");
setIncomes(response.data);
} catch (error) {
console.error(error);
alert("Failed to load income.");
}
};

const applyFilters = async () => {
try {
const params = {};


  if (category) {
    params.category = category;
  }

  if (incomeDate) {
    params.incomeDate = incomeDate;
  }

  const response = await api.get(
    "/income/filter",
    { params }
  );

  setIncomes(response.data);
} catch (error) {
  console.error(error);
  alert("Failed to filter income.");
}


};

const resetFilters = async () => {
setCategory("");
setIncomeDate("");

await fetchIncome();


};

const deleteIncome = async (id) => {
const confirmDelete = window.confirm(
"Are you sure you want to delete this income?"
);

if (!confirmDelete) {
  return;
}

try {
  await api.delete(`/income/${id}`);

  alert("Income deleted successfully!");

  if (category || incomeDate) {
    await applyFilters();
  } else {
    await fetchIncome();
  }
} catch (error) {
  console.error(error);
  alert("Failed to delete income.");
}


};

const closeModal = () => {
setShowModal(false);
setEditingIncome(null);
};

const refreshIncome = async () => {
if (category || incomeDate) {
await applyFilters();
} else {
await fetchIncome();
}
};

return ( <div className="flex min-h-screen bg-slate-100">


  <Sidebar />

  <div className="ml-64 flex-1 p-10">

    <div className="mb-8 flex items-center justify-between">

      <h1 className="text-4xl font-bold">
        Income
      </h1>

      <button
        onClick={() => {
          setEditingIncome(null);
          setShowModal(true);
        }}
        className="rounded-lg bg-green-600 px-5 py-3 text-white transition hover:bg-green-700"
      >
        + Add Income
      </button>

    </div>

    <div className="mb-6 rounded-xl bg-white p-5 shadow-md">

      <div className="flex flex-wrap gap-4">

        <select
          value={category}
          onChange={(e) => {
            setCategory(e.target.value);
          }}
          className="rounded-lg border p-3"
        >
          <option value="">
            All Categories
          </option>

          <option value="SALARY">
            SALARY
          </option>

          <option value="FREELANCE">
            FREELANCE
          </option>

          <option value="BUSINESS">
            BUSINESS
          </option>

          <option value="INVESTMENT">
            INVESTMENT
          </option>

          <option value="RENTAL">
            RENTAL
          </option>

          <option value="BONUS">
            BONUS
          </option>

          <option value="GIFT">
            GIFT
          </option>

          <option value="OTHER">
            OTHER
          </option>

        </select>

        <input
          type="date"
          value={incomeDate}
          onChange={(e) => {
            setIncomeDate(e.target.value);
          }}
          className="rounded-lg border p-3"
        />

        <button
          onClick={applyFilters}
          className="rounded-lg bg-green-600 px-6 text-white hover:bg-green-700"
        >
          Apply
        </button>

        <button
          onClick={resetFilters}
          className="rounded-lg bg-gray-600 px-6 text-white hover:bg-gray-700"
        >
          Clear
        </button>

      </div>

    </div>

    <div className="overflow-hidden rounded-xl bg-white shadow-md">

      <table className="w-full">

        <thead className="bg-slate-200">

          <tr>

            <th className="p-4 text-left">
              Title
            </th>

            <th className="p-4 text-left">
              Category
            </th>

            <th className="p-4 text-left">
              Amount
            </th>

            <th className="p-4 text-left">
              Date
            </th>

            <th className="p-4 text-left">
              Actions
            </th>

          </tr>

        </thead>

        <tbody>

          {incomes.length === 0 ? (

            <tr>

              <td
                colSpan="5"
                className="p-8 text-center text-gray-500"
              >
                No Income Found
              </td>

            </tr>

          ) : (

            incomes.map((income) => (

              <tr
                key={income.id}
                className="border-t hover:bg-slate-50"
              >

                <td className="p-4">
                  {income.title}
                </td>

                <td className="p-4">
                  {income.category}
                </td>

                <td className="p-4 font-semibold text-green-600">
                  ₹ {income.amount}
                </td>

                <td className="p-4">
                  {income.incomeDate}
                </td>

                <td className="space-x-2 p-4">

                  <button
                    onClick={() => {
                      setEditingIncome(income);
                      setShowModal(true);
                    }}
                    className="rounded bg-yellow-500 px-3 py-1 text-white hover:bg-yellow-600"
                  >
                    Edit
                  </button>

                  <button
                    onClick={() => {
                      deleteIncome(income.id);
                    }}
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

    <AddIncomeModal
      closeModal={closeModal}
      refreshIncome={refreshIncome}
      editingIncome={editingIncome}
    />

  )}

</div>


);
}

export default Income;
