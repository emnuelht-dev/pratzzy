import type { LoginCredentials } from "../types/login";
import api from "./axios";

export async function checkAuth(token: string | null): Promise<boolean> {
    if (!token) return Promise.resolve(false);
    try {
        const response = await api.post("/api/auth/check-auth", {}, {
            headers: {
                Authorization: `Bearer ${token}`
            }
        });
        return response.status === 200;
    } catch {
        return false;
    }
}

export async function authLogin(
    email: LoginCredentials['email'],
    password: LoginCredentials['password']
) {
    try {
        const response = await api.post('/api/auth/login', { email, password });
        return response.data;
    } catch (error) {
        console.error("Login failed:", error);
        throw error;
    }
}