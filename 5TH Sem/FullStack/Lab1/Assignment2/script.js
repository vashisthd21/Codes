document.getElementById('registrationForm').addEventListener('submit', function (e) {
    e.preventDefault();

    const username = document.getElementById('username').value.trim();
    const email = document.getElementById('email').value.trim();
    const age = parseInt(document.getElementById('age').value.trim());
    const contact = document.getElementById('contact').value.trim();
    const password = document.getElementById('password').value.trim();
    const message = document.getElementById('message');

    if (!/^[A-Z][a-zA-Z]*$/.test(username)) {
        message.textContent = "Name must start with a capital letter and contain only alphabets.";
        message.style.color = "red";
        return;
    }

    if (!/^[a-zA-Z0-9._]+@[a-zA-Z0-9]+\.[a-zA-Z]{2,}$/.test(email)) {
        message.textContent = "Enter a valid email address.";
        message.style.color = "red";
        return;
    }
    if (
        !/^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[^A-Za-z0-9])[A-Za-z\d\S]{8}$/.test(password)
    ) {
        message.textContent = "Password must be exactly 8 characters and include uppercase, lowercase, digit, and special character.";
        message.style.color = "red";
        return;
    }
    if (!/^\d{10}$/.test(contact)) {
        message.textContent = "Contact number must be exactly 10 digits.";  
        message.style.color = "red";
        return;
    }
    if (isNaN(age) || age < 18 || age > 60) {
        message.textContent = "Age must be between 18 and 60.";
        message.style.color = "red";
        return;
    }

    message.style.color = "green";
    message.textContent = "Registration successful!";
});
