import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { API_BASE, authHeaders } from "../api";
import "../App.css";

export default function TodosPage({ onLogout }) {
  const [todos, setTodos] = useState([]);
  const [newTask, setNewTask] = useState("");
  const [editingId, setEditingId] = useState(null);
  const [editingText, setEditingText] = useState("");
  const [error, setError] = useState("");
  const navigate = useNavigate();

  useEffect(() => {
    fetchTodos();
  }, []);

  function forceLogout() {
    localStorage.removeItem("jwt_token");
    onLogout();
    navigate("/login");
  }

  async function fetchTodos() {
    try {
      const res = await fetch(`${API_BASE}/todos`, { headers: authHeaders() });

      if (res.status === 401 || res.status === 403) {
        forceLogout();
        return;
      }

      const data = await res.json();
      setTodos(data);
    } catch {
      setError("Hindi ma-load ang todos mula sa server.");
    }
  }

  async function handleAddTodo(e) {
    e.preventDefault();
    if (!newTask.trim()) return;
    setError("");

    const res = await fetch(`${API_BASE}/todos`, {
      method: "POST",
      headers: authHeaders(true),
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
      headers: authHeaders(true),
      body: JSON.stringify({ task: todo.task, completed: !todo.completed }),
    });

    if (res.ok) {
      const updated = await res.json();
      setTodos(todos.map((item) => (item.id === todo.id ? updated : item)));
    }
  }

  function startEditing(todo) {
    setEditingId(todo.id);
    setEditingText(todo.task);
    setError("");
  }

  function cancelEditing() {
    setEditingId(null);
    setEditingText("");
  }

  async function handleSaveEdit(todo) {
    if (!editingText.trim()) {
      setError("Hindi pwedeng blangko ang edited task.");
      return;
    }

    const res = await fetch(`${API_BASE}/todos/${todo.id}`, {
      method: "PUT",
      headers: authHeaders(true),
      body: JSON.stringify({ task: editingText, completed: todo.completed }),
    });

    if (res.ok) {
      const updated = await res.json();
      setTodos(todos.map((item) => (item.id === todo.id ? updated : item)));
      cancelEditing();
    } else {
      const errData = await res.json();
      setError(errData.message || "Hindi na-update ang task.");
    }
  }

  async function handleDeleteTodo(id) {
    const res = await fetch(`${API_BASE}/todos/${id}`, {
      method: "DELETE",
      headers: authHeaders(),
    });

    if (res.ok) {
      setTodos(todos.filter((item) => item.id !== id));
    }
  }

  async function handleLogout() {
    await fetch(`${API_BASE}/auth/logout`, {
      method: "POST",
      headers: authHeaders(),
    });
    forceLogout();
  }

  return (
    <div className="page-container">
      <div className="header-row">
        <h2>My Todos</h2>
        <button onClick={handleLogout} className="btn btn-secondary">
          Logout
        </button>
      </div>

      {error && <p className="error-msg">{error}</p>}

      <form onSubmit={handleAddTodo} className="inline-form">
        <input
          type="text"
          className="text-input"
          placeholder="Maglagay ng bagong task..."
          value={newTask}
          onChange={(e) => setNewTask(e.target.value)}
        />
        <button type="submit" className="btn btn-primary">
          Add
        </button>
      </form>

      {todos.length === 0 ? (
        <p style={{ color: "#6b7280" }}>Wala ka pang tasks. Magdagdag sa itaas!</p>
      ) : (
        <ul className="todo-list">
          {todos.map((todo) => (
            <li key={todo.id} className="todo-item">
              {editingId === todo.id ? (
                <>
                  <input
                    type="text"
                    className="text-input"
                    value={editingText}
                    onChange={(e) => setEditingText(e.target.value)}
                  />
                  <div className="action-group">
                    <button onClick={() => handleSaveEdit(todo)} className="btn btn-success">
                      Save
                    </button>
                    <button onClick={cancelEditing} className="btn btn-secondary">
                      Cancel
                    </button>
                  </div>
                </>
              ) : (
                <>
                  <label className="todo-label">
                    <input
                      type="checkbox"
                      checked={todo.completed}
                      onChange={() => handleToggleComplete(todo)}
                    />
                    <span className={todo.completed ? "todo-completed" : ""}>{todo.task}</span>
                  </label>

                  <div className="action-group">
                    <button onClick={() => startEditing(todo)} className="btn-link-edit">
                      Edit
                    </button>
                    <button onClick={() => handleDeleteTodo(todo.id)} className="btn-link-delete">
                      Delete
                    </button>
                  </div>
                </>
              )}
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}
