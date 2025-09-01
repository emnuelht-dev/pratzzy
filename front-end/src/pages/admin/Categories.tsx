import React from "react";
import type { FormCategory } from "../../types/default";
import { useCategoriesQuery } from "../../hooks/useGetData";
import { useDeleteCategoryMutation } from "../../hooks/useDelete";
import { useSaveCategoryMutation } from "../../hooks/useSave";

function Categories() {
    const [data, setData] = React.useState<FormCategory>({ categories: [] });
    const [newCategory, setNewCategory] = React.useState<string>("");
    const [errorMessage, setErrorMessage] = React.useState<string | null>(null);
    const { data: categories } = useCategoriesQuery();
    const { mutate: deleteCategory } = useDeleteCategoryMutation();
    const { mutate: saveCategory } = useSaveCategoryMutation();

    React.useEffect(() => {
        if (categories) {
            setData({ categories });
        }
    }, [categories]);

    async function handleDeleteCategory(categoryToDelete: string) {
        const updatedCategories = data.categories.filter(category => category !== categoryToDelete);
        setData({ categories: updatedCategories });

        deleteCategory(updatedCategories);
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

            saveCategory(updatedData);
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
