import { useEffect, useState } from "react";
import {
    applyForLoan,
    getMyLoans
} from "../services/loanService";

function Loans() {

    const [loans, setLoans] = useState([]);

    const [form, setForm] = useState({
        loanType: "PERSONAL",
        loanAmount: "",
        tenureMonths: ""
    });

    const [loading, setLoading] = useState(false);
    const [submitting, setSubmitting] = useState(false);
    const [error, setError] = useState("");
    const [success, setSuccess] = useState("");

    const loadLoans = async () => {
        try {
            setLoading(true);
            setError("");

            const data = await getMyLoans();

            setLoans(Array.isArray(data) ? data : []);

        } catch (err) {
            console.error("Loan loading error:", err);

            setError(
                err.response?.data?.message ||
                "Unable to load loans."
            );

        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        loadLoans();
    }, []);

    const handleChange = (e) => {
        setForm({
            ...form,
            [e.target.name]: e.target.value
        });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            setSubmitting(true);
            setError("");
            setSuccess("");

            await applyForLoan({
                loanType: form.loanType,
                loanAmount: Number(form.loanAmount),
                tenureMonths: Number(form.tenureMonths)
            });

            setSuccess("Loan application submitted successfully!");

            setForm({
                loanType: "PERSONAL",
                loanAmount: "",
                tenureMonths: ""
            });

            await loadLoans();

        } catch (err) {
            console.error("Loan application error:", err);

            setError(
                err.response?.data?.message ||
                "Unable to submit loan application."
            );

        } finally {
            setSubmitting(false);
        }
    };

    return (
        <div className="container mt-4">

            <h2 className="mb-4">Loan Management</h2>

            {error && (
                <div className="alert alert-danger">
                    {error}
                </div>
            )}

            {success && (
                <div className="alert alert-success">
                    {success}
                </div>
            )}

            <div className="card shadow-sm mb-4">

                <div className="card-header">
                    <h5>Apply for a Loan</h5>
                </div>

                <div className="card-body">

                    <form onSubmit={handleSubmit}>

                        <div className="mb-3">

                            <label className="form-label">
                                Loan Type
                            </label>

                            <select
                                name="loanType"
                                className="form-select"
                                value={form.loanType}
                                onChange={handleChange}
                            >
                                <option value="PERSONAL">Personal</option>
                                <option value="HOME">Home</option>
                                <option value="EDUCATION">Education</option>
                                <option value="VEHICLE">Vehicle</option>
                            </select>

                        </div>

                        <div className="mb-3">

                            <label className="form-label">
                                Loan Amount
                            </label>

                            <input
                                type="number"
                                name="loanAmount"
                                className="form-control"
                                placeholder="Enter loan amount"
                                min="1000"
                                step="0.01"
                                value={form.loanAmount}
                                onChange={handleChange}
                                required
                            />

                        </div>

                        <div className="mb-3">

                            <label className="form-label">
                                Tenure (Months)
                            </label>

                            <input
                                type="number"
                                name="tenureMonths"
                                className="form-control"
                                placeholder="Enter tenure"
                                min="6"
                                max="360"
                                value={form.tenureMonths}
                                onChange={handleChange}
                                required
                            />

                        </div>

                        <button
                            type="submit"
                            className="btn btn-primary"
                            disabled={submitting}
                        >
                            {submitting
                                ? "Submitting..."
                                : "Apply for Loan"}
                        </button>

                    </form>

                </div>

            </div>

            <div className="card shadow-sm">

                <div className="card-header">
                    <h5>My Loan Applications</h5>
                </div>

                <div className="card-body">

                    {loading ? (
                        <p>Loading loans...</p>
                    ) : loans.length === 0 ? (
                        <p>No loan applications found.</p>
                    ) : (

                        <div className="table-responsive">

                            <table className="table table-bordered table-striped">

                                <thead>
                                    <tr>
                                        <th>ID</th>
                                        <th>Type</th>
                                        <th>Amount</th>
                                        <th>Tenure</th>
                                        <th>Status</th>
                                        <th>Remarks</th>
                                    </tr>
                                </thead>

                                <tbody>

                                    {loans.map((loan) => (

                                        <tr key={loan.loanId}>
                                            <td>{loan.loanId}</td>
                                            <td>{loan.loanType}</td>
                                            <td>₹{loan.loanAmount}</td>
                                            <td>{loan.tenureMonths}</td>
                                            <td>
                                                <span className="badge bg-info">
                                                    {loan.loanStatus}
                                                </span>
                                            </td>
                                            <td>
                                                {loan.remarks || "-"}
                                            </td>
                                        </tr>

                                    ))}

                                </tbody>

                            </table>

                        </div>

                    )}

                </div>

            </div>

        </div>
    );
}

export default Loans;