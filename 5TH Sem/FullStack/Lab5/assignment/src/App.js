import { BrowserRouter as Router, Routes, Route, NavLink } from "react-router-dom";
import Form from "./components/Form.jsx";
import Form1 from "./components/Form1.jsx";
import "./App.css";

export default function App() {
  return (
    <Router>
      <div className="container">
        <Routes>
          <Route path="/form" element={<Form />} />
          <Route path="/form1" element={<Form1 />} /> 
          <Route
            path="/"
            element={
              <div>
                <h1>Welcome!!! Select the form below to get registered</h1>
              </div>
            }
          />
        </Routes>

        <nav>
          <NavLink to="/form" className={({ isActive }) => (isActive ? "active" : "")}>
            Form to Register (Form a)
          </NavLink>
          <NavLink to="/form1" className={({ isActive }) => (isActive ? "active" : "")}>
            Form to Register (Form b)
          </NavLink>
        </nav>
      </div>
    </Router>
  );
}
