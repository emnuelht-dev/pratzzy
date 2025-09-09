import React from "react";
import { useClientCartQuery } from "../../hooks/useGetData";
import { useSaveItemsTheCartMutation } from "../../hooks/useSave";
import { useNavigate } from "react-router-dom";

function Cart() {
    const { data: clientCartData, isLoading: isLoadingClientCart, error: clientCartError } = useClientCartQuery();

    const updateOrDeleteProductInCartMutation = useSaveItemsTheCartMutation();

    const navigate = useNavigate();

    React.useEffect(() => {
        if (clientCartError) {
            console.error("Error fetching client cart data:", clientCartError);
        }
        console.log("Client Cart Data:", clientCartData);
    }, [clientCartData, clientCartError]);

    function toReal(value: number) {
        return value.toLocaleString('pt-BR', { style: 'currency', currency: 'BRL' });
    }

    function handleQuantityChange(itemId: string, newQuantity: number) {
        const item = clientCartData?.data.find((item: any) => item.id === itemId);
        if (item) {
            updateOrDeleteProductInCartMutation.mutate({ productId: itemId, quantity: newQuantity, priceAtTime: item.priceAtTime });
        }
    }

    function handleCheckout() {
        const amountToPay = clientCartData && clientCartData.data ? (
            clientCartData.data.filter((f: any) => !f.paid).reduce((acc: number, item: any) => acc + (item.quantity * item.priceAtTime), 0)
        ) : (0);

        confirm("Valor total: " + toReal(amountToPay) + "\n\nDeseja prosseguir para o checkout?");

        navigate("/checkout");
    }

    return (
        <>
            <h1>Your Cart</h1>
            <p>Items in your cart will be displayed here.</p>
            {
                clientCartData && clientCartData.data && clientCartData.data.length > 0 ? (
                    <ul>
                        {clientCartData.data.filter((f: any) => !f.paid).map((item: any) => (
                            <li key={item.id}>
                                {item.name} - {item.quantity} <span onClick={() => handleQuantityChange(item.id, item.quantity - 1)}>-</span> <span onClick={() => handleQuantityChange(item.id, item.quantity + 1)}>+</span> =======&gt; {toReal(item.priceAtTime)} = {toReal(item.quantity * item.priceAtTime)}
                            </li>
                        ))}
                    </ul>
                ) : (
                    <p>Your cart is empty.</p>
                )
            }
            <p>Total: {clientCartData && clientCartData.data ? (
                toReal(clientCartData.data.filter((f: any) => !f.paid).reduce((acc: number, item: any) => acc + (item.quantity * item.priceAtTime), 0))
            ) : (
                toReal(0)
            )}</p>
            <button onClick={handleCheckout}>Proceed to Checkout</button>
        </>
    );
}

export default Cart;