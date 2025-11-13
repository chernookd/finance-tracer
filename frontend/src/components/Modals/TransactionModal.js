import React from 'react';
import { Modal, Button, Form } from 'react-bootstrap';
import { useTranslation } from 'react-i18next';

const TransactionModal = ({ show, handleClose, transactionDetails, setTransactionDetails, categories, wallets, handleAddTransaction }) => {
    const { t } = useTranslation();

    return (

        <Modal show={show} onHide={handleClose}>
            <Modal.Header closeButton>
                <Modal.Title>{t('addTransaction')}</Modal.Title>
            </Modal.Header>
            <Modal.Body>
                <Form.Group controlId="formTransactionAmount">
                    <Form.Label>{t('amount')}</Form.Label>
                    <Form.Control
                        type="number"
                        placeholder={t('enterAmount')}
                        value={transactionDetails.amount}
                        onChange={(e) => setTransactionDetails({ ...transactionDetails, amount: e.target.value })}
                    />
                </Form.Group>
                <Form.Group controlId="formTransactionType">
                    <Form.Label>{t('transactionType')}</Form.Label>
                    <Form.Control
                        as="select"
                        value={transactionDetails.type}
                        onChange={(e) => setTransactionDetails({ ...transactionDetails, type: e.target.value })}
                    >
                        <option value="Доход">{t('income')}</option>
                        <option value="Расход">{t('expense')}</option>
                    </Form.Control>
                </Form.Group>
                <Form.Group controlId="formTransactionWallet">
                    <Form.Label>{t('wallet')}</Form.Label>
                    <Form.Control
                        as="select"
                        value={transactionDetails.walletId}
                        onChange={(e) => setTransactionDetails({ ...transactionDetails, walletId: e.target.value })}
                    >
                        <option value="">{t('selectWallet')}</option>
                        {wallets.map((wallet) => (
                            <option key={wallet.id} value={wallet.id}>{wallet.name}</option>
                        ))}
                    </Form.Control>
                </Form.Group>
                <Form.Group controlId="formTransactionCategory">
                    <Form.Label>{t('category')}</Form.Label>
                    <Form.Control
                        as="select"
                        value={transactionDetails.categoryName}
                        onChange={(e) => setTransactionDetails({ ...transactionDetails, categoryName: e.target.value })}
                    >
                        <option value="">{t('selectCategory')}</option>
                        {categories.map((category) => (
                            <option key={category.name} value={category.name}>{category.name}</option>
                        ))}
                    </Form.Control>
                </Form.Group>
                <Form.Group controlId="formTransactionDescription">
                    <Form.Label>{t('description')}</Form.Label>
                    <Form.Control
                        type="text"
                        placeholder={t('enterDescription')}
                        value={transactionDetails.description}
                        onChange={(e) => setTransactionDetails({ ...transactionDetails, description: e.target.value })}
                    />
                </Form.Group>
                <Form.Group controlId="formTransactionDate">
                    <Form.Label>{t('transactionDate')}</Form.Label>
                    <Form.Control
                        type="date"
                        value={transactionDetails.date}
                        onChange={(e) => setTransactionDetails({ ...transactionDetails, date: e.target.value })}
                    />
                </Form.Group>
            </Modal.Body>
            <Modal.Footer>
                <Button variant="secondary" onClick={handleClose}>{t('close')}</Button>
                <Button variant="primary" onClick={handleAddTransaction}>{t('add')}</Button>
            </Modal.Footer>
        </Modal>

    );
};

export default TransactionModal;
