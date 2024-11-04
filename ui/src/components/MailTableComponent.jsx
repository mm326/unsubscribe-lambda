import { Box, Table, Thead, Tbody, Tr, Th, Td, Button, Flex, Text } from "@chakra-ui/react";
import { useEffect, useState } from "react";
import { fetchMessages, unsubscribeMessage } from '../services/api.js';

export default function MailTableComponent() {
    const [messages, setMessages] = useState([]);
    const [currentPage, setCurrentPage] = useState(1);
    const [nextPageToken, setNextPageToken] = useState(null);
    const [isLastPage, setIsLastPage] = useState(false);

    const entriesPerPage = 10;

    useEffect(() => {
        loadMessages();
    }, []);

    const loadMessages = async (pageToken = null) => {
        const { messages: newMessages, nextPageToken: newNextPageToken } = await fetchMessages(pageToken);

        setMessages(newMessages);
        setNextPageToken(newNextPageToken);
        setIsLastPage(!newNextPageToken); // If no next page token, this is the last page
    };

    const handleUnsubscribe = async (messageUrl) => {
        const success = await unsubscribeMessage(messageUrl);
        if (success) {
            console.log("Message unsubscribed successfully", success);
            // Optionally refresh messages here if needed
        }
    };

    const handlePageChange = (isNext) => {
        if (isNext && nextPageToken) {
            loadMessages(nextPageToken);
            setCurrentPage(currentPage + 1);
        } else if (!isNext && currentPage > 1) {
            // Load the previous page; Implement your logic if you have page history
            setCurrentPage(currentPage - 1);
        }
    };

    return (
        <Box borderWidth="1px" borderRadius="lg" overflow="hidden" bg="white" p={4}>
            <Table variant="simple" colorScheme="gray">
                <Thead bg="gray.100">
                    <Tr>
                        <Th>Sender</Th>
                        <Th>Snippet</Th>
                        <Th>Date</Th>
                        <Th>Actions</Th>
                    </Tr>
                </Thead>
                <Tbody>
                    {messages.map((message) => (
                        <Tr key={message.id} borderBottom="1px solid" borderColor="gray.200">
                            <Td>
                                <Text fontWeight="bold" color="black">
                                    {message.from}
                                </Text>
                                <Text fontSize="sm" color="gray.500">
                                    {message.email}
                                </Text>
                            </Td>
                            <Td>{message.snippet}</Td>
                            <Td>{message.received}</Td>
                            <Td>
                                <Flex gap={2}>
                                    <Button colorScheme="blue" size="sm" onClick={() => handleUnsubscribe(message.url)}>Unsubscribe</Button>
                                </Flex>
                            </Td>
                        </Tr>
                    ))}
                </Tbody>
            </Table>
            <Flex justifyContent="space-between" mt={4}>
                <Button
                    colorScheme="blue"
                    onClick={() => handlePageChange(false)}
                    isDisabled={currentPage === 1}
                >
                    Previous
                </Button>
                <Text>
                    Page {currentPage}
                </Text>
                <Button
                    colorScheme="blue"
                    onClick={() => handlePageChange(true)}
                    isDisabled={isLastPage}
                >
                    Next
                </Button>
            </Flex>
            <Flex justifyContent="flex-end" mt={4} gap={2}>
                <Button colorScheme="red">Unsubscribe All</Button>
            </Flex>
        </Box>
    );
}
