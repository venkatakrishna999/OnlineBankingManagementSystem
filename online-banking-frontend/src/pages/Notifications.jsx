import { useEffect, useState } from "react";
import {
    getMyNotifications,
    markNotificationAsRead
} from "../services/notificationService";

function Notifications() {
    const [notifications, setNotifications] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    const loadNotifications = async () => {
        try {
            const response = await getMyNotifications();
            setNotifications(response);
            setError("");
        } catch (err) {
            setError(
                err.response?.data?.message ||
                "Unable to load notifications."
            );
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        loadNotifications();
    }, []);

    const handleRead = async (id) => {
        try {
            await markNotificationAsRead(id);
            setNotifications((previous) =>
                previous.map((notification) =>
                    notification.notificationId === id
                        ? { ...notification, readStatus: true }
                        : notification
                )
            );
        } catch (err) {
            setError(
                err.response?.data?.message ||
                "Unable to update notification."
            );
        }
    };

    return (
        <div className="container-fluid">
            <h2 className="page-title">My Notifications</h2>

            {error && <div className="alert alert-danger">{error}</div>}

            {loading ? (
                <p>Loading notifications...</p>
            ) : notifications.length === 0 ? (
                <div className="alert alert-info">
                    You don't have any notifications.
                </div>
            ) : (
                <div className="row">
                    {notifications.map((notification) => (
                        <div
                            className="col-md-6 mb-3"
                            key={notification.notificationId}
                        >
                            <div className={`card p-3 h-100 ${
                                notification.readStatus
                                    ? ""
                                    : "border-primary"
                            }`}>
                                <div className="d-flex justify-content-between">
                                    <h5>{notification.title}</h5>

                                    <span className={`badge ${
                                        notification.readStatus
                                            ? "bg-secondary"
                                            : "bg-primary"
                                    }`}>
                                        {notification.readStatus
                                            ? "Read"
                                            : "Unread"}
                                    </span>
                                </div>

                                <p>{notification.message}</p>

                                <small className="text-muted">
                                    {notification.createdAt
                                        ? new Date(notification.createdAt).toLocaleString()
                                        : ""}
                                </small>

                                {!notification.readStatus && (
                                    <button
                                        className="btn btn-outline-primary btn-sm mt-3"
                                        onClick={() =>
                                            handleRead(notification.notificationId)
                                        }
                                    >
                                        Mark as Read
                                    </button>
                                )}
                            </div>
                        </div>
                    ))}
                </div>
            )}
        </div>
    );
}

export default Notifications;