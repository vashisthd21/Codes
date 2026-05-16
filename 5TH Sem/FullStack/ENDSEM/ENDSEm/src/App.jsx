import { useState } from 'react'
import Filter from './components/Filter'
import Display from './components/Display'
function App() {
  
  const [minMarks,setMinMarks]=useState(0)
  const [data,setData]=useState([10,20,30,40,50,60,70,80,90,100])
  return (
    <>
      <h1 style={{margin:"20px",padding:"20px"}}>Parent Component</h1>
      <Filter setMinMarks={setMinMarks}/>
      <Display data={data} minMarks={minMarks}/>
    </>
  )
}

export default App
