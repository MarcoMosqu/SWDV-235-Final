
@import edu.cwi.data.User
@import edu.cwi.data.Order
@import java.util.List

@param User user
@param List<Order> orders
@param String currentOrderNumber
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Account - QuickOrder</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <style>
        body {
            min-height: 100vh;
            background: #f4f7fb;
            font-family: Arial, sans-serif;
            color: #1e293b;
        }

        .navbar {
            background: #ffffff;
            border-bottom: 1px solid #e5eaf1;
            padding: 16px 0;
        }

        .brand {
            color: #2563eb;
            font-size: 1.5rem;
            font-weight: 700;
            text-decoration: none;
        }

        .page-container {
            max-width: 1100px;
            margin: 45px auto;
            padding: 0 20px;
        }

        .welcome-section {
            margin-bottom: 30px;
        }

        .welcome-section h1 {
            font-size: 2rem;
            font-weight: 700;
        }

        .welcome-section p {
            color: #64748b;
        }

        .account-card {
            background: #ffffff;
            border: 1px solid #e5eaf1;
            border-radius: 12px;
            padding: 28px;
            height: 100%;
        }

        .section-title {
            font-size: 1.15rem;
            font-weight: 700;
            margin-bottom: 20px;
        }

        .info-label {
            color: #64748b;
            font-size: 0.85rem;
            margin-bottom: 5px;
        }

        .info-value {
            font-weight: 600;
            margin-bottom: 18px;
        }

        .order-number {
            color: #2563eb;
            font-size: 2rem;
            font-weight: 700;
        }

        .primary-btn {
            background: #2563eb;
            color: white;
            border: none;
            border-radius: 8px;
            padding: 12px 22px;
            font-weight: 600;
            text-decoration: none;
            display: inline-block;
            transition: background 0.2s;
        }

        .primary-btn:hover {
            background: #1d4ed8;
            color: white;
        }

        .secondary-btn {
            background: #eff6ff;
            color: #2563eb;
            border: 1px solid #bfdbfe;
            border-radius: 8px;
            padding: 10px 18px;
            font-weight: 600;
            text-decoration: none;
            display: inline-block;
        }

        .secondary-btn:hover {
            background: #dbeafe;
            color: #1d4ed8;
        }

        .account-link {
                        display: block;
                        width: fit-content;
                        background: none;
                        border: none;
                        padding: 0;
                        margin-top: 12px;
                        color: #2563EB;
                        text-decoration: none;
                        font: inherit;
                        cursor: pointer;
                    }

        .account-link:hover {
            text-decoration: underline;
        }

        .account-link:last-child {
            border-bottom: none;
        }

        .account-link:hover {
            color: #2563eb;
        }

        .footer {
            text-align: center;
            color: #94a3b8;
            padding: 30px 15px;
            font-size: 0.9rem;
        }
    </style>
</head>

<body>

<nav class="navbar">
    <div class="container d-flex justify-content-between align-items-center">
        <a href="/account" class="brand">QuickOrder</a>

        <a href="/" class="secondary-btn">Log Out</a>
    </div>
</nav>

<main class="page-container">

    <section class="welcome-section">
        <h1>Welcome, ${user.getFirstName()}!</h1>
        <p>Manage your account and keep track of your orders.</p>
    </section>

    <div class="row g-4">

        <!-- Customer information -->
        <div class="col-lg-7">
            <div class="account-card">
                <h2 class="section-title">Account Information</h2>

                <div class="row">
                    <div class="col-md-6">
                        <p class="info-label">First Name</p>
                        <p class="info-value">${user.getFirstName()}</p>
                    </div>

                    <div class="col-md-6">
                        <p class="info-label">Last Name</p>
                        <p class="info-value">${user.getLastName()}</p>
                    </div>

                    <div class="col-md-6">
                        <p class="info-label">Username</p>
                        <p class="info-value">${user.getUsername()}</p>
                    </div>

                    <div class="col-md-6">
                        <p class="info-label">Email Address</p>
                        <p class="info-value">${user.getEmail()}</p>
                    </div>
                </div>

                <a href="/account/edit" class="secondary-btn">
                    Edit Account
                </a>
            </div>
        </div>

    
        <!-- Current order -->
        <div class="col-lg-5">
            <div class="account-card">
                <h2 class="section-title">Current Order</h2>

                @if (currentOrderNumber != null && !currentOrderNumber.isBlank())
                    <p class="info-label">Your latest order number</p>
                    <p class="order-number">#${currentOrderNumber}</p>
                    <p class="text-muted">
                        Check your order details and status.
                    </p>
                    <a href="/orders/my-orders" class="secondary-btn">
                        View My Orders
                    </a>
                @else
                    <p class="text-muted">
                        You haven't placed an order yet.
                    </p>
                    <p>Ready to get started?</p>

                    <form action="/orders" method="post">
                        <button type="submit" class="account-link">
                             Create a New Order →
                        </button>
                    </form>
                @endif
            </div>
        </div>


        <!-- Order actions -->
        <div class="col-lg-7">
            <div class="account-card">
                <h2 class="section-title">My Orders</h2>

                <p class="text-muted">
                    View your previous orders and keep track of your purchases.
                </p>

                <a href="/orders/my-orders" class="account-link">
                    View Order History →
                </a>

                <form action="/orders" method="post">
                        <button type="submit" class="account-link">
                             Create a New Order →
                        </button>
                </form>
            </div>
        </div>

        <!-- Account shortcuts -->
        <div class="col-lg-5">
            <div class="account-card">
                <h2 class="section-title">Quick Links</h2>

                <a href="/account/edit" class="account-link">
                    Edit My Information →
                </a>

                <a href="/orders/my-orders" class="account-link">
                    My Orders →
                </a>

                <a href="/" class="account-link">
                    Log Out →
                </a>
            </div>
        </div>

    </div>
</main>

<footer class="footer">
    © 2026 QuickOrder. All rights reserved.
</footer>

</body>
</html>
