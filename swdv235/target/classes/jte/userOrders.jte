
@import java.util.List
@import edu.cwi.data.Order
@import edu.cwi.data.User
@import java.time.format.DateTimeFormatter

@param User user
@param List<Order> orders

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Orders</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

    <nav class="navbar navbar-dark bg-dark px-4">
        <a class="navbar-brand" href="/account">My Online Store</a>

        <a href="/" class="btn btn-outline-light">
            Logout
        </a>
    </nav>

    <div class="container mt-5">

        <h2>My Orders</h2>

        <p class="text-muted">
            Welcome, ${user.getFirstName()}!
        </p>

        <a href="/account" class="btn btn-outline-primary mb-3">
            &larr; Back to Account
        </a>

        <p>
            You have placed
            <strong>${orders.size()}</strong> order(s).
        </p>

        @if(orders.isEmpty())

            <div class="alert alert-info">
                You haven't placed any orders yet.
            </div>

        @else

            <div class="card shadow-sm">
                <div class="card-body">

                    <table class="table table-hover">

                        <thead>
                            <tr>
                                <th>Order Number</th>
                                <th>Order Date</th>
                                <th>Total Amount</th>
                                <th>Actions</th>
                            </tr>
                        </thead>

                        <tbody>

                            @for(Order order : orders)

                                <tr>
                                    <td>#${order.getOrderId()}</td>
                                    <td>${order.getOrderDate().format(
                                    DateTimeFormatter.ofPattern("MMM dd, yyyy hh:mm a"))}</td>
                                    <td>$${order.getTotalAmount()}</td>
                                    <td><a href="/orders/${order.getOrderId()}/details"class="btn btn-outline-primary btn-sm">
                                            View Details
                                            </a>
                                    </td>
                                </tr>

                            @endfor

                        </tbody>

                    </table>

                </div>
            </div>

        @endif

    </div>

</body>
</html>
