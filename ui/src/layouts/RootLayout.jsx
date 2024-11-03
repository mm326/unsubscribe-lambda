// src/layouts/RootLayout.jsx
import React, { useState } from 'react';
import { Outlet } from 'react-router-dom';
import {GoogleLogin, useGoogleLogin} from '@react-oauth/google';

const RootLayout = () => {
    const [accessToken, setAccessToken] = useState(null);

    const login = useGoogleLogin({
        onSuccess: codeResponse => {
            console.log(codeResponse);
            setAccessToken(codeResponse.access_token)
        }
    });

    return (
        <div>
            <button onClick={() => login()}>
                Log In Using Google
            </button>

            <Outlet context={{accessToken}}/>
        </div>
    );
};

export default RootLayout;
