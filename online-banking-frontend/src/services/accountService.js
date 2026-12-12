import api from "./api";

export const createAccount = async (data) => {
    const response = await api.post("/accounts/create", data);
    return response.data;
};

export const getMyAccounts = async () => {
    const response = await api.get("/accounts/my-accounts");
    return response.data;
};