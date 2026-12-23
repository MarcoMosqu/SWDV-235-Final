
@import edu.cwi.data.User
@import edu.cwi.data.Order
@import java.time.format.DateTimeFormatter

@param User user
@param Order order
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>QuickOrder - New Order</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background-color: #F8FAFC;
            color: #111827;
            font-family: Inter, Arial, sans-serif;
        }

        .navbar {
            background-color: #FFFFFF;
            border-bottom: 1px solid #E5E7EB;
        }

        .brand {
            color: #2563EB;
            font-size: 1.5rem;
            font-weight: 700;
            text-decoration: none;
        }

        .page-container {
            max-width: 1100px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .welcome-section {
            margin-bottom: 30px;
        }

        .welcome-section h1 {
            font-weight: 700;
        }

        .section-title {
            font-size: 1.3rem;
            font-weight: 700;
            margin-bottom: 20px;
        }

        .product-card {
            background: #FFFFFF;
            border: 1px solid #E5E7EB;
            border-radius: 12px;
            padding: 20px;
            height: 100%;
            transition: transform 0.2s, box-shadow 0.2s;
        }

        .product-card:hover {
            transform: translateY(-3px);
            box-shadow: 0 5px 18px rgba(0, 0, 0, 0.08);
        }

        .product-icon {
            font-size: 2.5rem;
            margin-bottom: 12px;
        }

        .product-name {
            font-weight: 700;
            font-size: 1.05rem;
        }

        .product-description {
            color: #64748B;
            font-size: 0.9rem;
            min-height: 42px;
        }

        .product-price {
            font-weight: 700;
            color: #2563EB;
            font-size: 1.1rem;
        }

        .primary-btn {
            background-color: #2563EB;
            color: white;
            border: none;
            border-radius: 8px;
            padding: 10px 16px;
            font-weight: 600;
        }

        .primary-btn:hover {
            background-color: #1D4ED8;
            color: white;
        }

        .cart-card {
            background: #FFFFFF;
            border: 1px solid #E5E7EB;
            border-radius: 12px;
            padding: 24px;
            position: sticky;
            top: 20px;
        }

        .cart-item {
            border-bottom: 1px solid #E5E7EB;
            padding: 14px 0;
        }

        .quantity-btn {
            border: 1px solid #CBD5E1;
            background: white;
            border-radius: 6px;
            width: 30px;
            height: 30px;
            font-weight: 700;
        }

        .quantity-btn:hover {
            background: #F1F5F9;
        }

        .remove-btn {
            color: #DC2626;
            border: none;
            background: none;
            font-size: 0.85rem;
        }

        .cart-total {
            font-size: 1.25rem;
            font-weight: 700;
        }

        .empty-cart {
            color: #64748B;
            text-align: center;
            padding: 25px 0;
        }

        .secondary-btn {
            background: #E2E8F0;
            color: #1E293B;
            border: none;
            border-radius: 8px;
            padding: 10px 16px;
            font-weight: 600;
        }

        .secondary-btn:hover {
            background: #CBD5E1;
        }
    </style>
</head>

<body>

    <!-- Navigation -->
    <nav class="navbar navbar-expand-lg">
        <div class="container">
            <a href="/account" class="brand">QuickOrder</a>

            <div class="d-flex align-items-center gap-3">
                <span class="text-muted">
                    ${user.getFirstName()} ${user.getLastName()}
                </span>
                <a href="/" class="btn btn-outline-secondary btn-sm">
                    Log Out
                </a>
            </div>
        </div>
    </nav>

    <main class="page-container">

        <!-- Welcome section -->
        <section class="welcome-section">
            <p class="text-primary fw-semibold mb-2">NEW ORDER</p>
            <h1>What would you like today?</h1>
            <div class="account-card">
                    <h2>Current Order</h2>

                    <p id="orderNumber" data-order-id="${order.getOrderId()}">
                        Order Number: #${order.getOrderId()}
                    </p>

                    <p> Order Date: ${order.getOrderDate().format(DateTimeFormatter.ofPattern("MMM dd, yyyy hh:mm a"))}</p>

                    <p>Total: $${order.getTotalAmount()}</p>
            </div>
        </section>

        <div class="row g-4">

            <!-- Product catalog -->
            <section class="col-lg-8">
                <h2 class="section-title">Explore Our Products</h2>

                <div class="row g-3" id="productCatalog">

                    <!-- Product 1 -->
                    <div class="col-md-6">
                        <div class="product-card">
                            <div class="product-icon">🍔</div>
                            <h3 class="product-name">Classic Burger</h3>
                            <p class="product-description">
                                Beef patty, lettuce, tomato, and our special sauce.
                            </p>
                            <div class="d-flex justify-content-between align-items-center mt-3">
                                <span class="product-price">$8.99</span>
                                <button class="primary-btn add-product"
                                    data-id="1"
                                    data-name="Classic Burger"
                                    data-description="Beef patty, lettuce, tomato, and our special sauce."
                                    data-price="8.99">
                                    Add to Order
                                </button>
                            </div>
                        </div>
                    </div>

                    <!-- Product 2 -->
                    <div class="col-md-6">
                        <div class="product-card">
                            <div class="product-icon">🍕</div>
                            <h3 class="product-name">Pepperoni Pizza</h3>
                            <p class="product-description">
                                Freshly baked pizza with mozzarella and pepperoni.
                            </p>
                            <div class="d-flex justify-content-between align-items-center mt-3">
                                <span class="product-price">$12.50</span>
                                <button class="primary-btn add-product"
                                    data-id="2"
                                    data-name="Pepperoni Pizza"
                                    data-description="Mozzarella cheese and pepperoni."
                                    data-price="12.50">
                                    Add to Order
                                </button>
                            </div>
                        </div>
                    </div>

                    <!-- Product 3 -->
                    <div class="col-md-6">
                        <div class="product-card">
                            <div class="product-icon">🥗</div>
                            <h3 class="product-name">Garden Salad</h3>
                            <p class="product-description">
                                Fresh greens, tomatoes, cucumber, and house dressing.
                            </p>
                            <div class="d-flex justify-content-between align-items-center mt-3">
                                <span class="product-price">$7.25</span>
                                <button class="primary-btn add-product"
                                    data-id="3"
                                    data-name="Garden Salad"
                                    data-description="Fresh greens, tomatoes, cucumber, and house dressing."
                                    data-price="7.25">
                                    Add to Order
                                </button>
                            </div>
                        </div>
                    </div>

                    <!-- Product 4 -->
                    <div class="col-md-6">
                        <div class="product-card">
                            <div class="product-icon">🥤</div>
                            <h3 class="product-name">Soft Drink</h3>
                            <p class="product-description">
                                Your choice of a refreshing cold soft drink.
                            </p>
                            <div class="d-flex justify-content-between align-items-center mt-3">
                                <span class="product-price">$2.50</span>
                                <button class="primary-btn add-product"
                                    data-id="4"
                                    data-name="Soft Drink"
                                    data-description="Refreshing cold soft drink."
                                    data-price="2.50">
                                    Add to Order
                                </button>
                            </div>
                        </div>
                    </div>

                </div>
            </section>

            <!-- Shopping cart -->
            <aside class="col-lg-4">
                <div class="cart-card">
                    <div class="d-flex justify-content-between align-items-center mb-3">
                        <h2 class="section-title mb-0">Your Order</h2>
                        <span class="badge rounded-pill text-bg-primary" id="cartCount">0</span>
                    </div>

                    <div id="cartItems">
                        <div class="empty-cart">
                            <div class="fs-1 mb-2">🛒</div>
                            <p class="mb-0">Your order is empty.</p>
                            <small>Select a product to get started.</small>
                        </div>
                    </div>

                    <div class="d-flex justify-content-between mt-3 pt-3 border-top">
                        <span class="fw-semibold">Total</span>
                        <span class="cart-total" id="cartTotal">$0.00</span>
                    </div>

                    <button class="primary-btn w-100 mt-2"
                        id="placeOrderBtn"
                        disabled>
                        Place Order
                    </button>

                    <form action="/orders/${order.getOrderId()}/cancel" method="POST">
                         <button type="submit" class="primary-btn w-100 mt-2">
                            Cancel Order
                        </button>
                    </form>

                    <p class="text-muted text-center mt-3 mb-0 small">
                        Review your items before placing your order.
                    </p>
                </div>
            </aside>

        </div>
    </main>

    <script>
        const cart = [];

        const cartItems = document.getElementById("cartItems");
        const cartCount = document.getElementById("cartCount");
        const cartTotal = document.getElementById("cartTotal");
        const placeOrderBtn = document.getElementById("placeOrderBtn");
        const orderNumber = document.getElementById("orderNumber");
        const orderId = Number(orderNumber.dataset.orderId);

        // Add a product to the cart
        document.querySelectorAll(".add-product").forEach(button => {
            button.addEventListener("click", function () {
                const id = Number(this.dataset.id);

                const existingItem = cart.find(item => item.id === id);

                if (existingItem) {
                    existingItem.quantity++;
                } else {
                    cart.push({
                        id: id,
                        itemName: this.dataset.name,
                        itemDescription: this.dataset.description,
                        itemPrice: Number(this.dataset.price),
                        quantity: 1
                    });
                }

                updateCart();
            });
        });

        // Change product quantity
        function changeQuantity(id, amount) {
            const item = cart.find(product => product.id === id);

            if (!item) return;

            item.quantity += amount;

            if (item.quantity <= 0) {
                removeItem(id);
                return;
            }

            updateCart();
        }

        // Remove a product
        function removeItem(id) {
            const index = cart.findIndex(item => item.id === id);

            if (index !== -1) {
                cart.splice(index, 1);
            }

            updateCart();
        }

        // Update the cart display and total
        function updateCart() {
            cartItems.innerHTML = "";

            let total = 0;
            let itemCount = 0;

            if (cart.length === 0) {
                cartItems.innerHTML = `
                    <div class="empty-cart">
                        <div class="fs-1 mb-2">🛒</div>
                        <p class="mb-0">Your order is empty.</p>
                        <small>Select a product to get started.</small>
                    </div>
                `;
            }

            cart.forEach(item => {
                const itemTotal = item.itemPrice * item.quantity;

                total += itemTotal;
                itemCount += item.quantity;

                const div = document.createElement("div");
                div.className = "cart-item";

                const name = document.createElement("div");
                name.className = "fw-semibold";
                name.textContent = item.itemName;

                const price = document.createElement("small");
                price.className = "text-muted";
                price.textContent = "$" + item.itemPrice.toFixed(2) + " each";

                const controls = document.createElement("div");
                controls.className = "d-flex justify-content-between align-items-center mt-2";

                const quantityControls = document.createElement("div");
                quantityControls.className = "d-flex align-items-center gap-2";

                const minus = document.createElement("button");
                minus.className = "quantity-btn";
                minus.textContent = "-";
                minus.addEventListener("click", () => changeQuantity(item.id, -1));

                const quantity = document.createElement("span");
                quantity.textContent = item.quantity;

                const plus = document.createElement("button");
                plus.className = "quantity-btn";
                plus.textContent = "+";
                plus.addEventListener("click", () => changeQuantity(item.id, 1));

                quantityControls.append(minus, quantity, plus);

                const subtotal = document.createElement("span");
                subtotal.className = "fw-semibold";
                subtotal.textContent = "$" + itemTotal.toFixed(2);

                controls.append(quantityControls, subtotal);

                const remove = document.createElement("button");
                remove.className = "remove-btn mt-2";
                remove.textContent = "Remove";
                remove.addEventListener("click", () => removeItem(item.id));

                div.append(name, price, controls, remove);
                cartItems.appendChild(div);
            });

            cartCount.textContent = itemCount;
            cartTotal.textContent = "$" + total.toFixed(2);
            placeOrderBtn.disabled = cart.length === 0;
        }

        // Submit the order
        placeOrderBtn.addEventListener("click", async function () {
            if (cart.length === 0) return;

            const order = {
                items: cart.map(item => ({
                    itemName: item.itemName,
                    itemDescription: item.itemDescription,
                    itemPrice: item.itemPrice,
                    quantity: item.quantity,
                    total: Number((item.itemPrice * item.quantity).toFixed(2))
                })),
                totalAmount: Number(
                    cart.reduce((sum, item) =>
                        sum + item.itemPrice * item.quantity, 0
                    ).toFixed(2)
                )
            };

            placeOrderBtn.disabled = true;
            placeOrderBtn.textContent = "Placing Order...";

            try {
                const response = await fetch("/orders/" + orderId + "/items", {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify(order)
                });

                if (!response.ok) {
                    throw new Error("Unable to place your order.");
                }

                const result = await response.json();
                window.location.href = "/orders/" + result.orderId;

                

            } catch (error) {
                alert(error.message);
                placeOrderBtn.disabled = false;
                placeOrderBtn.textContent = "Place Order";
            }
        });
    </script>

</body>
</html>
