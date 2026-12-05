package springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import springboot.Entity.OrderItems;
@Repository
public interface OrderItemRepository extends JpaRepository<OrderItems, Integer>{

}
