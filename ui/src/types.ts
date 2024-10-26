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
    threadId: string;
    labelIds: string[];
    snippet: string;
    payload: Payload;
    sizeEstimate: number;
    historyId: string;
    internalDate: string;
}

interface Payload {
    partId: string;
    mimeType: string;
    filename: string;
    headers: Array<Header>;
    body: Body;
    parts: Array<Part>;
}

interface Header {
    name: string;
    value: string;
}

interface Body {
    size: number;
    data?: string;
}

interface Part {
    partId: string;
    mimeType: string;
    filename: string;
    headers: Array<Header>;
    body: Body;
    parts?: Array<Part>;
}