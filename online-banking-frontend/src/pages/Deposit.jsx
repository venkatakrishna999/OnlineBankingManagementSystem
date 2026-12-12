import { useState } from "react";
import { depositMoney } from "../services/transactionService";

function Deposit() {
    const [form, setForm] = useState({
        accountNumber: "",
        amount: ""
    });

    const [result, setResult] = useState(null);
    const [error, setError] = useState("");
    const [loading, setLoading] = useState(false);

    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        setError("");
        setResult(null);

        try {
            setLoading(true);

            const response = await depositMoney({
                accountNumber: form.accountNumber.trim(),
                amount: Number(form.amount)
            });

            setResult(response);
            setForm({ accountNumber: "", amount: "" });
        } catch (err) {
            setError(err.response?.data?.message || "Deposit failed.");
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="container">
            <div className="form-card">
                <h2 className="page-title">Deposit Money</h2>

                {error && <div className="alert alert-danger">{error}</div>}

                {result && (
                    <div className="alert alert-success">
                        <h5>{result.message || "Deposit successful!"}</h5>
                        <p>Reference: {result.referenceNumber}</p>
                        <p>Amount: ₹{result.depositedAmount}</p>
                        <p>Previous Balance: ₹{result.previousBalance}</p>
                        <p>Current Balance: ₹{result.currentBalance}</p>
                    </div>
                )}

                <form onSubmit={handleSubmit}>
                    <div className="mb-3">
                        <label className="form-label">Account Number</label>
                        <input
                            type="text"
                            name="accountNumber"
                            className="form-control"
                            value={form.accountNumber}
                            onChange={handleChange}
                            required
                        />
                    </div>

                    <div className="mb-3">
                        <label className="form-label">Deposit Amount (₹)</label>
                        <input
                            type="number"
                            name="amount"
                            className="form-control"
                            min="0.01"
                            step="0.01"
                            value={form.amount}
                            onChange={handleChange}
                            required
                        />
                    </div>

                    <button className="btn btn-success w-100" disabled={loading}>
                        {loading ? "Processing..." : "Deposit Money"}
                    </button>
                </form>
            </div>
        </div>
    );
}

export default Deposit;