import { BrowserRouter, Routes, Route, Navigate } from "react-router-dom";

import Login from "./pages/Login";
import Register from "./pages/Register";

import CustomerDashboard from "./pages/CustomerDashboard";
import Accounts from "./pages/Accounts";
import Deposit from "./pages/Deposit";
import Withdrawal from "./pages/Withdrawal";
import Transfer from "./pages/Transfer";
import Transactions from "./pages/Transactions";
import Loans from "./pages/Loans";
import Notifications from "./pages/Notifications";

import AdminDashboard from "./pages/AdminDashboard";
import AdminCustomers from "./pages/AdminCustomers";
import AdminAccounts from "./pages/AdminAccounts";
import AdminLoans from "./pages/AdminLoans";
import Profile from "./pages/Profile";
import ProtectedRoute from "./components/ProtectedRoute";
import Layout from "./components/Layout";

function App() {
    return (
        <BrowserRouter>
            <Routes>
                {/* Public Routes */}
                <Route path="/" element={<Navigate to="/login" replace />} />
                <Route path="/login" element={<Login />} />
                <Route path="/register" element={<Register />} />

                {/* Customer Routes */}
                <Route element={<ProtectedRoute allowedRole="CUSTOMER" />}>
                    <Route element={<Layout />}>
                        <Route
                            path="/customer-dashboard"
                            element={<CustomerDashboard />}
                        />
                        <Route path="/accounts" element={<Accounts />} />
                        <Route path="/deposit" element={<Deposit />} />
                        <Route path="/withdrawal" element={<Withdrawal />} />
                        <Route path="/transfer" element={<Transfer />} />
                        <Route path="/transactions" element={<Transactions />} />
                        <Route path="/loans" element={<Loans />} />
                        <Route path="/profile" element={<Profile />} />
                        <Route
                            path="/notifications"
                            element={<Notifications />}
                        />
                    </Route>
                </Route>

                {/* Admin Routes */}
                <Route element={<ProtectedRoute allowedRole="ADMIN" />}>
                    <Route element={<Layout />}>
                        <Route
                            path="/admin-dashboard"
                            element={<AdminDashboard />}
                        />
                        <Route
                            path="/admin-customers"
                            element={<AdminCustomers />}
                        />
                        <Route
                            path="/admin-accounts"
                            element={<AdminAccounts />}
                        />
                        <Route
                            path="/admin-loans"
                            element={<AdminLoans />}
                        />
                        <Route path="/profile" element={<Profile />} />
                    </Route>
                </Route>

                {/* Unknown Routes */}
                <Route path="*" element={<Navigate to="/login" replace />} />
            </Routes>
        </BrowserRouter>
    );
}

export default App;