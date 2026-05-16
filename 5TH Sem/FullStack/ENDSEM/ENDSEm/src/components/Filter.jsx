import React from 'react'
import { useState } from 'react';

const Filter = (setMinMarks) => {
    const [marks,setMarks]= useState(0);
    const updateMarks=()=>{
        setMinMarks.setMinMarks(Number(marks));
    }
  return (
    <div>
      <input type="text"
        placeholder='Enter min marks to filter'
        onChange={(e)=>{setMarks(e.target.value)}}
        value={marks}
        style={{margin:"40px",padding:"20px"}}
      />
      <button onClick={updateMarks}
        style={{margin:"20px",padding:"20px"}}
      >Click to Filter</button>
    </div>
  )
}

export default Filter
