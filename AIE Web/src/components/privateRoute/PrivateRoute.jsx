import React from "react";
import { Navigate } from "react-router-dom";
import { useUser } from "../../context/UserContext";

const PrivateRoute = ({ children, allowedRoles }) => {
  const { user, loading } = useUser();

  if (loading) return null; // or show <Loader />

  if (!user){
    return <Navigate to="/login" replace />;
  } 

  if (allowedRoles && !allowedRoles.includes(user?.role)) {
    // Optional: Redirect to "not authorized" or fallback route
    return <Navigate to="/not-authorized" replace />;
  }

  return children;
};

export default PrivateRoute;
