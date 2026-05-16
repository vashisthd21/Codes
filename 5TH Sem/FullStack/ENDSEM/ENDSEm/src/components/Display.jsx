import React from 'react'

const Display = ({ data, minMarks }) => {
  const list = data.filter(val => val >= minMarks);

  return (
    <div>
      <h2 style={{margin:"20px",padding:"20px"}}>Filtered Students (having marks greater than {minMarks})</h2>
      <ul>
        {list.map((val, idx) => (
          <li key={idx} style={{padding: "6px 10px",
                background: "#f5f5f5",
                marginBottom: "6px",
                borderRadius: "6px",
                fontSize: "16px",
                listStyle: "none"}}>
                    {idx+1} : {val}
                </li>
        ))}
      </ul>
    </div>
  );
};

export default Display;
