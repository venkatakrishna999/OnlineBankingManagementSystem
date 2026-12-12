import { useState } from "react";
import { transferMoney } from "../services/transactionService";

function Transfer() {
    const [form, setForm] = useState({
        fromAccountNumber: "",
        toAccountNumber: "",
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

        if (form.fromAccountNumber.trim() === form.toAccountNumber.trim()) {
            setError("Source and destination accounts must be different.");
            return;
        }

        try {
            setLoading(true);

            const response = await transferMoney({
                fromAccountNumber: form.fromAccountNumber.trim(),
                toAccountNumber: form.toAccountNumber.trim(),
                amount: Number(form.amount)
            });

            setResult(response);

            setForm({
                fromAccountNumber: "",
                toAccountNumber: "",
                amount: ""
            });
        } catch (err) {
            setError(err.response?.data?.message || "Money transfer failed.");
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="container">
            <div className="form-card">
                <h2 className="page-title">Money Transfer</h2>

                {error && <div className="alert alert-danger">{error}</div>}

                {result && (
                    <div className="alert alert-success">
                        <h5>{result.message || "Transfer successful!"}</h5>
                        <p>Reference: {result.referenceNumber}</p>
                        <p>From: {result.senderAccountNumber || result.fromAccountNumber}</p>
                        <p>To: {result.receiverAccountNumber || result.toAccountNumber}</p>
                        <p>Amount: ₹{result.transferredAmount}</p>
                        <p>Sender Balance: ₹{result.senderBalance}</p>
                        <p>Receiver Balance: ₹{result.receiverBalance}</p>
                    </div>
                )}

                <form onSubmit={handleSubmit}>
                    <div className="mb-3">
                        <label className="form-label">From Account Number</label>
                        <input
                            type="text"
                            name="fromAccountNumber"
                            className="form-control"
                            value={form.fromAccountNumber}
                            onChange={handleChange}
                            required
                        />
                    </div>

                    <div className="mb-3">
                        <label className="form-label">To Account Number</label>
                        <input
                            type="text"
                            name="toAccountNumber"
                            className="form-control"
                            value={form.toAccountNumber}
                            onChange={handleChange}
                            required
                        />
                    </div>

                    <div className="mb-3">
                        <label className="form-label">Transfer Amount (₹)</label>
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

                    <button className="btn btn-primary w-100" disabled={loading}>
                        {loading ? "Transferring..." : "Transfer Money"}
                    </button>
                </form>
            </div>
        </div>
    );
}

export default Transfer;