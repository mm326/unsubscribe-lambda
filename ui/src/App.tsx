// src/App.tsx
import React from 'react';
import { BrowserRouter as Router, Route, Routes, Link } from 'react-router-dom';
import MessageList from './components/MessageList';
import MessageDetailView from './components/MessageDetailView'; // Import the new component name

const App: React.FC = () => {
    return (
        <Router>
            <div className="container mx-auto p-4">
                <header className="text-center my-4">
                    <h1 className="text-3xl font-bold text-gray-800">Message App</h1>
                    <Link
                        to="/"
                        className="inline-block mt-2 py-2 px-4 bg-blue-500 text-white rounded hover:bg-blue-600"
                    >
                        Home
                    </Link>
                </header>
                <Routes>
                    <Route path="/" element={<MessageList />} />
                    <Route path="/message/:id" element={<MessageDetailView />} />
                </Routes>
            </div>
        </Router>
    );
};

export default App;