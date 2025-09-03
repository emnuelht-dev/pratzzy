
import { useMutation, useQueryClient } from "@tanstack/react-query";
import type { FormCategory, FormManage, FormProduct, Json } from "../types/default";
import { AddToCart, SubmitFormCategories, SubmitFormManage, SubmitFormProduct } from "../lib/request-put";

export function useSaveProductMutation() {
    const queryClient = useQueryClient();
    return useMutation({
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
}

export function useSaveManageMutation() {
    const queryClient = useQueryClient();
    return useMutation({
        mutationFn: async (data: FormManage) => {
            const response: boolean = await SubmitFormManage(data);
            if (response) {
                return response;
            }
            throw new Error("Failed to save manage");
        },
        onSuccess: () => {
            queryClient.invalidateQueries({ queryKey: ["manage"] });
        },
        onError: (error) => {
            console.error(error);
        }
    });
}

export function useSaveCategoryMutation() {
    const queryClient = useQueryClient();
    return useMutation({
        mutationFn: async (data: FormCategory) => {
            const response: boolean = await SubmitFormCategories(data);
            if (response) {
                return response;
            }
            throw new Error("Failed to save category");
        },
        onSuccess: () => {
            queryClient.invalidateQueries({ queryKey: ["categories"] });
        },
        onError: (error) => {
            console.error(error);
        }
    });
}

export function useSaveProductToCartMutation() {
    const queryClient = useQueryClient();
    return useMutation({
        mutationFn: async (item: { clientId: string; menuId: string; quantity: number, priceAtTime: number }) => {
            const response: boolean = await AddToCart(item);
            if (response) {
                return response;
            }
            throw new Error("Failed to save product to the cart");
        },
        onSuccess: () => {
            queryClient.invalidateQueries({ queryKey: ["cart"] });
        },
        onError: (error) => {
            console.error(error);
        }
    });
}
