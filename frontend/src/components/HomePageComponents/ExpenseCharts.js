import React, { useState, useEffect } from 'react';
import { Pie } from 'react-chartjs-2';
import { Chart as ChartJS, ArcElement, Tooltip, Legend } from 'chart.js';
import { fetchWallets, fetchExpenses, fetchWalletById } from '../../services/api.js'; // Изменяем импорт
import { jwtDecode } from 'jwt-decode';
import { useTranslation } from 'react-i18next';
import '../../assets/HomePageComponents/ExpenseCharts.scss';

ChartJS.register(ArcElement, Tooltip, Legend);

const ExpenseCharts = () => {
    const { t } = useTranslation();
    const [expenses, setExpenses] = useState([]);
    const [balance, setBalance] = useState(0);
    const [wallets, setWallets] = useState([]);
    const [selectedWalletId, setSelectedWalletId] = useState(null);
    const [isLoading, setIsLoading] = useState(true);
    const [error, setError] = useState(null);

    const getUserIdFromToken = () => {
        const token = localStorage.getItem('jwt');
        if (!token) {
            setError(t('error.tokenNotFound'));
            return null;
        }
        try {
            const decodedToken = jwtDecode(token);
            return decodedToken.sub;
        } catch (error) {
            setError(t('error.tokenDecode'));
            return null;
        }
    };

    useEffect(() => {
        const fetchWalletsData = async () => {
            setIsLoading(true);
            const userId = getUserIdFromToken();
            if (!userId) return;

            try {
                const token = localStorage.getItem('jwt');
                const walletsData = await fetchWallets(token);
                if (walletsData && walletsData.length > 0) {
                    setWallets(walletsData);
                    setSelectedWalletId(walletsData[0].id);
                } else {
                    setError(t('error.noWalletsFound'));
                }
            } catch (error) {
                console.error('Ошибка при получении кошельков:', error);
                setError(t('error.walletsLoadFailed'));
            } finally {
                setIsLoading(false);
            }
        };

        fetchWalletsData();
    }, []);

    useEffect(() => {
        const fetchExpensesAndBalance = async (walletId) => {
            if (!walletId) {
                setError(t('error.walletNotSelected'));
                return;
            }

            try {
                const token = localStorage.getItem('jwt');
                const expensesData = await fetchExpenses(walletId, token);
                setExpenses(expensesData || []);

                const walletData = await fetchWalletById(walletId, token);
                setBalance(walletData.balance || 0);
            } catch (error) {
                console.error('Ошибка при загрузке расходов и баланса:', error);
                setError(t('error.walletDataLoadFailed'));
            }
        };

        if (selectedWalletId) {
            fetchExpensesAndBalance(selectedWalletId);
        }
    }, [selectedWalletId]);

    const categoryData = {};
    expenses.forEach(expense => {
        categoryData[expense.categoryName] = (categoryData[expense.categoryName] || 0) + expense.amount;
    });

    const totalExpenses = expenses.reduce((acc, expense) => acc + expense.amount, 0);
    const remainingBalance = balance;

    const balanceChartData = {
        labels: [t('expense'), t('remainingBalance')],
        datasets: [
            {
                data: [totalExpenses, Math.max(remainingBalance, 0)],
                backgroundColor: ['#5deb36', '#3e3e3e'],
                hoverBackgroundColor: ['#5deb36', '#3e3e3e'],
            },
        ],
    };

    const categoryChartData = {
        labels: Object.keys(categoryData),
        datasets: [
            {
                data: Object.values(categoryData),
                backgroundColor: [
                    '#5deb36',
                    '#0e4c0e',
                    '#244736',
                    '#244742',
                    '#3e3e3e',
                    '#40b340',
                    '#91f091',
                ],
                hoverBackgroundColor: [
                    '#5deb36',
                    '#0e4c0e',
                    '#244736',
                    '#244742',
                    '#3e3e3e',
                    '#40b340',
                    '#91f091',
                ],
            },
        ],
    };



    const options = {
        plugins: {
            legend: {
                labels: {
                    color: 'white',
                },
            },
        },
    };

    if (isLoading) return <div>{t('loading')}</div>;
    if (error) return <div className="error">{error}</div>;

    return (
        <div className="expense-charts-container">
            <div className="wallet-select">
                <label>
                    {t('wallet')}:
                    <select
                        value={selectedWalletId || ''}
                        onChange={(e) => setSelectedWalletId(Number(e.target.value))} // Преобразование в число
                    >
                        {wallets.map(wallet => (
                            <option key={wallet.id} value={wallet.id}>
                                {wallet.name}
                            </option>
                        ))}
                    </select>
                </label>
            </div>

            <div className="charts-wrapper">
                <div className="pie-chart">
                    <h4>{t('categoryExpensesDistribution')}</h4>
                    <Pie data={categoryChartData} options={options} />
                </div>
                <div className="pie-chart">
                    <h4>{t('expensesRelativeToBalance')}</h4>
                    <Pie data={balanceChartData} options={options} />
                </div>
            </div>
        </div>
    );
};

export default ExpenseCharts;
