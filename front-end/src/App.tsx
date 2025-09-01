import { BrowserRouter, Route, Routes } from "react-router-dom";
import Login from "./pages/Login";
import Dashboard from "./pages/admin/Dashboard";
import PrivateRoute from "./settings/private-route";
import Manage from "./pages/admin/Manage";
import Products from "./pages/admin/Products";
import Categories from "./pages/admin/Categories";
import Menu from "./pages/admin/Menu";
import Home from "./pages/client/Home";
import NotFound from "./pages/NoutFound";

function App() {
    return (
        <BrowserRouter>
            <Routes>
                <Route path="/admin/store/auth/login" element={<Login />} />
                <Route path="/admin/store/dashboard" element={<PrivateRoute children={<Dashboard />} />} />
                <Route path="/admin/store/oauth-result" element={<PrivateRoute children={<Dashboard />} />} />
                <Route path="/admin/store/manage" element={<PrivateRoute children={<Manage />} />} />
                <Route path="/admin/store/menu" element={<PrivateRoute children={<Menu />} />} >
                    <Route index element={<PrivateRoute children={<Products />} />} />
                    <Route path="products" element={<PrivateRoute children={<Products />} />} />
                    <Route path="categories" element={<PrivateRoute children={<Categories />} />} />
                </Route>
                <Route path="*" element={<NotFound />} />

                <Route path="/home/:id_store" element={<Home />} />
            </Routes>
        </BrowserRouter>
    );
}

export default App;
