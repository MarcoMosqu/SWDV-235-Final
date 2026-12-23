
@import java.util.List
@import edu.cwi.data.Order
@import edu.cwi.data.OrderItem

@param Order order
@param List<OrderItem> items

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>QuickOrder - Manage Order</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <style>
        body {
            font-family: Arial, sans-serif;
            background: linear-gradient(135deg, #eff6ff, #dbeafe);
            min-height: 100vh;
            padding: 35px 15px;
        }

        .order-container {
            background: white;
            width: 100%;
            max-width: 950px;
            margin: auto;
            padding: 35px;
            border-radius: 15px;
            box-shadow: 0 8px 25px rgba(0, 0, 0, 0.1);
        }

        .logo {
            font-size: 28px;
            font-weight: bold;
            color: #2563eb;
        }

        .welcome {
            color: #1e293b;
            font-size: 25px;
            margin-top: 15px;
        }

        .description {
            color: #64748b;
            font-size: 14px;
        }

        .item-card,
        .product-card {
            border: 1px solid #e2e8f0;
            border-radius: 10px;
            padding: 20px;
            margin-bottom: 15px;
        }

        .item-name,
        .product-name {
            color: #1e293b;
            font-size: 17px;
            font-weight: bold;
        }

        .item-description,
        .product-description {
            color: #64748b;
            font-size: 14px;
            margin-top: 5px;
        }

        .item-price {
            color: #334155;
            font-size: 14px;
        }

        .item-total,
        .product-price {
            color: #2563eb;
            font-weight: bold;
        }

        .product-price {
            font-size: 16px;
        }

        .btn-primary {
            background-color: #2563eb;
            border-color: #2563eb;
        }

        .btn-primary:hover {
            background-color: #1d4ed8;
            border-color: #1d4ed8;
        }

        .order-total,
        .cart-container {
            background: #eff6ff;
            border-radius: 10px;
            padding: 20px;
        }

        .quantity-controls {
            display: flex;
            align-items: center;
            gap: 8px;
        }

        .quantity-value {
            min-width: 25px;
            text-align: center;
            font-weight: bold;
        }

        .quantity-input {
            max-width: 85px;
        }

        .footer {
            font-size: 12px;
            color: #94a3b8;
            margin-top: 25px;
        }
    </style>
</head>

<body>

<div class="order-container"
     id="orderPage"
     data-order-id="${order.getOrderId()}">

    <!-- Page Header -->
    <div class="text-center mb-4">

        <div class="logo">QuickOrder 🛒</div>

        <h1 class="welcome">Manage Your Order</h1>

        <p class="description">
            Add products, remove items, or change quantities.
            Your changes will be saved when you click Save Changes.
        </p>

        <span class="badge bg-primary">
            Order #${order.getOrderId()}
        </span>

    </div>

    <div id="message" class="alert d-none" role="alert"></div>

    <!-- Existing Database Items
         JavaScript reads these values to initialize the temporary cart. -->
    <div id="existingItemsData" class="d-none">

        @for (OrderItem item : items)

            <div class="existing-item"
                 data-item-id="${item.getOrderItemId()}"
                 data-name="${item.getItemName()}"
                 data-description="${item.getItemDescription()}"
                 data-price="${item.getItemPrice()}"
                 data-quantity="${item.getQuantity()}">
            </div>

        @endfor

    </div>

    <!-- Temporary Cart -->
    <h5 class="mb-3">Your Order Items</h5>

    <div class="cart-container">

        <div id="cartItems">

            <p class="text-muted mb-0">Loading your order...</p>

        </div>

        <hr>

        <div class="d-flex justify-content-between align-items-center">

            <strong>Order Total</strong>

            <h4 class="text-primary mb-0" id="cartTotal">
                $0.00
            </h4>

        </div>

        <div class="d-flex flex-wrap gap-2 mt-4">

            <button type="button"
                    id="saveChangesBtn"
                    class="btn btn-success flex-grow-1"
                    disabled>
                Save Changes
            </button>

            <button type="button"
                    id="cancelChangesBtn"
                    class="btn btn-outline-secondary">
                Cancel Changes
            </button>

        </div>

        <p class="description mt-3 mb-0">
            Changes are temporary until you click Save Changes.
        </p>

    </div>

    <hr class="my-4">

    <!-- Product Catalog -->
    <div class="mb-4">

        <h5 class="mb-2">Add More Products</h5>

        <p class="description">
            Select products to add to your current order.
        </p>

        <div class="row">

            <!-- Classic Burger -->
            <div class="col-md-6">
                <div class="product-card h-100">

                    <div class="product-name">Classic Burger</div>

                    <div class="product-description">
                        Beef patty, lettuce, tomato, and our special sauce.
                    </div>

                    <div class="product-price mt-3">$8.99</div>

                    <div class="d-flex align-items-center gap-2 mt-3">

                        <input type="number"
                               class="form-control quantity-input"
                               min="1"
                               value="1"
                               id="quantity-1">

                        <button type="button"
                                class="btn btn-primary btn-sm add-product"
                                data-id="1"
                                data-name="Classic Burger"
                                data-description="Beef patty, lettuce, tomato, and our special sauce."
                                data-price="8.99">
                            Add
                        </button>

                    </div>

                </div>
            </div>

            <!-- Pepperoni Pizza -->
            <div class="col-md-6">
                <div class="product-card h-100">

                    <div class="product-name">Pepperoni Pizza</div>

                    <div class="product-description">
                        Mozzarella cheese and pepperoni.
                    </div>

                    <div class="product-price mt-3">$12.50</div>

                    <div class="d-flex align-items-center gap-2 mt-3">

                        <input type="number"
                               class="form-control quantity-input"
                               min="1"
                               value="1"
                               id="quantity-2">

                        <button type="button"
                                class="btn btn-primary btn-sm add-product"
                                data-id="2"
                                data-name="Pepperoni Pizza"
                                data-description="Mozzarella cheese and pepperoni."
                                data-price="12.50">
                            Add
                        </button>

                    </div>

                </div>
            </div>

            <!-- Garden Salad -->
            <div class="col-md-6">
                <div class="product-card h-100">

                    <div class="product-name">Garden Salad</div>

                    <div class="product-description">
                        Fresh greens, tomatoes, cucumber, and house dressing.
                    </div>

                    <div class="product-price mt-3">$7.25</div>

                    <div class="d-flex align-items-center gap-2 mt-3">

                        <input type="number"
                               class="form-control quantity-input"
                               min="1"
                               value="1"
                               id="quantity-3">

                        <button type="button"
                                class="btn btn-primary btn-sm add-product"
                                data-id="3"
                                data-name="Garden Salad"
                                data-description="Fresh greens, tomatoes, cucumber, and house dressing."
                                data-price="7.25">
                            Add
                        </button>

                    </div>

                </div>
            </div>

            <!-- Soft Drink -->
            <div class="col-md-6">
                <div class="product-card h-100">

                    <div class="product-name">Soft Drink</div>

                    <div class="product-description">
                        Refreshing cold soft drink.
                    </div>

                    <div class="product-price mt-3">$2.50</div>

                    <div class="d-flex align-items-center gap-2 mt-3">

                        <input type="number"
                               class="form-control quantity-input"
                               min="1"
                               value="1"
                               id="quantity-4">

                        <button type="button"
                                class="btn btn-primary btn-sm add-product"
                                data-id="4"
                                data-name="Soft Drink"
                                data-description="Refreshing cold soft drink."
                                data-price="2.50">
                            Add
                        </button>

                    </div>

                </div>
            </div>

        </div>

    </div>

    <!-- Navigation -->
    <div class="d-flex justify-content-between align-items-center mt-4 flex-wrap gap-2">

        <a href="/account" class="btn btn-outline-secondary">
            Back to Account
        </a>

        <a href="/orders/my-orders" class="btn btn-primary">
            Back to My Orders
        </a>

    </div>

    <div class="footer text-center">
        © 2026 QuickOrder. All rights reserved.
    </div>

</div>

<script>

    const orderPage = document.getElementById("orderPage");
    const orderId = Number(orderPage.dataset.orderId);

    const cartItems = document.getElementById("cartItems");
    const cartTotal = document.getElementById("cartTotal");

    const saveChangesBtn = document.getElementById("saveChangesBtn");
    const cancelChangesBtn = document.getElementById("cancelChangesBtn");

    const message = document.getElementById("message");

    // The temporary cart contains BOTH existing and new products.
    const cart = [];

    let hasChanges = false;

    // Initialize the cart using the existing database items.
    document.querySelectorAll(".existing-item").forEach(function(element) {

        cart.push({

            orderItemId: Number(element.dataset.itemId),

            itemName: element.dataset.name,

            itemDescription: element.dataset.description,

            itemPrice: Number(element.dataset.price),

            quantity: Number(element.dataset.quantity)

        });

    });

    // Display messages.
    function showMessage(text, type) {

        message.textContent = text;

        message.className = "alert alert-" + type;

        message.classList.remove("d-none");

    }

    // Mark the temporary cart as changed.
    function markAsChanged() {

        hasChanges = true;

        saveChangesBtn.disabled = false;

    }

    // Calculate the complete cart total.
    function calculateTotal() {

        return cart.reduce(function(total, item) {

            return total + (item.itemPrice * item.quantity);

        }, 0);

    }

    // Render the complete temporary cart.
    function renderCart() {

        cartItems.replaceChildren();

        if (cart.length === 0) {

            const emptyMessage = document.createElement("p");

            emptyMessage.className = "text-muted mb-0";

            emptyMessage.textContent =
                "Your cart is empty. Add products from the catalog below.";

            cartItems.appendChild(emptyMessage);

        }

        cart.forEach(function(item, index) {

            const card = document.createElement("div");

            card.className = "item-card";

            const row = document.createElement("div");

            row.className =
                "d-flex justify-content-between align-items-center flex-wrap gap-3";

            const details = document.createElement("div");

            details.className = "flex-grow-1";

            const name = document.createElement("div");

            name.className = "item-name";

            name.textContent = item.itemName;

            const description = document.createElement("div");

            description.className = "item-description";

            description.textContent = item.itemDescription;

            const price = document.createElement("div");

            price.className = "item-price mt-3";

            price.textContent =
                "Price: $" + item.itemPrice.toFixed(2);

            details.appendChild(name);
            details.appendChild(description);
            details.appendChild(price);

            const actions = document.createElement("div");

            actions.className = "text-end";

            const subtotal = document.createElement("div");

            subtotal.className = "item-total mb-3";

            subtotal.textContent =
                "$" + (item.itemPrice * item.quantity).toFixed(2);

            const controls = document.createElement("div");

            controls.className =
                "d-flex align-items-center justify-content-end gap-2";

            const minusButton = document.createElement("button");

            minusButton.type = "button";

            minusButton.className = "btn btn-outline-secondary btn-sm";

            minusButton.textContent = "−";

            minusButton.addEventListener("click", function() {

                changeQuantity(index, -1);

            });

            const quantity = document.createElement("span");

            quantity.className = "quantity-value";

            quantity.textContent = item.quantity;

            const plusButton = document.createElement("button");

            plusButton.type = "button";

            plusButton.className = "btn btn-outline-secondary btn-sm";

            plusButton.textContent = "+";

            plusButton.addEventListener("click", function() {

                changeQuantity(index, 1);

            });

            const removeButton = document.createElement("button");

            removeButton.type = "button";

            removeButton.className =
                "btn btn-outline-danger btn-sm ms-2";

            removeButton.textContent = "Delete";

            removeButton.addEventListener("click", function() {

                removeItem(index);

            });

            controls.appendChild(minusButton);
            controls.appendChild(quantity);
            controls.appendChild(plusButton);
            controls.appendChild(removeButton);

            actions.appendChild(subtotal);
            actions.appendChild(controls);

            row.appendChild(details);
            row.appendChild(actions);

            card.appendChild(row);

            cartItems.appendChild(card);

        });

        cartTotal.textContent = "$" + calculateTotal().toFixed(2);

        saveChangesBtn.disabled = !hasChanges;

    }

    // Change the quantity of an existing or new product.
    function changeQuantity(index, amount) {

        if (!cart[index]) {
            return;
        }

        const newQuantity = cart[index].quantity + amount;

        // Quantity cannot be zero or negative.
        if (newQuantity < 1) {
            showMessage(
                "Use the Delete button to remove a product.",
                "warning"
            );
            return;
        }

        cart[index].quantity = newQuantity;

        markAsChanged();

        renderCart();

    }

    // Remove a product from the temporary cart.
    function removeItem(index) {

        if (index < 0 || index >= cart.length) {
            return;
        }

        const removedName = cart[index].itemName;

        cart.splice(index, 1);

        markAsChanged();

        renderCart();

        showMessage(removedName + " removed from your temporary cart.", "info");

    }

    // Add products from the catalog.
    document.querySelectorAll(".add-product").forEach(function(button) {

        button.addEventListener("click", function() {

            const id = Number(button.dataset.id);

            const name = button.dataset.name;

            const description = button.dataset.description;

            const price = Number(button.dataset.price);

            const quantityInput =
                document.getElementById("quantity-" + id);

            const quantity = Number(quantityInput.value);

            if (!Number.isInteger(quantity) || quantity < 1) {

                showMessage("Please enter a valid quantity.", "warning");

                return;

            }

            // If the product is already in the cart, increase its quantity.
            const existingProduct = cart.find(function(item) {

                return item.itemName === name;

            });

            if (existingProduct) {

                existingProduct.quantity += quantity;

            } else {

                cart.push({

                    orderItemId: null,

                    itemName: name,

                    itemDescription: description,

                    itemPrice: price,

                    quantity: quantity

                });

            }

            quantityInput.value = 1;

            markAsChanged();

            renderCart();

            showMessage(name + " added to your temporary cart.", "success");

        });

    });

    // Save the complete temporary cart.
    saveChangesBtn.addEventListener("click", async function() {

        if (!hasChanges) {
            return;
        }

        const payload = {

            items: cart.map(function(item) {

                return {

                    orderItemId: item.orderItemId,

                    itemName: item.itemName,

                    itemDescription: item.itemDescription,

                    itemPrice: item.itemPrice,

                    quantity: item.quantity,

                    total: item.itemPrice * item.quantity

                };

            })

        };

        
saveChangesBtn.disabled = true;
cancelChangesBtn.disabled = true;

saveChangesBtn.textContent = "Saving Changes...";

try {

    const response = await fetch(
        "/orders/" + orderId + "/items",
        {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(payload)
        }
    );

    if (!response.ok) {

        let errorMessage = "Unable to save your order.";

        try {
            const errorData = await response.json();
            errorMessage = errorData.error || errorMessage;
        } catch (e) {
            // Keep the default error message.
        }

        showMessage(errorMessage, "danger");

        saveChangesBtn.disabled = false;
        cancelChangesBtn.disabled = false;
        saveChangesBtn.textContent = "Save Changes";

        return;
    }

    // Display confirmation before navigating.
    showMessage(
        "Your order was updated successfully! Redirecting...",
        "success"
    );

    setTimeout(function() {
        window.location.href = "/orders/" + orderId;
    }, 1200);

} catch (error) {

    console.error("Save error:", error);

    showMessage(
        "Something went wrong while saving your order.",
        "danger"
    );

    saveChangesBtn.disabled = false;
    cancelChangesBtn.disabled = false;
    saveChangesBtn.textContent = "Save Changes";

}

    });

    // Discard all temporary changes.
    cancelChangesBtn.addEventListener("click", function() {

        if (hasChanges) {

            const confirmed = confirm(
                "Discard all unsaved changes and restore your original order?"
            );

            if (!confirmed) {
                return;
            }

        }

        window.location.reload();

    });

    // Initial display.
    renderCart();

</script>

</body>
</html>
