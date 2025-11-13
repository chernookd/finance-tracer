import React from 'react';
import { useTranslation } from 'react-i18next';
import '../../assets/HomePageComponents/SideMenu.scss';

const SideMenu = () => {
    const { t } = useTranslation();

    return (
        <div className="side-menu">
            <ul className="menu-list">
                <li className="menu-item">
                    <a href="#current-balance">{t("currentBalance")}</a>
                </li>
                <li className="menu-item">
                    <a href="#transactions-table">{t("transactionsTable")}</a>
                </li>
                <li className="menu-item">
                    <a href="#charts">{t("charts")}</a>
                </li>
            </ul>
        </div>
    );
};

export default SideMenu;
