import { useEffect, useState } from "react";
import {
    getAllAccounts,
    updateAccountStatus
} from "../services/dashboardService";

function AdminAccounts() {
    const [accounts, setAccounts] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");
    const [success, setSuccess] = useState("");

    const loadAccounts = async () => {
        try {
            setLoading(true);
            const response = await getAllAccounts();
            setAccounts(response);
            setError("");
        } catch (err) {
            setError(
                err.response?.data?.message ||
                "Unable to load accounts."
            );
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        loadAccounts();
    }, []);

    const handleStatus = async (account, status) => {
        if (account.accountStatus === "CLOSED") {
            setError("Closed accounts cannot be changed.");
            return;
        }

        if (account.accountStatus === status) return;

        if (!window.confirm(`Change account status to ${status}?`)) {
            return;
        }

        try {
            setError("");
            setSuccess("");

            await updateAccountStatus(account.accountId, status);

            setSuccess("Account status updated successfully.");
            await loadAccounts();
        } catch (err) {
            setError(
                err.response?.data?.message ||
                "Unable to update account status."
            );
        }
    };

    const money = (amount) =>
        Number(amount || 0).toLocaleString("en-IN", {
            style: "currency",
            currency: "INR"
        });

    return (
        <div className="container-fluid">
            <h2 className="page-title">Account Management</h2>

            {error && <div className="alert alert-danger">{error}</div>}
            {success && <div className="alert alert-success">{success}</div>}

            <div className="table-container">
                {loading ? (
                    <p>Loading accounts...</p>
                ) : accounts.length === 0 ? (
                    <p>No accounts found.</p>
                ) : (
                    <div className="table-responsive">
                        <table className="table table-bordered table-hover">
                            <thead className="table-light">
                                <tr>
                                    <th>Account ID</th>
                                    <th>Account Number</th>
                                    <th>Customer</th>
                                    <th>Account Type</th>
                                    <th>Balance</th>
                                    <th>Status</th>
                                    <th>Update Status</th>
                                </tr>
                            </thead>

                            <tbody>
                                {accounts.map((account) => (
                                    <tr key={account.accountId}>
                                        <td>{account.accountId}</td>
                                        <td>{account.accountNumber}</td>
                                        <td>
                                            {account.customerName ||
                                                account.fullName ||
                                                account.userName ||
                                                "-"}
                                        </td>
                                        <td>{account.accountType}</td>
                                        <td>{money(account.balance)}</td>
                                        <td>{account.accountStatus}</td>
                                        <td>
                                            <select
                                                className="form-select"
                                                value={account.accountStatus}
                                                disabled={
                                                    account.accountStatus === "CLOSED"
                                                }
                                                onChange={(e) =>
                                                    handleStatus(
                                                        account,
                                                        e.target.value
                                                    )
                                                }
                                            >
                                                <option value="ACTIVE">ACTIVE</option>
                                                <option value="BLOCKED">BLOCKED</option>
                                            </select>
                                        </td>
                                    </tr>
                                ))}
                            </tbody>
                        </table>
                    </div>
                )}
            </div>
        </div>
    );
}

export default AdminAccounts;