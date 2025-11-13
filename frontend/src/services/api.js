import axios from 'axios';

const BASE_URL = 'http://localhost:8081';

const apiClient = axios.create({
    baseURL: BASE_URL,
    headers: {
        'Content-Type': 'application/json',
    },
});

const handleError = (error) => {
    const errorMessage = error.response?.data || error.message;
    console.error('Ошибка при отправке запроса:', errorMessage);
    throw new Error(errorMessage);
};

export const registerUser = async (registrationData) => {
    try {
        const response = await apiClient.post('/auth/register', registrationData);
        return response.data;
    } catch (error) {
        handleError(error);
    }
};

export const loginUser = async (loginData) => {
    try {
        const response = await apiClient.post('/auth/login', loginData);
        return response.data;
    } catch (error) {
        handleError(error);
    }
};

export const createWallet = async (walletData, token, userId) => {
    try {
        const response = await apiClient.post(`/wallets/create?user_id=${userId}`, walletData, {
            headers: {
                Authorization: `Bearer ${token}`,
            },
        });
        return response.data;
    } catch (error) {
        handleError(error);
    }
};

export const fetchWallets = async (token) => {
    try {
        const response = await apiClient.get('/users/find/wallets', {
            headers: { Authorization: `Bearer ${token}` },
        });
        return response.data;
    } catch (error) {
        handleError(error);
    }
};

export const fetchCategories = async (categoryType, token) => {
    try {
        const response = await apiClient.get(`/categories/find/all/${categoryType}`, {
            headers: { Authorization: `Bearer ${token}` },
        });
        return response.data;
    } catch (error) {
        handleError(error);
    }
};


export const updateWallet = async (id, walletData, token) => {
    try {
        const response = await apiClient.put(`/wallets/update/${id}`, walletData, {
            headers: { Authorization: `Bearer ${token}` },
        });
        return response.data;
    } catch (error) {
        handleError(error);
    }
};

export const addTransaction = async (walletId, transactionData, token) => {
    try {
        const response = await apiClient.post(`/operations/create?wallet_id=${walletId}`, {
            ...transactionData,
            createdAt: new Date(transactionData.createdAt).toISOString(),
        }, {
            headers: { Authorization: `Bearer ${token}` },
        });
        return response.data;
    } catch (error) {
        handleError(error);
    }
};
export const addScheduledPayment = async (walletId, scheduledPaymentData, token) => {
    try {
        const response = await apiClient.post(`/scheduled/create?wallet_id=${walletId}`, {
            ...scheduledPaymentData,
            createdAt: new Date(scheduledPaymentData.createdAt).toISOString(),
        }, {
            headers: { Authorization: `Bearer ${token}` },
        });
        return response.data;
    } catch (error) {
        handleError(error);
    }
};

export const fetchExpenses = async (walletId, token) => {
    try {
        const response = await apiClient.get(`/wallets/find/${walletId}/operations`, {
            headers: { Authorization: `Bearer ${token}` },
        });
        return response.data.filter(operation => !operation.isIncome) || [];
    } catch (error) {
        if (error.response?.status === 403) {
            console.error('Ошибка авторизации');
        } else {
            handleError(error);
        }
    }
};

export const fetchTransactions = async (walletId, token) => {
    try {
        const response = await apiClient.get(`/wallets/find/${walletId}/operations`, {
            headers: { Authorization: `Bearer ${token}` },
        });
        return response.data;
    } catch (error) {
        handleError(error);
    }
};

export const fetchWalletById = async (walletId, token) => {
    try {
        const response = await apiClient.get(`/wallets/find/${walletId}`, {
            headers: { Authorization: `Bearer ${token}` },
        });
        return response.data;
    } catch (error) {
        handleError(error);
    }
};

export const uploadProfilePicture = async (imageFile, token) => {
    try {
        const formData = new FormData();
        formData.append('image', imageFile);

        const response = await axios.post(`${BASE_URL}/images/create`, formData, {
            headers: {
                Authorization: `Bearer ${token}`,
                'Content-Type': 'multipart/form-data',
            },
        });
        return response.data;
    } catch (error) {
        handleError(error);
    }
};

export const getProfilePicture = async (token) => {
    try {
        const response = await axios.get(`${BASE_URL}/images/find/user_avatar`, {
            headers: {
                Authorization: `Bearer ${token}`,
            },
            responseType: 'blob',
        });
        return response.data;
    } catch (error) {
        handleError(error);
    }
};

export const sendVerificationCode = async () => {
    const token = localStorage.getItem('jwt');
    if (!token) {
        throw new Error('User is not authenticated');
    }

    try {
        const response = await apiClient.post(
            '/email/send/code',
            {},
            {
                headers: {
                    Authorization: `Bearer ${token}`
                }
            }
        );
        return response.data;
    } catch (error) {
        handleError(error);
    }
};

export const verifyCode = async (code) => {
    const token = localStorage.getItem('jwt');
    if (!token) {
        throw new Error('User is not authenticated');
    }

    try {
        const response = await apiClient.post(
            '/email/compare/code',
            null,
            {
                params: { code },
                headers: {
                    Authorization: `Bearer ${token}`
                }
            }
        );
        return response.data;
    } catch (error) {
        handleError(error);
    }
};

export const removeUser = async (id) => {
    try {
        const response = await axios.delete(`${BASE_URL}/users/remove/${id}`);
        return response.data;
    } catch (error) {
        throw new Error('Error removing user');
    }
};
