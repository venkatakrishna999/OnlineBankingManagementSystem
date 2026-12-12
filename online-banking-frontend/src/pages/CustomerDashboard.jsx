import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { getCustomerDashboard } from "../services/dashboardService";

function CustomerDashboard() {

    const [dashboard, setDashboard] = useState(null);
    const [error, setError] = useState("");
    const [loading, setLoading] = useState(true);

    useEffect(() => {

        const loadDashboard = async () => {
            try {
                const data = await getCustomerDashboard();
                setDashboard(data);
            } catch (err) {
                setError(
                    err.response?.data?.message ||
                    "Unable to load customer dashboard."
                );
            } finally {
                setLoading(false);
            }
        };

        loadDashboard();

    }, []);

    if (loading) {
        return <div className="container mt-4">Loading dashboard...</div>;
    }

    if (error) {
        return (
            <div className="container mt-4">
                <div className="alert alert-danger">{error}</div>
            </div>
        );
    }

    if (!dashboard) return null;

    const formatMoney = (amount) =>
        Number(amount || 0).toLocaleString("en-IN", {
            style: "currency",
            currency: "INR"
        });

    return (
        <div className="container-fluid">

            <h2 className="page-title">
                Welcome, {dashboard.customerName}
            </h2>

            <div className="row g-4 mb-4">

                <div className="col-md-3">
                    <div className="dashboard-card">
                        <h6>Total Balance</h6>
                        <h3>{formatMoney(dashboard.totalBalance)}</h3>
                    </div>
                </div>

                <div className="col-md-3">
                    <div className="dashboard-card">
                        <h6>Total Accounts</h6>
                        <h3>{dashboard.totalAccounts}</h3>
                    </div>
                </div>

                <div className="col-md-3">
                    <div className="dashboard-card">
                        <h6>Active Accounts</h6>
                        <h3>{dashboard.activeAccounts}</h3>
                    </div>
                </div>

                <div className="col-md-3">
                    <div className="dashboard-card">
                        <h6>Pending Loans</h6>
                        <h3>{dashboard.pendingLoans}</h3>
                    </div>
                </div>

            </div>

            <div className="row g-4 mb-4">

                <div className="col-md-3">
                    <div className="dashboard-card">
                        <h6>Unread Notifications</h6>
                        <h3>{dashboard.unreadNotifications}</h3>

                        <Link to="/notifications">
                            View Notifications
                        </Link>
                    </div>
                </div>

                <div className="col-md-3">
                    <div className="dashboard-card">
                        <h6>Money Transfer</h6>
                        <Link to="/transfer" className="btn btn-primary mt-2">
                            Transfer Money
                        </Link>
                    </div>
                </div>

                <div className="col-md-3">
                    <div className="dashboard-card">
                        <h6>Deposit Money</h6>
                        <Link to="/deposit" className="btn btn-success mt-2">
                            Deposit
                        </Link>
                    </div>
                </div>

                <div className="col-md-3">
                    <div className="dashboard-card">
                        <h6>Apply for Loan</h6>
                        <Link to="/loans" className="btn btn-warning mt-2">
                            Apply Now
                        </Link>
                    </div>
                </div>

            </div>

            <div className="table-container">

                <h5 className="mb-3">Recent Transactions</h5>

                {dashboard.recentTransactions?.length > 0 ? (

                    <div className="table-responsive">

                        <table className="table table-bordered table-hover">

                            <thead className="table-light">
                                <tr>
                                    <th>Reference</th>
                                    <th>Account</th>
                                    <th>Type</th>
                                    <th>Amount</th>
                                    <th>Balance After</th>
                                    <th>Date</th>
                                </tr>
                            </thead>

                            <tbody>
                                {dashboard.recentTransactions.map((transaction) => (

                                    <tr key={transaction.transactionId}>
                                        <td>{transaction.referenceNumber}</td>
                                        <td>{transaction.accountNumber}</td>
                                        <td>{transaction.transactionType}</td>
                                        <td>{formatMoney(transaction.amount)}</td>
                                        <td>{formatMoney(transaction.balanceAfter)}</td>
                                        <td>
                                            {transaction.transactionDate
                                                ? new Date(transaction.transactionDate).toLocaleString()
                                                : "-"}
                                        </td>
                                    </tr>

                                ))}
                            </tbody>

                        </table>

                    </div>

                ) : (
                    <p>No recent transactions found.</p>
                )}

            </div>

        </div>
    );
}

export default CustomerDashboard;