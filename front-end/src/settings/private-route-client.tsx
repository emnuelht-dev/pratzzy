import React from "react";
import { checkAuth } from "../lib/auth";
import { Navigate } from "react-router-dom";

function PrivateRouteClient({ children }: { children: React.ReactNode }) {
    const token = localStorage.getItem('iAccessToken');
    const [isAuth, setIsAuth] = React.useState<boolean | null>(null);

    // React.useEffect(() => {
    //     checkAuth(token).then((isAuth) => {
    //         setIsAuth(isAuth);
    //     });
    // }, [token]);

    if (!token) {
        return <Navigate to={`/login`} />;
    }

    return <>{children}</>;
}

export default PrivateRouteClient;