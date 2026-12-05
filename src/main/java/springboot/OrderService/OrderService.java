package springboot.OrderService;

import java.time.LocalDateTime;
import java.util.List;

import javax.naming.InsufficientResourcesException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import springboot.Entity.OrderItems;
import springboot.Entity.Orders;
import springboot.Entity.Product;
import springboot.Exception_Handling.InsufficientStockException;
import springboot.repository.OrdersRepository;
import springboot.repository.ProductRepository;
@Service
public class OrderService {
	@Autowired
	private ProductRepository Productrepository;
	
	@Autowired
	private OrdersRepository ordersrepository;

	@Transactional
	public Orders PlaceOrders(int id, int Qty) {
		Product product = Productrepository.findById(id).orElseThrow(() -> new RuntimeException("Product UnAvailable"));
		if (product.getStock() < Qty) {
			throw new InsufficientStockException(product.getName() + "is not Available in selected Quantity");
		}
		System.out.println("product Available");
		product.setStock(product.getStock() - Qty);
		System.out.println("product stock updated ");

		Orders orders = new Orders();
		orders.setDateTime(LocalDateTime.now());

		OrderItems orderitems = new OrderItems();
		orderitems.setQty(Qty);
		orderitems.setOrders(orders);

		orders.setItems(List.of(orderitems));

		return ordersrepository.save(orders);
	}

}
