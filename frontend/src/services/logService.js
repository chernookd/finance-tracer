// services/logService.js
const sendLogToServer = async (logText) => {
    try {
        const token = localStorage.getItem('jwt');
        if (!token) {
            console.error('No JWT token found');
            return;
        }

        const url = new URL('http://localhost:8081/front-log/add');
        url.searchParams.append('text', logText);

        const response = await fetch(url, {
            method: 'POST',
            headers: {
                'Authorization': `Bearer ${token}`,
                'Accept': '*/*',
            },
        });

        if (response.ok) {
            console.log(`Log sent successfully: "${logText}"`);
        } else {
            console.error(`Failed to send log: ${response.status}`);
        }
    } catch (error) {
        console.error('Error sending log to server:', error);
    }
};

export default sendLogToServer;
