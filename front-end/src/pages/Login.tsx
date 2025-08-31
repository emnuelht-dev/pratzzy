import { useNavigate } from "react-router-dom";
import { authLogin, checkAuth } from "../lib/auth";
import React from "react";

const Login = () => {
    const navigate = useNavigate();
    const token = localStorage.getItem('accessToken');

    React.useEffect(() => {
        checkAuth(token).then((isAuth) => {
            if (isAuth) {
                navigate('/admin/store/dashboard');
            }
        });
    }, [token]);

    const handleSubmit = async (event: React.FormEvent) => {
        event.preventDefault();
        try {
            const formData = new FormData(event.currentTarget as HTMLFormElement);
            const data = Object.fromEntries(formData.entries());
            const email = data.email as string;
            const password = data.password as string;

            const response = await authLogin(email, password);

            localStorage.setItem('accessToken', response.accessToken);
            localStorage.setItem('refreshToken', response.refreshToken);
            localStorage.setItem('user', JSON.stringify(response.user));
            navigate('/admin/store/dashboard');
        } catch (error) {
            console.error("Erro no login:", error);
            alert("Login falhou. Verifique suas credenciais.");
        }
    };

    return (
        <form onSubmit={handleSubmit}>
            <input type="email" name="email" placeholder="Email" /><br />
            <input type="password" name="password" placeholder="Password" /><br />
            <button type="submit">Login</button>
        </form>
    );
};

export default Login;
