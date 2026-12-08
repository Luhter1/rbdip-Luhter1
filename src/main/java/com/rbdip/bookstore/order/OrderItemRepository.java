package com.rbdip.bookstore.order;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    // Батч-загрузка позиций сразу для всех заказов: один запрос вместо
    // отдельного на каждый заказ (устраняет N+1 в OrderController#listOrders).
    List<OrderItem> findByOrderIdIn(List<Long> orderIds);
}
