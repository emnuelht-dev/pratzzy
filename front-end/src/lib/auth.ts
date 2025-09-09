import api, { setUserType } from "./axios";

export async function checkAuth(token: string | null): Promise<boolean> {
    if (!token) return Promise.resolve(false);
    try {
        setUserType("user");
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

export async function authLogin(email: string, password: string): Promise<any> {
    try {
        const response = await api.post('/api/auth/login', { email, password });
        return response.data;
    } catch (error) {
        console.error("Login failed:", error);
        throw error;
    }
}

export async function authClient(email: string, password: string): Promise<any> {
    try {
        const response = await api.post('/api/auth/client/login', { email, password });
        return response.data;
    } catch (error) {
        console.error("Login Client failed:", error);
        throw error;
    }
}

export function clientAuth(): boolean {
    return !!localStorage.getItem("iAccessToken");
}
