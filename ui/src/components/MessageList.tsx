// src/components/MessageList.tsx
import React, { useEffect, useState } from 'react';
import { getMessages, getMessage, deleteMessage } from '../services/api';
import { MessageDetailType, MessageListResponse } from '../types';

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

    const handleUnsubscribe = async (id: string, url: string) => {
        try {
            await deleteMessage(id, url);
            setMessages((prevMessages) => prevMessages.filter(message => message.id !== id));
        } catch (error) {
            console.error(`Error deleting message with ID ${id}:`, error);
        }
    };

    useEffect(() => {
        const fetchMessages = async () => {
            try {
                const messageList: MessageListResponse = await getMessages();
                const limitedSummaries = messageList.messages.slice(0, 5); // Get first 5 message summaries

                const detailedMessages = await fetchMessagesInBatch(
                    limitedSummaries.map(msg => msg.id),
                    10, // Batch size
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
                    <p><strong>Snippet:</strong> {message.snippet}</p>
                    <p className="text-gray-600"><strong>From:</strong> {message.from}</p>
                    <p className="text-gray-600"><strong>Received:</strong> {message.received}</p>
                    <p className="text-gray-600"><strong>Subject:</strong> {message.subject}</p>
                    <p className="text-gray-600"><strong>URL:</strong> <a href={message.url} target="_blank" rel="noopener noreferrer">{message.url}</a></p>
                    <button
                        onClick={() => handleUnsubscribe(message.id, message.url)}
                        className="mt-2 px-4 py-2 bg-red-500 text-white rounded"
                    >
                        Unsubscribe
                    </button>
                </div>
            ))}
        </div>
    );
};

export default MessageList;