import api from "./api";

export const registerUser = async (data) => {
    const response = await api.post("/auth/register", data);
    return response.data;
};

export const loginUser = async (data) => {
    const response = await api.post("/auth/login", data);

    const user = response.data;

    localStorage.setItem("token", user.token);
    localStorage.setItem("userId", user.userId);
    localStorage.setItem("fullName", user.fullName);
    localStorage.setItem("email", user.email);
    localStorage.setItem("role", user.role);

    return user;
};

export const logoutUser = () => {
    [
        "token",
        "userId",
        "fullName",
        "email",
        "role"
    ].forEach((key) => localStorage.removeItem(key));
};