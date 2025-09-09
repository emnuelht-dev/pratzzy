
import { useMutation, useQueryClient } from "@tanstack/react-query";
import type { FormCategory, FormManage, FormProduct } from "../types/default";
import { AddItemCart, SubmitFormCategories, SubmitFormManage, SubmitFormProduct, UpdateOrDeleteItemCart } from "../lib/request-put";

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
        mutationFn: async (item: { productId: string; quantity: number, priceAtTime: number }) => {
            const response: boolean = await AddItemCart(item);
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

export function useSaveItemsTheCartMutation() {
    const queryClient = useQueryClient();
    return useMutation({
        mutationFn: async (item: { productId: string; quantity: number, priceAtTime: number }) => {
            const response: boolean = await UpdateOrDeleteItemCart(item);
            if (response) {
                return response;
            }
            throw new Error("Failed to update or delete product in the cart");
        },
        onSuccess: () => {
            queryClient.invalidateQueries({ queryKey: ["cart"] });
        },
        onError: (error) => {
            console.error(error);
        }
    });
}
