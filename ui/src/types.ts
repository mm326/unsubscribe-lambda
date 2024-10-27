// src/types.ts

// Define the structure for the list of messages and meta information
export interface MessageType {
    id: string;
    threadId: string;
}

export interface MessageListResponse {
    messages: MessageType[];
    nextPageToken?: string;
    resultSizeEstimate: number;
}

// Define the structure for a single detailed message
export interface MessageDetailType { // Renamed to avoid conflict
    id: string;
    snippet: string;
    from: string;
    received: string;
    subject: string;
    url: string;
}

