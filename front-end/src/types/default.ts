export type Json = {
    [key: string]: any;
}

export type FormManage = {
    domain?: string;
    name?: string;
    description?: string;
    message?: string;
    urlLogo?: string;
    phone?: string;
    address?: string;
    hoursOperation?: string;
    deliveryFee?: number;
    layout?: string;
}

export type ErrorManage = {
    [key in keyof FormManage]?: string;
}

export type User = {
    id: string;
    firstName: string;
    lastName: string;
    cpf: string;
    email: string;
    emailVerified: boolean;
    phone: string | null;
    updatedAt: string;
    createdAt: string;
}

export type FormProduct = {
    id?: string;
    name?: string;
    description?: string;
    amount?: number;
    category?: string;
    urlOrder?: string;
    createdAt?: string;
    updatedAt?: string;
}

export type ErrorProduct = {
    [key in keyof FormProduct]?: string;
}

export type FormCategory = {
    id?: string;
    categories: string[];
    createdAt?: string;
    updatedAt?: string;
}

export type Store = {
    id?: string;
    name?: string;
    description?: string;
    message?: string;
    urlLogo?: string;
    phone?: string;
    address?: string;
    hoursOperation?: string;
    deliveryFee?: number;
    layout?: string;
}

export type PrivateRouteProps = {
    children: React.ReactNode;
};