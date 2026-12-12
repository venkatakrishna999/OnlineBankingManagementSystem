import api from "./api";

export const getCustomerDashboard = async () => {
    const response = await api.get("/customer/dashboard");
    return response.data;
};

export const getAdminDashboard = async () => {
    const response = await api.get("/admin/dashboard");
    return response.data;
};

export const getAllCustomers = async () => {
    const response = await api.get("/admin/customers");
    return response.data;
};

export const updateCustomerStatus = async (id, enabled) => {
    const response = await api.put(
        `/admin/customers/${id}/status`,
        null,
        { params: { enabled } }
    );

    return response.data;
};

export const getAllAccounts = async () => {
    const response = await api.get("/admin/accounts");
    return response.data;
};

export const updateAccountStatus = async (id, status) => {
    const response = await api.put(
        `/admin/accounts/${id}/status`,
        null,
        { params: { status } }
    );

    return response.data;
};