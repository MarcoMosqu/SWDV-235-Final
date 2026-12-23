package gg.jte.generated.ondemand.jte;
import java.util.List;
import edu.cwi.data.Order;
import edu.cwi.data.OrderItem;
import java.time.format.DateTimeFormatter;
@SuppressWarnings("unchecked")
public final class JteorderDetailsGenerated {
	public static final String JTE_NAME = "jte/orderDetails.jte";
	public static final int[] JTE_LINE_INFO = {1,1,2,3,4,6,6,6,6,24,24,39,57,75,75,75,87,88,88,88,100,100,100,111,124,124,130,130,150,150,156,156,156,161,161,161,165,165,165,169,169,169,174,174,174,180,180,194,194,194,206,206,212,231,231,231,6,7,7,7,7};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, Order order, List<OrderItem> items) {
		jteOutput.writeContent("\r\n<!DOCTYPE html>\r\n<html lang=\"en\">\r\n\r\n<head>\r\n    <meta charset=\"UTF-8\">\r\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\r\n\r\n    <title>Order Details</title>\r\n\r\n    <link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css\"\r\n          rel=\"stylesheet\">\r\n</head>\r\n\r\n<body class=\"bg-light\">\r\n\r\n    ");
		jteOutput.writeContent("\r\n    <nav class=\"navbar navbar-dark bg-dark px-4\">\r\n\r\n        <a class=\"navbar-brand\" href=\"/account\">\r\n            My Online Store\r\n        </a>\r\n\r\n        <a href=\"/\" class=\"btn btn-outline-light\">\r\n            Logout\r\n        </a>\r\n\r\n    </nav>\r\n\r\n    <div class=\"container mt-5 mb-5\">\r\n\r\n        ");
		jteOutput.writeContent("\r\n        <div class=\"d-flex justify-content-between align-items-center mb-4\">\r\n\r\n            <div>\r\n                <h2>Order Details</h2>\r\n\r\n                <p class=\"text-muted mb-0\">\r\n                    Review the information about your order.\r\n                </p>\r\n            </div>\r\n\r\n            <a href=\"/orders/my-orders\"\r\n               class=\"btn btn-outline-primary\">\r\n                &larr; Back to My Orders\r\n            </a>\r\n\r\n        </div>\r\n\r\n        ");
		jteOutput.writeContent("\r\n        <div class=\"card shadow-sm mb-4\">\r\n\r\n            <div class=\"card-header bg-white\">\r\n                <h5 class=\"mb-0\">Order Information</h5>\r\n            </div>\r\n\r\n            <div class=\"card-body\">\r\n\r\n                <div class=\"row\">\r\n\r\n                    <div class=\"col-md-4 mb-3\">\r\n\r\n                        <small class=\"text-muted\">\r\n                            Order Number\r\n                        </small>\r\n\r\n                        <h5>\r\n                            #");
		jteOutput.setContext("h5", null);
		jteOutput.writeUserContent(order.getOrderId());
		jteOutput.writeContent("\r\n                        </h5>\r\n\r\n                    </div>\r\n\r\n                    <div class=\"col-md-4 mb-3\">\r\n\r\n                        <small class=\"text-muted\">\r\n                            Order Date\r\n                        </small>\r\n\r\n                        <h5>\r\n                            ");
		jteOutput.setContext("h5", null);
		jteOutput.writeUserContent(order.getOrderDate().format(
                                DateTimeFormatter.ofPattern("MMM dd, yyyy hh:mm a")));
		jteOutput.writeContent("\r\n                        </h5>\r\n\r\n                    </div>\r\n\r\n                    <div class=\"col-md-4 mb-3\">\r\n\r\n                        <small class=\"text-muted\">\r\n                            Total Amount\r\n                        </small>\r\n\r\n                        <h5 class=\"text-success\">\r\n                            $");
		jteOutput.setContext("h5", null);
		jteOutput.writeUserContent(order.getTotalAmount());
		jteOutput.writeContent("\r\n                        </h5>\r\n\r\n                    </div>\r\n\r\n                </div>\r\n\r\n            </div>\r\n\r\n        </div>\r\n\r\n        ");
		jteOutput.writeContent("\r\n        <div class=\"card shadow-sm\">\r\n\r\n            <div class=\"card-header bg-white\">\r\n\r\n                <h5 class=\"mb-0\">\r\n                    Purchased Items\r\n                </h5>\r\n\r\n            </div>\r\n\r\n            <div class=\"card-body\">\r\n\r\n                ");
		if (items.isEmpty()) {
			jteOutput.writeContent("\r\n\r\n                    <div class=\"alert alert-info mb-0\">\r\n                        No items were found for this order.\r\n                    </div>\r\n\r\n                ");
		} else {
			jteOutput.writeContent("\r\n\r\n                    <div class=\"table-responsive\">\r\n\r\n                        <table class=\"table table-hover align-middle\">\r\n\r\n                            <thead class=\"table-light\">\r\n\r\n                                <tr>\r\n                                    <th>Item</th>\r\n                                    <th>Description</th>\r\n                                    <th>Unit Price</th>\r\n                                    <th>Quantity</th>\r\n                                    <th>Subtotal</th>\r\n                                </tr>\r\n\r\n                            </thead>\r\n\r\n                            <tbody>\r\n\r\n                                ");
			for (OrderItem item : items) {
				jteOutput.writeContent("\r\n\r\n                                    <tr>\r\n\r\n                                        <td>\r\n                                            <strong>\r\n                                                ");
				jteOutput.setContext("strong", null);
				jteOutput.writeUserContent(item.getItemName());
				jteOutput.writeContent("\r\n                                            </strong>\r\n                                        </td>\r\n\r\n                                        <td>\r\n                                            ");
				jteOutput.setContext("td", null);
				jteOutput.writeUserContent(item.getItemDescription());
				jteOutput.writeContent("\r\n                                        </td>\r\n\r\n                                        <td>\r\n                                            $");
				jteOutput.setContext("td", null);
				jteOutput.writeUserContent(item.getItemPrice());
				jteOutput.writeContent("\r\n                                        </td>\r\n\r\n                                        <td>\r\n                                            ");
				jteOutput.setContext("td", null);
				jteOutput.writeUserContent(item.getQuantity());
				jteOutput.writeContent("\r\n                                        </td>\r\n\r\n                                        <td>\r\n                                            <strong>\r\n                                                $");
				jteOutput.setContext("strong", null);
				jteOutput.writeUserContent(item.getTotal());
				jteOutput.writeContent("\r\n                                            </strong>\r\n                                        </td>\r\n\r\n                                    </tr>\r\n\r\n                                ");
			}
			jteOutput.writeContent("\r\n\r\n                            </tbody>\r\n\r\n                            <tfoot class=\"table-light\">\r\n\r\n                                <tr>\r\n\r\n                                    <td colspan=\"4\" class=\"text-end\">\r\n                                        <strong>Order Total:</strong>\r\n                                    </td>\r\n\r\n                                    <td>\r\n                                        <strong class=\"text-success\">\r\n                                            $");
			jteOutput.setContext("strong", null);
			jteOutput.writeUserContent(order.getTotalAmount());
			jteOutput.writeContent("\r\n                                        </strong>\r\n                                    </td>\r\n\r\n                                </tr>\r\n\r\n                            </tfoot>\r\n\r\n                        </table>\r\n\r\n                    </div>\r\n\r\n                ");
		}
		jteOutput.writeContent("\r\n\r\n            </div>\r\n\r\n        </div>\r\n\r\n        ");
		jteOutput.writeContent("\r\n        <div class=\"mt-4\">\r\n\r\n            <a href=\"/orders/my-orders\"\r\n               class=\"btn btn-primary\">\r\n                Back to My Orders\r\n            </a>\r\n\r\n            <a href=\"/account\"\r\n               class=\"btn btn-outline-secondary\">\r\n                Back to Account\r\n            </a>\r\n\r\n        </div>\r\n\r\n    </div>\r\n\r\n</body>\r\n</html>\r\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		Order order = (Order)params.get("order");
		List<OrderItem> items = (List<OrderItem>)params.get("items");
		render(jteOutput, jteHtmlInterceptor, order, items);
	}
}
