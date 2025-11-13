import React, { useState, useEffect } from 'react';
import { fetchWallets, fetchCategories, addTransaction, updateWallet, createWallet, addScheduledPayment } from '../../services/api.js';
import '../../assets/HomePageComponents/BalanceAndTransaction.scss';
import { useTranslation } from 'react-i18next';
import {jwtDecode} from 'jwt-decode';
import WalletModal from '../Modals/WalletModal';
import TransactionModal from '../Modals/TransactionModal';
import ScheduledPaymentModal from '../Modals/ScheduledPaymentModal';
import TransactionSection from "./TransactionSection";
import WalletsSection from "./WalletSection";

const BalanceAndTransaction = ({ onAddTransaction = () => {}, refreshTransactionTable, refreshExpenseChart }) => {
    const { t } = useTranslation();
    const [categories, setCategories] = useState([]);
    const [showTransactionModal, setShowTransactionModal] = useState(false);
    const [showScheduledModal, setShowScheduledModal] = useState(false);
    const [showWalletModal, setShowWalletModal] = useState(false);
    const [walletName, setWalletName] = useState('');
    const [walletBalance, setWalletBalance] = useState('');
    const [wallets, setWallets] = useState([]);
    const [userData, setUserData] = useState({});

    const [transactionDetails, setTransactionDetails] = useState({
        categoryName: '',
        type: 'Доход',
        amount: '',
        date: new Date().toISOString().slice(0, 10),
        walletId: '',
        description: '',
    });
    const [scheduledPaymentDetails, setScheduledPaymentDetails] = useState({
        walletId: '',
        categoryName: '',
        type: 'Доход',
        amount: '',
        dayOfFirstPayment: 1,
        period: 30,
        isPayed: false,
        createdAt: new Date().toISOString().slice(0, 10),
    });

    useEffect(() => {
        const loadWallets = async () => {
            const token = localStorage.getItem('jwt');
            if (!token) return;
            try {
                const walletsData = await fetchWallets(token);
                setWallets(walletsData);
            } catch (error) {
                console.error('Ошибка при получении кошельков:', error);
            }
        };

        loadWallets();
    }, []);

    const loadCategories = async (type) => {
        const token = localStorage.getItem('jwt');
        if (!token) return;
        const categoryType = type === 'Доход' ? 'INCOME' : 'EXPENSE';
        try {
            const categoriesData = await fetchCategories(categoryType, token);
            setCategories(categoriesData);
        } catch (error) {
            console.error('Ошибка при получении категорий:', error);
        }
    };

    useEffect(() => {
        loadCategories(transactionDetails.type);
    }, [transactionDetails.type]);

    useEffect(() => {
        loadCategories(scheduledPaymentDetails.type);
    }, [scheduledPaymentDetails.type]);

    const handleAddTransaction = async () => {
        const token = localStorage.getItem('jwt');
        if (!token) {
            console.error("Токен не найден. Войдите в систему заново.");
            return;
        }

        const selectedWalletId = Number(transactionDetails.walletId);
        const selectedWallet = wallets.find(wallet => wallet.id === selectedWalletId);
        if (!selectedWallet) {
            console.error("Выбранный кошелек не найден.");
            return;
        }

        const isIncome = transactionDetails.type === 'Доход';
        const transactionData = {
            amount: parseFloat(transactionDetails.amount),
            isIncome,
            walletName: selectedWallet.name,
            categoryName: transactionDetails.categoryName,
            description: transactionDetails.description,
            createdAt: new Date(transactionDetails.date).toISOString(),
        };

        try {
            await addTransaction(transactionDetails.walletId, transactionData, token);
            const newBalance = isIncome
                ? selectedWallet.balance + transactionData.amount
                : selectedWallet.balance - transactionData.amount;

            const updatedWallet = {
                ...selectedWallet,
                balance: newBalance,
                countOfOperation: selectedWallet.countOfOperation + 1,
            };

            await updateWallet(selectedWallet.id, updatedWallet, token);
            setWallets(wallets.map(wallet =>
                wallet.id === selectedWallet.id ? updatedWallet : wallet
            ));

            onAddTransaction(transactionData);
            refreshTransactionTable();
            refreshExpenseChart();

            setShowTransactionModal(false);
            setTransactionDetails({
                categoryName: '',
                type: 'Доход',
                amount: '',
                date: new Date().toISOString().slice(0, 10),
                walletId: '',
                description: '',
            });
        } catch (error) {
            console.error('Ошибка при добавлении транзакции:', error.message || error);
        }
    };

    useEffect(() => {
        const fetchUserData = () => {
            const token = localStorage.getItem('jwt');
            if (token) {
                const decodedToken = jwtDecode(token);
                setUserData({
                    id: decodedToken.sub,
                    username: decodedToken.username,
                    email: decodedToken.email,
                });
            }
        };

        fetchUserData();
    }, []);

    const handleAddWallet = async () => {
        const token = localStorage.getItem('jwt');

        const userId = userData.id;
        const walletData = {
            name: walletName,
            balance: parseFloat(walletBalance),
            expenses: 0,
            countOfOperation: 0
        };

        try {
            const newWallet = await createWallet(walletData, token, userId);
            setWallets((prevWallets) => [...prevWallets, newWallet]);
            setShowWalletModal(false);
            setWalletName('');
            setWalletBalance('');
        } catch (error) {
            alert(error.message);
        }
    };

    const handleAddScheduledPayment = async () => {
        const token = localStorage.getItem('jwt');
        if (!token) {
            console.error("Токен не найден. Войдите в систему заново.");
            return;
        }

        const createdAtValue = new Date(scheduledPaymentDetails.createdAt + "T00:00:00Z");

        const scheduledData = {
            ...scheduledPaymentDetails,
            createdAt: createdAtValue.toISOString(),
            dayOfFirstPayment: parseInt(scheduledPaymentDetails.dayOfFirstPayment),
        };
        try {
            await addScheduledPayment(scheduledData.walletId, scheduledData, token);
            setShowScheduledModal(false);
            setScheduledPaymentDetails({
                walletId: '',
                categoryName: '',
                type: 'Доход',
                amount: '',
                dayOfFirstPayment: 1,
                period: 30,
                isPayed: false,
                createdAt: new Date().toISOString().slice(0, 10),
            });
        } catch (error) {
            console.error('Ошибка при добавлении запланированного платежа:', error);
        }
    };

    return (

        <div className="balance-transaction-container">
            <WalletsSection wallets={wallets} />

            <TransactionSection
                onShowTransactionModal={() => setShowTransactionModal(true)}
                onShowWalletModal={() => setShowWalletModal(true)}
                onShowScheduledModal={() => setShowScheduledModal(true)}
            />


            <WalletModal
                show={showWalletModal}
                handleClose={() => setShowWalletModal(false)}
                walletName={walletName}
                setWalletName={setWalletName}
                walletBalance={walletBalance}
                setWalletBalance={setWalletBalance}
                handleWalletSubmit={handleAddWallet}
            />

            <TransactionModal
                show={showTransactionModal}
                handleClose={() => setShowTransactionModal(false)}
                transactionDetails={transactionDetails}
                setTransactionDetails={setTransactionDetails}
                categories={categories}
                wallets={wallets}
                handleAddTransaction={handleAddTransaction}
            />

            <ScheduledPaymentModal
                show={showScheduledModal}
                handleClose={() => setShowScheduledModal(false)}
                scheduledPaymentDetails={scheduledPaymentDetails}
                setScheduledPaymentDetails={setScheduledPaymentDetails}
                categories={categories}
                wallets={wallets}
                handleAddScheduledPayment={handleAddScheduledPayment}
            />
        </div>
    );
};
export default BalanceAndTransaction;
