import api from "../api/axios";

export const getDashboardStats = async () => {
    const response = await api.get("/expenses/dashboard");
    return response.data;
};