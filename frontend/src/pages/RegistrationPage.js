import React, { useState } from 'react';
import { Form, Container, Card, Spinner } from 'react-bootstrap';
import { useNavigate } from 'react-router-dom';
import { useTranslation } from 'react-i18next';
import { registerUser } from '../services/api.js';
import sendLogToServer from '../services/logService';
import '../assets/PagesAssets/RegistrationPage.scss';
import '../assets/HomePageComponents/Header.scss';
import logo from "../resources/logo.png";

const RegistrationPage = ({ setIsAuthenticated, setUserData }) => {
    const { t, i18n } = useTranslation();
    const [username, setUsername] = useState('');
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');
    const [confirmPassword, setConfirmPassword] = useState('');
    const [isLoading, setIsLoading] = useState(false);
    const navigate = useNavigate();

    const handleSubmit = async (e) => {
        e.preventDefault();

        if (password !== confirmPassword) {
            const logText = 'Registration failed: passwords do not match';
            alert(t('passwordsDoNotMatch'));
            await sendLogToServer(logText);
            return;
        }

        setIsLoading(true);

        const registrationData = { username, email, password };

        try {
            const data = await registerUser(registrationData);
            setIsAuthenticated(true);
            setUserData(data);
            localStorage.setItem('jwt', data.jwt);
            localStorage.setItem('userEmail', email);
            localStorage.setItem('userData', JSON.stringify(data));
            await sendLogToServer(`User registered successfully: ${email}`);
            navigate('/verify-email');
        } catch (error) {
            const logText = `Registration failed for ${email}: ${error.message}`;
            alert(error.message);
            await sendLogToServer(logText);
        } finally {
            setIsLoading(false);
        }
    };

    return (
        <div className="page-content">
            <div className="registration-container">
                <div className="circle-animation-wrapper">
                    <div className="rectangle rectangle-1"></div>
                    <div className="rectangle rectangle-2"></div>
                    <div className="rectangle rectangle-3"></div>
                    <div className="rectangle rectangle-4"></div>
                    <div className="rectangle rectangle-5"></div>
                </div>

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
                    <div className="registration-card">
                        <Card.Body>
                            <h3 className="registration-title">{t('register')}</h3>
                            <Form onSubmit={handleSubmit}>
                                <Form.Group controlId="formUsername">
                                    <Form.Control
                                        type="text"
                                        placeholder={t('enterUsername')}
                                        value={username}
                                        onChange={(e) => setUsername(e.target.value)}
                                        required
                                        className="registration-input"
                                    />
                                </Form.Group>

                                <Form.Group controlId="formEmail" className="mt-3">
                                    <Form.Control
                                        type="email"
                                        placeholder={t('enterEmail')}
                                        value={email}
                                        onChange={(e) => setEmail(e.target.value)}
                                        required
                                        className="registration-input"
                                    />
                                </Form.Group>

                                <Form.Group controlId="formPassword" className="mt-3">
                                    <Form.Control
                                        type="password"
                                        placeholder={t('enterPassword')}
                                        value={password}
                                        onChange={(e) => setPassword(e.target.value)}
                                        required
                                        className="registration-input"
                                    />
                                </Form.Group>

                                <Form.Group controlId="formConfirmPassword" className="mt-3">
                                    <Form.Control
                                        type="password"
                                        placeholder={t('confirmPassword')}
                                        value={confirmPassword}
                                        onChange={(e) => setConfirmPassword(e.target.value)}
                                        required
                                        className="registration-input"
                                    />
                                </Form.Group>

                                <button className="registration-btn mt-4 w-100" disabled={isLoading}>
                                    {isLoading ? <Spinner animation="border" size="sm"/> : t('register')}
                                </button>
                            </Form>
                            <button
                                className="registration-btn mt-4 w-100"
                                onClick={() => navigate('/login')}
                            >
                                {t('alreadyRegistered')}
                            </button>
                        </Card.Body>
                    </div>
                </Container>
            </div>
        </div>
    );
};

export default RegistrationPage;
