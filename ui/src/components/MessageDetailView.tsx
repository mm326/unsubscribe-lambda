// src/components/MessageDetailView.tsx
import React, { useState, useEffect } from 'react';
import { useParams } from 'react-router-dom';
import { getMessage } from '../services/api';
import { MessageDetailType } from '../types';

const MessageDetailView: React.FC = () => {
    const [message, setMessage] = useState<MessageDetailType | null>(null);
    const { id } = useParams<{ id: string }>();

    useEffect(() => {
        if (id) {
            const fetchMessage = async () => {
                try {
                    const fetchedMessage = await getMessage(id);
                    setMessage(fetchedMessage);
                } catch (error) {
                    console.error('Error fetching message:', error);
                }
            };

            fetchMessage();
        }
    }, [id]);

    if (!message) return <div>Loading...</div>;

    return (
        <div className="max-w-lg mx-auto p-6 bg-white rounded shadow">
            <h2 className="text-2xl font-semibold text-gray-700">Message Details</h2>
            <p><strong>ID:</strong> {message.id}</p>
            <p><strong>Thread ID:</strong> {message.threadId}</p>
            <p><strong>Snippet:</strong> {message.snippet}</p>
            {/* Add more fields as necessary */}
        </div>
    );
};

export default MessageDetailView;