import { Box, Heading, Text, UnorderedList, ListItem, Flex } from "@chakra-ui/react";
import MailTableComponent from '../components/MailTableComponent.jsx';

export default function Dashboard() {
    return (
        <>
            <Box
                bgGradient="linear(to-r, blue.800, blue.600)"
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
                <Heading fontSize="7xl" mb={6} color="orange.500" fontWeight="extrabold" letterSpacing="wider">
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
                        bg="blue.500"
                        borderRadius="lg"
                        p={6}
                        boxShadow="lg"
                        border="1px solid rgba(255, 255, 255, 0.1)" // subtle border to add separation
                    >
                        <UnorderedList fontSize="xl" color="gray.100" textAlign="left">
                            <ListItem>Declutter your inbox for a more organized digital space</ListItem>
                            <ListItem>Prioritize important messages easily</ListItem>
                            <ListItem>Reduce digital stress and increase productivity</ListItem>
                        </UnorderedList>
                    </Box>

                    {/* Second Box: Paragraph Text */}
                    <Box
                        maxWidth="300px"
                        flex="1"
                        bg="blue.500"
                        borderRadius="lg"
                        p={6}
                        boxShadow="lg"
                        border="1px solid rgba(255, 255, 255, 0.1)" // subtle border to add separation
                    >
                        <Text fontSize="xl" color="gray.100" fontStyle="italic">
                            In today’s fast-paced digital world, an overflowing inbox can feel overwhelming,
                            cluttering your mind and hindering your focus. Cleaning up your inbox helps create
                            mental clarity and allows you to concentrate on what truly matters.
                        </Text>
                    </Box>

                    {/* Third Box: Paragraph Text with Highlight */}
                    <Box
                        maxWidth="300px"
                        flex="1"
                        bg="blue.500"
                        borderRadius="lg"
                        p={6}
                        boxShadow="lg"
                        border="1px solid rgba(255, 255, 255, 0.1)" // subtle border to add separation
                    >
                        <Text fontSize="xl" color="gray.100">
                            With <Text as="span" fontWeight="bold" color="orange.300">Mail Sweeper</Text>, you can
                            effortlessly clean your inbox while safeguarding your privacy and security.
                            Discover the peace of mind that comes with a tidy, well-organized inbox!
                        </Text>
                    </Box>
                </Flex>
            </Box>

            <MailTableComponent/>
        </>
    );
}
