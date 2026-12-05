package springboot.Controllers;

import java.util.List;

import org.hibernate.internal.build.AllowSysOut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;


import springboot.Entity.Product;
import springboot.repository.ProductRepository;

@RestController
public class ProductController {
	@Autowired
	private ProductRepository productrepository;
//saving the product to the database
	@PostMapping("/save")
	public Product saveproduct(@RequestBody Product product) {
		return productrepository.save(product);

	}
	//fetching the products
@GetMapping("/Getallproducts")
	public List<Product> GetAllProducts() {
		return productrepository.findAll();
	}
//fetching the product based on id
@GetMapping("/products/{id}")
public Product getallproducts(@PathVariable int id) {
	return productrepository.findById(id).orElseThrow(()->new RuntimeException("no records of products"));
}
//updating the product based on id
@PutMapping("/updateorder/{id}")
public Product updateproduct(@PathVariable int id,@RequestBody Product updateproduct ) {
	Product product=productrepository.findById(id).orElseThrow(()->new RuntimeException("invalid id"));
	product.setName(updateproduct.getName());
	product.setQty(updateproduct.getQty());
	product.setPrice(updateproduct.getPrice());
	product.setStock(updateproduct.getStock());
	
	return productrepository.save(product);
}
//deleting product by id
@DeleteMapping("/deletebyid/{id}")
public String deletebyid(@PathVariable int id) {
	productrepository.deleteById(id);
	return "succesfully deleted";
}
}
