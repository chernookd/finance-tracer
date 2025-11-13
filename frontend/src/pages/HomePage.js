import React, { useState, useEffect } from 'react';
import Header from '../components/Header';
import '../assets/PagesAssets/HomePage.scss';
import TransactionsTable from '../components/HomePageComponents/TransactionsTable';
import BalanceAndTransaction from '../components/HomePageComponents/BalanceAndTransaction';
import ExpenseCharts from '../components/HomePageComponents/ExpenseCharts';
import SideMenu from '../components/HomePageComponents/SideMenu';
import ScheduledPayment from '../components/HomePageComponents/ScheduledPayment';
import sendLogToServer from '../services/logService';

const HomePage = () => {
    const [transactionTableKey, setTransactionTableKey] = useState(0);
    const [expenseChartKey, setExpenseChartKey] = useState(0);


    const logAndSend = async (logText) => {
        console.log(`Log Event: ${logText}`);
        await sendLogToServer(logText);
    };

    useEffect(() => {
        logAndSend('HomePage loaded');
    }, []);

    const refreshTransactionTable = () => {
        setTransactionTableKey((prevKey) => prevKey + 1);
        logAndSend('Transaction table refreshed');
    };

    const refreshExpenseChart = () => {
        setExpenseChartKey((prevKey) => prevKey + 1);
        logAndSend('Expense chart refreshed');
    };

    return (
        <div className="homepage-container">
            <Header />

            <div className="main-content">
                <SideMenu />
                <ScheduledPayment />

                <div className="content">
                    <div id="current-balance" className="balance-transaction-wrapper">
                        <BalanceAndTransaction
                            refreshTransactionTable={refreshTransactionTable}
                            refreshExpenseChart={refreshExpenseChart}
                        />
                    </div>
                    <div id="transactions-table" className="table-container">
                        <TransactionsTable key={transactionTableKey} />
                    </div>

                    <div id="charts">
                        <ExpenseCharts key={expenseChartKey} />
                    </div>
                </div>
            </div>
        </div>
    );
};

export default HomePage;
