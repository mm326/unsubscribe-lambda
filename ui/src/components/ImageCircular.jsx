import { Image } from "@chakra-ui/react"

export const ImageCircular = ({ src }) => (
    <Image
        src={src}
        boxSize="20px"
        borderRadius="full"
        fit="cover"
        alt="Naruto Uzumaki"
    />
)
