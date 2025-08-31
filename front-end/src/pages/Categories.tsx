import React from "react";
import type { FormCategory } from "../types/default";
import { SubmitFormCategories } from "../lib/forms";
import api from "../lib/axios";

function Categories() {
    const [data, setData] = React.useState<FormCategory>({ categories: [] });
    const [newCategory, setNewCategory] = React.useState<string>("");
    const [errorMessage, setErrorMessage] = React.useState<string | null>(null);

    React.useEffect(() => {
        loadData();
    }, []);

    React.useEffect(() => {
        console.log("Dados atualizados:", data);
    }, [data.categories]);

    async function loadData() {
        try {
            const response = await api.get("/api/store/categories");
            if (response.data.success) {
                const categories = JSON.parse(response.data.data.categories) || [];
                setData({ categories });
            }
        } catch (error: any) {
            if (!error.response.data.success) return;
            console.error("Error ao carregar dados:", error);
        }
    }

    async function handleDeleteCategory(categoryToDelete: string) {
        try {
            const updatedCategories = data.categories.filter(category => category !== categoryToDelete);
            setData({ categories: updatedCategories });

            await SubmitFormCategories({ categories: updatedCategories });
        } catch (error: any) {
            if (!error.response.data.success) return;
            console.error("Error ao deletar categoria:", error);
        }
    }

    async function handleSubmit(event: React.FormEvent) {
        event.preventDefault();
        setErrorMessage(null);

        try {
            if (newCategory.trim() === "") {
                setErrorMessage("Nome da categoria é obrigatório.");
                return;
            }

            const updatedData = { categories: [...data.categories, newCategory] };
            setData(updatedData);
            setNewCategory("");

            await SubmitFormCategories(updatedData);
        } catch (error: any) {
            if (!error.response.data.success) return;
            console.error(error);
        }
    }

    return (
        <>
            <h1>Gerenciar Categorias</h1>
            {data.categories.map((category, index) => (
                <div key={index}>
                    <span>{category}</span>
                    <span onClick={() => handleDeleteCategory(category)}>x</span>
                </div>
            ))}
            <form onSubmit={handleSubmit}>
                <input type="text" placeholder="Nome da Categoria" value={newCategory} onChange={(e) => setNewCategory(e.target.value)} />
                {errorMessage && <span>{errorMessage}</span>}
                <button type="submit">Adicionar</button>
            </form>
        </>
    );
}

export default Categories;
