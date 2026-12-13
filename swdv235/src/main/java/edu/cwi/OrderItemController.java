
package edu.cwi;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import edu.cwi.data.MyBatisConfig;
import edu.cwi.data.Order;
import edu.cwi.data.User;
import edu.cwi.data.OrderMapper;
import edu.cwi.AuthController;
import edu.cwi.data.OrderItem;
import edu.cwi.data.OrderItemMapper;
import edu.cwi.data.OrderItemRequest;
import io.javalin.apibuilder.CrudHandler;
import io.javalin.http.Context;

public class OrderItemController implements CrudHandler {

        // Get all order items belonging to the authenticated user
        @Override
        public void getAll(Context ctx) {

                Integer userId = ctx.cookieStore().get("user-id");

                if (userId == null) {
                        ctx.status(401).json(Map.of(
                                        "error", "You must be logged in"));
                        return;
                }

                try (SqlSession session = MyBatisConfig
                                .getSqlSessionFactory().openSession()) {

                        OrderMapper orderMapper = session.getMapper(OrderMapper.class);

                        OrderItemMapper itemMapper = session.getMapper(OrderItemMapper.class);

                        List<Order> orders = orderMapper.getByUserId(userId);

                        List<OrderItem> items = new ArrayList<>();

                        for (Order order : orders) {
                                items.addAll(
                                                itemMapper.getByOrderId(order.getOrderId()));
                        }

                        ctx.json(items);
                }
        }

        // Get one order item by ID
        @Override
        public void getOne(Context ctx, String id) {

                Integer userId = ctx.cookieStore().get("user-id");

                if (userId == null) {
                        ctx.status(401).json(Map.of(
                                        "error", "You must be logged in"));
                        return;
                }

                try (SqlSession session = MyBatisConfig
                                .getSqlSessionFactory().openSession()) {

                        OrderItemMapper itemMapper = session.getMapper(OrderItemMapper.class);

                        OrderMapper orderMapper = session.getMapper(OrderMapper.class);

                        int itemId = Integer.parseInt(id);

                        OrderItem item = itemMapper.getById(itemId);

                        if (item == null) {
                                ctx.status(404).json(Map.of(
                                                "error", "Order item not found"));
                                return;
                        }

                        Order order = orderMapper.getById(item.getOrderId());

                        if (order == null || order.getUserId() != userId) {
                                ctx.status(404).json(Map.of(
                                                "error", "Order item not found"));
                                return;
                        }

                        ctx.json(item);
                }
        }

        // Create order items
        @Override
        public void create(Context ctx) {

                Integer userId = ctx.cookieStore().get("user-id");

                if (userId == null) {
                        ctx.status(401).json(Map.of(
                                        "error", "You must be logged in"));
                        return;
                }

                int orderId = Integer.parseInt(ctx.pathParam("orderId"));

                try (SqlSession session = MyBatisConfig
                                .getSqlSessionFactory().openSession()) {

                        OrderMapper orderMapper = session.getMapper(OrderMapper.class);

                        OrderItemMapper itemMapper = session.getMapper(OrderItemMapper.class);

                        // Verify order ownership
                        Order order = orderMapper.getById(orderId);

                        if (order == null || order.getUserId() != userId) {
                                ctx.status(404).json(Map.of(
                                                "error", "Order not found"));
                                return;
                        }

                        // Deserialize JSON request
                        OrderItemRequest request = ctx.bodyAsClass(OrderItemRequest.class);

                        if (request.getItems() == null ||
                                        request.getItems().isEmpty()) {

                                ctx.status(400).json(Map.of(
                                                "error", "Your order must contain at least one item"));
                                return;
                        }

                        // Insert each item
                        for (OrderItem item : request.getItems()) {

                                if (item.getItemPrice() == null ||
                                                item.getItemPrice().compareTo(BigDecimal.ZERO) < 0 ||
                                                item.getQuantity() <= 0) {

                                        ctx.status(400).json(Map.of(
                                                        "error", "Invalid item information"));
                                        return;
                                }

                                item.setOrderId(orderId);
                                item.setCreatedAt(LocalDateTime.now());

                                BigDecimal itemTotal = item.getItemPrice()
                                                .multiply(BigDecimal.valueOf(item.getQuantity()));

                                item.setTotal(itemTotal);

                                itemMapper.createOrderItem(item);

                                
                        }
                        // Recalculate the order total
                        orderMapper.updateTotalAmount(orderId);

                        session.commit();

                        ctx.status(201).json(Map.of(
                                        "orderId", orderId,
                                        "message", "Order items created successfully"));
                                        

                }
        }

