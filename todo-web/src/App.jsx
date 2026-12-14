import { useState } from "react";
import { BrowserRouter, Navigate, Route, Routes } from "react-router-dom";
import LoginPage from "./pages/LoginPage";
import RegisterPage from "./pages/RegisterPage";
import TodosPage from "./pages/TodosPage";

export default function App() {
  const [token, setToken] = useState(() => localStorage.getItem("jwt_token") || "");

  return (
    <BrowserRouter>
      <Routes>
        <Route
          path="/login"
          element={
            token ? <Navigate to="/todos" replace /> : <LoginPage onLoginSuccess={setToken} />
          }
        />
        <Route
          path="/register"
          element={token ? <Navigate to="/todos" replace /> : <RegisterPage />}
        />
        <Route
          path="/todos"
          element={
            token ? <TodosPage onLogout={() => setToken("")} /> : <Navigate to="/login" replace />
          }
        />
        <Route path="*" element={<Navigate to={token ? "/todos" : "/login"} replace />} />
      </Routes>
    </BrowserRouter>
  );
}
