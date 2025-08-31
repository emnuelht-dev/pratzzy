import type { FormCategory, FormManage, FormProduct } from "../types/default";
import api from "./axios";

export async function SubmitFormManage(data: FormManage) {
    try {
        console.log("Enviando dados do formulário:", data);
        const response = await api.put("/api/store/manage/action", data);
        console.log("Respota da API:",response.data);
    } catch (error) {
        console.error("Error ao enviar dados do formulário:", error);
        throw error;
    }
}

export async function SubmitFormProduct(data: FormProduct): Promise<boolean> {
    try {
        console.log("Enviando dados do formulário:", data);
        const response = await api.put("/api/store/menu/action", data);
        console.log("Respota da API:",response.data);
        return response.data.success;
    } catch (error) {
        console.error("Error ao enviar dados do formulário:", error);
        throw error;
    }
}

export async function SubmitFormCategories(data: FormCategory) {
    try {
        console.log("Enviando dados do formulário:", data);
        const dataString = JSON.stringify(data.categories);
        const response = await api.put("/api/store/categories/action", { categories: dataString });
        console.log("Respota da API:",response.data);
    } catch (error) {
        console.error("Error ao enviar dados do formulário:", error);
        throw error;
    }
}

export async function DeleteProduct(id: string): Promise<boolean> {
    try {
        const response = await api.delete(`/api/store/menu/delete`, { data: { id: id } });
        console.log("Resposta da API:", response.data);
        return response.data.success;
    } catch (error) {
        console.error("Error ao enviar dados do formulário:", error);
        throw error;
    }
}