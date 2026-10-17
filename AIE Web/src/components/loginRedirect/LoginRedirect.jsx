import React from 'react';
import { Navigate } from 'react-router-dom';
import LoginPage from "../../pages/loginPage/LoginPage"

const LoginRedirect = ({ user }) => {
  if (user) {
    if (user?.role === "MANAGER") {
      return <Navigate to="/create-task" />;
    } else {
      return <Navigate to="/my-tasks" />;
    }
  } else {
    return <LoginPage />;
  }
};

export default LoginRedirect;
