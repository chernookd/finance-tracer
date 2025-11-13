import React from 'react';
import '../../assets/HomePageComponents/ScheduledPayment.scss';
import { useTranslation } from 'react-i18next';

const ScheduledPayment = () => {
    const { t } = useTranslation();
    return (
        <div className="scheduled-payment">
            <ul className="menu-list">
                <li className="menu-title">{t("scheduledTransactions")}</li>
            </ul>
        </div>
    );
};

export default ScheduledPayment;
