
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
        var app = Javalin.create(config -> {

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
                });

                // Create a new Order
                path("/orders", List.of(AppRole.CUSTOMER), () -> {

                    // Display oders by user
                    get("/my-orders", orderController::getUserOrders);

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
                    

                });
            });

            // Application routes
            /*
             * config.routes.apiBuilder(() -> {
             * 
             * // Authentication
             * post("/account", AuthController::authenticate);
             * get("/logout", AuthController::logout);
             * 
             * // Customer account
             * path("/account", List.of(AppRole.CUSTOMER), () -> {
             * get(AccountController::renderAccount);
             * get("/{accountId}/transactions",
             * AccountController::renderTransactions);
             * });
             * 
             * // Administration
             * path("/admin", List.of(AppRole.ADMIN), () -> {
             * get(UsersController::renderUsers);
             * get("/users/new", UsersController::showCreateForm);
             * crud("/{id}", usersController);
             * });
             * 
             * // Transactions
             * path("/transactions", List.of(AppRole.CUSTOMER), () -> {
             * 
             * // Display creation form
             * get("/new", ctx -> {
             * String view = controller.renderTransactionForm();
             * ctx.html(view);
             * });
             * 
             * // Display update form
             * get("/{resourceId}/edit", ctx -> {
             * String resourceId = ctx.pathParam("resourceId");
             * 
             * String description = controller.getTransaction(resourceId);
             * 
             * if (description != null) {
             * String view = controller.renderUpdateForm(
             * resourceId, description);
             * ctx.html(view);
             * } else {
             * ctx.status(404).result("Transaction not found");
             * }
             * });
             * 
             * // Create transaction
             * post("", controller::create);
             * 
             * // Update transaction
             * post("/{resourceId}", ctx -> {
             * controller.update(
             * ctx, ctx.pathParam("resourceId"));
             * });
             * 
             * // Delete transaction
             * post("/{resourceId}/delete", ctx -> {
             * controller.delete(
             * ctx, ctx.pathParam("resourceId"));
             * });
             * 
             * // CRUD routes
             * crud("/{resourceId}", controller);
             * });
             * });
             */

        }).start(7070);
    }
}