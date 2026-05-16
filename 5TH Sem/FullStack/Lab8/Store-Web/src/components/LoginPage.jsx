import React from 'react'
import { useParams, useNavigate } from 'react-router-dom';
const LoginPage = () => {
    const navigate = useNavigate();
    const handleLogin = () => {
        alert("Logged In Successfully");
        navigate('/');
    }
  return (
    <div>
      <label htmlFor="username">Username : </label>
      <input type="text" id='username' />
        <br />
        <label htmlFor="password">Password : </label>
        <input type="password" id='password'/>
        <button onClick={handleLogin}>Login</button>
    </div>
  )
}

export default LoginPage
