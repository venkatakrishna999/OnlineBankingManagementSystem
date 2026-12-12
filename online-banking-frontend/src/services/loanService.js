import api from "./api";

export const applyForLoan = async (data) => {
    const response = await api.post("/loans/apply", data);
    return response.data;
};

export const getMyLoans = async () => {
    const response = await api.get("/loans/my-loans");
    return response.data;
};

export const getAllLoans = async () => {
    const response = await api.get("/loans/admin/all");
    return response.data;
};

export const updateLoanStatus = async (id, status, remarks) => {
    const response = await api.put(
        `/loans/admin/${id}/status`,
        null,
        { params: { status, remarks } }
    );

    return response.data;
};