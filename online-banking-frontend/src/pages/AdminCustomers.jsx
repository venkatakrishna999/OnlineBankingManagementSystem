import { useEffect, useState } from "react";
import {
    getAllCustomers,
    updateCustomerStatus
} from "../services/dashboardService";

function AdminCustomers() {
    const [customers, setCustomers] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");
    const [success, setSuccess] = useState("");

    const loadCustomers = async () => {
        try {
            setLoading(true);
            const response = await getAllCustomers();
            setCustomers(response);
            setError("");
        } catch (err) {
            setError(
                err.response?.data?.message ||
                "Unable to load customers."
            );
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        loadCustomers();
    }, []);

    const handleStatus = async (customer) => {
        const newStatus = !customer.enabled;

        const confirmed = window.confirm(
            `Are you sure you want to ${
                newStatus ? "enable" : "disable"
            } this customer?`
        );

        if (!confirmed) return;

        try {
            setError("");
            setSuccess("");

            await updateCustomerStatus(customer.userId, newStatus);

            setSuccess(
                `Customer ${newStatus ? "enabled" : "disabled"} successfully.`
            );

            await loadCustomers();
        } catch (err) {
            setError(
                err.response?.data?.message ||
                "Unable to update customer status."
            );
        }
    };

    return (
        <div className="container-fluid">
            <h2 className="page-title">Customer Management</h2>

            {error && <div className="alert alert-danger">{error}</div>}
            {success && <div className="alert alert-success">{success}</div>}

            <div className="table-container">
                {loading ? (
                    <p>Loading customers...</p>
                ) : customers.length === 0 ? (
                    <p>No customers found.</p>
                ) : (
                    <div className="table-responsive">
                        <table className="table table-bordered table-hover">
                            <thead className="table-light">
                                <tr>
                                    <th>User ID</th>
                                    <th>Full Name</th>
                                    <th>Email</th>
                                    <th>Phone</th>
                                    <th>Role</th>
                                    <th>Status</th>
                                    <th>Action</th>
                                </tr>
                            </thead>

                            <tbody>
                                {customers.map((customer) => (
                                    <tr key={customer.userId}>
                                        <td>{customer.userId}</td>
                                        <td>{customer.fullName}</td>
                                        <td>{customer.email}</td>
                                        <td>{customer.phone}</td>
                                        <td>{customer.role}</td>
                                        <td>
                                            <span className={`badge ${
                                                customer.enabled
                                                    ? "bg-success"
                                                    : "bg-danger"
                                            }`}>
                                                {customer.enabled
                                                    ? "Enabled"
                                                    : "Disabled"}
                                            </span>
                                        </td>
                                        <td>
                                            <button
                                                className={`btn btn-sm ${
                                                    customer.enabled
                                                        ? "btn-danger"
                                                        : "btn-success"
                                                }`}
                                                onClick={() =>
                                                    handleStatus(customer)
                                                }
                                            >
                                                {customer.enabled
                                                    ? "Disable"
                                                    : "Enable"}
                                            </button>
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

export default AdminCustomers;