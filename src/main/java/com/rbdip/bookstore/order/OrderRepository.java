package com.rbdip.bookstore.order;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // JOIN FETCH items и customer: чтение всех заказов с позициями одним
    // запросом вместо N+1 (см. OrderController#listOrders).
    @Query("select distinct o from Order o left join fetch o.items join fetch o.customer")
    List<Order> findAllWithItemsAndCustomer();
}
