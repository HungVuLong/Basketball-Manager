import { Navigate, Outlet } from 'react-router-dom';

export function ProtectedRoute() {
  return localStorage.getItem('bm_token') ? <Outlet /> : <Navigate to="/login" replace />;
}
