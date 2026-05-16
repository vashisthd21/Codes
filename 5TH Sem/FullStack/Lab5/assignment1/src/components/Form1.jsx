import React, { useState } from "react";
import { styles } from "../formUtil";
import {validate} from "../validation.js"

export default function RegistrationForm() {
  const [formData, setFormData] = useState({
    name: "",
    contactNo: "",
    gender: "",
    dob: "",
    email: "",
    password: "",
  });

  const [errors, setErrors] = useState({});
  const [submitted, setSubmitted] = useState(false);

  const validateForm = () => {
    const newErrors = validate(formData)
    setErrors(newErrors);
    return Object.keys(newErrors).length === 0;
  };

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData((prev) => ({ ...prev, [name]: value }));
    setErrors((prev) => ({ ...prev, [name]: null })); //
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    if (validateForm()) {
      setSubmitted(true);
      console.log("Form Data Submitted:", formData);
    } else {
      setSubmitted(false);
    }
  };

  return (
    <div style={styles.formContainer}>
      <h2>Registration Form</h2>
      <form onSubmit={handleSubmit} noValidate>
        <div style={styles.formGroup}>
          <label style={styles.label} htmlFor="name">
            Name:
          </label>
          <input
            style={styles.input}
            type="text"
            id="name"
            name="name"
            value={formData.name}
            onChange={handleChange}
            placeholder="Your full name"
          />
          {errors.name && <div style={styles.error}>{errors.name}</div>}
        </div>

        <div style={styles.formGroup}>
          <label style={styles.label} htmlFor="contactNo">
            Contact No:
          </label>
          <input
            style={styles.input}
            type="text"
            id="contactNo"
            name="contactNo"
            value={formData.contactNo}
            onChange={handleChange}
            placeholder="10 digit number"
            maxLength={10}
          />
          {errors.contactNo && <div style={styles.error}>{errors.contactNo}</div>}
        </div>

        <div style={styles.formGroup}>
          <label style={styles.label}>Gender:</label>
          <select
            name="gender"
            value={formData.gender}
            onChange={handleChange}
            style={styles.input}
          >
            <option value="">-- Select Gender --</option>
            <option value="male">Male</option>
            <option value="female">Female</option>
            <option value="other">Other</option>
          </select>
          {errors.gender && <div style={styles.error}>{errors.gender}</div>}
        </div>

        <div style={styles.formGroup}>
          <label style={styles.label} htmlFor="dob">
            Date of Birth:
          </label>
          <input
            style={styles.input}
            type="date"
            id="dob"
            name="dob"
            value={formData.dob}
            onChange={handleChange}
          />
          {errors.dob && <div style={styles.error}>{errors.dob}</div>}
        </div>

        <div style={styles.formGroup}>
          <label style={styles.label} htmlFor="email">
            Email:
          </label>
          <input
            style={styles.input}
            type="email"
            id="email"
            name="email"
            value={formData.email}
            onChange={handleChange}
            placeholder="example@domain.com"
          />
          {errors.email && <div style={styles.error}>{errors.email}</div>}
        </div>

        <div style={styles.formGroup}>
          <label style={styles.label} htmlFor="password">
            Password:
          </label>
          <input
            style={styles.input}
            type="password"
            id="password"
            name="password"
            value={formData.password}
            onChange={handleChange}
            placeholder="At least 6 characters, letters & numbers"
          />
          {errors.password && <div style={styles.error}>{errors.password}</div>}
        </div>

        <button type="submit" style={styles.button}>
          Register
        </button>
      </form>

      {submitted && (
        <div style={styles.success}>Form submitted successfully!</div>
      )}
    </div>
  );
}
