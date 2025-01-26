package com.shopsense.controller;

import java.util.List;

import com.shopsense.dao.SellerDA;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shopsense.dao.AdminDA;
import com.shopsense.dto.AuthRequest;
import com.shopsense.dto.AuthResponse;
import com.shopsense.dto.StatusUpdate;
import com.shopsense.model.CustomerDto;
import com.shopsense.model.OrderDto;
import com.shopsense.model.OrderDetailsDto;
import com.shopsense.model.ProductDto;
import com.shopsense.model.SellerDto;
import com.shopsense.service.AuthService;

@RestController
public class AdminController {

	@Autowired
	AdminDA da;

	@Autowired
	AuthService authService;

	@PostMapping(value = "/admin/login")
	public AuthResponse login(@RequestBody AuthRequest a) {
		return authService.login(a);
	}

	@GetMapping(value = "/admin/products")
	public List<ProductDto> getAllProducts() {
		return da.getAllProducts();
	}

	@PutMapping(value = "/admin/product")
	public ProductDto updateProduct(@RequestBody ProductDto a) {
		return da.updateProduct(a);
	}

	@GetMapping(value = "/admin/sellers")
	public List<SellerDto> getAllSellers() {
		return da.getAllSellers();
	}

	@PutMapping(value = "/admin/seller")
	public StatusUpdate updateSeller(@RequestBody StatusUpdate a) {
		return da.updateSeller(a);
	}

	@GetMapping(value = "/admin/customers")
	public List<CustomerDto> getAllCustomers() {
		return da.getAllCustomers();
	}

	@PutMapping(value = "/admin/customer")
	public StatusUpdate updateCustomer(@RequestBody StatusUpdate a) {
		return da.updateCustomer(a);
	}

	@GetMapping(value = "/admin/orders")
	public List<OrderDto> getOrders() {
		return da.getOrders();
	}

	@GetMapping(value = "/admin/order")
	public OrderDto getOrder(@RequestParam("orderid") int orderId) {
		return da.getOrder(orderId);
	}

	@PutMapping(value = "/admin/order")
	public boolean updateOrder(@RequestBody OrderDetailsDto p) {
		return da.updateOrder(p);
	}

	@GetMapping(value = "/admin/orders/shipped")
	public List<OrderDto> getShippedOrders() {
		return da.getShippedOrders();
	}
}
