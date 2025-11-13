import React from 'react';
import { Modal, Button, Form } from 'react-bootstrap';
import { useTranslation } from 'react-i18next';

const WalletModal = ({ show, handleClose, walletName, setWalletName, walletBalance, setWalletBalance, handleWalletSubmit }) => {
    const { t } = useTranslation();

    return (
        <Modal show={show} onHide={handleClose}>
            <Modal.Header closeButton>
                <Modal.Title>{t('addWallet')}</Modal.Title>
            </Modal.Header>
            <Modal.Body>
                <Form.Group controlId="formWalletName">
                    <Form.Label>{t('walletName')}</Form.Label>
                    <Form.Control
                        type="text"
                        placeholder={t('enterWalletName')}
                        value={walletName}
                        onChange={(e) => setWalletName(e.target.value)}
                    />
                </Form.Group>
                <Form.Group controlId="formWalletBalance" className="mt-3">
                    <Form.Label>{t('walletBalance')}</Form.Label>
                    <Form.Control
                        type="number"
                        placeholder={t('enterWalletBalance')}
                        value={walletBalance}
                        onChange={(e) => setWalletBalance(e.target.value)}
                    />
                </Form.Group>
            </Modal.Body>
            <Modal.Footer>
                <Button variant="secondary" onClick={handleClose}>{t('cancel')}</Button>
                <Button variant="primary" onClick={handleWalletSubmit}>{t('add')}</Button>
            </Modal.Footer>
        </Modal>
    );
};

export default WalletModal;
