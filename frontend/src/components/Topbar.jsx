import { useNavigate } from "react-router-dom";

function Topbar() {
  const navigate = useNavigate();

  const handleLogout = () => {
    localStorage.removeItem("token");
    navigate("/login");
  };

  return (
    <header className="topbar">
      <div>
        <p className="fittrack-label">FITTRACK</p>
        <h2 className="fittrack-title">Performance Dashboard</h2>
      </div>

      <button
        className="topbar-profile"
        onClick={handleLogout}
        type="button"
      >
        Terminar sessão
      </button>
    </header>
  );
}

export default Topbar;