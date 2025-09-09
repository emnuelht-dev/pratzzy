import React from "react";
import PaymentForm from "../../../components/PaymentForm";

function Checkout() {
    const [selectedPaymentMethod, setSelectedPaymentMethod] = React.useState<string | null>(null);

    function handleClickType(method: string) {
        setSelectedPaymentMethod(method);
    }

    return (
        <div>
            <h2>Payment Method</h2>
            <p>Select your preferred payment method:</p>
            <ul>
                <li onClick={() => handleClickType("Credit Card")}>Credit Card</li>
                <li onClick={() => handleClickType("Credit Debit")}>Credit Debit</li>
                <li onClick={() => handleClickType("Pix")}>Pix</li>
            </ul>

            {
                selectedPaymentMethod && (
                    (() => {
                        switch (selectedPaymentMethod) {
                            case "Credit Card":
                            case "Credit Debit":
                                return <PaymentForm />;
                            case "Pix":
                                // return <PixPaymentForm />;
                            default:
                                return null;
                        }
                    })()
                )
            }
        </div>
    );
}

export default Checkout;
