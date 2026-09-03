import { NavLink } from "react-router-dom";

function Sidebar() {
  return (
    <aside className="sidebar">
      <div className="sidebar-brand">FitTrack</div>

      <nav className="sidebar-nav">
        <NavLink
          to="/dashboard"
          className={({ isActive }) =>
            isActive ? "sidebar-link active" : "sidebar-link"
          }
        >
          Dashboard
        </NavLink>

        <NavLink to="/workouts" className="sidebar-link">
          Workouts
        </NavLink>

        <NavLink to="/training-plans" className="sidebar-link">
          Planos
        </NavLink>

        <NavLink to="/exercises" className="sidebar-link">
          Exercícios
        </NavLink>

        <NavLink to="/weight" className="sidebar-link">
          Peso
        </NavLink>
      </nav>
    </aside>
  );
}

export default Sidebar;