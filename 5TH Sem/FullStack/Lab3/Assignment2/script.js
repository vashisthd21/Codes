const fields = ['name', 'email', 'dob', 'pincode', 'mobile', 'ipAddress'];
fields.forEach(id => {
  document.getElementById(id).addEventListener('input', () => validateField(id));
});

function validateField(id) {
  const value = document.getElementById(id).value.trim();
  const input = document.getElementById(id);
  const error = document.getElementById(id + 'Error');
  let isValid = true;
  let message = '';

  switch (id) {
    case 'name':
      isValid = /^[A-Z][a-zA-Z\s]*$/.test(value);
      message = 'Name must start with a capital letter and only contain letters.';
      break;
    case 'email':
      isValid = /^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$/.test(value);
      message = 'Enter a valid email address.';
      break;
    case 'dob':
      isValid = /^(0[1-9]|[12][0-9]|3[01])\/(0[1-9]|1[0-2])\/(19|20)\d{2}$/.test(value);
      message = 'Enter date in DD/MM/YYYY format.';
      break;
    case 'pincode':
      isValid = /^\d{6}$/.test(value);
      message = 'Pincode must be exactly 6 digits.';
      break;
    case 'mobile':
      isValid = /^[6-9]\d{9}$/.test(value);
      message = 'Enter a valid 10-digit mobile number.';
      break;
    case 'ipAddress':
      isValid = /^(25[0-5]|2[0-4]\d|[01]?\d\d?)\.(25[0-5]|2[0-4]\d|[01]?\d\d?)\.(25[0-5]|2[0-4]\d|[01]?\d\d?)\.(25[0-5]|2[0-4]\d|[01]?\d\d?)$/.test(value);
      message = 'Enter a valid IP address.';
      break;
  }

  if (!isValid) {
    input.classList.add('error');
    error.textContent = message;
    error.classList.add('show');
  } else {
    input.classList.remove('error');
    error.textContent = '';
    error.classList.remove('show');
  }
}

document.getElementById('registrationForm').addEventListener('submit', e => {
  e.preventDefault();
  fields.forEach(id => validateField(id));
  const successMessage = document.getElementById('successMessage');
  const hasError = document.querySelectorAll('.error').length > 0;

  if (!hasError) {
    successMessage.textContent = '✅ Registration successful!';
    successMessage.style.color = '#00b894';
    successMessage.style.fontWeight = '600';
    setTimeout(() => {
      document.getElementById('registrationForm').reset();
      successMessage.textContent = '';
    }, 2000);
  } else {
    successMessage.textContent = '⚠️ Please correct the highlighted errors.';
    successMessage.style.color = '#e74c3c';
    successMessage.style.fontWeight = '600';
  }
});
