import { useEffect, useState } from "react";
import { getAdminDashboard } from "../services/dashboardService";
import { ErrorMessage, Loading } from "../components/Message";

export default function AdminDashboard() {
    const [data, setData] = useState(null);
    const [error, setError] = useState("");
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        getAdminDashboard()
            .then(setData)
            .catch(err => {
                setError(
                    err.response?.data?.message ||
                    "Unable to load admin dashboard."
                );
            })
            .finally(() => setLoading(false));
    }, []);

    if (loading) return <Loading />;

    const cards = data ? [
        ["Total Customers", data.totalCustomers],
        ["Total Admins", data.totalAdmins],
        ["Total Accounts", data.totalAccounts],
        ["Active Accounts", data.activeAccounts],
        ["Blocked Accounts", data.blockedAccounts],
        ["Pending Loans", data.pendingLoans],
        ["Approved Loans", data.approvedLoans],
        ["Rejected Loans", data.rejectedLoans]
    ] : [];

    return (
        <>
            <h2>Admin Dashboard</h2>

            <ErrorMessage>{error}</ErrorMessage>

            <div className="row g-3">
                {cards.map(([title, value]) => (
                    <div className="col-md-3" key={title}>
                        <div className="card stat-card">
                            <h6>{title}</h6>
                            <h3>{value ?? 0}</h3>
                        </div>
                    </div>
                ))}
            </div>
        </>
    );
}