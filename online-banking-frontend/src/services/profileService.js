import api from "./api";

export const getMyProfile = async () => {
    const response = await api.get("/users/profile");
    return response.data;
};