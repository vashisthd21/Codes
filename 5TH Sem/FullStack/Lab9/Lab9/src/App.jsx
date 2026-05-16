import React from 'react'
import FetchUserAsync from './components/FetchUserAsync'
import FetchWeather from './components/FetchWeather'
const App = () => {
  return (
    <div>
      <FetchUserAsync/>
      <FetchWeather/>
    </div>
  )
}

export default App
