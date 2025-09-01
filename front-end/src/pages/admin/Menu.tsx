import { Outlet, useNavigate } from "react-router-dom";

function Menu() {
    const navigate = useNavigate();
    return (
        <>
            <h1>Gerenciar Cardápio</h1>
            <button onClick={() => navigate("/admin/store/menu/products")}>Produtos</button>
            <button onClick={() => navigate("/admin/store/menu/categories")}>Categorias</button>
            <Outlet />
        </>
    );
}

export default Menu;
