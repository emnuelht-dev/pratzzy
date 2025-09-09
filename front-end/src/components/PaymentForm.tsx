import { CardPayment, initMercadoPago } from "@mercadopago/sdk-react";
import React from "react";

function PaymentForm() {
    const publicKey = import.meta.env.VITE_MERCADO_PAGO_PUBLIC_KEY;
    const amountResponse = localStorage.getItem("amount");
    const amount = amountResponse ? parseFloat(amountResponse) : 0;
    
    React.useEffect(() => {
        console.log(publicKey);
        initMercadoPago(publicKey, { locale: "pt-BR" });
    }, [publicKey]);

    const juros = 0.2; // Card
    // const juros = 0.0099; // Pix 
    const totalAmount = amount + (amount * juros);

    const initialization = {
        amount: totalAmount,
        payer: {
            email: "exemplo@email.com",
        },
    };

    const customization = {
        paymentMethods: {
            minInstallments: 1,
            maxInstallments: 6,
        },
        visual: {
            style: {
                theme: "light",
            },
        }
    };

    const handleSubmit = async (data: any, additionalData?: any): Promise<void> => {
        const cardholderName = additionalData.cardholderName;
        const firstName = cardholderName.split(' ')[0];
        const lastName = cardholderName.split(' ')[1];

        const dataPayment = {
            transactionAmount: data.transaction_amount,
            token: data.token,
            description: "Descrição do produto",
            installments: data.installments,
            paymentMethodId: data.payment_method_id,
            email: data.payer.email,
            firstName: firstName,
            lastName: lastName,
            type: data.payer.identification.type,
            number: data.payer.identification.number
        }

        try {
            // Simular atraso para evitar erro 429
            await new Promise(resolve => setTimeout(resolve, 1000));

            // Simular sucesso na transação
            console.log(dataPayment);

            return; // Retorna sucesso
        } catch (error) {
            console.error("Erro ao processar o pagamento:", error);
            throw new Error("Erro ao processar o pagamento"); // Retorna erro
        }
    };

    return (
        <form>
            <CardPayment
                initialization={initialization}
                customization={customization}
                onSubmit={handleSubmit}
            />
        </form>
    );
}

export default PaymentForm;
