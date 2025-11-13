import React, { useState, useEffect } from 'react';
import { fetchWallets, fetchTransactions } from '../../services/api.js';
import { useTranslation } from 'react-i18next';
import '../../assets/HomePageComponents/TransactionsTable.scss';

const TransactionsTable = () => {
    const { t } = useTranslation();
    const [transactions, setTransactions] = useState([]);
    const [wallets, setWallets] = useState([]);
    const [selectedWalletId, setSelectedWalletId] = useState(null);
    const [filterType, setFilterType] = useState('Все');
    const [startDate, setStartDate] = useState('');
    const [endDate, setEndDate] = useState('');

    useEffect(() => {
        const loadWallets = async () => {
            const token = localStorage.getItem('jwt');
            if (!token) {
                alert(t('error.tokenNotFound'));
                return;
            }

            try {
                const walletsData = await fetchWallets(token);
                setWallets(walletsData);
                if (walletsData.length > 0) {
                    setSelectedWalletId(walletsData[0].id);
                }
            } catch (error) {
                console.error(t('error.walletsLoadFailed'), error);
            }
        };

        loadWallets();
    }, [t]);

    useEffect(() => {
        const loadTransactions = async () => {
            if (!selectedWalletId) return;

            const token = localStorage.getItem('jwt');
            if (!token) return;

            try {
                const transactionsData = await fetchTransactions(selectedWalletId, token);
                setTransactions(transactionsData);
            } catch (error) {
                console.error(t('error.walletDataLoadFailed'), error);
            }
        };

        loadTransactions();
    }, [selectedWalletId, t]);

    const filteredTransactions = transactions.filter((tx) => {
        const txDate = new Date(tx.createdAt);
        const inDateRange = (!startDate || txDate >= new Date(startDate)) && (!endDate || txDate <= new Date(endDate));
        const matchesType = filterType === 'Все' || (tx.isIncome ? 'Доход' : 'Расход') === filterType;
        return inDateRange && matchesType;
    });

    return (
        <div className="transactions-table-container">
            <h2 className="transactions-table-title">{t('transactionsTable')}</h2>

            <div className="filters">
                <label>
                    {t('selectWallet')}:
                    <select value={selectedWalletId || ''} onChange={(e) => setSelectedWalletId(e.target.value)} className="filter-select">
                        {wallets.map(wallet => (
                            <option key={wallet.id} value={wallet.id}>{wallet.name}</option>
                        ))}
                    </select>
                </label>
                <label>
                    {t('type')}:
                    <select value={filterType} onChange={(e) => setFilterType(e.target.value)} className="filter-select">
                        <option value="Все">{t('all')}</option>
                        <option value="Доход">{t('income')}</option>
                        <option value="Расход">{t('expense')}</option>
                    </select>
                </label>
                <label>
                    {t('date')}:
                    <input
                        type="date"
                        value={startDate}
                        onChange={(e) => setStartDate(e.target.value)}
                        className="filter-input"
                    />
                </label>
                <label>
                    {t('to')}:
                    <input
                        type="date"
                        value={endDate}
                        onChange={(e) => setEndDate(e.target.value)}
                        className="filter-input"
                    />
                </label>
            </div>

            <table className="transactions-table">
                <thead>
                <tr>
                    <th>#</th>
                    <th>{t('category')}</th>
                    <th>{t('type')}</th>
                    <th>{t('count')}</th>
                    <th>{t('date')}</th>
                </tr>
                </thead>
                <tbody>
                {filteredTransactions.length > 0 ? (
                    filteredTransactions.map((tx, index) => (
                        <tr key={tx.id}>
                            <td>{index + 1}</td>
                            <td>{tx.categoryName}</td>
                            <td>{tx.isIncome ? t('income') : t('expense')}</td>
                            <td>{tx.isIncome ? `+${tx.amount}` : `-${tx.amount}`}</td>
                            <td>{new Date(tx.createdAt).toLocaleDateString()}</td>
                        </tr>
                    ))
                ) : (
                    <tr>
                        <td colSpan="5" className="no-transactions">
                            {t('noTransactions')}
                        </td>
                    </tr>
                )}
                </tbody>
            </table>
        </div>
    );
};

export default TransactionsTable;