        // Update an order item
        @Override
        public void update(Context ctx, String id) {

                Integer userId = ctx.cookieStore().get("user-id");

                if (userId == null) {
                        ctx.status(401).json(Map.of(
                                        "error", "You must be logged in"));
                        return;
                }

                try (SqlSession session = MyBatisConfig
                                .getSqlSessionFactory().openSession()) {

                        OrderItemMapper itemMapper = session.getMapper(OrderItemMapper.class);

                        OrderMapper orderMapper = session.getMapper(OrderMapper.class);

                        int itemId = Integer.parseInt(id);

                        OrderItem existingItem = itemMapper.getById(itemId);

                        if (existingItem == null) {
                                ctx.status(404).json(Map.of(
                                                "error", "Order item not found"));
                                return;
                        }

                        Order order = orderMapper.getById(existingItem.getOrderId());

                        if (order == null || order.getUserId() != userId) {
                                ctx.status(404).json(Map.of(
                                                "error", "Order item not found"));
                                return;
                        }

                        OrderItem updatedItem = ctx.bodyAsClass(OrderItem.class);

                        if (updatedItem.getItemPrice() == null ||
                                        updatedItem.getItemPrice().compareTo(BigDecimal.ZERO) < 0 ||
                                        updatedItem.getQuantity() <= 0) {

                                ctx.status(400).json(Map.of(
                                                "error", "Invalid item information"));
                                return;
                        }

                        existingItem.setItemName(updatedItem.getItemName());
                        existingItem.setItemDescription(updatedItem.getItemDescription());
                        existingItem.setItemPrice(updatedItem.getItemPrice());
                        existingItem.setQuantity(updatedItem.getQuantity());

                        BigDecimal total = existingItem.getItemPrice()
                                        .multiply(BigDecimal.valueOf(existingItem.getQuantity()));

                        existingItem.setTotal(total);

                        itemMapper.updateOrderItem(existingItem);

                        session.commit();

                        ctx.json(existingItem);
                }
        }

        // Delete an order item
        @Override
        public void delete(Context ctx, String id) {

                Integer userId = ctx.cookieStore().get("user-id");

                if (userId == null) {
                        ctx.status(401).json(Map.of(
                                        "error", "You must be logged in"));
                        return;
                }

                try (SqlSession session = MyBatisConfig
                                .getSqlSessionFactory().openSession()) {

                        OrderItemMapper itemMapper = session.getMapper(OrderItemMapper.class);

                        OrderMapper orderMapper = session.getMapper(OrderMapper.class);

                        int itemId = Integer.parseInt(id);

                        OrderItem item = itemMapper.getById(itemId);

                        if (item == null) {
                                ctx.status(404).json(Map.of(
                                                "error", "Order item not found"));
                                return;
                        }

                        Order order = orderMapper.getById(item.getOrderId());

                        if (order == null || order.getUserId() != userId) {
                                ctx.status(404).json(Map.of(
                                                "error", "Order item not found"));
                                return;
                        }

                        itemMapper.deleteOrderItem(itemId);

                        session.commit();

                        ctx.json(Map.of(
                                        "id", itemId,
                                        "deleted", true));
                }
        }

        public void resumeOrder(Context ctx) {

                int orderId = Integer.parseInt(ctx.pathParam("orderId"));

                try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {

                        OrderMapper orderMapper = session.getMapper(OrderMapper.class);

                        OrderItemMapper orderItemsMapper = session.getMapper(OrderItemMapper.class);

                        // Retrieve the order
                        Order order = orderMapper.getById(orderId);

                        if (order == null) {
                                ctx.status(404).result("Order not found.");
                                return;
                        }

                        // Retrieve the order items
                        List<OrderItem> items = orderItemsMapper.getOrderItemsWithTotal(orderId);

                        // Retrieve the authenticated customer
                        User user = AuthController.getAuthenticatedUser(ctx, session);

                        // Verify that the customer owns this order
                        if (user == null || order.getUserId() != user.getUserId()) {
                                ctx.status(403).result("Access denied.");
                                return;
                        }

                        ctx.render("jte/resumeOrder.jte", Map.of(
                                        "user", user,
                                        "order", order,
                                        "items", items));
                }

        }

        
}
