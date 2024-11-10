import axios from 'axios';
import Cookies from 'js-cookie'
import { formatDistanceToNow } from 'date-fns';


const API_URL = 'http://localhost:8080/unsubscribe';

function timeAgo(dateString) {
    return formatDistanceToNow(new Date(dateString), { addSuffix: true });
}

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

const emailToWebsite = (email) => {
    if (email) {
        const domain = email.split('@')[1];
        return `https://${domain}`;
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
        const formattedReceivedDate = timeAgo(data.date);
        return {
            id: data.id,
            snippet: data.snippet,
            from: name, // Set the name
            email: email, // Set the email
            received: formattedReceivedDate,
            subject: data.subject,
            url: data.url,
            logo: `https://www.google.com/s2/favicons?sz=64&domain=${emailToWebsite(email)}`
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
