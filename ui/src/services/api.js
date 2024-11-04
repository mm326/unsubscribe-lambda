import axios from 'axios';
import Cookies from 'js-cookie'
const API_URL = 'http://localhost:8080/unsubscribe';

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
                Authorization: `Bearer ${Cookies.get('access_token')}`,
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
                Authorization: `Bearer ${Cookies.get('access_token')}`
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

export const fetchMessages = async (pageToken) => {
    try {
        const response = await axios.get(API_URL, {
            headers: {
                Authorization: `Bearer ${Cookies.get('access_token')}`,
            },
            params: {
                pageToken: pageToken || '', // Always include pageToken with an empty string if undefined or null
            },
        });
        const messages = response.data.messages;
        const nextPageToken = response.data.nextPageToken;

        const detailedMessages = await Promise.all(
            messages.map((msg) => fetchMessageDetails(msg.id))
        );

        return {
            messages: detailedMessages.filter(Boolean),
            nextPageToken
        };
    } catch (error) {
        console.error("Error fetching messages:", error);
        return { messages: [], nextPageToken: null };
    }
};
