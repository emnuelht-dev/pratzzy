import axios from "axios";

let currentUserType: "user" | "client" | "guest" = "guest";

export function setUserType(type: "user" | "client" | "guest") {
    currentUserType = type;
}

const api = axios.create({
    baseURL: "https://api.pratzzy.com.br",
    headers: {
        'Content-Type': 'application/json',
    },
});

const urls = ["/login", "/register", "/client/login", "/client/register"];

api.interceptors.request.use(
    (config) => {
        if (currentUserType === "client") {
            const accessTokenClient = localStorage.getItem("iAccessToken");
            if (accessTokenClient) config.headers.Authorization = `Bearer ${accessTokenClient}`;
        } else if (currentUserType === "user") {
            const accessToken = localStorage.getItem("accessToken");
            if (accessToken) config.headers.Authorization = `Bearer ${accessToken}`;
        }
        return config;
    },
    (error) => {
        return Promise.reject(error);
    }
);

api.interceptors.response.use(
    (response) => response,
    async (error) => {
        const originalRequest = error.config;

        if (
            error.response &&
            error.response.status === 401 &&
            !originalRequest._retry &&
            !urls.some(url => originalRequest.url.includes(url))
        ) {
            originalRequest._retry = true;
            try {
                if (currentUserType === "user") {
                    const refreshToken = localStorage.getItem("refreshToken");
                    if (refreshToken) {
                        const { data } = await axios.post("https://api.pratzzy.com.br/api/auth/refresh", { refreshToken });
                        localStorage.setItem("accessToken", data.accessToken);
                        originalRequest.headers.Authorization = `Bearer ${data.accessToken}`;
                        return api(originalRequest);
                    }
                } else if (currentUserType === "client") {
                    const refreshTokenClient = localStorage.getItem("iRefreshToken");
                    if (refreshTokenClient) {
                        const { data } = await axios.post("https://api.pratzzy.com.br/api/auth/refresh", { refreshTokenClient });
                        localStorage.setItem("iAccessToken", data.accessToken);
                        originalRequest.headers.Authorization = `Bearer ${data.accessToken}`;
                        return api(originalRequest);
                    }
                }
                // Se for guest ou não tiver refresh, não tenta renovar
                localStorage.removeItem("accessToken");
                localStorage.removeItem("refreshToken");
                localStorage.removeItem("iAccessToken");
                localStorage.removeItem("iRefreshToken");
                return Promise.reject(error);
            } catch (refreshError) {
                localStorage.removeItem("accessToken");
                localStorage.removeItem("refreshToken");
                localStorage.removeItem("iAccessToken");
                localStorage.removeItem("iRefreshToken");
                console.error(refreshError);
                return Promise.reject(refreshError);
            }
        }

        return Promise.reject(error);
    }
);

export default api;
