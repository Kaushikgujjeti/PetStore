import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import AuthModal from "./AuthModal";
import "../App.css";

function Header() {
  const [openModal, setOpenModal] = useState(false);
  const [user, setUser] = useState(null);

  const navigate = useNavigate();

  useEffect(() => {
    const storedUser = JSON.parse(localStorage.getItem("user"));
    setUser(storedUser);
  }, []);

  const handleLogout = () => {
    localStorage.removeItem("user");
    window.location.reload();
  };

  return (
    <>
      <header className="header">
        <h2>PetStore</h2>

        {user ? (
          <div className="header-right">
            <span>Welcome, {user.name}</span>

            <button onClick={() => navigate("/cart")}>
              Cart
            </button>

            <button onClick={handleLogout}>
              Logout
            </button>
          </div>
        ) : (
          <button onClick={() => setOpenModal(true)}>
            Login / Register
          </button>
        )}
      </header>

      {openModal && (
        <AuthModal closeModal={() => setOpenModal(false)} />
      )}
    </>
  );
}

export default Header;