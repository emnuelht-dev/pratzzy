import { useParams } from "react-router-dom";
import { useProductsClientQuery, useStoresQuery } from "../../hooks/useGetData";
import type { Json } from "../../types/default";
import { useSaveProductToCartMutation } from "../../hooks/useSave";

function Home() {
    const { id_store } = useParams<{ id_store: string }>();
    const { data: storeData } = useStoresQuery(id_store ?? "");
    const { data: productsData } = useProductsClientQuery(storeData.id ?? "");
    const saveProductToCartMutation = useSaveProductToCartMutation();

    const handleAddToCart = async (item: Json) => {
        const cartData = {
            clientId: "e1cd884b-f1e4-40d6-bac6-ccfafb66a99e",
            menuId: item.id,
            quantity: 1,
            priceAtTime: item.amount,
        }

        await saveProductToCartMutation.mutateAsync(cartData);
    };

    return (
        <div>
            <h1>Bem-vindo à Pratzzy!</h1>
            <p>Aqui você pode gerenciar sua loja de forma fácil e rápida.</p>

            <h2>Categorias</h2>
            {
                productsData.categories ? (
                    JSON.parse(productsData.categories).map((category: string) => (
                        <p key={category}>{category}</p>
                    ))
                ) : (
                    <div>Nenhuma categoria encontrada.</div>
                )
            }

            <h2>Menus</h2>
            {
                productsData.menus ? (
                    productsData.menus.map((menu: Json, index: number) => (
                        <div key={index}>
                            <p>{menu.name}</p>
                            <p>{menu.description}</p>
                            <p>{menu.amount}</p>
                            <button onClick={() => handleAddToCart(menu)}>Adicionar ao carrinho</button>
                        </div>
                    ))
                ) : (
                    <div>Nenhum menu encontrado.</div>
                )
            }
        </div>
    );
}

export default Home;
