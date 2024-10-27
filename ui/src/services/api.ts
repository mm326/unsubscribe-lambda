// src/services/api.ts
import axios from 'axios';
import { MessageListResponse, MessageDetailType } from '../types';

const API_URL = 'https://3lx1ma7h3c.execute-api.eu-west-2.amazonaws.com/prod/unsubscribe';
const AUTH_TOKEN = 'ya29.a0AeDClZABWbjh8Zz6i-1r7lg7zvnwmL4LEGxviINfg1z1jdeht-ad0kJjW8HO4ccn9LqVlgJcokUiEuEXpPXXBOnSCKoOdOSH9ISupR_GWlrECcrLpuyLNl55IyRKKA73f8e76IdKt85r6E3pF3hGMG04ofm4rvRc95kv064oaCgYKAUESARISFQHGX2MilmAMrvHm9ff17b__UcL2zA0175';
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
        return response.data[0];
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