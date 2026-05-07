import { useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";
import "../App.css";

function ForgetPassword() {

  const [email, setEmail] = useState("");
  const [otp, setOtp] = useState("");
  const [generatedOtp, setGeneratedOtp] = useState("");

  const [password, setPassword] = useState("");
  const [confirmPassword, setConfirmPassword] = useState("");

  const [otpSent, setOtpSent] = useState(false);
  const [otpVerified, setOtpVerified] = useState(false);

  const navigate = useNavigate();

  // SEND OTP (frontend only)
  const handleSendOtp = async () => {
  if (!email) {
    alert("Enter email first");
    return;
  }

  try {
    const res = await axios.post("http://localhost:8080/users/sendotp", {
      email: email
    });

    alert(res.data); // should say "OTP sent to email"
    setOtpSent(true);

  } catch (err) {
    console.error(err);
    alert("Failed to send OTP");
  }
};

  // VERIFY OTP (frontend only)
  const handleVerifyOtp = async () => {
    try {
    const res = await axios.post("http://localhost:8080/users/verifyotp", {
      email: email,
      otp: otp
    });

    alert(res.data); // should say "OTP sent to email"
    setOtpVerified(true);

  } catch (err) {
    console.error(err);
    alert("Invalid OTP");
  }
  };

  // RESET PASSWORD 
  const handleReset = async (e) => {
    e.preventDefault();

    if (!otpVerified) {
      alert("Verify OTP first");
      return;
    }

    if (password !== confirmPassword) {
      alert("Passwords do not match");
      return;
    }

    try {
      await axios.post("http://localhost:8080/login/forgotPass", {
        email: email,
        password: password
      });

      alert("Password updated successfully");
      navigate("/");

    } catch (error) {
      alert("User not found");
    }
  };

  return (
    <div className="reset-container">

      <h2 style={{ color: "black" }}>Reset Password</h2>

      <form onSubmit={handleReset} className="reset-form">

        {/* EMAIL */}
        <input
          type="email"
          placeholder="Enter Email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          required
        />

        <button type="button" onClick={handleSendOtp}>
          Send OTP
        </button>

        {/* OTP */}
        {otpSent && (
          <>
            <input
              type="text"
              placeholder="Enter OTP"
              value={otp}
              onChange={(e) => setOtp(e.target.value)}
            />

            <button type="button" onClick={handleVerifyOtp}>
              Verify OTP
            </button>
          </>
        )}

        {/* PASSWORD (locked until OTP verified) */}
        <input
          type="password"
          placeholder="New Password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          disabled={!otpVerified}
          required
        />

        <input
          type="password"
          placeholder="Confirm Password"
          value={confirmPassword}
          onChange={(e) => setConfirmPassword(e.target.value)}
          disabled={!otpVerified}
          required
        />

        <button type="submit" disabled={!otpVerified}>
          Reset Password
        </button>

      </form>
    </div>
  );
}

export default ForgetPassword;