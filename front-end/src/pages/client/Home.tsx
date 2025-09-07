import { useNavigate, useParams } from "react-router-dom";
import { useClientCartQuery, useClientDataQuery, useProductsClientQuery, useStoresQuery } from "../../hooks/useGetData";
import type { Json } from "../../types/default";
import { useSaveProductToCartMutation } from "../../hooks/useSave";
import React from "react";

function Home() {
    const { id_store } = useParams<{ id_store: string }>();
    const { data: storeData, isLoading: isLoadingStore, error: storeError } = useStoresQuery(id_store ?? "");
    const { data: productsData, isLoading: isLoadingProducts, error: productsError } = useProductsClientQuery(storeData.id ?? "");
    const { data: clientData, isLoading: isLoadingClient, error: clientError } = useClientDataQuery();
    const { data: clientCartData, isLoading: isLoadingClientCart, error: clientCartError } = useClientCartQuery();

    const saveProductToCartMutation = useSaveProductToCartMutation();

    const [client, setClient] = React.useState<Json | null>(null);
    const [cart, setCart] = React.useState<Json[]>([]);
    const navigate = useNavigate();

    React.useEffect(() => {
        setClient(clientData?.data ?? null);
        if (clientError) {
            console.log(clientData.data);
        }
    },[clientData, clientError]);

    React.useEffect(() => {
        setCart(clientCartData?.data ?? []);
        if (clientCartError) {
            console.error("Error fetching client cart data:", clientCartError);
        }
    }, [clientCartData, clientCartError]);

    // React.useEffect(() => {
    //     if (storeError) {
    //         console.error("Error fetching store data:", storeError);
    //     }
    //     console.log("Store Data:", storeData);
    // }, [storeError, storeData]);

    // React.useEffect(() => {
    //     if (productsError) {
    //         console.error("Error fetching products data:", productsError);
    //     }
    //     console.log("Products Data:", productsData);
    // }, [productsError, productsData]);

    const handleAddToCart = async (item: Json) => {
        if (!client) {
            alert("Por favor, faça login para adicionar itens ao carrinho.");
            navigate("/login");
            return;
        }
        if (!item.id || !item.amount) {
            alert("Item inválido.");
            return;
        }
        
        try {
            const cartData = {
                productId: item.id,
                quantity: 1,
                priceAtTime: item.amount,
            };
            await saveProductToCartMutation.mutateAsync(cartData);
            alert("Item adicionado ao carrinho!");
        } catch (error) {
            console.error("Erro ao adicionar ao carrinho:", error);
            alert("Não foi possível adicionar o item ao carrinho. Tente novamente.");
        }
    };

    return (
        <div>
            <h1>Bem-vindo à {storeData.name}!</h1>
            <p>Aqui você pode gerenciar sua loja de forma fácil e rápida.</p>

            <button onClick={() => navigate("/cart")}>Carrinho {cart.length > 0 && `(${cart.reduce((acc: number, item: Json) => acc + (item.quantity || 0), 0)})`}</button>

            <div>
                <p>Usuário: {client !== null ? client.name : <button onClick={() => navigate("/login")}>Faça login</button>}</p>
            </div>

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
                productsData.products ? (
                    productsData.products.map((product: Json, index: number) => (
                        <div key={index}>
                            <p>{product.name}</p>
                            <p>{product.description}</p>
                            <p>{product.amount}</p>
                            <button onClick={() => handleAddToCart(product)}>Adicionar ao carrinho</button>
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
