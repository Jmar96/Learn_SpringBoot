import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { API_BASE } from "../api";
import "../App.css";

export default function RegisterPage() {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");
  const navigate = useNavigate();

  async function handleRegister(e) {
    e.preventDefault();
    setError("");

    try {
      const res = await fetch(`${API_BASE}/auth/register`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ username, password }),
      });

      const data = await res.json();

      if (!res.ok) {
        setError(data.message || "Hindi ma-register ang account.");
        return;
      }

      alert("Account created! Mag-login ka na ngayon.");
      navigate("/login");
    } catch {
      setError("Hindi makakonekta sa Spring Boot server (port 8080).");
    }
  }

  return (
    <div className="page-container auth-container">
      <div className="header-row">
        <h2>Create Account</h2>
      </div>

      {error && <p className="error-msg">{error}</p>}

      <form onSubmit={handleRegister} className="stack-form">
        <input
          type="text"
          className="text-input"
          placeholder="Username"
          value={username}
          onChange={(e) => setUsername(e.target.value)}
          required
        />
        <input
          type="password"
          className="text-input"
          placeholder="Password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          required
        />
        <button type="submit" className="btn btn-primary">
          Register
        </button>
      </form>

      <p className="auth-footer">
        May account na? <Link to="/login">Mag-login dito</Link>
      </p>
    </div>
  );
}
