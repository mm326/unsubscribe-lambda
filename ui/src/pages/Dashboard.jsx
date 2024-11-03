import { Box, Heading, Text } from "@chakra-ui/react";
import MailTableComponent from '../components/MailTableComponent.jsx';
import {useOutletContext} from "react-router-dom";

export default function Dashboard() {
    const { accessToken } = useOutletContext();

    return (
        <>
            <Box
                bg="blue.800"
                p={8}
                textAlign="center"
                borderRadius="md"
                boxShadow="md"
                color={"white"}
                mb={8} // Margin below the box for spacing
            >
                <Heading size="4xl" mb={4}>
                    Clean Your Mailbox
                </Heading>
                <Text fontSize="lg" color="gray.100" mb={4}>
                    In today’s fast-paced digital world, an overflowing inbox can feel overwhelming, cluttering your mind and hindering your focus.
                    Decluttering your inbox creates a more organized space and allows you to prioritize what truly matters.
                </Text>
                <Text fontSize="lg" color="gray.100" mb={4}>
                    With Mail Sweeper, you can effortlessly clean your inbox while ensuring your privacy and security are safeguarded.
                    Experience the clarity that comes from a well-managed inbox and declutter your mind today!
                </Text>
            </Box>
            <MailTableComponent accessToken={accessToken}/>
        </>
    );
}
