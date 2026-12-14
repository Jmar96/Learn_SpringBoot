import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { API_BASE } from "../api";
import "../App.css";

export default function LoginPage({ onLoginSuccess }) {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");
  const navigate = useNavigate();

  async function handleLogin(e) {
    e.preventDefault();
    setError("");

    try {
      const res = await fetch(`${API_BASE}/auth/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ username, password }),
      });

      const data = await res.json();

      if (!res.ok) {
        setError(data.message || "Incorrect username or password.");
        return;
      }

      localStorage.setItem("jwt_token", data.token);
      onLoginSuccess(data.token);
      navigate("/todos");
    } catch {
      setError("Unable to connect to the Spring Boot server (port 8080).");
    }
  }

  return (
    <div className="page-container auth-container">
      <div className="header-row">
        <h2>Todo App Login</h2>
      </div>

      {error && <p className="error-msg">{error}</p>}

      <form onSubmit={handleLogin} className="stack-form">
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
          Login
        </button>
      </form>

      <p className="auth-footer">
        Don't have an account? <Link to="/register">Register here</Link>
      </p>
    </div>
  );
}
