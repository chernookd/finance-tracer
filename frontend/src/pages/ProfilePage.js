import React, { useEffect, useState, useRef } from 'react';
import { Card, Form, OverlayTrigger, Tooltip } from 'react-bootstrap';
import { useNavigate } from 'react-router-dom';
import { jwtDecode } from 'jwt-decode';
import { uploadProfilePicture, getProfilePicture } from '../services/api.js';
import SockJS from 'sockjs-client';
import { Client } from '@stomp/stompjs';
import '../assets/PagesAssets/ProfilePage.scss';
import '../assets/HomePageComponents/Header.scss';
import '../assets/OtherComponents/Chat.scss';
import logo from "../resources/logo.png";
import { useTranslation } from 'react-i18next';
import i18n from "i18next";

const ProfilePage = () => {
    const { t } = useTranslation();
    const [userData, setUserData] = useState({});
    const [profilePicture, setProfilePicture] = useState(null);
    const [message, setMessage] = useState('');
    const [chatHistory, setChatHistory] = useState([]);
    const [chatVisible, setChatVisible] = useState(false);
    const navigate = useNavigate();
    const stompClientRef = useRef(null);

    useEffect(() => {
        const fetchUserData = async () => {
            const token = localStorage.getItem('jwt');
            if (token) {
                const decodedToken = jwtDecode(token);
                setUserData({
                    id: decodedToken.sub,
                    username: decodedToken.username,
                    email: decodedToken.email,
                });

                try {
                    const imageBlob = await getProfilePicture(token);
                    setProfilePicture(URL.createObjectURL(imageBlob));
                } catch (error) {
                    console.error('Error fetching profile picture:', error);
                }
            }
        };

        const setupWebSocket = () => {
            const socket = new SockJS('http://localhost:8081/chat');
            stompClientRef.current = new Client({
                webSocketFactory: () => socket,
                debug: (str) => console.log(str),
                onConnect: () => {
                    console.log("Connected to WebSocket");

                    stompClientRef.current.subscribe('/topic/public', (message) => {
                        const chatMessage = JSON.parse(message.body);
                        if (chatMessage.content.trim()) {
                            setChatHistory((prev) => [...prev, chatMessage]);
                        }
                    });

                    const token = localStorage.getItem('jwt');
                    if (token) {
                        const user = jwtDecode(token);
                        stompClientRef.current.publish({
                            destination: '/app/chat/newUser',
                            body: JSON.stringify({ sender: user.username, type: 'JOIN' }),
                        });
                    }
                },
                onStompError: (frame) => {
                    console.error("STOMP error: ", frame);
                },
            });
            stompClientRef.current.activate();
        };

        fetchUserData();
        setupWebSocket();

        return () => {
            if (stompClientRef.current) {
                stompClientRef.current.deactivate();
            }
        };
    }, []);

    const sendMessage = () => {
        if (!message.trim()) return;

        if (stompClientRef.current && stompClientRef.current.connected) {
            const token = localStorage.getItem('jwt');
            if (token) {
                const user = jwtDecode(token);
                const chatMessage = { sender: user.username, content: message, type: 'CHAT' };

                stompClientRef.current.publish({
                    destination: '/app/chat/sendMessage',
                    body: JSON.stringify(chatMessage),
                });

                setMessage('');
            }
        } else {
            console.error('STOMP client is not connected');
        }
    };

    const handleProfilePictureUpload = async (e) => {
        const file = e.target.files[0];
        if (!file) return;

        const token = localStorage.getItem('jwt');
        try {
            await uploadProfilePicture(file, token);
            setProfilePicture(URL.createObjectURL(file));
        } catch (error) {
            console.error('Error uploading profile picture:', error);
            setProfilePicture(null);
        }
    };

    const toggleChatVisibility = () => {
        setChatVisible(!chatVisible);
    };

    const handleLogout = () => {
        localStorage.removeItem('jwt');
        if (stompClientRef.current) {
            stompClientRef.current.deactivate();
        }
        navigate('/registration');
    };

    return (
        <div className="page-content">
            <div className="profile-page-container">
                <header className="header">
                    <h1 className="header-title">
                        <span className="financial-word">{t('finance')}</span>
                        <span className="tracker-highlight">{t('tracker')}</span>
                    </h1>
                    <div className="header-logo">
                        <img src={logo} alt="Логотип" />
                    </div>
                    <select
                        onChange={(e) => i18n.changeLanguage(e.target.value)}
                        className="language-select"
                    >
                        <option value="ru">RU</option>
                        <option value="en">EN</option>
                    </select>
                </header>

                <div className="profile-card p-4">
                    <Card.Body>
                        <h3 className="text-center mb-4 green-text">{t('profile')}</h3>
                        <div className="text-center mb-4">
                            <OverlayTrigger
                                placement="top"
                                overlay={<Tooltip id="tooltip-top">{t('tooltip.changeProfilePicture')}</Tooltip>}
                            >
                                <div
                                    className="profile-picture-container"
                                    onClick={() => document.getElementById('profilePictureInput').click()}
                                >
                                    {profilePicture ? (
                                        <img src={profilePicture} alt="Profile" className="profile-picture" />
                                    ) : (
                                        <div className="profile-placeholder"></div>
                                    )}
                                    <input
                                        type="file"
                                        id="profilePictureInput"
                                        onChange={handleProfilePictureUpload}
                                        style={{ display: 'none' }}
                                    />
                                </div>
                            </OverlayTrigger>
                        </div>
                        <Form.Group controlId="formUsername">
                            <Form.Label className="form-label">{t('Username')}</Form.Label>
                            <Form.Control
                                type="text"
                                value={userData.username || ''}
                                readOnly
                                className="form-control"
                            />
                        </Form.Group>
                        <Form.Group controlId="formEmail" className="mt-3">
                            <Form.Label className="form-label">{t('Email')}</Form.Label>
                            <Form.Control
                                type="email"
                                value={userData.email || ''}
                                readOnly
                                className="form-control"
                            />
                        </Form.Group>
                        <button
                            className="analytics-button mt-4 w-100"
                            onClick={() => navigate('/home')}
                        >
                            {t('goToAnalytics')}
                        </button>
                        <button
                            className="analytics-button mt-4 w-100"
                            onClick={toggleChatVisibility}
                        >
                            {t('supportChat')}
                        </button>
                        <button
                            className="exit-button mt-4 w-100"
                            onClick={handleLogout}
                        >
                            {t('Exit')}
                        </button>
                    </Card.Body>
                </div>
            </div>

            {chatVisible && (
                <div className={`chat-widget ${chatVisible ? 'visible' : ''}`}>
                    <div className="chat-header" onClick={toggleChatVisibility}>
                        {t('supportChat')}
                        <span className="toggle-icon">{chatVisible ? '−' : '+'}</span>
                    </div>
                    <div className="chat-body">
                        <div className="chat-history">
                            {chatHistory.map((msg, index) => (
                                <div key={index} className="message-container">
                                    <div
                                        className={`message ${msg.sender === userData.username ? 'user' : 'other'}`}
                                    >
                                        {msg.content}
                                    </div>
                                </div>
                            ))}
                        </div>

                        <div className="chat-input-container">
                            <input
                                type="text"
                                className="chat-input"
                                placeholder={t('typeYourMessage')}
                                value={message}
                                onChange={(e) => setMessage(e.target.value)}
                                onKeyDown={(e) => {
                                    if (e.key === 'Enter') sendMessage();
                                }}
                            />
                            <button className="send-button" onClick={sendMessage}>
                                {t('Send')}
                            </button>
                        </div>
                    </div>
                </div>
            )}
        </div>
    );
};

export default ProfilePage;
