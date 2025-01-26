package com.shopsense.controller;

import java.util.List;

import com.shopsense.model.SellerDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shopsense.dao.SellerDA;
import com.shopsense.dto.AuthRequest;
import com.shopsense.dto.AuthResponse;
import com.shopsense.model.OrderDto;
import com.shopsense.model.OrderDetailsDto;
import com.shopsense.model.ProductDto;
import com.shopsense.service.AuthService;

@RestController
public class SellerController {
	@Autowired
	SellerDA da;
	@Autowired
	AuthService authService;
	
	@PostMapping(value = "/seller/login")
	public AuthResponse login(@RequestBody AuthRequest a) {
		return authService.sellerLogin(a);
	}
	
	@PostMapping(value = "/seller/signup")
	public SellerDto signup(@RequestBody SellerDto a) {
		return da.signup(a);
	}
	
	@GetMapping(value = "/seller/{sellerId}")
	public SellerDto getSeller(@PathVariable("sellerId") int sellerId) {
		return da.getSeller(sellerId);
	}
	
	@GetMapping(value = "/seller/product/{productId}")
	public ProductDto getProduct(@PathVariable("productId") int productId) {
		return da.getProduct(productId);
	}
	
	@GetMapping(value = "/seller/products/{sellerId}")
	public List<ProductDto> getProducts(@PathVariable("sellerId") int sellerId) {
		return da.getProducts(sellerId);
	}
	
	@PostMapping(value = "/seller/product")
	public ProductDto addProduct(@RequestBody ProductDto p) {

		return da.createProduct(p);
	}
	
	@PutMapping(value = "/seller/product")
	public boolean updateProduct(@RequestBody ProductDto p) {

		return da.updateProduct(p);
	}

	@DeleteMapping(value = "/seller/product/{id}")
	public boolean deleteProduct(@PathVariable("id") int id) {

		return da.deleteProduct(id);
	}
	
	@GetMapping(value = "/seller/orders")
	public List<OrderDto> getOrders(@RequestParam int id) {
		return da.getOrders(id);
	}

	@GetMapping(value = "/seller/order")
	public OrderDto getOrder(@RequestParam("orderid") int orderId, @RequestParam("sellerid") int sellerId) {
		return da.getOrder(orderId, sellerId);
	}
	
	@PutMapping(value = "/seller/order")
	public boolean updateOrder(@RequestBody OrderDetailsDto p) {
		return da.updateOrder(p);
	}
}
