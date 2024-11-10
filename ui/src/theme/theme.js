// theme.js
import { extendTheme } from "@chakra-ui/react";
import '@fontsource/jersey-15';

const theme = extendTheme({
    fonts: {
        heading: `'Jersey 15', system-ui;`

    },
});

export default theme;