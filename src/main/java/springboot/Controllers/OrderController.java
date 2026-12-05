package springboot.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import springboot.Entity.Orders;
import springboot.OrderService.OrderService;

@RestController
@RequestMapping("/Orders")
public class OrderController {
@Autowired
private OrderService orderservice;
public ResponseEntity<Orders>placeorder(@RequestParam int id,@RequestParam int Qty){
	
	return ResponseEntity.ok(orderservice.PlaceOrders(id,Qty));
	
}
}
