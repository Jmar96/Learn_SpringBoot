export const API_BASE = "http://localhost:8080/api";

export function authHeaders(includeJson = false) {
  const token = localStorage.getItem("jwt_token");
  const headers = {
    Authorization: `Bearer ${token}`,
  };
  if (includeJson) {
    headers["Content-Type"] = "application/json";
  }
  return headers;
}
