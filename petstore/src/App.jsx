import { useState } from "react";
import { Route, Routes } from "react-router-dom";

import Home from "./pages/Home";
import "./App.css";
import Header from "./components/Header";
import Footer from "./components/Footer";
import ForgetPassword from "./components/ForgetPassword";
import Admin from "./pages/Admin";
import UserDashboard from "./components/temp";
import AuthModal from "./components/AuthModal";
import Cart from "./components/Cart";


function App() {
  const [showModal, setShowModal] = useState(false);

  return (
    <div>
      <Header openModal={() => setShowModal(true)} />

      {showModal && (
        <AuthModal closeModal={() => setShowModal(false)} />
      )}

      <main>
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/forgot-password" element={<ForgetPassword />} />
          <Route path="/admin" element={<Admin />} />
          <Route path="/UserDashboard" element={<UserDashboard />} />
          <Route path="/cart" element={<Cart />} />
        </Routes>
      </main>

      <Footer />
    </div>
  );
}

export default App;