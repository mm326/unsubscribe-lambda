import { Box, Table, Thead, Tbody, Tr, Th, Td, Button, Checkbox, Flex, Text, Icon, Input, Tooltip, Menu, MenuButton, MenuList, MenuItem } from "@chakra-ui/react";
import { useEffect, useState, useRef } from "react";
import { fetchMessages, unsubscribeMessage } from '../services/api.js';
import { ImageCircular } from "./ImageCircular.jsx";
import { FontAwesomeIcon } from "@fortawesome/react-fontawesome";
import { faLink, faSort } from "@fortawesome/free-solid-svg-icons";
import Fuse from "fuse.js"; // For fuzzy search

export default function MailTableComponent() {
    const [messages, setMessages] = useState([]);
    const [filteredMessages, setFilteredMessages] = useState([]); // For displaying filtered results
    const [selectedMessages, setSelectedMessages] = useState([]);
    const [currentPage, setCurrentPage] = useState(1);
    const [nextPageToken, setNextPageToken] = useState(null);
    const [pageTokens, setPageTokens] = useState([null]);
    const [isLastPage, setIsLastPage] = useState(false);
    const [searchTerm, setSearchTerm] = useState("");
    const [sortBy, setSortBy] = useState({ field: null, ascending: true }); // Sorting state with field and direction
    const cache = useRef({});

    useEffect(() => {
        loadMessages();
    }, []);

    const loadMessages = async (pageToken = null, page = 1) => {
        if (cache.current[page]) {
            const { messages: cachedMessages, nextPageToken: cachedToken } = cache.current[page];
            setMessages(cachedMessages);
            setFilteredMessages(cachedMessages); // Set initially displayed results
            setNextPageToken(cachedToken);
            setIsLastPage(!cachedToken);
            return;
        }

        const { messages: newMessages, nextPageToken: newNextPageToken } = await fetchMessages(pageToken);
        cache.current[page] = { messages: newMessages, nextPageToken: newNextPageToken };
        setMessages(newMessages);
        setFilteredMessages(newMessages); // Set initially displayed results
        setNextPageToken(newNextPageToken);
        setIsLastPage(!newNextPageToken);
    };

    const handleSearch = (term) => {
        setSearchTerm(term);
        if (!term) {
            setFilteredMessages(messages);
            return;
        }

        const fuse = new Fuse(messages, { keys: ["from", "email"] });
        const results = fuse.search(term).map(result => result.item);
        setFilteredMessages(results);
    };

    const handleSort = (field) => {
        const isAscending = sortBy.field === field ? !sortBy.ascending : true;
        const sortedMessages = [...filteredMessages].sort((a, b) => {
            if (a[field] < b[field]) return isAscending ? -1 : 1;
            if (a[field] > b[field]) return isAscending ? 1 : -1;
            return 0;
        });

        setFilteredMessages(sortedMessages);
        setSortBy({ field, ascending: isAscending });
    };

    return (
        <Box borderWidth="1px" borderRadius="lg" overflow="hidden" bg="white" p={4} maxWidth="80%" mx="auto">
            <Input
                placeholder="Search by sender or email..."
                value={searchTerm}
                onChange={(e) => handleSearch(e.target.value)}
                mb={4}
            />

            <Table variant="simple" colorScheme="gray">
                <Thead bg="gray.100">
                    <Tr>
                        <Th w="5%">
                            <Flex align="center">
                                <Checkbox onChange={(e) => e.target.checked ? handleSelectAll() : handleDeselectAll()} />
                                <Text ml={2}>Select all</Text>
                            </Flex>
                        </Th>
                        <Th>Sender</Th>
                        <Th>Date</Th>
                        <Th w="10%">
                            <Flex justify="flex-end" align="center">
                                <Menu>
                                    <Tooltip label="Sort options">
                                        <MenuButton as={Button} colorScheme="blue" size="sm" rightIcon={<Icon as={FontAwesomeIcon} icon={faSort} />}>
                                            Sort
                                        </MenuButton>
                                    </Tooltip>
                                    <MenuList>
                                        <MenuItem onClick={() => handleSort("received", true)}>Date: Oldest to Newest</MenuItem>
                                        <MenuItem onClick={() => handleSort("received", false)}>Date: Newest to Oldest</MenuItem>
                                        <MenuItem onClick={() => handleSort("numberOfEmails", true)}>Emails: Low to High</MenuItem>
                                        <MenuItem onClick={() => handleSort("numberOfEmails", false)}>Emails: High to Low</MenuItem>
                                    </MenuList>
                                </Menu>
                            </Flex>
                        </Th>
                    </Tr>
                </Thead>
                <Tbody>
                    {filteredMessages.map((message) => (
                        <Tr key={message.id} borderBottom="1px solid" borderColor="gray.200">
                            <Td w="5%">
                                <Checkbox
                                    isChecked={selectedMessages.includes(message.id)}
                                    onChange={() => handleSelectMessage(message.id)}
                                />
                            </Td>
                            <Td>
                                <Flex align="center">
                                    <ImageCircular src={message.logo} />
                                    <Text fontWeight="bold" color="black" ml={2}>
                                        {message.from} ({message.numberOfEmails})
                                    </Text>
                                </Flex>
                                <Text fontSize="sm" color="gray.500">
                                    {message.email}
                                </Text>
                            </Td>
                            <Td>{message.received}</Td>
                            <Td>
                                <Flex align="center" gap={2}>
                                    <Button
                                        colorScheme="red"
                                        size="sm"
                                        onClick={() => handleUnsubscribe(message.url)}
                                        leftIcon={<Icon as={FontAwesomeIcon} icon={faLink} color="white" />}
                                    >
                                        <Text color="white" fontSize="sm">Unsubscribe</Text>
                                    </Button>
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
