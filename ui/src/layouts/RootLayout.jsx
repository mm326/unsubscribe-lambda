// src/layouts/RootLayout.jsx
import React, { useState } from 'react';
import { Outlet } from 'react-router-dom';
import {useGoogleLogin} from '@react-oauth/google';
import Cookies from 'js-cookie';

const RootLayout = () => {

    const login = useGoogleLogin({
        onSuccess: codeResponse => {
            console.log(codeResponse);
            Cookies.set("access_token", codeResponse.access_token)
        }
    });

    return (
        <div>
            <button onClick={() => login()}>
                Log In Using Google
            </button>

            <Outlet />
        </div>
    );
};

export default RootLayout;
