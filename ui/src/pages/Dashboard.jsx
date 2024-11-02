import MailTableComponent from "../components/MailTableComponent.jsx";
import {Heading} from "@chakra-ui/react";


export default function Dashboard() {
  return (
      <>
        <Heading>Clean yor mailbox</Heading>
        <MailTableComponent/>
      </>
  )
}
