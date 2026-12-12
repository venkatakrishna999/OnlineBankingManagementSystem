import { useEffect, useState } from "react";
import { getMyTransactions } from "../services/transactionService";
import { ErrorMessage } from "../components/Message";

export default function Transactions() {
    const [transactions, setTransactions] = useState([]);
    const [error, setError] = useState("");

    useEffect(() => {
        getMyTransactions()
            .then(setTransactions)
            .catch(err => {
                setError(err.response?.data?.message || "Unable to load transactions.");
            });
    }, []);

    return (
        <>
            <h2>Transaction History</h2>

            <ErrorMessage>{error}</ErrorMessage>

            <div className="card p-3">
                <div className="table-responsive">
                    <table className="table table-striped">
                        <thead>
                            <tr>
                                <th>Date</th>
                                <th>Reference</th>
                                <th>Account</th>
                                <th>Type</th>
                                <th>Amount</th>
                                <th>Balance After</th>
                                <th>Description</th>
                            </tr>
                        </thead>

                        <tbody>
                            {transactions.map(t => (
                                <tr key={t.transactionId}>
                                    <td>
                                        {t.transactionDate
                                            ? new Date(t.transactionDate).toLocaleString()
                                            : "-"}
                                    </td>
                                    <td>{t.referenceNumber}</td>
                                    <td>{t.accountNumber}</td>
                                    <td>{t.transactionType}</td>
                                    <td>₹{t.amount}</td>
                                    <td>₹{t.balanceAfter}</td>
                                    <td>{t.description}</td>
                                </tr>
                            ))}

                            {transactions.length === 0 && (
                                <tr>
                                    <td colSpan="7" className="text-center">
                                        No transactions found.
                                    </td>
                                </tr>
                            )}
                        </tbody>
                    </table>
                </div>
            </div>
        </>
    );
}