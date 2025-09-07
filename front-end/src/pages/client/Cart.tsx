import React from "react";
import { useClientCartQuery } from "../../hooks/useGetData";

function Cart() {
    const { data: clientCartData, isLoading: isLoadingClientCart, error: clientCartError } = useClientCartQuery();

    React.useEffect(() => {
        if (clientCartError) {
            console.error("Error fetching client cart data:", clientCartError);
        }
        console.log("Client Cart Data:", clientCartData);
    }, [clientCartData, clientCartError]);

    return (
        <>
            <h1>Your Cart</h1>
            <p>Items in your cart will be displayed here.</p>
            {
                clientCartData && clientCartData.data && clientCartData.data.length > 0 ? (
                    <ul>
                        {clientCartData.data.map((item: any) => (
                            <li key={item.id}>
                                {item.name} - {item.quantity} x {(item.priceAtTime).toLocaleString('pt-BR', { style: 'currency', currency: 'BRL' })} = {(item.quantity * item.priceAtTime).toLocaleString('pt-BR', { style: 'currency', currency: 'BRL' })}
                            </li>
                        ))}
                    </ul>
                ) : (
                    <p>Your cart is empty.</p>
                )
            }
            <p>Total: {clientCartData && clientCartData.data ? (
                clientCartData.data.reduce((acc: number, item: any) => acc + (item.quantity * item.priceAtTime), 0).toLocaleString('pt-BR', { style: 'currency', currency: 'BRL' })
            ) : (
                (0).toLocaleString('pt-BR', { style: 'currency', currency: 'BRL' })
            )}</p>
        </>
    );
}

export default Cart;