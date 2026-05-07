import { useEffect, useState } from "react";
import axios from "axios";

function Cart() {
  const [cart, setCart] = useState([]);
  const user = JSON.parse(localStorage.getItem("user"));

  useEffect(() => {
    fetchCart();
  }, []);

  const fetchCart = () => {
    axios
      .get(`http://localhost:8080/cart/user/${user.id}`)
      .then((res) => setCart(res.data))
      .catch(() => alert("Error fetching cart"));
  };

  // INCREASE
  const increaseQty = (item) => {
    axios
      .post(
        `http://localhost:8080/cart/add/${user.id}/${item.pet.id}?quantity=1`
      )
      .then(fetchCart);
  };

  // DECREASE
  const decreaseQty = (item) => {
    if (item.quantity > 1) {
      axios
        .post(
          `http://localhost:8080/cart/add/${user.id}/${item.pet.id}?quantity=-1`
        )
        .then(fetchCart);
    }
  };

  // REMOVE
  const removeItem = (cartId) => {
    axios
      .delete(`http://localhost:8080/cart/delete/${user.id}/${cartId}`)
      .then(fetchCart);
  };

  // TOTAL
  const getTotal = () => {
    return cart.reduce(
      (total, item) => total + item.pet.price * item.quantity,
      0
    );
  };

  return (
    <div className="cart-page">
      <h2>Your Cart</h2>

      {cart.length === 0 ? (
        <p>No items in cart</p>
      ) : (
        <>
          {cart.map((item) => (
            <div key={item.id} className="cart-item">
              
              {/* IMAGE */}
              <img
                src={item.pet.image}
                alt={item.pet.name}
                width="100"
              />

              {/* NAME + PRICE */}
              <div>
                <h3>{item.pet.name}</h3>
                <p>₹ {item.pet.price}</p>
              </div>

              {/* QUANTITY */}
              <div className="qty-box">
                <button onClick={() => decreaseQty(item)}>-</button>
                <span>{item.quantity}</span>
                <button onClick={() => increaseQty(item)}>+</button>
              </div>

              {/* ITEM TOTAL */}
              <p>₹ {item.pet.price * item.quantity}</p>

              {/* REMOVE */}
              <button onClick={() => removeItem(item.id)}>
                Remove
              </button>
            </div>
          ))}

          {/* TOTAL */}
          <h3>Total Amount: ₹ {getTotal()}</h3>
        </>
      )}
    </div>
  );
}

export default Cart;