import { CardPayment, initMercadoPago } from "@mercadopago/sdk-react";
import { useEffect } from "react";

function Form() {
    const publicKey = import.meta.env.VITE_MERCADOPAGO_PUBLIC_KEY;
    console.log(publicKey);

    useEffect(() => {
        initMercadoPago("APP_USR-cdf87593-4727-4001-9e72-0eeaaeebd224", { locale: "pt-BR" });

    }, []);

    const juros = 0.2; // Card
    // const juros = 0.0099; // Pix 
    const amount = 100;
    const totalAmount = amount + (amount * juros);
    const statement_descriptor = "EMANUEL CONFECÇÕES";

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

    const handleSubmit = async (
        data: any, // Substituir por tipos corretos quando disponíveis
        additionalData?: any
    ): Promise<void> => {
        console.log("Dados enviados:", data, additionalData);

        const cardholderName = additionalData.cardholderName;
        const firstName = cardholderName.split(' ')[0];
        const lastName = cardholderName.split(' ')[1];

        // Adicionar log para verificar o estado dos campos
        console.log("Verificando estado dos campos antes do envio:", data);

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
            console.log("Transação bem-sucedida");
            return; // Retorna sucesso
        } catch (error) {
            console.error("Erro ao processar o pagamento:", error);
            throw new Error("Erro ao processar o pagamento"); // Retorna erro
        }
    };

    return (
        <>
            <h2>Pagamento com Mercado Pago</h2>
            <form>
                <CardPayment
                    initialization={initialization}
                    customization={customization}
                    onSubmit={handleSubmit}
                    // customization={{
                    //     visual: {
                    //         style: {
                    //             theme: "light",
                    //         },
                    //     }
                    // }}
                />
            </form>
        </>
    );
}

export default Form;
