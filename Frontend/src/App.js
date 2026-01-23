import React,{ useState } from 'react';
import ProductList from './components/ProductList';
import Cart from './components/Cart';
import Checkout from './components/Checkout';
import './App.css';

function App() {
  const [cart, setCart] = useState([]);

  const addToCart = (product) => {
    setCart([...cart, product]);
  };

  return (
    <div className="app">
      <h1>E-Commerce Web App</h1>

      <ProductList addToCart={addToCart} />
      <Cart cart={cart} />
      <Checkout />
    </div>
  );
}

export default App;