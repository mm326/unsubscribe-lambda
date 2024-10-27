// src/components/MessageDetail.tsx
import React, { useEffect, useState } from 'react';
import { useParams } from 'react-router-dom';
import { getMessage } from '../services/api';
import {MessageDetailType, MessageType} from '../types';

const MessageDetail: React.FC = () => {
    const { id } = useParams<{ id: string }>();
    const [message, setMessage] = useState<MessageDetailType | null>(null);
    const [loading, setLoading] = useState<boolean>(true);
    const [error, setError] = useState<string | null>(null);

    useEffect(() => {
        const fetchMessage = async () => {
            try {
                console.log(`Fetching message with ID: ${id}`);
                const fetchedMessage = await getMessage(id as string);
                if (!fetchedMessage) {
                    console.error('Fetched message is undefined');
                    setError('Message not found.');
                } else {
                    console.log('Fetched message:', fetchedMessage);
                    setMessage(fetchedMessage);
                }
            } catch (error) {
                console.error('Error fetching message detail:', error);
                setError('Failed to fetch message details.');
            } finally {
                setLoading(false);
            }
        };

        fetchMessage();
    }, [id]);

    if (loading) {
        return <div>Loading...</div>;
    }

    if (error) {
        return <div>{error}</div>;
    }

    if (!message) {
        return <div>Message not found.</div>;
    }

    return (
        <div className="p-4 bg-white rounded shadow">
            <h2 className="text-2xl font-semibold text-gray-700">Message Detail</h2>
            <p><strong>ID:</strong> {message.id}</p>
            <p><strong>Thread ID:</strong> {message.threadId}</p>
            <p><strong>Snippet:</strong> {message.snippet}</p>
        </div>
    );
};

export default MessageDetail;