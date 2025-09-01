
import { useQuery } from "@tanstack/react-query";
import type { FormManage, FormProduct, Store } from "../types/default";
import api from "../lib/axios";

export function useCategoriesQuery() {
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
    return useQuery<FormProduct[]>({
        queryKey: ["products"],
        queryFn: async () => {
            const response = await api.get("/api/store/menu/all");
            if (response.data.success) {
                const datas: FormProduct[] = response.data.datas;
                return datas;
            }
            return [];
        },
        initialData: [],
    });
}

export function useManageQuery() {
    return useQuery<FormManage>({
        queryKey: ["manage"],
        queryFn: async () => {
            const response = await api.get("/api/store/manage");
            if (response.data.success) {
                const data = {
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

export function useStoresQuery(name: string) {
    return useQuery<Store>({
        queryKey: ["store", name],
        queryFn: async () => {
            const response = await api.post("/pl/store", { name });
            return response?.data?.data;
        },
        initialData: {},
    });
}
