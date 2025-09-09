import type { FormEvent } from "react";
import { useNavigate } from "react-router-dom";
import { authClient } from "../../../lib/auth";
import React from "react";

function ClientLogin() {
    const navigate = useNavigate();

    React.useEffect(() => {
        const token = localStorage.getItem('iAccessToken');
        if (token) {
            navigate(-1);
        }
    }, [navigate]);

    async function handleSubmit(event: FormEvent) {
        event.preventDefault();
        try {
            const formData = new FormData(event.currentTarget as HTMLFormElement);
            const data = Object.fromEntries(formData.entries());
            const email = data.email as string;
            const password = data.password as string;

            console.log(email, password);
            const response = await authClient(email, password);

            localStorage.setItem('iAccessToken', response.accessToken);
            localStorage.setItem('iRefreshToken', response.refreshToken);
            navigate(-1);
        } catch (error) {
            console.error("Erro no login:", error);
            alert("Login falhou. Verifique suas credenciais.");
        }
    }

    return (
        <div>
            <form onSubmit={handleSubmit}>
                <input type="text" placeholder="Login" name="email" />
                <input type="password" placeholder="Senha" name="password" />
                <button type="submit">Entrar</button>
            </form>
        </div>
    );
}

export default ClientLogin;