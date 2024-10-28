// src/services/api.ts
import axios from 'axios';
import { MessageListResponse, MessageDetailType } from '../types';

const API_URL = 'https://3lx1ma7h3c.execute-api.eu-west-2.amazonaws.com/prod/unsubscribe';
const AUTH_TOKEN = 'ya29.a0AeDClZAbqG8XjFAT-1XXV-ody17w0-CazavnhaGvyYXNmiOsLSqZq3I5OI6CT1dq45svgaEnyT0TMQjboZv87hwTDYivBxfOBAkkSjjRfFrpBz45Zhn7-qPl8ofAKkIXyiRJtjR9AvCwYP8C-_94j9-V4-XSVkYlu9bgpktGaCgYKAWESARISFQHGX2MivvVosmJIyEhweNpUdsX9Fg0175';
axios.defaults.headers.common['Authorization'] = `Bearer ${AUTH_TOKEN}`;

export const getMessages = async (): Promise<MessageListResponse> => {
    try {
        const response = await axios.get(API_URL);
        console.log('Fetched messages:', response.data);
        return response.data[0];
    } catch (error) {
        console.error('Error fetching messages:', error);
        throw error;
    }
};

export const getMessage = async (id: string): Promise<MessageDetailType | undefined> => {
    try {
        const response = await axios.get(`${API_URL}/${id}`);
        const data = response.data;
        return {
            id: data.id,
            snippet: data.snippet,
            from: data.from,
            received: data.received,
            subject: data.subject,
            url: data.url,
        };
    } catch (error) {
        console.error(`Error fetching message with ID ${id}:`, error);
        return undefined; // Return undefined on error
    }
};

export const deleteMessage = async (url: string): Promise<void> => {
    try {
        await axios.delete(`${API_URL}`, {
            params: {
                url // Add the url as a query parameter
            },
        });
        console.log('Deleted message');
    } catch (error) {
        console.error('Error deleting message', error);
    }
};