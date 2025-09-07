import { useNavigate } from "react-router-dom";

function Dashboard() {
    // const [oAuth, setOAuth] = React.useState<string>("#");
    // const oAuthLink = `${import.meta.env.VITE_MERCADO_PAGO_OAUTH_URL}`;
    const navigate = useNavigate();

    // React.useEffect(() => {
    //     const responseUsuario = localStorage.getItem("user");
    //     const usuario = responseUsuario ? JSON.parse(responseUsuario) : null;
    //     setOAuth(`${oAuthLink}&state=${usuario?.id}`);
    // }, []);

    // const handleInfosMp = () => {
    //     // Implementar lógica para obter informações do Mercado Pago
    // };

    // const handleLogout = () => {
    //     localStorage.clear();
    //     navigate("/admin/store/auth/login");
    // };

    return (
        <>
            {/* <a href={oAuth}>Conectar ao Mercado Pago</a>
            <button onClick={handleInfosMp}>Informações do Mercado Pago</button>
            <button onClick={handleLogout}>Logout</button> */}

            <button onClick={() => navigate("/admin/store/manage")}>Gerenciar Loja</button>
            <button onClick={() => navigate("/admin/store/menu")}>Gerenciar Cardápio</button>

        </>
    );
}

export default Dashboard;