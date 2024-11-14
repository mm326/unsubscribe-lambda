import { Box, Table, Thead, Tbody, Tr, Th, Td, Button, Checkbox, Flex, Text, Icon, Input, Tooltip, Menu, MenuButton, MenuList, MenuItem } from "@chakra-ui/react";
import { useEffect, useState, useRef } from "react";
import { fetchMessages, unsubscribeMessage } from '../services/api.js';
import { ImageCircular } from "./ImageCircular.jsx";
import { FontAwesomeIcon } from "@fortawesome/react-fontawesome";
import { faLink, faSort } from "@fortawesome/free-solid-svg-icons";
import Fuse from "fuse.js";

export default function MailTableComponent() {
    const [messages, setMessages] = useState([]);
    const [filteredMessages, setFilteredMessages] = useState([]);
    const [selectedMessages, setSelectedMessages] = useState([]);
    const [currentPage, setCurrentPage] = useState(1);
    const [nextPageToken, setNextPageToken] = useState(null);
    const [pageTokens, setPageTokens] = useState([null]);
    const [isLastPage, setIsLastPage] = useState(false);
    const [searchTerm, setSearchTerm] = useState("");
    const [sortBy, setSortBy] = useState({ field: null, ascending: true });
    const cache = useRef({});
    const isInitialSession = useRef(true);

    // Clear cache on full refresh (initial mount)
    useEffect(() => {
        cache.current = {};
        loadMessages();
    }, []);

    const loadMessages = async (pageToken = null, page = 1) => {
        // If cached data exists for the page and it’s not the first session load, use cached data
        if (cache.current[page] && !isInitialSession.current) {
            const { messages: cachedMessages, nextPageToken: cachedToken } = cache.current[page];
            setMessages(cachedMessages);
            setFilteredMessages(cachedMessages);
            setNextPageToken(cachedToken);
            setIsLastPage(!cachedToken);
            return;
        }

        // If no cache for the page or it’s the initial session load, make a network call
        const { messages: newMessages, nextPageToken: newNextPageToken } = await fetchMessages(pageToken);
        cache.current[page] = { messages: newMessages, nextPageToken: newNextPageToken };
        setMessages(newMessages);
        setFilteredMessages(newMessages);
        setNextPageToken(newNextPageToken);
        setIsLastPage(!newNextPageToken);
        isInitialSession.current = false; // Disable first-load cache usage
    };

    const handlePageChange = async (isNext) => {
        const newPage = isNext ? currentPage + 1 : currentPage - 1;
        const newPageToken = pageTokens[newPage - 1] || nextPageToken;

        setCurrentPage(newPage);
        setPageTokens((tokens) => {
            const updatedTokens = [...tokens];
            updatedTokens[newPage - 1] = newNextPageToken;
            return updatedTokens;
        });

        // Load messages from cache or network based on the above loadMessages logic
        await loadMessages(newPageToken, newPage);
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

    const handleSelectMessage = (id) => {
        setSelectedMessages((prevSelected) =>
            prevSelected.includes(id)
                ? prevSelected.filter((messageId) => messageId !== id)
                : [...prevSelected, id]
        );
    };

    const handleUnsubscribeSelected = async () => {
        for (const messageId of selectedMessages) {
            await unsubscribeMessage(messageId);
        }
        setSelectedMessages([]);
        loadMessages();
    };

    const handleSelectAll = () => {
        setSelectedMessages(filteredMessages.map((message) => message.id));
    };

    const handleDeselectAll = () => {
        setSelectedMessages([]);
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
                                        <MenuItem onClick={() => handleSort("received")}>Date: Oldest to Newest</MenuItem>
                                        <MenuItem onClick={() => handleSort("received")}>Date: Newest to Oldest</MenuItem>
                                        <MenuItem onClick={() => handleSort("numberOfEmails")}>Subscriptions: Low to High</MenuItem>
                                        <MenuItem onClick={() => handleSort("numberOfEmails")}>Subscriptions: High to Low</MenuItem>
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
                                        Unsubscribe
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
                <Button colorScheme="red" onClick={handleUnsubscribeSelected}>Unsubscribe Selected</Button>
            </Flex>
        </Box>
    );
}
