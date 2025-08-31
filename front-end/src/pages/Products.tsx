import React from "react";
import type { ErrorProduct, FormProduct } from "../types/default";
import { DeleteProduct, SubmitFormProduct } from "../lib/forms";
import api from "../lib/axios";
import { useMutation, useQuery, useQueryClient } from "@tanstack/react-query";

function Products() {
    const [errorMessage, setErrorMessage] = React.useState<ErrorProduct>({});
    // const [optionsCategory, setOptionsCategory] = React.useState<string[]>([]);
    const [data, setData] = React.useState<FormProduct>({
        name: "",
        description: "",
        amount: 0,
        category: "",
        urlOrder: "",
    });
    // const [products, setProducts] = React.useState<FormProduct[]>([]);

    const queryClient = useQueryClient();

    const { data: optionsCategory = [], isLoading: isLoadingCategories } = useQuery<string[]>({
        queryKey: ["categories"],
        queryFn: async () => {
            const response = await api.get("/api/store/categories");
            if (response.data.success) {
                const categoriesString: string = response.data.data.categories;
                const categories: string[] = JSON.parse(categoriesString) || [];
                return categories;
            }
            return [];
        }
    });

    const { data: products = [], isLoading: isLoadingProducts } = useQuery<FormProduct[]>({
        queryKey: ["products"],
        queryFn: async () => {
            const response = await api.get("/api/store/menu/all");
            if (response.data.success) {
                const datas: FormProduct[] = response.data.datas;
                return datas;
            }
            return [];
        }
    });

    const saveProductMutation = useMutation({
        mutationFn: async (newProduct: FormProduct) => {
            const response: boolean = await SubmitFormProduct(newProduct);
            if (response) {
                return response;
            }
            throw new Error("Failed to save product");
        },
        onSuccess: () => {
            queryClient.invalidateQueries({ queryKey: ["products"] });
        },
        onError: (error) => {
            console.error(error);
        }
    });

    const deleteProductMutation = useMutation({
        mutationFn: async (id: string) => {
            const response: boolean = await DeleteProduct(id);
            if (response) {
                return response;
            }
            throw new Error("Failed to delete product");
        },
        onSuccess: () => {
            queryClient.invalidateQueries({ queryKey: ["products"] });
        },
        onError: (error) => {
            console.error(error);
        }
    });

    // React.useEffect(() => {
    //     loadData();
    // }, []);

    // async function loadCategories() {
    //     try {
    //         const response = await api.get("/api/store/categories");
    //         if (response.data.success) {
    //             const categoriesString: string = response.data.data.categories;
    //             const categories: string[] = JSON.parse(categoriesString) || [];
    //             setOptionsCategory(categories);
    //         }
    //     } catch (error: any) {
    //         if (!error.response.data.success) return;
    //         console.error(error);
    //     }
    // }

    // async function loadData() {
    //     try {
    //         const response = await api.get("/api/store/menu/all");
    //         if (response.data.success) {
    //             const datas: FormProduct[] = response.data.datas;
    //             setProducts(datas);
    //         }
    //     } catch (error: any) {
    //         if (!error.response.data.success) return;
    //         console.error(error);
    //     }
    // }

    function handleDeleteProduct(id: string | undefined) {
        try {
            if (id) {
                deleteProductMutation.mutate(id);
            }
        } catch (error: any) {
            if (!error.response.data.success) return;
            console.error(error);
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

        saveProductMutation.mutate(data);

        // await SubmitFormProduct(data);
    }

    return (
        <>
            <h1>Gerenciar Produtos</h1>
            {
                products.length > 0 && (
                    <ul>
                        {products.map((product: FormProduct) => (
                            <li key={product.id}>{product.name} <span onClick={() => handleDeleteProduct(product.id)}>x</span></li>
                        ))}
                    </ul>
                )
            }
            {
                optionsCategory.length > 0
                    ? (
                        <form onSubmit={handleSubmit}>
                            <input type="text" name="name" placeholder="Nome do Produto" value={data.name} onChange={(e) => setData({ ...data, name: e.target.value })} />
                            {errorMessage?.name && <span>{errorMessage.name}</span>}
                            <input type="text" name="description" placeholder="Descrição do Produto" value={data.description} onChange={(e) => setData({ ...data, description: e.target.value })} />
                            {errorMessage?.description && <span>{errorMessage.description}</span>}
                            <input type="number" name="amount" placeholder="Quantidade" value={data.amount} onChange={(e) => setData({ ...data, amount: Number(e.target.value) })} />
                            {errorMessage?.amount && <span>{errorMessage.amount}</span>}
                            <select name="category" id="category" value={data.category} onChange={(e) => setData({ ...data, category: e.target.value })}>
                                <option value="">Selecione uma categoria</option>
                                {optionsCategory.map((category) => (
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
            }
        </>
    );
}

export default Products;
