package gg.jte.generated.ondemand.jte;
import java.util.List;
import edu.cwi.data.Order;
import edu.cwi.data.User;
import java.time.format.DateTimeFormatter;
@SuppressWarnings("unchecked")
public final class JteuserOrdersGenerated {
	public static final String JTE_NAME = "jte/userOrders.jte";
	public static final int[] JTE_LINE_INFO = {1,1,2,3,4,6,6,6,6,36,36,36,36,45,45,45,48,48,54,54,72,72,75,75,75,76,77,77,77,78,78,78,79,79,79,79,85,85,94,94,100,100,100,6,7,7,7,7};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, User user, List<Order> orders) {
		jteOutput.writeContent("\r\n<!DOCTYPE html>\r\n<html lang=\"en\">\r\n\r\n<head>\r\n    <meta charset=\"UTF-8\">\r\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\r\n    <title>My Orders</title>\r\n\r\n    <link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css\"\r\n          rel=\"stylesheet\">\r\n</head>\r\n\r\n<body class=\"bg-light\">\r\n\r\n    <nav class=\"navbar navbar-dark bg-dark px-4\">\r\n        <a class=\"navbar-brand\" href=\"/account\">My Online Store</a>\r\n\r\n        <a href=\"/\" class=\"btn btn-outline-light\">\r\n            Logout\r\n        </a>\r\n    </nav>\r\n\r\n    <div class=\"container mt-5\">\r\n\r\n        <h2>My Orders</h2>\r\n\r\n        <p class=\"text-muted\">\r\n            Welcome, ");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(user.getFirstName());
		jteOutput.writeContent("!\r\n        </p>\r\n\r\n        <a href=\"/account\" class=\"btn btn-outline-primary mb-3\">\r\n            &larr; Back to Account\r\n        </a>\r\n\r\n        <p>\r\n            You have placed\r\n            <strong>");
		jteOutput.setContext("strong", null);
		jteOutput.writeUserContent(orders.size());
		jteOutput.writeContent("</strong> order(s).\r\n        </p>\r\n\r\n        ");
		if (orders.isEmpty()) {
			jteOutput.writeContent("\r\n\r\n            <div class=\"alert alert-info\">\r\n                You haven't placed any orders yet.\r\n            </div>\r\n\r\n        ");
		} else {
			jteOutput.writeContent("\r\n\r\n            <div class=\"card shadow-sm\">\r\n                <div class=\"card-body\">\r\n\r\n                    <table class=\"table table-hover\">\r\n\r\n                        <thead>\r\n                            <tr>\r\n                                <th>Order Number</th>\r\n                                <th>Order Date</th>\r\n                                <th>Total Amount</th>\r\n                                <th>Actions</th>\r\n                            </tr>\r\n                        </thead>\r\n\r\n                        <tbody>\r\n\r\n                            ");
			for (Order order : orders) {
				jteOutput.writeContent("\r\n\r\n                                <tr>\r\n                                    <td>#");
				jteOutput.setContext("td", null);
				jteOutput.writeUserContent(order.getOrderId());
				jteOutput.writeContent("</td>\r\n                                    <td>");
				jteOutput.setContext("td", null);
				jteOutput.writeUserContent(order.getOrderDate().format(
                                    DateTimeFormatter.ofPattern("MMM dd, yyyy hh:mm a")));
				jteOutput.writeContent("</td>\r\n                                    <td>$");
				jteOutput.setContext("td", null);
				jteOutput.writeUserContent(order.getTotalAmount());
				jteOutput.writeContent("</td>\r\n                                    <td><a href=\"/orders/");
				jteOutput.setContext("a", "href");
				jteOutput.writeUserContent(order.getOrderId());
				jteOutput.setContext("a", null);
				jteOutput.writeContent("/details\"class=\"btn btn-outline-primary btn-sm\">\r\n                                            View Details\r\n                                            </a>\r\n                                    </td>\r\n                                </tr>\r\n\r\n                            ");
			}
			jteOutput.writeContent("\r\n\r\n                        </tbody>\r\n\r\n                    </table>\r\n\r\n                </div>\r\n            </div>\r\n\r\n        ");
		}
		jteOutput.writeContent("\r\n\r\n    </div>\r\n\r\n</body>\r\n</html>\r\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		User user = (User)params.get("user");
		List<Order> orders = (List<Order>)params.get("orders");
		render(jteOutput, jteHtmlInterceptor, user, orders);
	}
}
