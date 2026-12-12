import { useEffect, useState } from "react";
import { getMyProfile } from "../services/profileService";

function Profile() {

    const [profile, setProfile] = useState(null);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {
        const loadProfile = async () => {
            try {
                const data = await getMyProfile();
                setProfile(data);
            } catch (err) {
                setError(
                    err.response?.data?.message ||
                    "Unable to load profile."
                );
            } finally {
                setLoading(false);
            }
        };

        loadProfile();
    }, []);

    if (loading) {
        return <div className="container mt-4">Loading profile...</div>;
    }

    if (error) {
        return (
            <div className="container mt-4">
                <div className="alert alert-danger">{error}</div>
            </div>
        );
    }

    if (!profile) return null;

    return (
        <div className="container mt-4">
            <div className="card shadow p-4">
                <h3 className="mb-4">My Profile</h3>

                <p><strong>User ID:</strong> {profile.userId}</p>
                <p><strong>Full Name:</strong> {profile.fullName}</p>
                <p><strong>Email:</strong> {profile.email}</p>
                <p><strong>Phone:</strong> {profile.phone}</p>
                <p><strong>Role:</strong> {profile.role}</p>
                <p>
                    <strong>Account Status:</strong>{" "}
                    {profile.enabled ? "Active" : "Disabled"}
                </p>
                <p>
                    <strong>Registered On:</strong>{" "}
                    {profile.createdAt
                        ? new Date(profile.createdAt).toLocaleString()
                        : "N/A"}
                </p>
            </div>
        </div>
    );
}

export default Profile;