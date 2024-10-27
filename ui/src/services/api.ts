// src/services/api.ts
import axios from 'axios';
import { MessageListResponse, MessageDetailType } from '../types';

const API_URL = 'https://3lx1ma7h3c.execute-api.eu-west-2.amazonaws.com/prod/unsubscribe';
const AUTH_TOKEN = 'ya29.a0AeDClZAqBk5IP4DNxM18aR_aiMRF8UMVBJ5broVq6SxKHOXlrJnfBhoMhu_OTUunVlZ2ENxh3bizCWh0vI67i5tE-ih6EEVEMZTm5iLm5ESzEGrdyoMt9s1M7WZR2_c0-2rTwS1rE0s3RXVQMmpTZJSlahcBXWsJjOLfwo6faCgYKAbISARISFQHGX2Mia5O7q-svGcmon45HQ9EtSQ0175';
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

export const deleteMessage = async (id: string, url: string): Promise<void> => {
    try {
        await axios.get(`${API_URL}/delete`, {
            headers: {
                Authorization: `Bearer ${AUTH_TOKEN}`,
            },
            params: {
                url, // Add the url as a query parameter
            },
        });
        console.log(`Deleted message with ID ${id}`);
    } catch (error) {
        console.error(`Error deleting message with ID ${id}:`, error);
        throw error;
    }
};