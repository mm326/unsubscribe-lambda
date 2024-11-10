import React from 'react'
import ReactDOM from 'react-dom/client'
import App from './App'
import {ChakraProvider} from "@chakra-ui/react";
import {GoogleOAuthProvider} from "@react-oauth/google";
import theme from "./theme/theme.js";

ReactDOM.createRoot(document.getElementById('root')).render(
    <GoogleOAuthProvider clientId="760838159714-o74c91vqffmn1aar2ss43a1fmdc7cnrk.apps.googleusercontent.com">
      <ChakraProvider theme={theme}>
          <App />
      </ChakraProvider>
    </GoogleOAuthProvider>

)
