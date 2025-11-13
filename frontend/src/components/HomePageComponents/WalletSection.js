import React from 'react';
import { useTranslation } from 'react-i18next';
import '../../assets/HomePageComponents/BalanceAndTransaction.scss';

const WalletsSection = ({ wallets }) => {
    const { t } = useTranslation();

    return (
        <div className="wallets-list">
            {wallets.length > 0 ? (
                wallets.map((wallet) => (
                    <div key={wallet.id} className="wallet-info-section">
                        <h4 className="wallet-name">{wallet.name}</h4>
                        <div className="wallet-balance">
                            {t('walletBalance')}: {wallet.balance} BYN
                        </div>
                    </div>
                ))
            ) : (
                <p>{t('noWallets')}</p>
            )}
        </div>
    );
};

export default WalletsSection;
