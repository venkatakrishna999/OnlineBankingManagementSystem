import { Navigate, Outlet } from "react-router-dom";

function ProtectedRoute({ allowedRole }) {

    const token = localStorage.getItem("token");
    const userRole = localStorage.getItem("role");

    if (!token) {
        return <Navigate to="/login" replace />;
    }

    if (userRole !== allowedRole) {

        if (userRole === "ADMIN") {
            return <Navigate to="/admin-dashboard" replace />;
        }

        if (userRole === "CUSTOMER") {
            return <Navigate to="/customer-dashboard" replace />;
        }

        return <Navigate to="/login" replace />;
    }

    return <Outlet />;
}

export default ProtectedRoute;