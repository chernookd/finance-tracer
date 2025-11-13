import React, { useState, useEffect } from 'react';
import { Container, Card, Form, Button, Spinner } from 'react-bootstrap';
import { useNavigate } from 'react-router-dom';
import { sendVerificationCode, verifyCode, removeUser } from '../services/api';
import { useTranslation } from 'react-i18next';
import '../assets/PagesAssets/EmailVerificationPage.scss';
import '../assets/HomePageComponents/Header.scss';
import logo from "../resources/logo.png";
import i18n from "i18next";
import {jwtDecode} from 'jwt-decode';

const EmailVerificationPage = () => {
    const { t } = useTranslation();
    const navigate = useNavigate();

    const [isLoading, setIsLoading] = useState(false);
    const [email, setEmail] = useState(localStorage.getItem('userEmail') || '');
    const [code, setCode] = useState('');
    const [message, setMessage] = useState('');
    const [timerExpired, setTimerExpired] = useState(false);
    const [timeRemaining, setTimeRemaining] = useState(300);

    const token = localStorage.getItem('jwt');
    const [userData, setUserData] = useState({});

    useEffect(() => {
        const fetchUserData = async () => {
            if (token) {
                const decodedToken = jwtDecode(token);
                setUserData({
                    id: decodedToken.sub,
                    username: decodedToken.username,
                    email: decodedToken.email,
                });

                try {
                } catch (error) {
                }
            }
        };

        fetchUserData();
    }, [token]);

    useEffect(() => {
        const timer = setInterval(() => {
            setTimeRemaining((prevTime) => {
                if (prevTime <= 1) {
                    clearInterval(timer);
                    setTimerExpired(true);
                    removeUserIfExpired();
                    return 0;
                }
                return prevTime - 1;
            });
        }, 1000);

        return () => clearInterval(timer);
    }, []);

    const removeUserIfExpired = async () => {
        try {
            if (userData.id) {
                await removeUser(userData.id);
                setMessage(t('userRemoved'));
                localStorage.removeItem('jwt');
                navigate('/registration');
            }
        } catch (error) {
            setMessage(t('errorRemovingUser'));
        }
    };

    const handleSendCode = async () => {
        setIsLoading(true);
        try {
            await sendVerificationCode();
            setMessage(t('verificationCodeSent'));
            setTimeRemaining(300);
            setTimerExpired(false);
        } catch (error) {
            setMessage(t('errorSendingCode'));
        } finally {
            setIsLoading(false);
        }
    };

    const handleVerifyCode = async (e) => {
        e.preventDefault();
        setIsLoading(true);
        try {
            const isValid = await verifyCode(code);
            if (isValid) {
                setMessage(t('codeVerified'));
                navigate('/home');
            } else {
                setMessage(t('invalidCode'));
            }
        } catch (error) {
            setMessage(t('errorVerifyingCode'));
        } finally {
            setIsLoading(false);
        }
    };

    const handleReRegister = async () => {
        try {
            if (userData.id) {
                await removeUser(userData.id);
                setMessage(t('userRemoved'));
                localStorage.removeItem('jwt');
                navigate('/registration');
            }
        } catch (error) {
            setMessage(t('errorRemovingUser'));
        }
    };

    return (
        <div className="email-verification-container">
            <header className="header">
                <h1 className="header-title">
                    <span className="financial-word">{t('finance')}</span>
                    <span className="tracker-highlight">{t('tracker')}</span>
                </h1>
                <div className="header-logo">
                    <img src={logo} alt="Логотип"/>
                </div>
                <select
                    onChange={(e) => i18n.changeLanguage(e.target.value)}
                    className="language-select"
                >
                    <option value="ru">RU</option>
                    <option value="en">EN</option>
                </select>
            </header>
            <Container className="d-flex justify-content-center align-items-center my-5">
                <Card className="verification-card">
                    <Card.Body>
                        <h3 className="verification-title">{t('emailVerification')}</h3>
                        <p>{t('verificationCodeSentTo')} <strong>{email}</strong></p>

                        <Form onSubmit={handleVerifyCode} className="mt-4">
                            <Form.Group controlId="formCode">
                                <Form.Control
                                    type="text"
                                    placeholder={t('enterVerificationCode')}
                                    value={code}
                                    onChange={(e) => setCode(e.target.value)}
                                    required
                                    className="verification-input"
                                />
                            </Form.Group>

                            <Button
                                onClick={handleSendCode}
                                disabled={isLoading || timerExpired}
                                className="verification-btn"
                            >
                                {isLoading ? <Spinner animation="border" size="sm"/> : t('resendCode')}
                            </Button>

                            <Button type="submit" className="verification-btn" disabled={isLoading || timerExpired}>
                                {isLoading ? <Spinner animation="border" size="sm"/> : t('verifyCode')}
                            </Button>

                            <Button
                                onClick={handleReRegister}
                                className="exit-button mt-3"
                            >
                                {t('reRegister')}
                            </Button>
                        </Form>
                    </Card.Body>
                </Card>
            </Container>
        </div>
    );
};

export default EmailVerificationPage;
