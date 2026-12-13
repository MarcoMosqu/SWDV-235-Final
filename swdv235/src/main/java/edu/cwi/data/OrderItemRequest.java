
package edu.cwi.data;

import java.math.BigDecimal;
import java.util.List;

public class OrderItemRequest {

    private List<OrderItem> items;
    private BigDecimal totalAmount;

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
}
