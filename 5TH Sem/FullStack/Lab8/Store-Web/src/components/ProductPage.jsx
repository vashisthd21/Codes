import { useParams, useNavigate } from 'react-router-dom';
import './ProductPage.css';
function ProductPage({ products, setCart }) {
  const { id } = useParams(); 
  const navigate = useNavigate();
  const product = products.find(p => p.id === id);

  const handleAddToCart = () => {
    setCart(prevCart => {
      const existingItem = prevCart.find(item => item.productId === product.id);
      if (existingItem) {
        return prevCart.map(item =>
          item.productId === product.id ? { ...item, quantity: item.quantity + 1 } : item
        );
      }
      return [...prevCart, { productId: product.id, name: product.name, price: product.price, quantity: 1 }];
    });
    navigate('/cart'); 
  };

    if (!product) {
        return <h1 className="not-found">404 - Product Not Found!</h1>;
    }

    return (
    <div className="product-page-wrapper">
        <div className="product-page">
        <h1>{product.name}</h1>
        <p className="price">Price: ${product.price.toFixed(2)}</p>
        <p>{product.description}</p>
        <button onClick={handleAddToCart}>Add to Cart</button>
        </div>
    </div>
    );

}
export default ProductPage;