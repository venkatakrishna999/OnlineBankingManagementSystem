import { Link, useNavigate } from "react-router-dom";
import { logoutUser } from "../services/authService";

function Navbar() {

    const navigate = useNavigate();

    const role = localStorage.getItem("role");
    const fullName = localStorage.getItem("fullName");

    const handleLogout = () => {
        logoutUser();
        navigate("/login");
    };

    return (

        <nav className="navbar navbar-expand-lg navbar-dark bg-primary shadow">

            <div className="container-fluid">

                <Link
                    className="navbar-brand fw-bold"
                    to={role === "ADMIN" ? "/admin-dashboard" : "/customer-dashboard"}
                >
                    Online Banking
                </Link>

                <button
                    className="navbar-toggler"
                    type="button"
                    data-bs-toggle="collapse"
                    data-bs-target="#bankingNavbar"
                >
                    <span className="navbar-toggler-icon"></span>
                </button>

                <div
                    className="collapse navbar-collapse"
                    id="bankingNavbar"
                >

                    {role === "CUSTOMER" && (

                        <ul className="navbar-nav me-auto">

                            <li className="nav-item">
                                <Link className="nav-link" to="/customer-dashboard">
                                    Dashboard
                                </Link>
                            </li>

                            <li className="nav-item">
                                <Link className="nav-link" to="/accounts">
                                    My Accounts
                                </Link>
                            </li>

                            <li className="nav-item">
                                <Link className="nav-link" to="/deposit">
                                    Deposit
                                </Link>
                            </li>

                            <li className="nav-item">
                                <Link className="nav-link" to="/withdrawal">
                                    Withdrawal
                                </Link>
                            </li>

                            <li className="nav-item">
                                <Link className="nav-link" to="/transfer">
                                    Transfer
                                </Link>
                            </li>

                            <li className="nav-item">
                                <Link className="nav-link" to="/transactions">
                                    Transactions
                                </Link>
                            </li>

                            <li className="nav-item">
                                <Link className="nav-link" to="/loans">
                                    Loans
                                </Link>
                            </li>

                            <li className="nav-item">
                                <Link className="nav-link" to="/notifications">
                                    Notifications
                                </Link>
                            </li>

                        </ul>

                    )}

                    {role === "ADMIN" && (

                        <ul className="navbar-nav me-auto">

                            <li className="nav-item">
                                <Link className="nav-link" to="/admin-dashboard">
                                    Dashboard
                                </Link>
                            </li>

                            <li className="nav-item">
                                <Link className="nav-link" to="/admin-customers">
                                    Customers
                                </Link>
                            </li>

                            <li className="nav-item">
                                <Link className="nav-link" to="/admin-accounts">
                                    Accounts
                                </Link>
                            </li>

                            <li className="nav-item">
                                <Link className="nav-link" to="/admin-loans">
                                    Loan Management
                                </Link>
                            </li>

                        </ul>

                    )}

                    <div className="d-flex align-items-center">

                        <span className="text-white me-3">
                            Welcome, {fullName || "User"}
                        </span>

                        <button
                            className="btn btn-light btn-sm"
                            onClick={handleLogout}
                        >
                            Logout
                        </button>

                    </div>

                </div>

            </div>

        </nav>

    );
}

export default Navbar;