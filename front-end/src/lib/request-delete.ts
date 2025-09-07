import api from "./axios";

export async function DeleteProduct(id: string): Promise<boolean> {
    try {
        const response = await api.delete(`/api/store/product/delete`, { data: { id: id } });
        console.log("Resposta da API:", response.data);
        return response.data.success;
    } catch (error) {
        console.error("Error ao enviar dados do formulário:", error);
        throw error;
    }
}