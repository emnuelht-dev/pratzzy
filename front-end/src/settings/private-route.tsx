import { Navigate } from "react-router-dom";
import React from "react";
import { checkAuth } from "../lib/auth";
import type { PrivateRouteProps } from "../types/default";

function PrivateRoute({ children }: PrivateRouteProps) {
    const token = localStorage.getItem('accessToken');
    const [isAuth, setIsAuth] = React.useState<boolean | null>(null);

    React.useEffect(() => {
        checkAuth(token).then((isAuth) => {
            setIsAuth(isAuth);
        });
    }, [token]);

    if (!isAuth && !token) {
        return <Navigate to="/admin/store/auth/login" />;
    }

    return <>{children}</>;
}

export default PrivateRoute;