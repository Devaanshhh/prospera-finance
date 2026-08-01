import { NavLink, useNavigate } from "react-router-dom";

const Sidebar = () => {
  const navigate = useNavigate();

  const menuItems = [
  { name: "Dashboard", path: "/dashboard" },
  { name: "Expenses", path: "/expenses" },
  { name: "Income", path: "/income" },
  { name: "Budget", path: "/budget" },
  { name: "Analytics", path: "/analytics" },
  { name: "Settings", path: "/settings" },
];

  const handleLogout = () => {
    localStorage.removeItem("token");
    navigate("/");
  };

  return (
    <div className="w-64 h-screen bg-slate-900 text-white fixed left-0 top-0 flex flex-col">
      <div className="text-3xl font-bold p-6 border-b border-slate-700">
        Prospera
      </div>

      <nav className="mt-6 flex-1">
        {menuItems.map((item) => (
          <NavLink
            key={item.name}
            to={item.path}
            className={({ isActive }) =>
              `block px-6 py-3 transition ${
                isActive
                  ? "bg-blue-600"
                  : "hover:bg-slate-800"
              }`
            }
          >
            {item.name}
          </NavLink>
        ))}
      </nav>

      <button
        onClick={handleLogout}
        className="m-4 bg-red-600 hover:bg-red-700 py-2 rounded-lg"
      >
        Logout
      </button>
    </div>
  );
};

export default Sidebar;