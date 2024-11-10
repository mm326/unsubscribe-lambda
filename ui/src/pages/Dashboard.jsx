import { Box, Heading, Text, UnorderedList, ListItem, Flex } from "@chakra-ui/react";
import MailTableComponent from '../components/MailTableComponent.jsx';

export default function Dashboard() {
    return (
        <>
            <Box
                bgGradient="linear(to-r, gray.800, gray.700)"
                p={10}
                textAlign="center"
                borderRadius="lg"
                boxShadow="xl"
                color="white"
                maxWidth="80%"
                mx="auto"
                mt={8}
                mb={10}
            >
                <Heading fontSize="6xl" mb={6} color="white.700" fontWeight="black" letterSpacing="wide">
                    Clean Your Mailbox
                </Heading>
                {/* Flex container for horizontal layout */}
                <Flex
                    direction={["column", "row"]}  // Stacks vertically on small screens and horizontally on larger screens
                    justify="space-between"
                    gap={6}
                    mb={6}
                    mx="auto"
                    maxWidth="80%"
                >
                    {/* First Box: Bullet Points */}
                    <Box
                        maxWidth="300px"
                        flex="1"
                        bg="green.900"
                        borderRadius="lg"
                        p={6}
                        boxShadow="lg"
                        border="1px solid rgba(255, 255, 255, 0.05)" // subtle border to add separation
                    >
                        1
                    </Box>

                    {/* Second Box: Paragraph Text */}
                    <Box
                        maxWidth="300px"
                        flex="1"
                        bg="green.900"
                        borderRadius="lg"
                        p={6}
                        boxShadow="lg"
                        border="1px solid rgba(255, 255, 255, 0.05)" // subtle border to add separation
                    >
                        <Text fontSize="xl" color="gray.100" fontStyle="italic">
                            2
                        </Text>
                    </Box>

                    {/* Third Box: Paragraph Text with Highlight */}
                    <Box
                        maxWidth="300px"
                        flex="1"
                        bg="green.900"
                        borderRadius="lg"
                        p={6}
                        boxShadow="lg"
                        border="1px solid rgba(255, 255, 255, 0.05)" // subtle border to add separation
                    >
                        <Text fontSize="xl" color="gray.100">
                           3
                        </Text>
                    </Box>
                </Flex>

            </Box>

            <MailTableComponent/>
        </>
    );
}
