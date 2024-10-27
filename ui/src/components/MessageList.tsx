// src/components/MessageList.tsx
import React, { useEffect, useState } from 'react';
import { getMessages, getMessage } from '../services/api';
import {MessageListResponse, MessageDetailType} from '../types';

const MessageList: React.FC = () => {
    const [messages, setMessages] = useState<MessageDetailType[]>([]);
    const [loading, setLoading] = useState<boolean>(true);
    const [error, setError] = useState<string | null>(null);

    const fetchMessagesInBatch = async (messageIds: string[], batchSize: number) => {
        const batchedPromises = [];

        for (let i = 0; i < messageIds.length; i += batchSize) {
            const batch = messageIds.slice(i, i + batchSize).map(id => getMessage(id));
            batchedPromises.push(...(await Promise.all(batch)));
        }

        return batchedPromises.filter(message => message) as MessageDetailType[];
    };

    useEffect(() => {
        const fetchMessages = async () => {
            try {
                const messageList: MessageListResponse = await getMessages();

                const detailedMessages = await fetchMessagesInBatch(
                    messageList.messages.map(msg => msg.id),
                    10 // Batch size
                );

                setMessages(detailedMessages);
            } catch (error) {
                console.error('Error fetching messages:', error);
                setError('Failed to fetch messages. Check console for details.');
            } finally {
                setLoading(false);
            }
        };

        fetchMessages();
    }, []);

    if (loading) {
        return <div>Loading...</div>;
    }

    if (error) {
        return <div>{error}</div>;
    }

    return (
        <div className="space-y-4">
            {messages.map((message) => (
                <div key={message.id} className="p-4 bg-white rounded shadow">
                    <h2 className="text-2xl font-semibold text-gray-700">Message Detail</h2>
                    <p><strong>ID:</strong> {message.id}</p>
                    <p><strong>Thread ID:</strong> {message.threadId}</p>
                    <p><strong>Snippet:</strong> {message.snippet}</p>
                    <p className="text-gray-600">Received: {message.payload.headers.find((header) => header.name === 'Received')?.value || 'N/A'}</p>
                    <p className="text-gray-600">From: {message.payload.headers.find((header) => header.name === 'From')?.value || 'N/A'}</p>
                    <p className="text-gray-600">Subject: {message.payload.headers.find((header) => header.name === 'Subject')?.value || 'N/A'}</p>
                </div>
            ))}
        </div>
    );
};

export default MessageList;