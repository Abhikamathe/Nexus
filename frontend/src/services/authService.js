
import api from './api';

export const loginUser = async (username, password) => {

    // First get a fresh CSRF token
    const csrfResponse = await api.get('/api/auth/csrf');

    const csrfToken = csrfResponse.data.token;

    // Send login request with CSRF token
    const response = await api.post(
        '/api/auth/login',
        {
            username: username,
            password: password
        },
        {
            headers: {
                'X-CSRF-TOKEN': csrfToken
            }
        }
    );

    return response.data;
};
