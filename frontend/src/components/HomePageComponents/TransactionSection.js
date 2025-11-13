import React from 'react';
import { useTranslation } from 'react-i18next';
import '../../assets/HomePageComponents/BalanceAndTransaction.scss';

const TransactionSection = ({
                                onShowTransactionModal,
                                onShowWalletModal,
                                onShowScheduledModal
                            }) => {
    const { t } = useTranslation();

    return (
        <div className="transaction-section">
            <button className="add-transaction-button" onClick={onShowTransactionModal}>
                {t('addTransaction')}
            </button>
            <button className="add-transaction-button" onClick={onShowWalletModal}>
                {t('addWallet')}
            </button>
            <button className="add-transaction-button" onClick={onShowScheduledModal}>
                {t('addScheduledPayment')}
            </button>
        </div>
    );
};

export default TransactionSection;
