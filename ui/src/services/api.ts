// src/services/api.ts
import axios from 'axios';
import { MessageListResponse, MessageDetailType } from '../types';

const API_URL = 'http://localhost:8080/unsubscribe';
const AUTH_TOKEN = 'ya29.a0AeDClZALAr2Vpx_9F0V7qMUCAK92Js5WjqzuzX_yTgJ0ijNsPYAZTtu9yDrYt1sn_GkRRE3r5qCZLhP7rGMV8_ajqjithjdU2mmQQQETxZKlqc4dFXhtTXu9S1lhuWxKGdo_5oZek_1MJaazG1LE0WReK3vIBzCNatWsIJP4aCgYKATkSARISFQHGX2Mi-NdtYUAt2mWPtx6w2oPv6A0175';
axios.defaults.headers.common['Authorization'] = `Bearer ${AUTH_TOKEN}`;

export const getMessages = async (): Promise<MessageListResponse> => {
    try {
        const response = await axios.get(API_URL);
        console.log('Fetched messages:', response.data);
        return response.data;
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