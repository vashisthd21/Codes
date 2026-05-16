import React, { useState } from "react";

const FetchWeather = () => {
  const [city, setCity] = useState("");
  const [weather, setWeather] = useState(null);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  const getWeatherDescription = (code) => {
    const weatherMap = {
      0: "☀️ Clear sky",
      1: "🌤️ Mainly clear",
      2: "⛅ Partly cloudy",
      3: "☁️ Overcast",
      45: "🌫️ Fog",
      48: "🌫️ Depositing rime fog",
      51: "🌦️ Light drizzle",
      53: "🌧️ Moderate drizzle",
      55: "🌧️ Dense drizzle",
      56: "🌨️ Light freezing drizzle",
      57: "🌨️ Dense freezing drizzle",
      61: "🌧️ Slight rain",
      63: "🌧️ Moderate rain",
      65: "🌧️ Heavy rain",
      66: "🌨️ Light freezing rain",
      67: "🌨️ Heavy freezing rain",
      71: "❄️ Slight snowfall",
      73: "❄️ Moderate snowfall",
      75: "❄️ Heavy snowfall",
      77: "🌨️ Snow grains",
      80: "🌧️ Slight rain showers",
      81: "🌧️ Moderate rain showers",
      82: "⛈️ Violent rain showers",
      85: "❄️ Slight snow showers",
      86: "❄️ Heavy snow showers",
      95: "⛈️ Thunderstorm",
      96: "⛈️ Thunderstorm with light hail",
      99: "🌩️ Thunderstorm with heavy hail",
    };
    return weatherMap[code] || "❔ Unknown";
  };

  const fetchWeatherByCity = async () => {
    if (!city) {
      setError("Please enter a city name");
      return;
    }

    setError("");
    setWeather(null);
    setLoading(true);

    try {
      const geoRes = await fetch(
        `https://geocoding-api.open-meteo.com/v1/search?name=${city}`
      );

      if (!geoRes.ok) throw new Error("Failed to fetch city coordinates");

      const geoData = await geoRes.json();

      if (!geoData.results || geoData.results.length === 0) {
        throw new Error("City not found");
      }

      const { latitude, longitude } = geoData.results[0];

      const weatherRes = await fetch(
        `https://api.open-meteo.com/v1/forecast?latitude=${latitude}&longitude=${longitude}&current_weather=true`
      );

      if (!weatherRes.ok) throw new Error("Failed to fetch weather");

      const weatherData = await weatherRes.json();
      setWeather(weatherData.current_weather);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div style={{ padding: "20px" }}>
      <h2>🌦️ Weather by City Name</h2>

      <input
        type="text"
        value={city}
        onChange={(e) => setCity(e.target.value)}
        placeholder="Enter city name"
      />
      <button onClick={fetchWeatherByCity}>Get Weather</button>

      {loading && <p>Loading...</p>}
      {error && <p style={{ color: "red" }}>{error}</p>}

      {weather && (
        <table border="1" cellPadding="5" style={{ marginTop: "10px" }}>
          <tbody>
            <tr>
              <td>Temperature</td>
              <td>{weather.temperature} °C</td>
            </tr>
            <tr>
              <td>Wind Speed</td>
              <td>{weather.windspeed} km/h</td>
            </tr>
            <tr>
              <td>Time</td>
              <td>{weather.time}</td>
            </tr>
            <tr>
              <td>Weather</td>
              <td>{getWeatherDescription(weather.weathercode)}</td>
            </tr>
          </tbody>
        </table>
      )}
    </div>
  );
};

export default FetchWeather;
