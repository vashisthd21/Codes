import { useState } from 'react';
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import HomePage from './components/HomePage.jsx';
import ProductPage from './components/ProductPage.jsx';
import CartPage from './components/CartPage.jsx';
import LoginPage from './components/LoginPage.jsx';
import SignupPage from './components/SignupPage.jsx';
const PRODUCTS = [
  { id: 'sh01', name: 'Airstride Runner', price: 89.99, description: 'Lightweight running shoes with breathable mesh.', image: '/airstride.jpg' },
  { id: 'sh02', name: 'TrailBlazer Pro', price: 109.50, description: 'Rugged trail shoes for all terrains.', image: '/trailblazer.jpg' },
  { id: 'sh03', name: 'Urban Flex', price: 79.00, description: 'Flexible sneakers perfect for urban movement.', image: '/urbanflex.jpg' },
  { id: 'sh04', name: 'Classic Court', price: 69.99, description: 'Retro-inspired court sneakers.', image: '/classiccourt.jpg' },
  { id: 'sh05', name: 'Zenith Zoom', price: 120.00, description: 'Performance trainers with extra cushioning.', image: '/zenithzoom.jpg' },
  { id: 'sh06', name: 'Nimbus Glide', price: 95.00, description: 'Cloud-like comfort with every step.', image: '/nimbusglide.jpg' },
  { id: 'sh07', name: 'Stealth Runner', price: 105.75, description: 'Sleek design with silent tread technology.', image: '/stealthrunner.jpg' },
  { id: 'sh08', name: 'EcoStep Low', price: 85.50, description: 'Sustainable materials meet modern style.', image: '/ecostep.jpg' },
  { id: 'sh09', name: 'Velocity Max', price: 130.00, description: 'Built for speed with aerodynamic contours.', image: '/velocitymax.jpg' },
  { id: 'sh10', name: 'Chroma Kicks', price: 99.99, description: 'Bold colorways for standout steps.', image: '/chromakicks.jpg' },
];
function App() {
  const [cart, setCart] = useState([]);

  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<HomePage products={PRODUCTS} />} />
        <Route path="/product/:id" element={<ProductPage products={PRODUCTS} setCart={setCart} />} />
        <Route path="/cart" element={<CartPage cart={cart} setCart={setCart} />} />
        <Route path="/login" element={<LoginPage />} />
        <Route path="/signup" element={<SignupPage />} />
        <Route path="*" element={<h1>404 - Page Not Found!</h1>} />
      </Routes>
    </BrowserRouter>
  );
}

export default App;
