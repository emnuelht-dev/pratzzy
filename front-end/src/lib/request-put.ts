import type { FormCategory, FormManage, FormProduct } from "../types/default";
import api from "./axios";

export async function SubmitFormManage(data: FormManage): Promise<boolean> {
    try {
        console.log("Enviando dados do formulário:", data);
        const response = await api.put("/api/store/manage/action", data);
        console.log("Respota da API:",response.data);
        return response.data.success;
    } catch (error) {
        console.error("Error ao enviar dados do formulário:", error);
        throw error;
    }
}

export async function SubmitFormProduct(data: FormProduct): Promise<boolean> {
    try {
        console.log("Enviando dados do formulário:", data);
        const response = await api.put("/api/store/product/action", data);
        console.log("Respota da API:",response.data);
        return response.data.success;
    } catch (error) {
        console.error("Error ao enviar dados do formulário:", error);
        throw error;
    }
}

export async function SubmitFormCategories(data: FormCategory): Promise<boolean> {
    try {
        console.log("Enviando dados do formulário:", data);
        const dataString = JSON.stringify(data.categories);
        const response = await api.put("/api/store/categories/action", { categories: dataString });
        console.log("Respota da API:",response.data);
        return response.data.success;
    } catch (error) {
        console.error("Error ao enviar dados do formulário:", error);
        throw error;
    }
}

export async function ActionToCart(item: { productId: string; quantity: number, priceAtTime: number }): Promise<boolean> {
    try {
        console.log("Adicionando item ao carrinho:", item);
        const response = await api.put("/api/client/cart/action", item);
        console.log("Respota da API:",response.data);
        return response.data.success;
    } catch (error) {
        console.error("Error ao adicionar item ao carrinho:", error);
        throw error;
    }
}
