
package edu.cwi;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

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

                        // Verify that the customer owns this order
                        if (order == null || order.getUserId() != userId) {
                                ctx.status(404).json(Map.of(
                                                "error", "Order item not found"));
                                return;
                        }

                        // Delete the selected item
                        itemMapper.deleteOrderItem(itemId);

                        // Recalculate the order total
                        orderMapper.updateTotalAmount(item.getOrderId());

                        session.commit();

                        ctx.json(Map.of(
                                        "id", itemId,
                                        "deleted", true));

                } catch (NumberFormatException e) {

                        ctx.status(400).json(Map.of(
                                        "error", "Invalid order item ID"));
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

        public void updateOrderPage(Context ctx) {

                Integer userId = ctx.cookieStore().get("user-id");

                if (userId == null) {
                        ctx.status(401).result("Please log in.");
                        return;
                }

                int orderId = Integer.parseInt(ctx.pathParam("orderId"));

                try (SqlSession session = MyBatisConfig
                                .getSqlSessionFactory().openSession()) {

                        OrderMapper orderMapper = session.getMapper(OrderMapper.class);
                        OrderItemMapper itemMapper = session.getMapper(OrderItemMapper.class);

                        Order order = orderMapper.getById(orderId);

                        if (order == null || order.getUserId() != userId) {
                                ctx.status(404).result("Order not found.");
                                return;
                        }

                        List<OrderItem> items = itemMapper.getByOrderId(orderId);

                        ctx.render("jte/updateOrderItems.jte", Map.of(
                                        "order", order,
                                        "items", items));
                }
        }

        private record CatalogProduct(String description, BigDecimal price) {
        }

        private static final Map<String, CatalogProduct> CATALOG = Map.of(
                        "Classic Burger",
                        new CatalogProduct(
                                        "Beef patty, lettuce, tomato, and our special sauce.",
                                        new BigDecimal("8.99")),

                        "Pepperoni Pizza",
                        new CatalogProduct(
                                        "Mozzarella cheese and pepperoni.",
                                        new BigDecimal("12.50")),

                        "Garden Salad",
                        new CatalogProduct(
                                        "Fresh greens, tomatoes, cucumber, and house dressing.",
                                        new BigDecimal("7.25")),

                        "Soft Drink",
                        new CatalogProduct(
                                        "Refreshing cold soft drink.",
                                        new BigDecimal("2.50")));

        public void updateItems(Context ctx, String orderId) {

                Integer userId = ctx.cookieStore().get("user-id");

                if (userId == null) {
                        ctx.status(401).json(Map.of(
                                        "error", "You must be logged in"));
                        return;
                }

                int parsedOrderId;

                try {
                        parsedOrderId = Integer.parseInt(orderId);
                } catch (NumberFormatException e) {
                        ctx.status(400).json(Map.of(
                                        "error", "Invalid order ID"));
                        return;
                }

                try (SqlSession session = MyBatisConfig
                                .getSqlSessionFactory().openSession()) {

                        try {

                                OrderMapper orderMapper = session.getMapper(OrderMapper.class);

                                OrderItemMapper itemMapper = session.getMapper(OrderItemMapper.class);

                                // 1. Verify that the order exists and belongs to the customer
                                Order order = orderMapper.getById(parsedOrderId);

                                if (order == null || order.getUserId() != userId) {
                                        ctx.status(404).json(Map.of(
                                                        "error", "Order not found"));
                                        return;
                                }

                                // 2. Retrieve the current database items
                                List<OrderItem> existingItems = itemMapper.getByOrderId(parsedOrderId);

                                // Store existing items by ID for easy lookup
                                Map<Integer, OrderItem> existingItemsMap = new HashMap<>();

                                for (OrderItem item : existingItems) {
                                        existingItemsMap.put(
                                                        item.getOrderItemId(), item);
                                }

                                // 3. Read the complete cart submitted by JavaScript
                                OrderItemRequest request = ctx.bodyAsClass(OrderItemRequest.class);

                                List<OrderItem> requestedItems = request.getItems();

                                if (requestedItems == null) {
                                        ctx.status(400).json(Map.of(
                                                        "error", "Invalid cart information"));
                                        return;
                                }

                                // Keep track of existing items that should remain
                                Set<Integer> retainedItemIds = new HashSet<>();

                                // 4. Validate the entire request before changing the database
                                for (OrderItem item : requestedItems) {

                                        if (item == null || item.getQuantity() <= 0) {
                                                ctx.status(400).json(Map.of(
                                                                "error", "Invalid item quantity"));
                                                return;
                                        }

                                        Integer itemId = item.getOrderItemId();

                                        // Existing database item
                                        if (itemId != null && itemId > 0) {

                                                OrderItem existingItem = existingItemsMap.get(itemId);

                                                // Prevent updating an item from another order
                                                if (existingItem == null) {
                                                        ctx.status(400).json(Map.of(
                                                                        "error", "Invalid order item"));
                                                        return;
                                                }

                                                // Prevent submitting the same item twice
                                                if (!retainedItemIds.add(itemId)) {
                                                        ctx.status(400).json(Map.of(
                                                                        "error", "Duplicate order item"));
                                                        return;
                                                }

                                        } else {

                                                // New product must exist in our server-side catalog
                                                if (item.getItemName() == null ||
                                                                !CATALOG.containsKey(item.getItemName())) {

                                                        ctx.status(400).json(Map.of(
                                                                        "error", "Invalid product"));
                                                        return;
                                                }
                                        }
                                }

                                // 5. Update existing items and insert new items
                                for (OrderItem item : requestedItems) {

                                        Integer itemId = item.getOrderItemId();

                                        // Existing item: update quantity and total
                                        if (itemId != null && itemId > 0) {

                                                OrderItem existingItem = existingItemsMap.get(itemId);

                                                existingItem.setQuantity(item.getQuantity());

                                                BigDecimal total = existingItem.getItemPrice()
                                                                .multiply(BigDecimal.valueOf(
                                                                                existingItem.getQuantity()));

                                                existingItem.setTotal(total);

                                                itemMapper.updateOrderItem(existingItem);

                                        } else {

                                                // New item: use trusted server-side product information
                                                CatalogProduct product = CATALOG.get(item.getItemName());

                                                OrderItem newItem = new OrderItem();

                                                newItem.setOrderId(parsedOrderId);
                                                newItem.setItemName(item.getItemName());
                                                newItem.setItemDescription(product.description());
                                                newItem.setItemPrice(product.price());
                                                newItem.setQuantity(item.getQuantity());

                                                BigDecimal total = product.price()
                                                                .multiply(BigDecimal.valueOf(
                                                                                item.getQuantity()));

                                                newItem.setTotal(total);
                                                newItem.setCreatedAt(LocalDateTime.now());

                                                itemMapper.createOrderItem(newItem);
                                        }
                                }

                                // 6. Delete existing items removed from the temporary cart
                                for (OrderItem existingItem : existingItems) {

                                        if (!retainedItemIds.contains(
                                                        existingItem.getOrderItemId())) {

                                                itemMapper.deleteOrderItem(
                                                                existingItem.getOrderItemId());
                                        }
                                }

                                // 7. Recalculate the complete order total
                                orderMapper.updateTotalAmount(parsedOrderId);

                                // 8. Save all changes together
                                session.commit();

                                ctx.json(Map.of(
                                                "success", true,
                                                "orderId", parsedOrderId,
                                                "message", "Order updated successfully"));

                        } catch (Exception e) {

                                session.rollback();

                                e.printStackTrace();

                                ctx.status(500).json(Map.of(
                                                "error", "Unable to update the order. No changes were saved."));
                        }

                }
        }

}
