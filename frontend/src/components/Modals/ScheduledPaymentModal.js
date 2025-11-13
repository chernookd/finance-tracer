import React from 'react';
import { Modal, Button, Form } from 'react-bootstrap';
import { useTranslation } from 'react-i18next';

const ScheduledPaymentModal = ({ show, handleClose, scheduledPaymentDetails, setScheduledPaymentDetails, categories, wallets, handleAddScheduledPayment }) => {
    const { t } = useTranslation();

    return (
        <Modal show={show} onHide={handleClose}>
            <Modal.Header closeButton>
                <Modal.Title>{t('addScheduledPayment')}</Modal.Title>
            </Modal.Header>
            <Modal.Body>
                <Form.Group controlId="formScheduledWallet">
                    <Form.Label>{t('wallet')}</Form.Label>
                    <Form.Control
                        as="select"
                        value={scheduledPaymentDetails.walletId}
                        onChange={(e) => setScheduledPaymentDetails({ ...scheduledPaymentDetails, walletId: e.target.value })}
                    >
                        <option value="">{t('selectWallet')}</option>
                        {wallets.map((wallet) => (
                            <option key={wallet.id} value={wallet.id}>{wallet.name}</option>
                        ))}
                    </Form.Control>
                </Form.Group>
                <Form.Group controlId="formScheduledAmount">
                    <Form.Label>{t('amount')}</Form.Label>
                    <Form.Control
                        type="number"
                        placeholder={t('enterAmount')}
                        value={scheduledPaymentDetails.amount}
                        onChange={(e) => setScheduledPaymentDetails({ ...scheduledPaymentDetails, amount: e.target.value })}
                    />
                </Form.Group>
                <Form.Group controlId="formScheduledType">
                    <Form.Label>{t('transactionType')}</Form.Label>
                    <Form.Control
                        as="select"
                        value={scheduledPaymentDetails.type}
                        onChange={(e) => setScheduledPaymentDetails({ ...scheduledPaymentDetails, type: e.target.value })}
                    >
                        <option value="Доход">{t('income')}</option>
                        <option value="Расход">{t('expense')}</option>
                    </Form.Control>
                </Form.Group>
                <Form.Group controlId="formScheduledCategory">
                    <Form.Label>{t('category')}</Form.Label>
                    <Form.Control
                        as="select"
                        value={scheduledPaymentDetails.categoryName}
                        onChange={(e) => setScheduledPaymentDetails({ ...scheduledPaymentDetails, categoryName: e.target.value })}
                    >
                        <option value="">{t('selectCategory')}</option>
                        {categories.map((category) => (
                            <option key={category.name} value={category.name}>{category.name}</option>
                        ))}
                    </Form.Control>
                </Form.Group>
                <Form.Group controlId="formScheduledPaymentDay">
                    <Form.Label>{t('firstPaymentDate')}</Form.Label>
                    <Form.Control
                        type="number"
                        min={1}
                        max={31}
                        value={scheduledPaymentDetails.dayOfFirstPayment}
                        onChange={(e) => setScheduledPaymentDetails({ ...scheduledPaymentDetails, dayOfFirstPayment: e.target.value })}
                    />
                </Form.Group>
                <Form.Group controlId="formScheduledPeriod">
                    <Form.Label>{t('paymentPeriod')}</Form.Label>
                    <Form.Control
                        type="number"
                        placeholder={t('enterPaymentPeriod')}
                        value={scheduledPaymentDetails.period}
                        onChange={(e) => setScheduledPaymentDetails({ ...scheduledPaymentDetails, period: e.target.value })}
                    />
                </Form.Group>
            </Modal.Body>
            <Modal.Footer>
                <Button variant="secondary" onClick={handleClose}>{t('close')}</Button>
                <Button variant="primary" onClick={handleAddScheduledPayment}>{t('add')}</Button>
            </Modal.Footer>
        </Modal>
    );
};

export default ScheduledPaymentModal;
