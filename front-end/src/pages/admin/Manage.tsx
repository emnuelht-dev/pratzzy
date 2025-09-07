import React from "react";
import type { ErrorManage, FormManage } from "../../types/default";
import { useManageQuery } from "../../hooks/useGetData";
import { useSaveManageMutation } from "../../hooks/useSave";

function Manage() {
    const [errorMessage, setErrorMessage] = React.useState<ErrorManage>({});
    const [dataForm, setDataForm] = React.useState<FormManage>({});
    const { data: manageData, isLoading: isLoadingManage, error: manageError } = useManageQuery();
    const { mutate: saveManage } = useSaveManageMutation();

    React.useEffect(() => {
        console.log("Error: ",manageError);
        if (manageData) {
            setDataForm(manageData);
        }
    }, [manageData]);

    function handleDataChange(updatedData: FormManage) {
        setDataForm(updatedData);
    }

    async function handleSubmit(event: React.FormEvent) {
        event.preventDefault();
        setErrorMessage({});

        try {
            const namesRequired: (keyof FormManage)[] = ["domain", "name", "description", "phone", "address", "hoursOperation", "deliveryFee"];

            const missingFields = namesRequired.filter((field) => !dataForm[field] || dataForm[field] === '');

            let isValid = true;
            if (missingFields.length > 0) {
                for (const field of missingFields) {
                    setErrorMessage((prev) => ({ ...prev, [field]: "Campo obrigatório" }));
                }
                isValid = false;
            } else {
                const regexDomain = /^[a-z_-]+$/;
                if (dataForm.domain && !regexDomain.test(dataForm.domain)) {
                    setErrorMessage((prev) => ({ ...prev, domain: "Domínio inválido" }));
                    isValid = false;
                }
            }

            if (!isValid) return;

            saveManage(dataForm);
        } catch (error: any) {
            console.error(error);
        }
    }

    return (
        <>
            <h1>Gerenciar Loja</h1>
            {
                isLoadingManage ? (
                    <p>Loading...</p>
                ) : (

                    <form onSubmit={handleSubmit}>
                        <p>Informações Básicas</p>
                        <input type="text" name="domain" placeholder="Domain" value={dataForm?.domain || ''} onChange={(e) => handleDataChange({ ...dataForm, domain: e.target.value })} />
                        {errorMessage?.domain && <span>{errorMessage.domain}</span>}
                        <input type="text" name="name" placeholder="Nome da Loja" value={dataForm?.name || ''} onChange={(e) => handleDataChange({ ...dataForm, name: e.target.value })} />
                        {errorMessage?.name && <span>{errorMessage.name}</span>}
                        <input type="text" name="description" placeholder="Descrição da Loja" value={dataForm?.description || ''} onChange={(e) => handleDataChange({ ...dataForm, description: e.target.value })} />
                        {errorMessage?.description && <span>{errorMessage.description}</span>}
                        <input type="text" name="message" placeholder="Mensagem de Boas-Vindas" value={dataForm?.message || ''} onChange={(e) => handleDataChange({ ...dataForm, message: e.target.value })} />
                        <p>Logo do Restaurante</p>
                        <input type="text" name="urlLogo" placeholder="Link do Logo" value={dataForm?.urlLogo || ''} onChange={(e) => handleDataChange({ ...dataForm, urlLogo: e.target.value })} />
                        <p>Contato e Horário</p>
                        <input type="text" name="phone" placeholder="Telefone" value={dataForm?.phone || ''} onChange={(e) => handleDataChange({ ...dataForm, phone: e.target.value })} />
                        {errorMessage?.phone && <span>{errorMessage.phone}</span>}
                        <input type="text" name="address" placeholder="Endereço" value={dataForm?.address || ''} onChange={(e) => handleDataChange({ ...dataForm, address: e.target.value })} />
                        {errorMessage?.address && <span>{errorMessage.address}</span>}
                        <input type="text" name="hoursOperation" placeholder="Horário de Funcionamento" value={dataForm?.hoursOperation || ''} onChange={(e) => handleDataChange({ ...dataForm, hoursOperation: e.target.value })} />
                        {errorMessage?.hoursOperation && <span>{errorMessage.hoursOperation}</span>}
                        <input type="number" name="deliveryFee" min={0} placeholder="Taxa de Entrega" value={dataForm?.deliveryFee || 1} onChange={(e) => handleDataChange({ ...dataForm, deliveryFee: Number(e.target.value) })} />
                        {errorMessage?.deliveryFee && <span>{errorMessage.deliveryFee}</span>}
                        <p>Layout</p>
                        <input type="text" name="layout" placeholder="Layout" value={dataForm?.layout || ''} onChange={(e) => handleDataChange({ ...dataForm, layout: e.target.value })} />
                        <button type="submit">Salvar</button>
                    </form>
                )
            }
        </>
    );
}

export default Manage;