
@import edu.cwi.data.User
@import edu.cwi.data.Order
@import edu.cwi.data.OrderItem
@import java.util.List
@import java.time.format.DateTimeFormatter

@param User user
@param Order order
@param List<OrderItem> items

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>QuickOrder - Order Summary</title>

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
            max-width: 850px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .receipt-card {
            background: white;
            border: 1px solid #E5E7EB;
            border-radius: 12px;
            padding: 35px;
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.04);
        }

        .success-icon {
            width: 65px;
            height: 65px;
            background: #DCFCE7;
            color: #15803D;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 2rem;
            margin: 0 auto 15px;
        }

        .receipt-header {
            text-align: center;
            margin-bottom: 30px;
        }

        .receipt-header h1 {
            font-weight: 700;
        }

        .order-details {
            background: #F8FAFC;
            border-radius: 10px;
            padding: 20px;
            margin-bottom: 30px;
        }

        .detail-label {
            color: #64748B;
            font-size: 0.85rem;
            margin-bottom: 4px;
        }

        .detail-value {
            font-weight: 600;
        }

        .section-title {
            font-size: 1.15rem;
            font-weight: 700;
            margin-bottom: 18px;
        }

        .table th {
            color: #64748B;
            font-size: 0.85rem;
            font-weight: 600;
        }

        .table td {
            vertical-align: middle;
        }

        .item-name {
            font-weight: 600;
        }

        .item-description {
            color: #64748B;
            font-size: 0.85rem;
        }

        .total-section {
            border-top: 2px dashed #CBD5E1;
            padding-top: 20px;
            margin-top: 20px;
        }

        .grand-total {
            color: #2563EB;
            font-size: 1.5rem;
            font-weight: 700;
        }

        .primary-btn {
            background: #2563EB;
            color: white;
            border: none;
            border-radius: 8px;
            padding: 11px 18px;
            font-weight: 600;
            text-decoration: none;
            display: inline-block;
            text-align: center;
        }

        .primary-btn:hover {
            background: #1D4ED8;
            color: white;
        }

        .secondary-btn {
            background: #E2E8F0;
            color: #1E293B;
            border: none;
            border-radius: 8px;
            padding: 11px 18px;
            font-weight: 600;
            text-decoration: none;
            display: inline-block;
            text-align: center;
        }

        .secondary-btn:hover {
            background: #CBD5E1;
            color: #1E293B;
        }

        @media (max-width: 576px) {
            .receipt-card {
                padding: 20px;
            }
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

        <div class="receipt-card">

            <!-- Confirmation -->
            <section class="receipt-header">
                <div class="success-icon">✓</div>

                <h1>Order Confirmed!</h1>

                <p class="text-muted">
                    Thank you for your order, ${user.getFirstName()}!
                    Here is your order summary.
                </p>
            </section>

            <!-- Order Information -->
            <section class="order-details">

                <div class="row g-3">

                    <div class="col-sm-6">
                        <p class="detail-label">Order Number</p>
                        <p class="detail-value">
                            #${order.getOrderId()}
                        </p>
                    </div>

                    <div class="col-sm-6">
                        <p class="detail-label">Order Date</p>
                        <p class="detail-value">
                            ${order.getOrderDate().format(DateTimeFormatter.ofPattern("MMM dd, yyyy hh:mm a"))}
                        </p>
                    </div>

                    <div class="col-sm-6">
                        <p class="detail-label">Customer</p>
                        <p class="detail-value">
                            ${user.getFirstName()} ${user.getLastName()}
                        </p>
                    </div>

                    <div class="col-sm-6">
                        <p class="detail-label">Order Status</p>
                        <span class="badge text-bg-success">Confirmed</span>
                    </div>

                </div>
            </section>

            <!-- Purchased Items -->
            <section>

                <h2 class="section-title">Order Details</h2>

                <div class="table-responsive">

                    <table class="table">
                        <thead>
                            <tr>
                                <th>Product</th>
                                <th class="text-center">Qty</th>
                                <th class="text-end">Price</th>
                                <th class="text-end">Subtotal</th>
                            </tr>
                        </thead>

                        <tbody>

                            @for (OrderItem item : items)
                                <tr>
                                    <td>
                                        <div class="item-name">
                                            ${item.getItemName()}
                                        </div>

                                        <div class="item-description">
                                            ${item.getItemDescription()}
                                        </div>
                                    </td>

                                    <td class="text-center">
                                        ${item.getQuantity()}
                                    </td>

                                    <td class="text-end">
                                        $${String.format("%.2f", item.getItemPrice())}
                                    </td>

                                    <td class="text-end fw-semibold">
                                        $${String.format("%.2f", item.getTotal())}
                                    </td>
                                </tr>
                            @endfor

                        </tbody>
                    </table>

                </div>

            </section>

            <!-- Order Total -->
            <section class="total-section">

                <div class="d-flex justify-content-between mb-2">
                    <span class="text-muted">Items</span>
                    <span>${items.size()}</span>
                </div>

                <div class="d-flex justify-content-between align-items-center">
                    <span class="fw-bold">Total Amount</span>

                    <span class="grand-total">
                        $${String.format("%.2f", order.getTotalAmount())}
                    </span>
                </div>

            </section>

            <!-- Actions -->
            <section class="mt-4">

                <div class="d-grid gap-2">

                    <a href="/account" class="primary-btn">
                        Create New Order
                    </a>

                    <a href="/orders/${order.getOrderId()}/edit"
                       class="secondary-btn">
                        Add or Edit Items
                    </a>

                    <a href="/"
                       class="text-center text-muted text-decoration-none mt-2">
                        Log Out
                    </a>

                </div>

            </section>

            <p class="text-center text-muted small mt-4 mb-0">
                Thank you for choosing QuickOrder!
            </p>

        </div>

    </main>

</body>
</html>
