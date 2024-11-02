import axios from 'axios';


const API_URL = 'http://localhost:8080/unsubscribe';
const AUTH_TOKEN = 'ya29.a0AeDClZBqNE-RSfl9OZbNX0LGb1QzMwIdVYGwBmQsIt-9L-LUUfphwT4XMCwpOR2wsu94_7V_VZLw1ZW4kvG7G55_TFhHA4xOiydqq5BWLaSTLJUqKVwP4kGf__fjXoOKCAXqG64eZE3kGPDdri4hszKXkD_FX78KFEmu-c6WaCgYKASgSARISFQHGX2MiXKubwVF48hocby8IYrwFKw0175';

export const fetchMessageDetails = async (id) => {
    try {
        const response = await axios.get(`${API_URL}/${id}`, {
            headers: {
                Authorization: `Bearer ${AUTH_TOKEN}`,
            },
        });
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
        console.error("Error fetching message details:", error);
        return null;
    }
};

export const fetchMessages = async () => {
    try {
        const response = await axios.get(API_URL, {
            headers: {
                Authorization: `Bearer ${AUTH_TOKEN}`,
            },
        });
        const messages = response.data.messages;

        // Fetch details for each message
        const detailedMessages = await Promise.all(
            messages.map((msg) => fetchMessageDetails(msg.id))
        );

        return detailedMessages.filter(Boolean);
    } catch (error) {
        console.error("Error fetching messages:", error);
        return [];
    }

};
