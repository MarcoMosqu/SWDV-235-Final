
@import java.util.List
@import edu.cwi.data.Order
@import edu.cwi.data.OrderItem
@import java.time.format.DateTimeFormatter

@param Order order
@param List<OrderItem> items

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Order Details</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

    <!-- Navigation -->
    <nav class="navbar navbar-dark bg-dark px-4">

        <a class="navbar-brand" href="/account">
            My Online Store
        </a>

        <a href="/" class="btn btn-outline-light">
            Logout
        </a>

    </nav>

    <div class="container mt-5 mb-5">

        <!-- Page Header -->
        <div class="d-flex justify-content-between align-items-center mb-4">

            <div>
                <h2>Order Details</h2>

                <p class="text-muted mb-0">
                    Review the information about your order.
                </p>
            </div>

            <a href="/orders/my-orders"
               class="btn btn-outline-primary">
                &larr; Back to My Orders
            </a>

        </div>

        <!-- Order Information -->
        <div class="card shadow-sm mb-4">

            <div class="card-header bg-white">
                <h5 class="mb-0">Order Information</h5>
            </div>

            <div class="card-body">

                <div class="row">

                    <div class="col-md-4 mb-3">

                        <small class="text-muted">
                            Order Number
                        </small>

                        <h5>
                            #${order.getOrderId()}
                        </h5>

                    </div>

                    <div class="col-md-4 mb-3">

                        <small class="text-muted">
                            Order Date
                        </small>

                        <h5>
                            ${order.getOrderDate().format(
                                DateTimeFormatter.ofPattern("MMM dd, yyyy hh:mm a"))}
                        </h5>

                    </div>

                    <div class="col-md-4 mb-3">

                        <small class="text-muted">
                            Total Amount
                        </small>

                        <h5 class="text-success">
                            $${order.getTotalAmount()}
                        </h5>

                    </div>

                </div>

            </div>

        </div>

        <!-- Order Items -->
        <div class="card shadow-sm">

            <div class="card-header bg-white">

                <h5 class="mb-0">
                    Purchased Items
                </h5>

            </div>

            <div class="card-body">

                @if(items.isEmpty())

                    <div class="alert alert-info mb-0">
                        No items were found for this order.
                    </div>

                @else

                    <div class="table-responsive">

                        <table class="table table-hover align-middle">

                            <thead class="table-light">

                                <tr>
                                    <th>Item</th>
                                    <th>Description</th>
                                    <th>Unit Price</th>
                                    <th>Quantity</th>
                                    <th>Subtotal</th>
                                </tr>

                            </thead>

                            <tbody>

                                @for(OrderItem item : items)

                                    <tr>

                                        <td>
                                            <strong>
                                                ${item.getItemName()}
                                            </strong>
                                        </td>

                                        <td>
                                            ${item.getItemDescription()}
                                        </td>

                                        <td>
                                            $${item.getItemPrice()}
                                        </td>

                                        <td>
                                            ${item.getQuantity()}
                                        </td>

                                        <td>
                                            <strong>
                                                $${item.getTotal()}
                                            </strong>
                                        </td>

                                    </tr>

                                @endfor

                            </tbody>

                            <tfoot class="table-light">

                                <tr>

                                    <td colspan="4" class="text-end">
                                        <strong>Order Total:</strong>
                                    </td>

                                    <td>
                                        <strong class="text-success">
                                            $${order.getTotalAmount()}
                                        </strong>
                                    </td>

                                </tr>

                            </tfoot>

                        </table>

                    </div>

                @endif

            </div>

        </div>

        <!-- Bottom Navigation -->
        <div class="mt-4">

            <a href="/orders/my-orders"
               class="btn btn-primary">
                Back to My Orders
            </a>

            <a href="/account"
               class="btn btn-outline-secondary">
                Back to Account
            </a>

        </div>

    </div>

</body>
</html>
