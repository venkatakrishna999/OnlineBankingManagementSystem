import api from "./api";

export const depositMoney = async (data) => {
    const response = await api.post("/deposits", data);
    return response.data;
};

export const withdrawMoney = async (data) => {
    const response = await api.post("/withdrawals", data);
    return response.data;
};

export const transferMoney = async (data) => {
    const response = await api.post("/transfers", data);
    return response.data;
};

export const getMyTransactions = async () => {
    const response = await api.get("/transactions/my-transactions");
    return response.data;
};

export const getAccountTransactions = async (accountNumber) => {
    const response = await api.get(
        `/transactions/account/${accountNumber}`
    );

    return response.data;
};