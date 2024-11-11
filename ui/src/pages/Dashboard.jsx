import { Box, Heading, Text, UnorderedList, ListItem, Flex } from "@chakra-ui/react";
import MailTableComponent from '../components/MailTableComponent.jsx';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome'
import {faBroom, faClock, faGlasses} from "@fortawesome/free-solid-svg-icons";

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
                        bg="gray.800"
                        borderRadius="lg"
                        p={6}
                        boxShadow="lg"
                        border="1px solid rgba(255, 255, 255, 0.05)" // subtle border to add separation
                    >
                        <FontAwesomeIcon icon={faClock} />

                        <Text>Save time when going through your mailbox, clear the clutter from all those subscriptions you never read anymore!</Text>
                    </Box>

                    {/* Second Box: Paragraph Text */}
                    <Box
                        maxWidth="300px"
                        flex="1"
                        bg="gray.800"
                        borderRadius="lg"
                        p={6}
                        boxShadow="lg"
                        border="1px solid rgba(255, 255, 255, 0.05)" // subtle border to add separation
                    >
                            <FontAwesomeIcon icon={faBroom} />
                            <Text>Sed ut perspiciatis unde omnis iste natus error sit voluptatem accusantium doloremque laudantium, totam rem aperiam. </Text>
                    </Box>

                    {/* Third Box: Paragraph Text with Highlight */}
                    <Box
                        maxWidth="300px"
                        flex="1"
                        bg="gray.800"
                        borderRadius="lg"
                        p={6}
                        boxShadow="lg"
                        border="1px solid rgba(255, 255, 255, 0.05)" // subtle border to add separation
                    >
                        <FontAwesomeIcon icon={faGlasses} />
                        <Text>Sed ut perspiciatis unde omnis iste natus error sit voluptatem ab illo inventore veritatis et quasi architecto beatae vitae dicta sunt explicabo. </Text>

                    </Box>
                </Flex>

            </Box>

            <MailTableComponent/>
        </>
    );
}
