import { useEffect, useState } from "react";

const API_BASE = "http://localhost:8080/api";

export default function App() {
  const [token, setToken] = useState(() => localStorage.getItem("jwt_token") || "");
  const [isRegisterMode, setIsRegisterMode] = useState(false);
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");

  const [todos, setTodos] = useState([]);
  const [newTask, setNewTask] = useState("");
  const [message, setMessage] = useState("");
  const [error, setError] = useState("");

  // Automatic na kukunin ang todos kapag may valid token na
  useEffect(() => {
    if (!token) return;
    fetchTodos();
  }, [token]);

  async function handleAuthSubmit(e) {
    e.preventDefault();
    setError("");
    setMessage("");

    const endpoint = isRegisterMode ? "/auth/register" : "/auth/login";

    try {
      const res = await fetch(`${API_BASE}${endpoint}`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ username, password }),
      });

      const data = await res.json();

      if (!res.ok) {
        setError(data.message || "May error sa authentication.");
        return;
      }

      if (isRegisterMode) {
        setMessage("Account created! Mag-login ka na ngayon.");
        setIsRegisterMode(false);
        setPassword("");
      } else {
        localStorage.setItem("jwt_token", data.token);
        setToken(data.token);
        setUsername("");
        setPassword("");
      }
    } catch {
      setError("Hindi makakonekta sa Spring Boot server (port 8080).");
    }
  }

  async function fetchTodos() {
    try {
      const res = await fetch(`${API_BASE}/todos`, {
        headers: { Authorization: `Bearer ${token}` },
      });

      if (res.status === 401 || res.status === 403) {
        clearSession("Session expired. Mag-login ulit.");
        return;
      }

      const data = await res.json();
      setTodos(data);
    } catch {
      setError("Hindi ma-load ang todos.");
    }
  }

  async function handleAddTodo(e) {
    e.preventDefault();
    if (!newTask.trim()) return;
    setError("");

    const res = await fetch(`${API_BASE}/todos`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${token}`,
      },
      body: JSON.stringify({ task: newTask, completed: false }),
    });

    if (res.ok) {
      const created = await res.json();
      setTodos([...todos, created]);
      setNewTask("");
    } else {
      const errData = await res.json();
      setError(errData.message || "Hindi na-save ang task.");
    }
  }

  async function handleToggleComplete(todo) {
    const res = await fetch(`${API_BASE}/todos/${todo.id}`, {
      method: "PUT",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${token}`,
      },
      body: JSON.stringify({ task: todo.task, completed: !todo.completed }),
    });

    if (res.ok) {
      const updated = await res.json();
      setTodos(todos.map((item) => (item.id === todo.id ? updated : item)));
    }
  }

  async function handleDeleteTodo(id) {
    const res = await fetch(`${API_BASE}/todos/${id}`, {
      method: "DELETE",
      headers: { Authorization: `Bearer ${token}` },
    });

    if (res.ok) {
      setTodos(todos.filter((item) => item.id !== id));
    }
  }

  async function handleLogout() {
    await fetch(`${API_BASE}/auth/logout`, {
      method: "POST",
      headers: { Authorization: `Bearer ${token}` },
    });
    clearSession("Naka-logout ka na.");
  }

  function clearSession(infoMsg) {
    localStorage.removeItem("jwt_token");
    setToken("");
    setTodos([]);
    setMessage(infoMsg);
  }

  // VIEW 1: Login / Register Form
  if (!token) {
    return (
      <div style={{ maxWidth: 400, margin: "60px auto", fontFamily: "sans-serif" }}>
        <h2>{isRegisterMode ? "Create Account" : "Todo App Login"}</h2>

        {message && <p style={{ color: "green" }}>{message}</p>}
        {error && <p style={{ color: "crimson" }}>{error}</p>}

        <form onSubmit={handleAuthSubmit} style={{ display: "grid", gap: 12 }}>
          <input
            type="text"
            placeholder="Username"
            value={username}
            onChange={(e) => setUsername(e.target.value)}
            required
            style={{ padding: 10 }}
          />
          <input
            type="password"
            placeholder="Password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
            style={{ padding: 10 }}
          />
          <button type="submit" style={{ padding: 10, cursor: "pointer" }}>
            {isRegisterMode ? "Register" : "Login"}
          </button>
        </form>

        <button
          type="button"
          onClick={() => {
            setIsRegisterMode(!isRegisterMode);
            setError("");
            setMessage("");
          }}
          style={{ marginTop: 14, background: "none", border: "none", color: "#0969da", cursor: "pointer" }}
        >
          {isRegisterMode ? "May account na? Mag-login" : "Wala pang account? Mag-register"}
        </button>
      </div>
    );
  }

  // VIEW 2: Logged-in Todo List
  return (
    <div style={{ maxWidth: 520, margin: "40px auto", fontFamily: "sans-serif" }}>
      <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center" }}>
        <h2>My Todos</h2>
        <button onClick={handleLogout} style={{ padding: "6px 12px", cursor: "pointer" }}>
          Logout
        </button>
      </div>

      {error && <p style={{ color: "crimson" }}>{error}</p>}

      <form onSubmit={handleAddTodo} style={{ display: "flex", gap: 8, marginBottom: 20 }}>
        <input
          type="text"
          placeholder="Maglagay ng bagong task..."
          value={newTask}
          onChange={(e) => setNewTask(e.target.value)}
          style={{ flex: 1, padding: 10 }}
        />
        <button type="submit" style={{ padding: "10px 16px", cursor: "pointer" }}>
          Add
        </button>
      </form>

      {todos.length === 0 ? (
        <p style={{ color: "#666" }}>Wala ka pang tasks. Magdagdag sa itaas!</p>
      ) : (
        <ul style={{ listStyle: "none", padding: 0, display: "grid", gap: 8 }}>
          {todos.map((todo) => (
            <li
              key={todo.id}
              style={{
                display: "flex",
                justifyContent: "space-between",
                alignItems: "center",
                padding: 10,
                border: "1px solid #ddd",
                borderRadius: 6,
              }}
            >
              <label style={{ display: "flex", alignItems: "center", gap: 10, cursor: "pointer" }}>
                <input
                  type="checkbox"
                  checked={todo.completed}
                  onChange={() => handleToggleComplete(todo)}
                />
                <span style={{ textDecoration: todo.completed ? "line-through" : "none" }}>
                  {todo.task}
                </span>
              </label>

              <button
                onClick={() => handleDeleteTodo(todo.id)}
                style={{ color: "crimson", border: "none", background: "none", cursor: "pointer" }}
              >
                Delete
              </button>
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}
