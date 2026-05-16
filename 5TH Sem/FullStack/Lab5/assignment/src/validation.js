import { regex } from "./formUtil";

export function validate(formData) {
  const { name, contactNo, gender, dob, email, password } = formData;
  const newErrors = {};

  if (!regex.name.test(name.trim())) {
    newErrors.name = "Name should be at least 3 letters and only alphabets.";
  }

  if (!regex.contactNo.test(contactNo.trim())) {
    newErrors.contactNo = "Contact number must be exactly 10 digits.";
  }

  if (!gender) {
    newErrors.gender = "Please select a gender.";
  }

  if (!dob) {
    newErrors.dob = "Please select date of birth.";
  } else {
    const dobDate = new Date(dob);
    if (dobDate > new Date()) {
      newErrors.dob = "Date of birth cannot be in the future.";
    }
  }

  if (!regex.email.test(email.trim())) {
    newErrors.email = "Please enter a valid email address.";
  }

  if (!regex.password.test(password.trim())) {
    newErrors.password =
      "Password must be at least 6 characters, with letters and numbers.";
  }

  return newErrors;
}
