
package edu.cwi.data;

import java.util.List;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Delete;

public interface OrderItemMapper {

    // Get all order items
    @Select("""
            SELECT order_item_id AS orderItemId,
                   order_id AS orderId,
                   item_name AS itemName,
                   item_description AS itemDescription,
                   item_price AS itemPrice,
                   quantity,
                   total,
                   created_at AS createdAt
            FROM order_items
            """)
    List<OrderItem> getAllOrderItems();

    // Get one order item by ID
    @Select("""
            SELECT order_item_id AS orderItemId,
                   order_id AS orderId,
                   item_name AS itemName,
                   item_description AS itemDescription,
                   item_price AS itemPrice,
                   quantity,
                   total,
                   created_at AS createdAt
            FROM order_items
            WHERE order_item_id = #{orderItemId}
            """)
    OrderItem getById(int orderItemId);

    // Get all items belonging to one order
    @Select("""
            SELECT order_item_id AS orderItemId,
                   order_id AS orderId,
                   item_name AS itemName,
                   item_description AS itemDescription,
                   item_price AS itemPrice,
                   quantity,
                   total,
                   created_at AS createdAt
            FROM order_items
            WHERE order_id = #{orderId}
            ORDER BY created_at DESC
            """)
    List<OrderItem> getByOrderId(int orderId);

    // Create an order item
    @Insert("""
            INSERT INTO order_items (
                order_id,
                item_name,
                item_description,
                item_price,
                quantity,
                total,
                created_at
            )
            VALUES (
                #{orderId},
                #{itemName},
                #{itemDescription},
                #{itemPrice},
                #{quantity},
                #{total},
                #{createdAt}
            )
            """)
    @Options(useGeneratedKeys = true, keyProperty = "orderItemId", keyColumn = "order_item_id")
    int createOrderItem(OrderItem orderItem);

    // Update an order item
    @Update("""
            UPDATE order_items
            SET item_name = #{itemName},
                item_description = #{itemDescription},
                item_price = #{itemPrice},
                quantity = #{quantity},
                total = #{total}
            WHERE order_item_id = #{orderItemId}
            """)
    int updateOrderItem(OrderItem orderItem);

    // Delete an order item
    @Delete("""
            DELETE FROM order_items
            WHERE order_item_id = #{orderItemId}
            """)
    int deleteOrderItem(int orderItemId);

    // Calculate the total for each order item
    @Select("""
            SELECT order_item_id AS orderItemId,
                   order_id AS orderId,
                   item_name AS itemName,
                   item_description AS itemDescription,
                   item_price AS itemPrice,
                   quantity,
                   (item_price * quantity) AS total,
                   created_at AS createdAt
            FROM order_items
            WHERE order_id = #{orderId}
            ORDER BY created_at DESC
            """)
    List<OrderItem> getOrderItemsWithTotal(int orderId);
}
