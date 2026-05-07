import { useState } from "react";
import { useNavigate } from "react-router-dom";
import axios from "axios";
import "../App.css";

function AuthModal({ closeModal }) {
  const [isLogin, setIsLogin] = useState(true);

  const [formData, setFormData] = useState({
    name: "",
    email: "",
    password: "",
    confirmPassword: "",
  });

  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();

    // LOGIN section
   if (isLogin) {
  try {
    const response = await axios.post(
      "http://localhost:8080/users/login",
      {
        email: formData.email,
        password: formData.password,
      }
    );

    const user = response.data;

    localStorage.setItem("user", JSON.stringify(user));

    if (user.email === "admin@gmail.com") {
      navigate("/admin");
    } else {
      navigate("/UserDashboard"); 
    }

    closeModal();
    window.location.reload();

  } catch (error) {
    alert("Invalid email or password");
  }
}

    // REGISTER SECTION
    else {
      if (formData.password !== formData.confirmPassword) {
        alert("Passwords do not match");
        return;
      }

      try {
        const newUser = {
          name: formData.name,
          email: formData.email,
          password: formData.password,
        };

        await axios.post(
          "http://localhost:8080/users/addUser",
          newUser
        );

        alert("Registration successful");
        setIsLogin(true);

      } catch (error) {
        console.error(error);
        alert("Registration failed");
      }
    }
  };

  return (
    <div className="modal-overlay">
      <div className="modal-box">

        <button className="close-btn" onClick={closeModal}>X</button>

        {isLogin ? (
          <>
            <h2 className="authHeading">Login</h2>

            <input
              type="email"
              placeholder="Email"
              value={formData.email}
              onChange={(e) =>
                setFormData({ ...formData, email: e.target.value })
              }
            />

            <input
              type="password"
              placeholder="Password"
              value={formData.password}
              onChange={(e) =>
                setFormData({ ...formData, password: e.target.value })
              }
            />

            <button className="submit-btn" onClick={handleSubmit}>
              Login
            </button>

            <p> 
              Forgot Password?{" "}
              <span
                onClick={() => {
                  closeModal();
                  navigate("/forgot-password");
                }}
              >
                Reset
              </span>
            </p>

            <p>
              Don't have an account?{" "}
              <span onClick={() => setIsLogin(false)}>Register</span>
            </p>
          </>
        ) : (
          <>
            <h2 className="authHeading">Register</h2>

            <input
              type="text"
              placeholder="Name"
              value={formData.name}
              onChange={(e) =>
                setFormData({ ...formData, name: e.target.value })
              }
            />

            <input
              type="email"
              placeholder="Email"
              value={formData.email}
              onChange={(e) =>
                setFormData({ ...formData, email: e.target.value })
              }
            />

            <input
              type="password"
              placeholder="Password"
              value={formData.password}
              onChange={(e) =>
                setFormData({ ...formData, password: e.target.value })
              }
            /> 

            <input
              type="password"
              placeholder="Confirm Password"
              value={formData.confirmPassword}
              onChange={(e) =>
                setFormData({
                  ...formData,
                  confirmPassword: e.target.value,
                })
              }
            />

            <button className="submit-btn" onClick={handleSubmit}>
              Register
            </button>

            <p>
              Already have an account?{" "}
              <span onClick={() => setIsLogin(true)}>Login</span>
            </p>
          </>
        )}
      </div>
    </div>
  );
}

export default AuthModal;