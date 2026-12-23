package gg.jte.generated.ondemand.jte;
import edu.cwi.data.User;
import edu.cwi.data.Order;
import edu.cwi.data.OrderItem;
import java.util.List;
import java.time.format.DateTimeFormatter;
@SuppressWarnings("unchecked")
public final class JteresumeOrderGenerated {
	public static final String JTE_NAME = "jte/resumeOrder.jte";
	public static final int[] JTE_LINE_INFO = {1,1,2,3,4,5,7,7,7,7,174,174,181,181,181,181,181,181,195,202,202,202,207,215,215,215,222,222,222,229,229,229,229,229,229,241,260,260,264,264,264,268,268,268,273,273,273,277,277,277,281,281,281,284,284,293,298,298,298,305,305,305,311,320,320,320,320,344,344,344,7,8,9,9,9,9};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, User user, Order order, List<OrderItem> items) {
		jteOutput.writeContent("\r\n<!DOCTYPE html>\r\n<html lang=\"en\">\r\n<head>\r\n    <meta charset=\"UTF-8\">\r\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\r\n\r\n    <title>QuickOrder - Order Summary</title>\r\n\r\n    <link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css\" rel=\"stylesheet\">\r\n\r\n    <style>\r\n        body {\r\n            background-color: #F8FAFC;\r\n            color: #111827;\r\n            font-family: Inter, Arial, sans-serif;\r\n        }\r\n\r\n        .navbar {\r\n            background-color: #FFFFFF;\r\n            border-bottom: 1px solid #E5E7EB;\r\n        }\r\n\r\n        .brand {\r\n            color: #2563EB;\r\n            font-size: 1.5rem;\r\n            font-weight: 700;\r\n            text-decoration: none;\r\n        }\r\n\r\n        .page-container {\r\n            max-width: 850px;\r\n            margin: 40px auto;\r\n            padding: 0 20px;\r\n        }\r\n\r\n        .receipt-card {\r\n            background: white;\r\n            border: 1px solid #E5E7EB;\r\n            border-radius: 12px;\r\n            padding: 35px;\r\n            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.04);\r\n        }\r\n\r\n        .success-icon {\r\n            width: 65px;\r\n            height: 65px;\r\n            background: #DCFCE7;\r\n            color: #15803D;\r\n            border-radius: 50%;\r\n            display: flex;\r\n            align-items: center;\r\n            justify-content: center;\r\n            font-size: 2rem;\r\n            margin: 0 auto 15px;\r\n        }\r\n\r\n        .receipt-header {\r\n            text-align: center;\r\n            margin-bottom: 30px;\r\n        }\r\n\r\n        .receipt-header h1 {\r\n            font-weight: 700;\r\n        }\r\n\r\n        .order-details {\r\n            background: #F8FAFC;\r\n            border-radius: 10px;\r\n            padding: 20px;\r\n            margin-bottom: 30px;\r\n        }\r\n\r\n        .detail-label {\r\n            color: #64748B;\r\n            font-size: 0.85rem;\r\n            margin-bottom: 4px;\r\n        }\r\n\r\n        .detail-value {\r\n            font-weight: 600;\r\n        }\r\n\r\n        .section-title {\r\n            font-size: 1.15rem;\r\n            font-weight: 700;\r\n            margin-bottom: 18px;\r\n        }\r\n\r\n        .table th {\r\n            color: #64748B;\r\n            font-size: 0.85rem;\r\n            font-weight: 600;\r\n        }\r\n\r\n        .table td {\r\n            vertical-align: middle;\r\n        }\r\n\r\n        .item-name {\r\n            font-weight: 600;\r\n        }\r\n\r\n        .item-description {\r\n            color: #64748B;\r\n            font-size: 0.85rem;\r\n        }\r\n\r\n        .total-section {\r\n            border-top: 2px dashed #CBD5E1;\r\n            padding-top: 20px;\r\n            margin-top: 20px;\r\n        }\r\n\r\n        .grand-total {\r\n            color: #2563EB;\r\n            font-size: 1.5rem;\r\n            font-weight: 700;\r\n        }\r\n\r\n        .primary-btn {\r\n            background: #2563EB;\r\n            color: white;\r\n            border: none;\r\n            border-radius: 8px;\r\n            padding: 11px 18px;\r\n            font-weight: 600;\r\n            text-decoration: none;\r\n            display: inline-block;\r\n            text-align: center;\r\n        }\r\n\r\n        .primary-btn:hover {\r\n            background: #1D4ED8;\r\n            color: white;\r\n        }\r\n\r\n        .secondary-btn {\r\n            background: #E2E8F0;\r\n            color: #1E293B;\r\n            border: none;\r\n            border-radius: 8px;\r\n            padding: 11px 18px;\r\n            font-weight: 600;\r\n            text-decoration: none;\r\n            display: inline-block;\r\n            text-align: center;\r\n        }\r\n\r\n        .secondary-btn:hover {\r\n            background: #CBD5E1;\r\n            color: #1E293B;\r\n        }\r\n\r\n        @media (max-width: 576px) {\r\n            .receipt-card {\r\n                padding: 20px;\r\n            }\r\n        }\r\n    </style>\r\n</head>\r\n\r\n<body>\r\n\r\n    ");
		jteOutput.writeContent("\r\n    <nav class=\"navbar navbar-expand-lg\">\r\n        <div class=\"container\">\r\n            <a href=\"/account\" class=\"brand\">QuickOrder</a>\r\n\r\n            <div class=\"d-flex align-items-center gap-3\">\r\n                <span class=\"text-muted\">\r\n                    ");
		jteOutput.setContext("span", null);
		jteOutput.writeUserContent(user.getFirstName());
		jteOutput.writeContent(" ");
		jteOutput.setContext("span", null);
		jteOutput.writeUserContent(user.getLastName());
		jteOutput.writeContent("\r\n                </span>\r\n\r\n                <a href=\"/\" class=\"btn btn-outline-secondary btn-sm\">\r\n                    Log Out\r\n                </a>\r\n            </div>\r\n        </div>\r\n    </nav>\r\n\r\n    <main class=\"page-container\">\r\n\r\n        <div class=\"receipt-card\">\r\n\r\n            ");
		jteOutput.writeContent("\r\n            <section class=\"receipt-header\">\r\n                <div class=\"success-icon\">✓</div>\r\n\r\n                <h1>Order Confirmed!</h1>\r\n\r\n                <p class=\"text-muted\">\r\n                    Thank you for your order, ");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(user.getFirstName());
		jteOutput.writeContent("!\r\n                    Here is your order summary.\r\n                </p>\r\n            </section>\r\n\r\n            ");
		jteOutput.writeContent("\r\n            <section class=\"order-details\">\r\n\r\n                <div class=\"row g-3\">\r\n\r\n                    <div class=\"col-sm-6\">\r\n                        <p class=\"detail-label\">Order Number</p>\r\n                        <p class=\"detail-value\">\r\n                            #");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(order.getOrderId());
		jteOutput.writeContent("\r\n                        </p>\r\n                    </div>\r\n\r\n                    <div class=\"col-sm-6\">\r\n                        <p class=\"detail-label\">Order Date</p>\r\n                        <p class=\"detail-value\">\r\n                            ");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(order.getOrderDate().format(DateTimeFormatter.ofPattern("MMM dd, yyyy hh:mm a")));
		jteOutput.writeContent("\r\n                        </p>\r\n                    </div>\r\n\r\n                    <div class=\"col-sm-6\">\r\n                        <p class=\"detail-label\">Customer</p>\r\n                        <p class=\"detail-value\">\r\n                            ");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(user.getFirstName());
		jteOutput.writeContent(" ");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(user.getLastName());
		jteOutput.writeContent("\r\n                        </p>\r\n                    </div>\r\n\r\n                    <div class=\"col-sm-6\">\r\n                        <p class=\"detail-label\">Order Status</p>\r\n                        <span class=\"badge text-bg-success\">Confirmed</span>\r\n                    </div>\r\n\r\n                </div>\r\n            </section>\r\n\r\n            ");
		jteOutput.writeContent("\r\n            <section>\r\n\r\n                <h2 class=\"section-title\">Order Details</h2>\r\n\r\n                <div class=\"table-responsive\">\r\n\r\n                    <table class=\"table\">\r\n                        <thead>\r\n                            <tr>\r\n                                <th>Product</th>\r\n                                <th class=\"text-center\">Qty</th>\r\n                                <th class=\"text-end\">Price</th>\r\n                                <th class=\"text-end\">Subtotal</th>\r\n                            </tr>\r\n                        </thead>\r\n\r\n                        <tbody>\r\n\r\n                            ");
		for (OrderItem item : items) {
			jteOutput.writeContent("\r\n                                <tr>\r\n                                    <td>\r\n                                        <div class=\"item-name\">\r\n                                            ");
			jteOutput.setContext("div", null);
			jteOutput.writeUserContent(item.getItemName());
			jteOutput.writeContent("\r\n                                        </div>\r\n\r\n                                        <div class=\"item-description\">\r\n                                            ");
			jteOutput.setContext("div", null);
			jteOutput.writeUserContent(item.getItemDescription());
			jteOutput.writeContent("\r\n                                        </div>\r\n                                    </td>\r\n\r\n                                    <td class=\"text-center\">\r\n                                        ");
			jteOutput.setContext("td", null);
			jteOutput.writeUserContent(item.getQuantity());
			jteOutput.writeContent("\r\n                                    </td>\r\n\r\n                                    <td class=\"text-end\">\r\n                                        $");
			jteOutput.setContext("td", null);
			jteOutput.writeUserContent(String.format("%.2f", item.getItemPrice()));
			jteOutput.writeContent("\r\n                                    </td>\r\n\r\n                                    <td class=\"text-end fw-semibold\">\r\n                                        $");
			jteOutput.setContext("td", null);
			jteOutput.writeUserContent(String.format("%.2f", item.getTotal()));
			jteOutput.writeContent("\r\n                                    </td>\r\n                                </tr>\r\n                            ");
		}
		jteOutput.writeContent("\r\n\r\n                        </tbody>\r\n                    </table>\r\n\r\n                </div>\r\n\r\n            </section>\r\n\r\n            ");
		jteOutput.writeContent("\r\n            <section class=\"total-section\">\r\n\r\n                <div class=\"d-flex justify-content-between mb-2\">\r\n                    <span class=\"text-muted\">Items</span>\r\n                    <span>");
		jteOutput.setContext("span", null);
		jteOutput.writeUserContent(items.size());
		jteOutput.writeContent("</span>\r\n                </div>\r\n\r\n                <div class=\"d-flex justify-content-between align-items-center\">\r\n                    <span class=\"fw-bold\">Total Amount</span>\r\n\r\n                    <span class=\"grand-total\">\r\n                        $");
		jteOutput.setContext("span", null);
		jteOutput.writeUserContent(String.format("%.2f", order.getTotalAmount()));
		jteOutput.writeContent("\r\n                    </span>\r\n                </div>\r\n\r\n            </section>\r\n\r\n            ");
		jteOutput.writeContent("\r\n            <section class=\"mt-4\">\r\n\r\n                <div class=\"d-grid gap-2\">\r\n\r\n                    <a href=\"/account\" class=\"primary-btn\">\r\n                        Create New Order\r\n                    </a>\r\n\r\n                    <a href=\"/orders/");
		jteOutput.setContext("a", "href");
		jteOutput.writeUserContent(order.getOrderId());
		jteOutput.setContext("a", null);
		jteOutput.writeContent("/edit\"\r\n                       class=\"secondary-btn\">\r\n                        Add or Edit Items\r\n                    </a>\r\n\r\n                    <a href=\"/\"\r\n                       class=\"text-center text-muted text-decoration-none mt-2\">\r\n                        Log Out\r\n                    </a>\r\n\r\n                </div>\r\n\r\n            </section>\r\n\r\n            <p class=\"text-center text-muted small mt-4 mb-0\">\r\n                Thank you for choosing QuickOrder!\r\n            </p>\r\n\r\n        </div>\r\n\r\n    </main>\r\n\r\n</body>\r\n</html>\r\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		User user = (User)params.get("user");
		Order order = (Order)params.get("order");
		List<OrderItem> items = (List<OrderItem>)params.get("items");
		render(jteOutput, jteHtmlInterceptor, user, order, items);
	}
}
