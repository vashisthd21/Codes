import React from 'react';
import { useNavigate } from 'react-router-dom';
import './HomePage.css';
function HomePage({ products }) {
  const navigate = useNavigate(); 

  return (
    <div>
      <h2>Today's Products</h2>
      <div className="product-list">
        {products.map(product => (
          <div key={product.id} className="product-card">
            <h3>{product.name}</h3>
            <p>${product.price.toFixed(2)}</p>
            <button onClick={() => navigate(`/product/${product.id}`)}>
              View Details
            </button>
          </div>
        ))}
      </div>
    </div>
  );
}
export default HomePage;