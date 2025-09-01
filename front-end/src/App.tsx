import { BrowserRouter, Route, Routes } from "react-router-dom";
import Login from "./pages/Login";
import Dashboard from "./pages/Dashboard";
import PrivateRoute from "./settings/private-route";
import Manage from "./pages/Manage";
import Products from "./pages/Products";
import Categories from "./pages/Categories";
import Menu from "./pages/Menu";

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
            </Routes>
        </BrowserRouter>
    );
}

export default App;
