import { Box, Table, Thead, Tbody, Tr, Th, Td, Button, Flex, Text } from "@chakra-ui/react";
import { useEffect, useState } from "react";
import { fetchMessages, unsubscribeMessage } from '../services/api.js';
import App from "../App.jsx";

export default function MailTableComponent({ accessToken }) { // Receive accessToken as a prop
    const [messages, setMessages] = useState([]);
    const [currentPage, setCurrentPage] = useState(1);
    const entriesPerPage = 10; // Number of entries per page

    useEffect(() => {
        const loadMessages = async () => {
            if (accessToken) {
                const fetchedMessages = await fetchMessages(accessToken);
                setMessages(fetchedMessages);
            }
        };
        loadMessages();
    }, [accessToken]);

    const handleUnsubscribe = async (messageUrl) => {
        const success = await unsubscribeMessage(messageUrl);
        if (success) {
            console.log("Message unsubscribed successfully", success);
        }
    };

    // Calculate the index of the last and first message on the current page
    const indexOfLastMessage = currentPage * entriesPerPage;
    const indexOfFirstMessage = indexOfLastMessage - entriesPerPage;
    const currentMessages = messages.slice(indexOfFirstMessage, indexOfLastMessage);

    // Calculate total pages
    const totalPages = Math.ceil(messages.length / entriesPerPage);

    // Handler for changing pages
    const handlePageChange = (pageNumber) => {
        setCurrentPage(pageNumber);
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
                    {currentMessages.map((message) => (
                        <Tr key={message.id} borderBottom="1px solid" borderColor="gray.200">
                            <Td>
                                <Text fontWeight="bold" color="black">
                                    {message.from} {/* Display name in bold black */}
                                </Text>
                                <Text fontSize="sm" color="gray.500">
                                    {message.email} {/* Display email in gray */}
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
                    onClick={() => handlePageChange(currentPage - 1)}
                    isDisabled={currentPage === 1}
                >
                    Previous
                </Button>
                <Text>
                    Page {currentPage} of {totalPages}
                </Text>
                <Button
                    colorScheme="blue"
                    onClick={() => handlePageChange(currentPage + 1)}
                    isDisabled={currentPage === totalPages}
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
