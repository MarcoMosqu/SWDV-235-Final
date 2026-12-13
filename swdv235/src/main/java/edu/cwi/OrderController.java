package edu.cwi;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import edu.cwi.data.MyBatisConfig;

import edu.cwi.data.Order;
import edu.cwi.data.OrderMapper;
import edu.cwi.data.User;
import edu.cwi.data.UserMapper;
import io.javalin.apibuilder.CrudHandler;
import io.javalin.http.Context;

public class OrderController implements CrudHandler {

    @Override
    public void getAll(Context ctx) {
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {

            OrderMapper mapper = session.getMapper(OrderMapper.class);

            List<Order> orders = mapper.getAllOrders();

            ctx.json(orders);
        }
    }

    @Override
    public void getOne(Context ctx, String resourceId) {
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {

            OrderMapper mapper = session.getMapper(OrderMapper.class);

            int orderId = Integer.parseInt(resourceId);

            Order order = mapper.getById(orderId);

            if (order == null) {
                ctx.status(404).json(Map.of(
                        "error", "Order not found"));
                return;
            }

            ctx.json(order);
        }
    }

    @Override
    public void create(Context ctx) {

        Integer userId = ctx.cookieStore().get("user-id");

        if (userId == null) {
            ctx.status(401).result("You must be logged in to create an order");
            return;
        }

        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {

            OrderMapper mapper = session.getMapper(OrderMapper.class);

            // Create a new order
            Order order = new Order();

            order.setUserId(userId);
            order.setOrderDate(java.time.LocalDateTime.now());
            order.setTotalAmount(java.math.BigDecimal.ZERO);

            // Save the order
            mapper.createOrder(order);

            // Commit database transaction
            session.commit();

            // Redirect to the new order page
            ctx.redirect("/orders/" + order.getOrderId() + "/new");

        } catch (Exception e) {
            e.printStackTrace();
            ctx.status(500).result("Unable to create order");
        }
    }

    @Override
    public void update(Context ctx, String resourceId) {
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {

            OrderMapper mapper = session.getMapper(OrderMapper.class);

            int orderId = Integer.parseInt(resourceId);

            Order existingOrder = mapper.getById(orderId);

            if (existingOrder == null) {
                ctx.status(404).json(Map.of(
                        "error", "Order not found"));
                return;
            }

            Order updatedOrder = ctx.bodyAsClass(Order.class);

            existingOrder.setTotalAmount(updatedOrder.getTotalAmount());

            mapper.updateOrder(existingOrder);

            session.commit();

            ctx.json(existingOrder);
        }
    }

    @Override
    public void delete(Context ctx, String resourceId) {

        try (SqlSession session = MyBatisConfig
                .getSqlSessionFactory().openSession()) {

            OrderMapper mapper = session.getMapper(OrderMapper.class);

            int orderId = Integer.parseInt(resourceId);

            Order order = mapper.getById(orderId);

            if (order == null) {
                ctx.status(404).json(Map.of(
                        "error", "Order not found"));
                return;
            }

            mapper.deleteOrder(orderId);

            session.commit();

            // Redirect customer to account page
            ctx.redirect("/account");
        }
    }

    public void newOrderPage(Context ctx) {

        Integer userId = ctx.cookieStore().get("user-id");

        if (userId == null) {
            ctx.redirect("/");
            return;
        }

        try (SqlSession session = MyBatisConfig
                .getSqlSessionFactory().openSession()) {

            UserMapper userMapper = session.getMapper(UserMapper.class);
            OrderMapper orderMapper = session.getMapper(OrderMapper.class);

            User user = userMapper.getById(userId);

            if (user == null) {
                ctx.cookieStore().clear();
                ctx.redirect("/");
                return;
            }

            // Retrieve the order ID from the URL
            int orderId = Integer.parseInt(ctx.pathParam("orderId"));

            // Retrieve the order and verify ownership
            Order order = orderMapper.getById(orderId);

            if (order == null || order.getUserId() != userId) {
                ctx.status(404).result("Order not found");
                return;
            }

            // Render page with user and order information
            ctx.render("jte/newOrderPage.jte", Map.of(
                    "user", user,
                    "order", order));
        }
    }

    public void deleteOrder(Context ctx) {

        int orderId = Integer.parseInt(ctx.pathParam("orderId"));

        try (SqlSession session = MyBatisConfig
                .getSqlSessionFactory().openSession()) {

            OrderMapper orderMapper = session.getMapper(OrderMapper.class);

            // Get authenticated user
            User user = AuthController.getAuthenticatedUser(ctx, session);

            if (user == null) {
                ctx.redirect("/");
                return;
            }

            // Find order
            Order order = orderMapper.getById(orderId);

            if (order == null || order.getUserId() != user.getUserId()) {
                ctx.status(404).result("Order not found.");
                return;
            }

            // Delete order
            delete(ctx, String.valueOf(orderId));

            // Retrieve updated orders
            List<Order> orders = orderMapper.getByUserId(user.getUserId());

            String currentOrderNumber = orders.isEmpty()
                    ? ""
                    : String.valueOf(orders.get(0).getOrderId());

            // Render account page
            ctx.render("jte/account.jte", Map.of(
                    "user", user,
                    "orders", orders,
                    "currentOrderNumber", currentOrderNumber));
        }
    }

    public void getUserOrders(Context ctx) {

        try (SqlSession session = MyBatisConfig
                .getSqlSessionFactory().openSession()) {

            // Get authenticated user
            User user = AuthController.getAuthenticatedUser(ctx, session);

            if (user == null) {
                ctx.redirect("/");
                return;
            }

            // Get all orders belonging to this user
            OrderMapper orderMapper = session.getMapper(OrderMapper.class);

            List<Order> orders = orderMapper.getByUserId(user.getUserId());

            // Render user orders page
            ctx.render("jte/userOrders.jte", Map.of(
                    "user", user,
                    "orders", orders));

        } catch (Exception e) {
            e.printStackTrace();
            ctx.status(500).result("Unable to retrieve your orders.");
        }
    }

}
