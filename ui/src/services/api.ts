// src/services/api.ts
import axios from 'axios';
import { MessageListResponse, MessageDetailType } from '../types';

const API_URL = 'https://d1mbs47fg4.execute-api.eu-west-2.amazonaws.com/prod/unsubscribe';
const AUTH_TOKEN = 'ya29.a0AeDClZANSIkSJoefUtwGY2DP5zoKIl34REK9GID213HBcU1PVewPfR9ZtGmfW6YyZcsiR_3bsbyTcBKUn0DRD3L4nWjsNIFWpBH-nymqTUcsu918NXrYqUCXQMZ1pw4kLhR6mSo7TxDtyvABPFD4UjU6PaDxIfb6qj1OAhMaCgYKAR0SARISFQHGX2MinT8KERQNeRcqv4B0s_8s7Q0174\n';
axios.defaults.headers.common['Authorization'] = `Bearer ${AUTH_TOKEN}`;

export const getMessages = async (): Promise<MessageListResponse> => {
    try {
        console.log('Fetching messages from API');
        const response = await axios.get(API_URL);
        console.log('Messages fetched successfully', response.data);
        return response.data[0]; // Unwrapping the array
    } catch (error) {
        console.error('Error fetching messages', error);
        throw error;
    }
};

export const getMessage = async (id: string): Promise<MessageDetailType> => {
    try {
        console.log(`Fetching message with ID: ${id} from API`);
        const response = await axios.get(`${API_URL}/${id}`);
        console.log(`Message fetched successfully: ${id}`, response.data);
        return response.data;
    } catch (error) {
        console.error(`Error fetching message with ID: ${id}`, error);
        throw error;
    }
};

export const deleteMessage = async (id: string): Promise<void> => {
    try {
        console.log(`Deleting message with ID: ${id}`);
        await axios.delete(`${API_URL}/${id}`);
        console.log(`Message deleted successfully: ${id}`);
    } catch (error) {
        console.error(`Error deleting message with ID: ${id}`, error);
        throw error;
    }
};