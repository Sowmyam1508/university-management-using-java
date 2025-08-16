document.getElementById('loginForm').addEventListener('submit', function(e) {
    e.preventDefault();
    
    const username = document.getElementById('username').value;
    const password = document.getElementById('password').value;
    
    // Send login request
    fetch('login', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded',
        },
        body: `username=${encodeURIComponent(username)}&password=${encodeURIComponent(password)}`
    })
    .then(response => {
        if (response.redirected) {
            window.location.href = response.url;
        } else {
            document.getElementById('error-message').style.display = 'block';
        }
    })
    .catch(error => {
        console.error('Login error:', error);
        document.getElementById('error-message').style.display = 'block';
    });
});

// Check for error parameter in URL
const urlParams = new URLSearchParams(window.location.search);
if (urlParams.get('error') === '1') {
    document.getElementById('error-message').style.display = 'block';
}
