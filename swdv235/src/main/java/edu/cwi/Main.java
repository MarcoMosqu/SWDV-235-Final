
package edu.cwi;

import io.javalin.Javalin;
import io.javalin.http.UnauthorizedResponse;
import io.javalin.rendering.template.JavalinJte;
import io.javalin.json.JavalinJackson;

import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.util.List;

import static io.javalin.apibuilder.ApiBuilder.*;

public class Main {

    public static void main(String[] args) {

        UsersController usersController = new UsersController();
        OrderController orderController = new OrderController();
        OrderItemController orderItemController = new OrderItemController();

        // Create and configure Javalin
        Javalin.create(config -> {

            // JSON configuration
            config.jsonMapper(
                    new JavalinJackson().updateMapper(mapper -> {
                        mapper.registerModule(new JavaTimeModule());
                    }));
            // Template configuration
            config.fileRenderer(new JavalinJte());

            // Static files
            config.staticFiles.add("/public");

            // Route security
            config.routes.beforeMatched(ctx -> {

                // If the route has no roles, allow it
                if (ctx.routeRoles().isEmpty()) {
                    return;
                }

                String role = ctx.cookieStore().get("user-role");

                // No role means the user is not logged in
                if (role == null) {
                    throw new UnauthorizedResponse();
                }

                try {
                    AppRole appRole = AppRole.valueOf(role);

                    // User does not have the required role
                    if (!ctx.routeRoles().contains(appRole)) {
                        throw new UnauthorizedResponse();
                    }

                } catch (IllegalArgumentException e) {
                    throw new UnauthorizedResponse();
                }
            });

            // API Routes
            config.routes.apiBuilder(() -> {

                // Home page
                get("/", ctx -> {
                    ctx.redirect("/index.html");
                });

                // Registration page
                get("/register", ctx -> {
                    ctx.redirect("/register.html");
                });

                post("/register", usersController::create);

                // Authentication
                post("/account", AuthController::authenticate);

                // Account routes
                path("/account", List.of(AppRole.CUSTOMER), () -> {

                    get("", usersController::account);

                    get("/edit", usersController::editAccount);

                    put("/edit", ctx -> {

                        Object userId = ctx.cookieStore().get("user-id");

                        if (userId == null) {
                            ctx.status(401).result("Please log in.");
                            return;
                        }

                        usersController.update(ctx, userId.toString());
                    });

                });

                // Create a new Order
                path("/orders", List.of(AppRole.CUSTOMER), () -> {

                    // Display oders by user
                    get("/my-orders", orderController::getUserOrders);

                    // Display details of one order
                    get("/{orderId}/details", orderController::showDetails);

                    // Display the new order page
                    get("/{orderId}/new", orderController::newOrderPage);

                    // Submit the new order
                    post("", orderController::create);

                    // Submit the new orderItems
                    post("/{orderId}/items", orderItemController::create);

                    // Display order receipt
                    get("/{orderId}", orderItemController::resumeOrder);
                    // cancel a order
                    post("/{orderId}/cancel", orderController::deleteOrder);

                    // Display form for update or add item to an order
                    get("/{orderId}/edit", orderController::updateOrderPage);

                    // Updating an order item
                    put("/{orderId}/items", ctx -> {
                        String orderId = ctx.pathParam("orderId");
                        orderItemController.updateItems(ctx, orderId);
                    });

                });
            });

        }).start(7070);
    }
}