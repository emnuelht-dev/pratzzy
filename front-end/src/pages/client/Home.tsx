import React from "react";
import { useParams } from "react-router-dom";
import { useStoresQuery } from "../../hooks/useGetData";

function Home() {
    const { id_store } = useParams<{ id_store: string }>();
    const { data: storeData } = useStoresQuery(id_store ?? "");

    React.useEffect(() => {
        console.log("ID da loja:", id_store);
        console.log("Dados da loja:", storeData);
    }, [id_store, storeData]);

    return (
        <div>
            <h1>Bem-vindo à Pratzzy!</h1>
            <p>Aqui você pode gerenciar sua loja de forma fácil e rápida.</p>
        </div>
    );
}

export default Home;
