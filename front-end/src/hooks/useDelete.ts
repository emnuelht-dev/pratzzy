import { useMutation, useQueryClient } from "@tanstack/react-query";
import { DeleteProduct } from "../lib/request-delete";
import { SubmitFormCategories } from "../lib/request-put";

export function useDeleteProductMutation() {
    const queryClient = useQueryClient();
    return useMutation({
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
}

export function useDeleteCategoryMutation() {
    const queryClient = useQueryClient();
    return useMutation({
        mutationFn: async (updateData: string[]) => {
            const response: boolean = await SubmitFormCategories({ categories: updateData });
            if (response) {
                return response;
            }
            throw new Error("Failed to delete category");
        },
        onSuccess: () => {
            queryClient.invalidateQueries({ queryKey: ["categories"] });
        },
        onError: (error) => {
            console.error(error);
        }
    });
}
