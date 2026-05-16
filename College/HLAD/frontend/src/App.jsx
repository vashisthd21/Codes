import React, { useEffect, useState } from 'react';
import './App.css';

function App() {
  const [message, setMessage] = useState('');

  useEffect(() => {
    fetch('http://localhost:5000/api/jokes')
      .then(res => res.json())
      .then(data => setMessage(JSON.stringify(data, null, 2)))
      .catch(err => console.error(err));
  }, []);

  return (
    <div>
      <h1>HLAD Frontend</h1>
      <pre>{message}</pre>
    </div>
  );
}

export default App;
