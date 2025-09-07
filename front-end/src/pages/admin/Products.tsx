import React from "react";
import type { ErrorProduct, FormProduct } from "../../types/default";
import { useCategoriesQuery, useProductsQuery } from "../../hooks/useGetData";
import { useSaveProductMutation } from "../../hooks/useSave";
import { useDeleteProductMutation } from "../../hooks/useDelete";

function Products() {
    const [errorMessage, setErrorMessage] = React.useState<ErrorProduct>({});
    const [data, setData] = React.useState<FormProduct>({});
    const { mutate: saveProduct } = useSaveProductMutation();
    const { mutate: deleteProduct } = useDeleteProductMutation();
    const { data: products, isLoading: isLoadingProducts } = useProductsQuery();
    const { data: categories, isLoading: isLoadingCategories } = useCategoriesQuery();

    function handleDeleteProduct(id: string | undefined) {
        try {
            if (id) {
                deleteProduct(id);
            }
        } catch (error: any) {
            if (!error.response.data.success) return;
            console.error("Error: ", error);
        }
    }

    async function handleSubmit(event: React.FormEvent) {
        event.preventDefault();
        setErrorMessage({});

        const namesRequired: (keyof FormProduct)[] = ["name", "description", "amount", "category"];

        const missingFields = namesRequired.filter((field) => !data[field]);

        let isValid = true;
        if (missingFields.length > 0) {
            for (const field of missingFields) {
                setErrorMessage((prev) => ({ ...prev, [field]: "Campo obrigatório" }));
            }
            isValid = false;
        }

        if (!isValid) return;

        saveProduct(data);
    }

    return (
        <>
            <h1>Gerenciar Produtos</h1>
            {
                isLoadingProducts ? (
                    <p>Loading...</p>
                ) : (
                    products && products.length > 0 && (
                        <ul>
                            {products.map((product: FormProduct) => (
                                <li key={product.id}>{product.name} <span onClick={() => handleDeleteProduct(product.id)}>x</span></li>
                            ))}
                        </ul>
                    )
                )
            }
            {
                isLoadingCategories ? (
                    <p>Loading...</p>
                ) : (
                    categories && categories.length > 0
                        ? (
                            <form onSubmit={handleSubmit}>
                                <input type="text" name="name" placeholder="Nome do Produto" value={data.name} onChange={(e) => setData({ ...data, name: e.target.value })} />
                                {errorMessage?.name && <span>{errorMessage.name}</span>}
                                <input type="text" name="description" placeholder="Descrição do Produto" value={data.description} onChange={(e) => setData({ ...data, description: e.target.value })} />
                                {errorMessage?.description && <span>{errorMessage.description}</span>}
                                <input type="number" name="amount" placeholder="Valor" value={data.amount} onChange={(e) => setData({ ...data, amount: Number(e.target.value) })} />
                                {errorMessage?.amount && <span>{errorMessage.amount}</span>}
                                <select name="category" id="category" value={data.category} onChange={(e) => setData({ ...data, category: e.target.value })}>
                                    <option value="">Selecione uma categoria</option>
                                    {categories.map((category) => (
                                        <option key={category} value={category}>
                                            {category}
                                        </option>
                                    ))}
                                </select>
                                {errorMessage?.category && <span>{errorMessage.category}</span>}
                                <input type="text" name="urlOrder" placeholder="URL do Pedido" value={data.urlOrder} onChange={(e) => setData({ ...data, urlOrder: e.target.value })} />
                                <button type="submit">Salvar</button>
                            </form>
                        ) : (
                            <p>Para cadastrar um produto, primeiro crie uma categoria.</p>
                        )
                    )
            }
        </>
    );
}

export default Products;
