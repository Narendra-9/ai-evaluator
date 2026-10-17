import React from "react";
import { Navigate, Route, Routes, useLocation } from "react-router-dom";
import Header from "../layout/header/Header";
import SideMenu from "../layout/sideMenu/SideMenu";
import CreateTaskPage from "../../pages/createTaskPage/CreateTaskPage";
import MyTasksPage from "../../pages/myTasksPage/MyTasksPage";
import MyResultsPage from "../../pages/myResultsPage/MyResultsPage";
import UploadTask from "../../pages/UploadTask/UploadTask";
import ResultReport from "../../pages/ResultReport/ResultReport";
import { useUser } from "../../context/UserContext";
import PrivateRoute from "../privateRoute/PrivateRoute.jsx";
import UnauthorizedPage from "../../pages/unauthorizedPage/UnauthorizedPage.jsx";
import ViewTaskDefination from "../../pages/supervisor/viewTasks/ViewTaskDefinition.jsx";
import EmployeeResults from "../../pages/supervisor/employeeResults/EmployeeResults.jsx";
import LoginRedirect from "../loginRedirect/LoginRedirect.jsx";

const MyRoutes = () => {
  const location = useLocation();
  const isLoginPage = location.pathname === "/login";
  const { user } = useUser();

  return (
    <>
      <Header />
      {!isLoginPage && <SideMenu />}
      <Routes>
        {/* PUBLIC */}
        <Route path="/login" element={<LoginRedirect user={user} />} />
        <Route path="/not-authorized" element={<UnauthorizedPage />} />
        <Route path="/" element={<Navigate to="/login" />} />

        {/* USER */}
        <Route
          path="/my-results"
          element={
            <PrivateRoute allowedRoles={["USER"]}>
              <MyResultsPage />
            </PrivateRoute>
          }
        />
        <Route
          path="/upload-task"
          element={
            <PrivateRoute allowedRoles={["USER"]}>
              <UploadTask />
            </PrivateRoute>
          }
        />
        <Route
          path="/result-report"
          element={
            <PrivateRoute allowedRoles={["USER"]}>
              <ResultReport />
            </PrivateRoute>
          }
        />
        <Route
          path="/my-tasks"
          element={
            <PrivateRoute allowedRoles={["USER"]}>
              <MyTasksPage />
            </PrivateRoute>
          }
        />

        {/* MANAGER */}
        <Route
          path="/create-task"
          element={
            <PrivateRoute allowedRoles={["MANAGER"]}>
              <CreateTaskPage />
            </PrivateRoute>
          }
        />

        <Route
          path="/view-tasks"
          element={
            <PrivateRoute allowedRoles={["MANAGER"]}>
              <ViewTaskDefination />
            </PrivateRoute>
          }
        />

        <Route
          path="/employee-results"
          element={
            <PrivateRoute allowedRoles={["MANAGER"]}>
              <EmployeeResults />
            </PrivateRoute>
          }
        />

      </Routes>
    </>
  );
};

export default MyRoutes;
