// login.js
function store_data() {
  const email = document.getElementById("username").value;
  const password = document.getElementById("password").value;

  const correctEmail = "user@example.com";
  const correctPassword = "password123";

  // Hide error message initially
  document.getElementById("errorMessage").style.display = 'none';

  if (email === correctEmail && password === correctPassword) {
      localStorage.setItem('loggedIn', 'true',email);
      window.location.href = "index.html";  // Redirect to the home page
  } else {
      document.getElementById("errorMessage").style.display = 'block';  // Show error message
  }
}
