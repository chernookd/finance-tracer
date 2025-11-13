import React, { useState } from 'react';
import { Form, Container, Card, Spinner } from 'react-bootstrap';
import { useNavigate } from 'react-router-dom';
import { useTranslation } from 'react-i18next';
import { loginUser } from '../services/api.js';
import sendLogToServer from '../services/logService';
import '../assets/PagesAssets/LoginPage.scss';
import logo from "../resources/logo.png";

const LoginPage = ({ setIsAuthenticated }) => {
    const { t, i18n } = useTranslation();
    const [username, setUsername] = useState('');
    const [password, setPassword] = useState('');
    const [isLoading, setIsLoading] = useState(false);
    const navigate = useNavigate();

    const handleLogin = async (e) => {
        e.preventDefault();
        setIsLoading(true);

        const loginData = { username, password };

        try {
            const data = await loginUser(loginData);
            setIsAuthenticated(true);
            localStorage.setItem('jwt', data.jwt);
            await sendLogToServer(`User logged in successfully: ${username}`); // Логирование
            navigate('/home');
        } catch (error) {
            const logText = `Login failed for ${username}: ${error.message}`;
            alert(error.message);
            await sendLogToServer(logText);
        } finally {
            setIsLoading(false);
        }
    };

    return (
        <div className="page-content">
            <div className="login-container">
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

                <div className="rectangle-animation-wrapper">
                    <div className="rectangle rectangle-1"></div>
                    <div className="rectangle rectangle-2"></div>
                    <div className="rectangle rectangle-3"></div>
                    <div className="rectangle rectangle-4"></div>
                    <div className="rectangle rectangle-5"></div>
                </div>

                <Container className="d-flex justify-content-center align-items-center my-5">
                    <div className="login-card">
                        <Card.Body>
                            <h3 className="login-title">{t('login')}</h3>
                            <Form onSubmit={handleLogin}>
                                <Form.Group controlId="formUsername" className="mt-3">
                                    <Form.Control
                                        type="text"
                                        placeholder={t('enterUsername')}
                                        value={username}
                                        onChange={(e) => setUsername(e.target.value)}
                                        required
                                        className="login-input"
                                    />
                                </Form.Group>

                                <Form.Group controlId="formPassword" className="mt-3">
                                    <Form.Control
                                        type="password"
                                        placeholder={t('enterPassword')}
                                        value={password}
                                        onChange={(e) => setPassword(e.target.value)}
                                        required
                                        className="login-input"
                                    />
                                </Form.Group>

                                <button className="login-btn mt-4 w-100" disabled={isLoading}>
                                    {isLoading ? <Spinner animation="border" size="sm"/> : t('login')}
                                </button>
                                <button
                                    className="login-btn mt-4 w-100"
                                    onClick={() => navigate('/registration')}
                                >
                                    {t('register')}
                                </button>
                            </Form>
                        </Card.Body>
                    </div>
                </Container>
            </div>
        </div>
    );
};

export default LoginPage;
