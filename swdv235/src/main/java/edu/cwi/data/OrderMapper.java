
package edu.cwi.data;

import java.util.List;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Delete;

public interface OrderMapper {

    // Get all orders
    @Select("""
            SELECT order_id AS orderId,
                   user_id AS userId,
                   order_date AS orderDate,
                   total_amount AS totalAmount
            FROM orders
            """)
    List<Order> getAllOrders();

    // Get one order by ID
    @Select("""
            SELECT order_id AS orderId,
                   user_id AS userId,
                   order_date AS orderDate,
                   total_amount AS totalAmount
            FROM orders
            WHERE order_id = #{orderId}
            """)
    Order getById(int orderId);

    // Get orders belonging to one user
    @Select("""
            SELECT order_id AS orderId,
                   user_id AS userId,
                   order_date AS orderDate,
                   total_amount AS totalAmount
            FROM orders
            WHERE user_id = #{userId}
            ORDER BY order_date DESC
            """)
    List<Order> getByUserId(int userId);

    // Create an order
    @Insert("""
            INSERT INTO orders (user_id, order_date, total_amount)
            VALUES (#{userId}, #{orderDate}, #{totalAmount})
            """)
    @Options(useGeneratedKeys = true, keyProperty = "orderId", keyColumn = "order_id")
    int createOrder(Order order);

    // Update an order
    @Update("""
            UPDATE orders
            SET user_id = #{userId},
                order_date = #{orderDate},
                total_amount = #{totalAmount}
            WHERE order_id = #{orderId}
            """)
    int updateOrder(Order order);

    // Delete an order
    @Delete("""
            DELETE FROM orders
            WHERE order_id = #{orderId}
            """)
    int deleteOrder(int orderId);

    @Update("""
            UPDATE orders
            SET total_amount = (
                SELECT COALESCE(SUM(item_price * quantity), 0)
                FROM order_items
                WHERE order_id = #{orderId}
            )
            WHERE order_id = #{orderId}
            """)
    int updateTotalAmount(int orderId);
}
