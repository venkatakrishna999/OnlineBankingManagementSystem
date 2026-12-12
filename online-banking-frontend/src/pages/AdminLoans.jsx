import { useEffect, useState } from "react";
import {
    getAllLoans,
    updateLoanStatus
} from "../services/loanService";

function AdminLoans() {
    const [loans, setLoans] = useState([]);
    const [remarks, setRemarks] = useState({});
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");
    const [success, setSuccess] = useState("");
    const [processingId, setProcessingId] = useState(null);

    const loadLoans = async () => {
        try {
            setLoading(true);
            const response = await getAllLoans();
            setLoans(response);
            setError("");
        } catch (err) {
            setError(
                err.response?.data?.message ||
                "Unable to load loan applications."
            );
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        loadLoans();
    }, []);

    const handleDecision = async (loan, status) => {
        if (loan.loanStatus !== "PENDING") {
            setError("This loan application has already been processed.");
            return;
        }

        if (!window.confirm(`Are you sure you want to ${status} this loan?`)) {
            return;
        }

        try {
            setProcessingId(loan.loanId);
            setError("");
            setSuccess("");

            await updateLoanStatus(
                loan.loanId,
                status,
                remarks[loan.loanId] || ""
            );

            setSuccess(`Loan application ${status.toLowerCase()} successfully.`);
            await loadLoans();
        } catch (err) {
            setError(
                err.response?.data?.message ||
                "Unable to update loan application."
            );
        } finally {
            setProcessingId(null);
        }
    };

    const money = (amount) =>
        Number(amount || 0).toLocaleString("en-IN", {
            style: "currency",
            currency: "INR"
        });

    return (
        <div className="container-fluid">
            <h2 className="page-title">Loan Management</h2>

            {error && <div className="alert alert-danger">{error}</div>}
            {success && <div className="alert alert-success">{success}</div>}

            <div className="table-container">
                {loading ? (
                    <p>Loading loan applications...</p>
                ) : loans.length === 0 ? (
                    <p>No loan applications found.</p>
                ) : (
                    <div className="table-responsive">
                        <table className="table table-bordered table-hover">
                            <thead className="table-light">
                                <tr>
                                    <th>Loan ID</th>
                                    <th>Customer</th>
                                    <th>Loan Type</th>
                                    <th>Amount</th>
                                    <th>Tenure</th>
                                    <th>Application Date</th>
                                    <th>Status</th>
                                    <th>Remarks</th>
                                    <th>Action</th>
                                </tr>
                            </thead>

                            <tbody>
                                {loans.map((loan) => (
                                    <tr key={loan.loanId}>
                                        <td>{loan.loanId}</td>
                                        <td>{loan.customerName}</td>
                                        <td>{loan.loanType}</td>
                                        <td>{money(loan.loanAmount)}</td>
                                        <td>{loan.tenureMonths} months</td>
                                        <td>
                                            {loan.applicationDate
                                                ? new Date(
                                                    loan.applicationDate
                                                ).toLocaleDateString()
                                                : "-"}
                                        </td>
                                        <td>
                                            <span className={`badge ${
                                                loan.loanStatus === "APPROVED"
                                                    ? "bg-success"
                                                    : loan.loanStatus === "REJECTED"
                                                    ? "bg-danger"
                                                    : "bg-warning text-dark"
                                            }`}>
                                                {loan.loanStatus}
                                            </span>
                                        </td>
                                        <td style={{ minWidth: "180px" }}>
                                            {loan.loanStatus === "PENDING" ? (
                                                <input
                                                    type="text"
                                                    className="form-control"
                                                    placeholder="Enter remarks"
                                                    value={remarks[loan.loanId] || ""}
                                                    onChange={(e) =>
                                                        setRemarks({
                                                            ...remarks,
                                                            [loan.loanId]: e.target.value
                                                        })
                                                    }
                                                />
                                            ) : (
                                                loan.remarks || "-"
                                            )}
                                        </td>
                                        <td style={{ minWidth: "190px" }}>
                                            {loan.loanStatus === "PENDING" ? (
                                                <>
                                                    <button
                                                        className="btn btn-success btn-sm me-2 mb-1"
                                                        disabled={
                                                            processingId === loan.loanId
                                                        }
                                                        onClick={() =>
                                                            handleDecision(
                                                                loan,
                                                                "APPROVED"
                                                            )
                                                        }
                                                    >
                                                        Approve
                                                    </button>

                                                    <button
                                                        className="btn btn-danger btn-sm mb-1"
                                                        disabled={
                                                            processingId === loan.loanId
                                                        }
                                                        onClick={() =>
                                                            handleDecision(
                                                                loan,
                                                                "REJECTED"
                                                            )
                                                        }
                                                    >
                                                        Reject
                                                    </button>
                                                </>
                                            ) : (
                                                <span>Processed</span>
                                            )}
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

export default AdminLoans;