import axios from 'axios';


const API_URL = 'http://localhost:8080/unsubscribe';
const AUTH_TOKEN = 'ya29.a0AeDClZBoQxRIR5Z2WzUF75ubR8xwXOzefSFg6Ro0b1Bbpyd8G-HHyWBCq3tSOFi4taTxglbAj5WnAbi8Lhkg5TeqYiFR0Nhkp4KvDK_mJSiu-NWzx5ACzUoFm9L8lyEfWk9oZTRF2-iwbQpMwpIhXiPEE0Peq4RRiXvjk3UaCgYKAfkSARISFQHGX2MioUibxVJS9Kpmt6UWle9Vjw0174';

const parseEmail = (from) => {
    const fromPattern = /(.+?)\s+<(.+?)>/; // Regex to match "Name <email>"
    const matches = from.match(fromPattern);

    if (matches) {
        return {
            name: matches[1].trim(), // Name is the first captured group
            email: matches[2].trim(), // Email is the second captured group
        };
    }
    return { name: null, email: null }; // Return nulls if no match found
};

const formatDate = (dateString) => {
    const date = new Date(dateString);
    const now = new Date();
    const secondsDiff = Math.floor((now - date) / 1000);

    if (secondsDiff < 60) {
        return `${secondsDiff} seconds ago`;
    } else if (secondsDiff < 3600) { // less than an hour
        const minutes = Math.floor(secondsDiff / 60);
        return `${minutes} minute${minutes !== 1 ? 's' : ''} ago`;
    } else if (secondsDiff < 86400) { // less than a day
        const hours = Math.floor(secondsDiff / 3600);
        return `${hours} hour${hours !== 1 ? 's' : ''} ago`;
    } else if (secondsDiff < 604800) { // less than a week
        const days = Math.floor(secondsDiff / 86400);
        return `${days} day${days !== 1 ? 's' : ''} ago`;
    } else { // one week or more
        const weeks = Math.floor(secondsDiff / 604800);
        return `${weeks} week${weeks !== 1 ? 's' : ''} ago`;
    }
};

export const unsubscribeMessage = async (messageUrl) => {
    try {
        await axios.delete(`${API_URL}`, {
            params: {
                url: messageUrl // Add the url as a query parameter
            },
            headers: {
                Authorization: `Bearer ${AUTH_TOKEN}`,
            }
        });
        console.log('Deleted message');
    } catch (error) {
        console.error('Error deleting message', error);
    }
};



export const fetchMessageDetails = async (id) => {
    try {
        const response = await axios.get(`${API_URL}/${id}`, {
            headers: {
                Authorization: `Bearer ${AUTH_TOKEN}`,
            }
        });
        const data = response.data;

        // Use the parseEmail function to split the `from` field
        const { name, email } = parseEmail(data.from);
        const formattedReceivedDate = formatDate(data.received);
        return {
            id: data.id,
            snippet: data.snippet,
            from: name, // Set the name
            email: email, // Set the email
            received: formattedReceivedDate,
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
