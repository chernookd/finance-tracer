import React from 'react';
import { useNavigate } from 'react-router-dom';
import { useTranslation } from 'react-i18next';
import '../assets/HomePageComponents/Header.scss';
import i18n from "../resources/i18n";

const Header = () => {
    const navigate = useNavigate();
    const { t } = useTranslation();

    return (
        <header className="header">
            <h1 className="header-title">
                <span className="financial-word">{t('finance')}</span>
                <span className="tracker-highlight">{t('tracker')}</span>
            </h1>
            <select
                    onChange={(e) => i18n.changeLanguage(e.target.value)}
                    className="language-select"
                >
                    <option value="ru">RU</option>
                    <option value="en">EN</option>
                </select>

            <button className="header-button" onClick={() => navigate('/profile')}>
                {t('profile')}
            </button>
        </header>
    );
};

export default Header;
