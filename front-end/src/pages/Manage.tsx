import React from "react";
import type { ErrorManage, FormManage } from "../types/default";
import { SubmitFormManage } from "../lib/forms";
import api from "../lib/axios";

function Manage() {
    const [errorMessage, setErrorMessage] = React.useState<ErrorManage>({});
    const [data, setData] = React.useState<FormManage>({
        name: '',
        description: '',
        message: '',
        urlLogo: '',
        phone: '',
        address: '',
        hoursOperation: '',
        deliveryFee: 0,
        layout: '',
    });

    React.useEffect(() => {
        loadData();
    }, []);

    async function loadData() {
        try {
            const response = await api.get("/api/store/manage");
            if (response.data.success) {
                setData({
                    name: response.data.data.name,
                    description: response.data.data.description,
                    message: response.data.data.message,
                    urlLogo: response.data.data.urlLogo,
                    phone: response.data.data.phone,
                    address: response.data.data.address,
                    hoursOperation: response.data.data.hoursOperation,
                    deliveryFee: response.data.data.deliveryFee,
                    layout: response.data.data.layout,
                });

            }
        } catch (error: any) {
            if (!error.response.data.success) return;
            console.error(error);
        }

        console.log(data);
    }

    function handleDataChange(updatedData: FormManage) {
        setData(updatedData);
    }

    async function handleSubmit(event: React.FormEvent) {
        event.preventDefault();
        setErrorMessage({});

        try {
            const namesRequired: (keyof FormManage)[] = ["name", "description", "phone", "address", "hoursOperation", "deliveryFee"];

            const missingFields = namesRequired.filter((field) => !data[field]);

            let isValid = true;
            if (missingFields.length > 0) {
                for (const field of missingFields) {
                    setErrorMessage((prev) => ({ ...prev, [field]: "Campo obrigatório" }));
                }
                isValid = false;
            }

            if (!isValid) return;

            await SubmitFormManage(data);
        } catch (error: any) {
            console.error(error);
        }
    }

    return (
        <>
            <h1>Gerenciar Loja</h1>
            <form onSubmit={handleSubmit}>
                <p>Informações Básicas</p>
                <input type="text" name="name" placeholder="Nome da Loja" value={data?.name || ''} onChange={(e) => handleDataChange({ ...data, name: e.target.value })} />
                {errorMessage?.name && <span>{errorMessage.name}</span>}
                <input type="text" name="description" placeholder="Descrição da Loja" value={data?.description || ''} onChange={(e) => handleDataChange({ ...data, description: e.target.value })} />
                {errorMessage?.description && <span>{errorMessage.description}</span>}
                <input type="text" name="message" placeholder="Mensagem de Boas-Vindas" value={data?.message || ''} onChange={(e) => handleDataChange({ ...data, message: e.target.value })} />
                <p>Logo do Restaurante</p>
                <input type="text" name="urlLogo" placeholder="Link do Logo" value={data?.urlLogo || ''} onChange={(e) => handleDataChange({ ...data, urlLogo: e.target.value })} />
                <p>Contato e Horário</p>
                <input type="text" name="phone" placeholder="Telefone" value={data?.phone || ''} onChange={(e) => handleDataChange({ ...data, phone: e.target.value })} />
                {errorMessage?.phone && <span>{errorMessage.phone}</span>}
                <input type="text" name="address" placeholder="Endereço" value={data?.address || ''} onChange={(e) => handleDataChange({ ...data, address: e.target.value })} />
                {errorMessage?.address && <span>{errorMessage.address}</span>}
                <input type="text" name="hoursOperation" placeholder="Horário de Funcionamento" value={data?.hoursOperation || ''} onChange={(e) => handleDataChange({ ...data, hoursOperation: e.target.value })} />
                {errorMessage?.hoursOperation && <span>{errorMessage.hoursOperation}</span>}
                <input type="number" name="deliveryFee" min={0} placeholder="Taxa de Entrega" value={data?.deliveryFee || 1} onChange={(e) => handleDataChange({ ...data, deliveryFee: Number(e.target.value) })} />
                {errorMessage?.deliveryFee && <span>{errorMessage.deliveryFee}</span>}
                <p>Layout</p>
                <input type="text" name="layout" placeholder="Layout" value={data?.layout || ''} onChange={(e) => handleDataChange({ ...data, layout: e.target.value })} />
                <button type="submit">Salvar</button>
            </form>
        </>
    );
}

export default Manage;