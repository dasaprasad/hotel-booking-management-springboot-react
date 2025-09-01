import React from "react";
import { Navigate, useLocation } from "react-router-dom";
import ApiService from "./ApiService";

// For authenticated users
export const ProtectedRoute = ({ children }) => {
  const location = useLocation();

  return ApiService.isAuthenticated() ? (
    children
  ) : (
    <Navigate to="/login" replace state={{ from: location }} />
  );
};

// Admin users only
export const AdminRoute = ({ children }) => {
  const location = useLocation();

  return ApiService.isAdmin() ? (
    children
  ) : (
    <Navigate to="/login" replace state={{ from: location }} />
  );
};
