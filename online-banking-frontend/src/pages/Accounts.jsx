import { useEffect, useState } from "react";
import { createAccount, getMyAccounts } from "../services/accountService";

function Accounts() {
    const [accounts, setAccounts] = useState([]);
    const [accountType, setAccountType] = useState("SAVINGS");
    const [loading, setLoading] = useState(true);
    const [submitting, setSubmitting] = useState(false);
    const [error, setError] = useState("");
    const [success, setSuccess] = useState("");

    const loadAccounts = async () => {
        try {
            setLoading(true);
            const response = await getMyAccounts();
            setAccounts(response);
            setError("");
        } catch (err) {
            setError(err.response?.data?.message || "Unable to load accounts.");
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        loadAccounts();
    }, []);

    const handleCreate = async (e) => {
        e.preventDefault();

        try {
            setSubmitting(true);
            setError("");
            setSuccess("");

            await createAccount({ accountType });

            setSuccess("Account created successfully.");
            await loadAccounts();
        } catch (err) {
            setError(err.response?.data?.message || "Unable to create account.");
        } finally {
            setSubmitting(false);
        }
    };

    const money = (amount) =>
        Number(amount || 0).toLocaleString("en-IN", {
            style: "currency",
            currency: "INR"
        });

    return (
        <div className="container-fluid">
            <h2 className="page-title">My Bank Accounts</h2>

            {error && <div className="alert alert-danger">{error}</div>}
            {success && <div className="alert alert-success">{success}</div>}

            <div className="card p-4 mb-4">
                <h5>Create New Account</h5>

                <form onSubmit={handleCreate}>
                    <div className="row align-items-end">
                        <div className="col-md-4">
                            <label className="form-label">Account Type</label>
                            <select
                                className="form-select"
                                value={accountType}
                                onChange={(e) => setAccountType(e.target.value)}
                            >
                                <option value="SAVINGS">Savings Account</option>
                                <option value="CURRENT">Current Account</option>
                            </select>
                        </div>

                        <div className="col-md-3">
                            <button
                                className="btn btn-primary mt-3"
                                disabled={submitting}
                            >
                                {submitting ? "Creating..." : "Create Account"}
                            </button>
                        </div>
                    </div>
                </form>
            </div>

            <div className="table-container">
                <h5 className="mb-3">Account Details</h5>

                {loading ? (
                    <p>Loading accounts...</p>
                ) : accounts.length === 0 ? (
                    <p>No accounts found. Create your first account.</p>
                ) : (
                    <div className="table-responsive">
                        <table className="table table-bordered table-hover">
                            <thead className="table-light">
                                <tr>
                                    <th>Account Number</th>
                                    <th>Account Type</th>
                                    <th>Balance</th>
                                    <th>Status</th>
                                    <th>Created Date</th>
                                </tr>
                            </thead>

                            <tbody>
                                {accounts.map((account) => (
                                    <tr key={account.accountId}>
                                        <td>{account.accountNumber}</td>
                                        <td>{account.accountType}</td>
                                        <td>{money(account.balance)}</td>
                                        <td>
                                            <span className={`badge ${
                                                account.accountStatus === "ACTIVE"
                                                    ? "bg-success"
                                                    : "bg-danger"
                                            }`}>
                                                {account.accountStatus}
                                            </span>
                                        </td>
                                        <td>
                                            {account.createdAt
                                                ? new Date(account.createdAt).toLocaleDateString()
                                                : "-"}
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

export default Accounts;