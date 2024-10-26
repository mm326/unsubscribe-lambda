// src/components/MessageList.tsx
import React, { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import { getMessages, deleteMessage } from '../services/api';
import { MessageListResponse } from '../types';

const MessageList: React.FC = () => {
    const [messageList, setMessageList] = useState<MessageListResponse | null>(null);
    const [loading, setLoading] = useState<boolean>(true);
    const [error, setError] = useState<string | null>(null);

    useEffect(() => {
        const fetchMessages = async () => {
            try {
                const data = await getMessages();
                setMessageList(data);
            } catch (error) {
                console.error('Error fetching messages:', error);
                setError('Failed to fetch messages.');
            } finally {
                setLoading(false);
            }
        };

        fetchMessages();
    }, []);

    const handleDelete = async (id: string) => {
        try {
            await deleteMessage(id);
            setMessageList((prevState) => ({
                ...prevState!,
                messages: prevState!.messages.filter(message => message.id !== id)
            }));
        } catch (error) {
            console.error('Error deleting message:', error);
        }
    };

    if (loading) {
        return <div>Loading...</div>;
    }

    if (error) {
        return <div>{error}</div>;
    }

    return (
        <div className="space-y-4">
            {messageList?.messages.map(message => (
                <div key={message.id} className="p-4 bg-white rounded shadow">
                    <h2 className="text-2xl font-semibold text-gray-700">Message ID: {message.id}</h2>
                    <p className="text-gray-600">Thread ID: {message.threadId}</p>
                    <div className="flex space-x-4 mt-2">
                        <Link
                            to={`/message/${message.id}`}
                            className="py-1 px-3 bg-green-500 text-white rounded hover:bg-green-600"
                        >
                            View
                        </Link>
                        <button
                            onClick={() => handleDelete(message.id)}
                            className="py-1 px-3 bg-red-500 text-white rounded hover:bg-red-600"
                        >
                            Delete
                        </button>
                    </div>
                </div>
            ))}
        </div>
    );
};

export default MessageList;