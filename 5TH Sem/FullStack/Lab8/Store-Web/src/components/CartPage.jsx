import React from 'react'
// import './CartPage.css';
function CartPage({cart,setCart}) {

    return (
        <div>
            <h2>Your cart</h2>
            {cart.length === 0 ? (
                <p>Your cart is Empty</p>
            ):
            (
                <>
                    {cart.map(item => (
                        <div className='cart-page-wrapper'>
                            <div key={item.productId} className='cart-page'>
                                <h3>{item.name}</h3>
                                <p>Price: <b>${item.price.toFixed(2)}</b></p>
                                <p>Quantity: {item.quantity}</p>
                                <p>Total Amount for {item.name} : <b>${(item.price * item.quantity).toFixed(2)}</b></p>
                            </div>
                        </div>
                    ))}
                </>
            )}

        </div>
    )
}
export default CartPage;
