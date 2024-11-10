import { Box, Table, Thead, Tbody, Tr, Th, Td, Button, Flex, Text } from "@chakra-ui/react";
import { useEffect, useState, useRef } from "react";
import { fetchMessages, unsubscribeMessage } from '../services/api.js';
import { ImageCircular } from "../components/ImageCircular";

export default function MailTableComponent() {
    const [messages, setMessages] = useState([]);
    const [currentPage, setCurrentPage] = useState(1);
    const [nextPageToken, setNextPageToken] = useState(null);
    const [pageTokens, setPageTokens] = useState([null]);
    const [isLastPage, setIsLastPage] = useState(false);
    const cache = useRef({});

    useEffect(() => {
        loadMessages();
    }, []);

    const loadMessages = async (pageToken = null, page = 1) => {
        if (cache.current[page]) {
            const { messages: cachedMessages, nextPageToken: cachedToken } = cache.current[page];
            setMessages(cachedMessages);
            setNextPageToken(cachedToken);
            setIsLastPage(!cachedToken);
            return;
        }

        const { messages: newMessages, nextPageToken: newNextPageToken } = await fetchMessages(pageToken);
        cache.current[page] = { messages: newMessages, nextPageToken: newNextPageToken };
        setMessages(newMessages);
        setNextPageToken(newNextPageToken);
        setIsLastPage(!newNextPageToken);
    };

    const handleUnsubscribe = async (messageUrl) => {
        const success = await unsubscribeMessage(messageUrl);
        if (success) {
            console.log("Message unsubscribed successfully", success);
        }
    };

    const handlePageChange = (isNext) => {
        if (isNext && nextPageToken) {
            setPageTokens([...pageTokens, nextPageToken]);
            const newPage = currentPage + 1;
            loadMessages(nextPageToken, newPage);
            setCurrentPage(newPage);
        } else if (!isNext && currentPage > 1) {
            const previousPage = currentPage - 1;
            const previousPageToken = pageTokens[previousPage - 1];
            loadMessages(previousPageToken, previousPage);
            setCurrentPage(previousPage);
        }
    };

    return (
        <Box borderWidth="1px" borderRadius="lg" overflow="hidden" bg="white" p={4} maxWidth="80%" mx="auto">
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
                                <Flex align="center">
                                    <ImageCircular src={message.logo} />
                                    <Text fontWeight="bold" color="black" ml={2}>
                                        {message.from}
                                    </Text>
                                </Flex>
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
