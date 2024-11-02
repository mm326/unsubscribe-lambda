import { Box, Table, Thead, Tbody, Tr, Th, Td, Button, Flex, Text, Image } from "@chakra-ui/react";
import {useEffect, useState} from "react";
import { fetchMessages } from '../services/api.js';

export default function MailTableComponent(props) {
    const [messages, setMessages] = useState([]);

    useEffect(() => {
        const loadMessages = async () => {
            const fetchedMessages = await fetchMessages();
            setMessages(fetchedMessages);
        };
        loadMessages();
    }, []);

    return (
        <Box borderWidth="1px" borderRadius="lg" overflow="hidden" bg="white" p={4}>
            <Table variant="simple" colorScheme="gray">
                <Thead bg="gray.100">
                    <Tr>
                        <Th>Logo</Th>
                        <Th>Sender</Th>
                        <Th>Snippet</Th>
                        <Th>Actions</Th>
                    </Tr>
                </Thead>
                <Tbody>
                    {messages.map((message) => (
                        <Tr key={message.id} borderBottom="1px solid" borderColor="gray.200">
                            <Td>{message.from}</Td>
                            <Td>{message.snippet}</Td>
                            <Td>{message.received}</Td>
                            <Td>
                                <Flex gap={2}>
                                    <Button colorScheme="red" size="sm">Delete</Button>
                                    <Button colorScheme="blue" size="sm">Add</Button>
                                </Flex>
                            </Td>
                        </Tr>
                    ))}
                </Tbody>
            </Table>
            <Flex justifyContent="flex-end" mt={4} gap={2}>
                <Button colorScheme="red">Unsubscribe All</Button>
            </Flex>
        </Box>
    );
}
