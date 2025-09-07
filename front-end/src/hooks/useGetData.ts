
import { useQuery } from "@tanstack/react-query";
import type { FormManage, FormProduct, Json, Store } from "../types/default";
import api, { setUserType } from "../lib/axios";
import { clientAuth } from "../lib/auth";

export function useCategoriesQuery() {
    setUserType("user");
    return useQuery<string[]>({
        queryKey: ["categories"],
        queryFn: async () => {
            const response = await api.get("/api/store/categories");
            if (response.data.success) {
                const categoriesString: string = response.data.data.categories;
                const categories: string[] = JSON.parse(categoriesString) || [];
                return categories;
            }
            return [];
        },
        initialData: [],
    });
}

export function useProductsQuery() {
    setUserType("user");
    return useQuery<FormProduct[]>({
        queryKey: ["products"],
        queryFn: async () => {
            const response = await api.get("/api/store/product/all");
            if (response.data.success) {
                const datas: FormProduct[] = response.data.data;
                return datas;
            }
            return [];
        },
        initialData: [],
    });
}

export function useManageQuery() {
    setUserType("user");
    return useQuery<FormManage>({
        queryKey: ["manage"],
        queryFn: async () => {
            const response = await api.get("/api/store/manage");
            if (response.data.success) {
                const data = {
                    domain: response.data.data.domain,
                    name: response.data.data.name,
                    description: response.data.data.description,
                    message: response.data.data.message,
                    urlLogo: response.data.data.urlLogo,
                    phone: response.data.data.phone,
                    address: response.data.data.address,
                    hoursOperation: response.data.data.hoursOperation,
                    deliveryFee: response.data.data.deliveryFee,
                    layout: response.data.data.layout,
                };
                return data;
            }
            return {};
        },
        initialData: {},
    });
}

export function useStoresQuery(domain: string) {
    setUserType("guest");
    return useQuery<Store>({
        queryKey: ["store", domain],
        queryFn: async () => {
            const response = await api.post("/pl/store", { domain });
            return response?.data?.data;
        },
        initialData: {},
    });
}

export function useProductsClientQuery(id: string): Json {
    setUserType("guest");
    return useQuery<{}>({
        queryKey: ["products_client", id],
        queryFn: async () => {
            const response = await api.post(`/pl/store/products`, { id });
            if (response.data.success) {
                return {
                    categories: response.data.categories.categories,
                    products: response.data.products
                }
            }
            return {};
        },
        initialData: {},
    });
}

export function useClientDataQuery(): Json {
    setUserType("client");
    if (clientAuth()) {
        return useQuery<{}>({
            queryKey: ["client"],
            queryFn: async () => {
                const response = await api.get(`/api/client/get`);
                if (response.data.success) {
                    return response.data;
                }
                return {};
            },
            initialData: {},
        });
    }
    return {};
}

export function useClientCartQuery(): Json {
    setUserType("client");
    if (clientAuth()) {
        return useQuery<Json>({
            queryKey: ["client_cart"],
            queryFn: async () => {
                const response = await api.get(`/api/client/cart/all`);
                if (response.data.success) {
                    return response.data;
                }
                return {};
            },
            initialData: {},
        });
    }
    return {};
}
