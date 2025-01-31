package com.shopsense.dao;

import java.util.List;
import java.util.Objects;
import java.util.Random;

import com.shopsense.entity.*;
import com.shopsense.mapper.*;
import com.shopsense.model.*;
import com.shopsense.repository.*;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.shopsense.db;
import com.shopsense.service.EmailService;

@Service
public class CustomerDA {
	@Autowired
	EmailService mailer;
	@Autowired
	CustomerRepository customerRepository;
	@Autowired
	ProductRepository productRepository;
	@Autowired
	OrderRepository orderRepository;
	@Autowired
	OrderDetailsRepository orderDetailsRepository;
	@Autowired
	CartItemRepository cartItemRepository;
	@Autowired
	EntityManager entityManager;
    @Autowired
    private VerificationCodeRepository verificationCodeRepository;

	public Customer findByEmail(String email) throws UsernameNotFoundException {
		return customerRepository.findByEmail(email).orElse(null);
	}
	
	public CustomerDto login(CustomerDto a) {
		return customerRepository.findByEmailAndPassword(a.getEmail(), a.getPassword())
				.map(CustomerMapper::toDto).orElse(null);
//		Customer customer = null;
//		try {
//			pst = db.get().prepareStatement(
//					"SELECT customer_id, name, email, role, address FROM customers WHERE email = ? AND password = ? AND status = 'Active'");
//			pst.setString(1, a.getEmail());
//			pst.setString(2, a.getPassword());
//			ResultSet rs = pst.executeQuery();
//			if (rs.next()) {
//				customer = new Customer();
//				customer.setId(rs.getInt(1));
//				customer.setName(rs.getString(2));
//				customer.setEmail(rs.getString(3));
//				customer.setRole(Role.valueOf(rs.getString(4)));
//				customer.setAddress(rs.getString(5));
//			}
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return customer;
	}

	public CustomerDto signup(CustomerDto a) {
		// Convert Request DTO to Entity
		Customer customer = CustomerMapper.toEntity(a);
		// Save the Customer
		Customer savedCustomer = customerRepository.save(customer);
		// Convert Entity to Response DTO
		return CustomerMapper.toDto(savedCustomer);
//		try {
//			pst = db.get().prepareStatement(
//					"INSERT INTO customers (name, email, password, role, address) VALUES (?, ?, ?, ?, ?)");
//			pst.setString(1, a.getName());
//			pst.setString(2, a.getEmail());
//			pst.setString(3, a.getPassword());
//			pst.setString(4, a.getRole().name());
//			pst.setString(5, a.getAddress());
//			int x = pst.executeUpdate();
//			if (x != -1) {
//				return a;
//			}
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return null;
	}

	public CustomerDto getCustomer(int customerId) {
		return customerRepository.findById(customerId).map(CustomerMapper::toDto).orElse(null);
	}

	public ProductDto getProduct(int productId) {
		return productRepository.findById(productId).map(ProductMapper::toDto).orElse(null);
	}
	public List<ProductDto> getProducts() {
		return productRepository.findAll().stream().map(ProductMapper::toDto).toList();
	}
	public CartItemDto addToCart(CartItemDto a) {
		return CartItemMapper.toDto(cartItemRepository.save(
				CartItemMapper.toEntity(
						a,
						entityManager.getReference(Customer.class, a.getCustomerId()),
						entityManager.getReference(Product.class, a.getProductId()),
						entityManager.getReference(Seller.class, a.getSellerId())
				)));

//		try {
//			pst = db.get().prepareStatement(
//					"INSERT INTO carts (customer_id, product_id, seller_id, store_name, product_name, product_thumbnail_url, product_unit_price, quantity, sub_total) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)");
//			pst.setInt(1, a.getCustomerId());
//			pst.setInt(2, a.getProductId());
//			pst.setInt(3, a.getSellerId());
//			pst.setString(4, a.getStoreName());
//			pst.setString(5, a.getProductName());
//			pst.setString(6, a.getProductThumbnailUrl());
//			pst.setDouble(7, a.getProductUnitPrice());
//			pst.setInt(8, a.getProductQuantity());
//			pst.setDouble(9, a.getSubTotal());
//			int x = pst.executeUpdate();
//			if (x != -1) {
//				return a;
//			}
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return null;
	}

	public boolean updateCart(CartItemDto a) {

		CartItem cartItem = cartItemRepository.findById(a.getId()).orElse(null);
        if(cartItem == null) return false;
        cartItem.setProductQuantity(a.getProductQuantity());
		cartItem.setSubTotal(a.getSubTotal());
		cartItemRepository.save(cartItem);
		return true;
//		try {
//			pst = db.get().prepareStatement("UPDATE carts SET quantity = ?, sub_total = ? WHERE cart_id = ?");
//			pst.setInt(1, a.getProductQuantity());
//			pst.setDouble(2, a.getSubTotal());
//			pst.setInt(3, a.getId());
//			int x = pst.executeUpdate();
//			if (x != -1) {
//				return true;
//			}
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return false;
	}

	public boolean removeFromCart(int id) {
		if(cartItemRepository.existsById(id)) {
			cartItemRepository.deleteById(id);
			return true;
		}
		return false;

//		try {
//			pst = db.get().prepareStatement("DELETE FROM carts WHERE cart_id = ?");
//			pst.setInt(1, id);
//			int x = pst.executeUpdate();
//			if (x != -1) {
//				return true;
//			}
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return false;
	}

	public List<CartItemDto> getCartItems(int customerId) {
		return cartItemRepository.findByCustomerId(customerId).stream().map(CartItemMapper::toDto).toList();
//		List<CartItem> list = new ArrayList<>();
//		try {
//			pst = db.get().prepareStatement(
//					"SELECT cart_id, customer_id, product_id, seller_id, store_name, product_name, product_thumbnail_url, product_unit_price, quantity, sub_total FROM carts WHERE customer_id = ?");
//			pst.setInt(1, customerId);
//			ResultSet rs = pst.executeQuery();
//			CartItem p;
//			while (rs.next()) {
//				p = new CartItem();
//				p.setId(rs.getInt(1));
//				p.setCustomerId(rs.getInt(2));
//				p.setProductId(rs.getInt(3));
//				p.setSellerId(rs.getInt(4));
//				p.setStoreName(rs.getString(5));
//				p.setProductName(rs.getString(6));
//				p.setProductThumbnailUrl(rs.getString(7));
//				p.setProductUnitPrice(rs.getDouble(8));
//				p.setProductQuantity(rs.getInt(9));
//				p.setSubTotal(rs.getDouble(10));
//				list.add(p);
//			}
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return list;
	}

	public OrderDto placeOrder(OrderDto a) {
		List<OrderDetailsDto> orderDetails = a.getOrderDetails();
		Order savedOrder = orderRepository.save(OrderMapper.toEntity(a,
				entityManager.getReference(Customer.class, a.getCustomerId())));
		 orderDetailsRepository.saveAll(orderDetails.stream().map(
				dto -> OrderDetailsMapper.toEntity(
						dto, savedOrder,
						entityManager.getReference(Product.class, dto.getProductId())
				)).toList());

//		sendEmail(a.getOrderDetails());
		return OrderMapper.toDTO(Objects.requireNonNull(orderRepository.findById(savedOrder.getId()).orElse(null)));
//		try {
//			pst = db.get().prepareStatement(
//					"INSERT INTO orders (order_date, order_total, customer_id, discount, shipping_charge, tax, shipping_street, shipping_city, shipping_post_code, shipping_state, shipping_country, status, sub_total, payment_status, payment_method, card_number, card_cvv, card_holder_name, card_expiry_date, gateway_fee) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
//					Statement.RETURN_GENERATED_KEYS);
//			pst.setDate(1, a.getOrderDate());
////			pst.setDate(1, new Date(System.currentTimeMillis()));
//			pst.setDouble(2, a.getOrderTotal());
//			pst.setInt(3, a.getCustomerId());
//			pst.setDouble(4, a.getDiscount());
//			pst.setDouble(5, a.getShippingCharge());
//			pst.setDouble(6, a.getTax());
//			pst.setString(7, a.getShippingStreet());
//			pst.setString(8, a.getShippingCity());
//			pst.setString(9, a.getShippingPostCode());
//			pst.setString(10, a.getShippingState());
//			pst.setString(11, a.getShippingCountry());
//			pst.setString(12, a.getStatus());
//			pst.setDouble(13, a.getSubTotal());
//			pst.setString(14, a.getPaymentStatus());
//			pst.setString(15, a.getPaymentMethod());
//			pst.setString(16, a.getCardNumber());
//			pst.setString(17, a.getCardCvv());
//			pst.setString(18, a.getCardHolderName());
//			pst.setString(19, a.getCardExpiryDate());
//			pst.setDouble(20, a.getGatewayFee());
//			int x = pst.executeUpdate();
//			if (x != -1) {
//				ResultSet generatedKeys = pst.getGeneratedKeys();
//				int generatedId = 0;
//				if (generatedKeys.next()) {
//					generatedId = generatedKeys.getInt(1);
//					a.setId(generatedId);
//				}
//
//				List<OrderDetails> orderDetails = a.getOrderDetails();
//				PreparedStatement pst2 = db.get().prepareStatement(
//						"INSERT INTO order_details (order_id, product_id, seller_id, store_name, product_name, product_unit_price, product_thumbnail_url, status, quantity, sub_total, delivery_date) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
//				for (OrderDetails o : orderDetails) {
//					pst2.setInt(1, generatedId);
//					pst2.setInt(2, o.getProductId());
//					pst2.setInt(3, o.getSellerId());
//					pst2.setString(4, o.getStoreName());
//					pst2.setString(5, o.getProductName());
//					pst2.setDouble(6, o.getProductUnitPrice());
//					pst2.setString(7, o.getProductThumbnailUrl());
//					pst2.setString(8, o.getStatus());
//					pst2.setInt(9, o.getQuantity());
//					pst2.setDouble(10, o.getSubTotal());
//					pst2.setDate(11, o.getDeliveryDate());
//
//					pst2.addBatch();
//				}
//				pst2.executeBatch();
//
//				PreparedStatement pst3 = db.get().prepareStatement("DELETE FROM carts WHERE customer_id = ?");
//				pst3.setInt(1, a.getCustomerId());
//				pst3.executeUpdate();
//
//				// send email
//				StringBuilder orderDetailString = new StringBuilder();
//				for (OrderDetails o : orderDetails) {
//					orderDetailString.append("<tr>");
//					orderDetailString.append("<td>" + o.getProductName() + "</td>");
//					orderDetailString.append("<td>" + o.getQuantity() + "</td>");
//					orderDetailString.append("<td>" + o.getSubTotal() + "</td>");
//					orderDetailString.append("</tr>");
//				}
//
//				String customerEmail = String.format("""
//						<html>
//						<head>
//						<style>
//							.header {
//								width: 400px;
//								background-color: #04AA6D;
//								color: white;
//								padding: 10px 20px;
//							}
//							table {
//							  border-collapse: collapse;
//							  width: 400px;
//							}
//
//							td, th {
//							  border: 1px solid #ddd;
//							  padding: 8px;
//							}
//
//							th {
//							  padding-top: 12px;
//							  padding-bottom: 12px;
//							  text-align: left;
//							  background-color: #04AA6D;
//							  color: white;
//							}
//						</style>
//						</head>
//						<body>
//							<h1 class="header">Order Placed</h1>
//							<p>Your order is placed successfully. The order is as follows:</p>
//							<table>
//								<tr>
//									<th>Product</th>
//									<th>Quantity</th>
//									<th>Price</th>
//								</tr>
//								%s
//							</table>
//						</body>
//						</html>
//						""", orderDetailString.toString());
//
//				String sellerEmail = String.format("""
//						<html>
//						<head>
//						<style>
//							.header {
//								width: 400px;
//								background-color: #04AA6D;
//								color: white;
//								padding: 10px 20px;
//							}
//							table {
//							  border-collapse: collapse;
//							  width: 400px;
//							}
//
//							td, th {
//							  border: 1px solid #ddd;
//							  padding: 8px;
//							}
//
//							th {
//							  padding-top: 12px;
//							  padding-bottom: 12px;
//							  text-align: left;
//							  background-color: #04AA6D;
//							  color: white;
//							}
//						</style>
//						</head>
//						<body>
//							<h1 class="header">New Order</h1>
//							<p>You got a new order. The order is as follows:</p>
//							<table>
//								<tr>
//									<th>Product</th>
//									<th>Quantity</th>
//									<th>Price</th>
//								</tr>
//								%s
//							</table>
//						</body>
//						</html>
//						""", orderDetailString.toString());
//
//				mailer.sendContentEmail("humahfuj@gmail.com", "Order Placed", customerEmail);
//				mailer.sendContentEmail("humahfuj@gmail.com", "New Order", sellerEmail);
//				return a;
//			}
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return null;
	}

	private void sendEmail(List<OrderDetailsDto> orderDetails) {
						// send email
				StringBuilder orderDetailString = new StringBuilder();
				for (OrderDetailsDto o : orderDetails) {
					orderDetailString.append("<tr>");
					orderDetailString.append("<td>" + o.getProductName() + "</td>");
					orderDetailString.append("<td>" + o.getQuantity() + "</td>");
					orderDetailString.append("<td>" + o.getSubTotal() + "</td>");
					orderDetailString.append("</tr>");
				}

				String customerEmail = String.format("""
						<html>
						<head>
						<style>
							.header {
								width: 400px;
								background-color: #04AA6D;
								color: white;
								padding: 10px 20px;
							}
							table {
							  border-collapse: collapse;
							  width: 400px;
							}

							td, th {
							  border: 1px solid #ddd;
							  padding: 8px;
							}

							th {
							  padding-top: 12px;
							  padding-bottom: 12px;
							  text-align: left;
							  background-color: #04AA6D;
							  color: white;
							}
						</style>
						</head>
						<body>
							<h1 class="header">Order Placed</h1>
							<p>Your order is placed successfully. The order is as follows:</p>
							<table>
								<tr>
									<th>Product</th>
									<th>Quantity</th>
									<th>Price</th>
								</tr>
								%s
							</table>
						</body>
						</html>
						""", orderDetailString.toString());

				String sellerEmail = String.format("""
						<html>
						<head>
						<style>
							.header {
								width: 400px;
								background-color: #04AA6D;
								color: white;
								padding: 10px 20px;
							}
							table {
							  border-collapse: collapse;
							  width: 400px;
							}

							td, th {
							  border: 1px solid #ddd;
							  padding: 8px;
							}

							th {
							  padding-top: 12px;
							  padding-bottom: 12px;
							  text-align: left;
							  background-color: #04AA6D;
							  color: white;
							}
						</style>
						</head>
						<body>
							<h1 class="header">New Order</h1>
							<p>You got a new order. The order is as follows:</p>
							<table>
								<tr>
									<th>Product</th>
									<th>Quantity</th>
									<th>Price</th>
								</tr>
								%s
							</table>
						</body>
						</html>
						""", orderDetailString.toString());

				mailer.sendContentEmail("humahfuj@gmail.com", "Order Placed", customerEmail);
				mailer.sendContentEmail("humahfuj@gmail.com", "New Order", sellerEmail);
	}

	public OrderDto getOrder(int id) {
		if(orderRepository.existsById(id)) {
			return orderRepository.findById(id).map(OrderMapper::toDTO).orElse(null);
		}
		return null;
	}

	// get a customers all orders by customer id
	public List<OrderDto> getOrders(int id) {
		return orderRepository.findByCustomerId(id).stream().map(OrderMapper::toDTO).toList();
//		try {
//			pst = db.get().prepareStatement(
//					"SELECT order_id, order_date, order_total, customer_id, discount, shipping_charge, tax, shipping_street, shipping_city, shipping_post_code, shipping_state, shipping_country, status, sub_total, payment_status, payment_method, card_number, card_cvv, card_holder_name, card_expiry_date, gateway_fee FROM orders WHERE customer_id = ? ORDER BY order_id DESC");
//			pst.setInt(1, id);
//			ResultSet rs = pst.executeQuery();
//			List<Order> o = new ArrayList<>();
//			Order a;
//			while (rs.next()) {
//				a = new Order();
//				a.setId(rs.getInt(1));
//				a.setOrderDate(rs.getDate(2));
//				a.setOrderTotal(rs.getDouble(3));
//				a.setCustomerId(rs.getInt(4));
//				a.setDiscount(rs.getDouble(5));
//				a.setShippingCharge(rs.getDouble(6));
//				a.setTax(rs.getDouble(7));
//				a.setShippingStreet(rs.getString(8));
//				a.setShippingCity(rs.getString(9));
//				a.setShippingPostCode(rs.getString(10));
//				a.setShippingState(rs.getString(11));
//				a.setShippingCountry(rs.getString(12));
//				a.setStatus(rs.getString(13));
//				a.setSubTotal(rs.getDouble(14));
//				a.setPaymentStatus(rs.getString(15));
//				a.setPaymentMethod(rs.getString(16));
//				a.setCardNumber(rs.getString(17));
//				a.setCardCvv(rs.getString(18));
//				a.setCardHolderName(rs.getString(19));
//				a.setCardExpiryDate(rs.getString(20));
//				a.setGatewayFee(rs.getDouble(21));
//				o.add(a);
//			}
//			return o;
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return null;
	}

	public OrderDetailsDto trackOrder(int id) {

		return orderDetailsRepository.findById(id).map(OrderDetailsMapper::toDTO).orElse(null);
//		try {
//			pst = db.get().prepareStatement(
//					"SELECT order_details_id, order_id, product_id, seller_id, store_name, product_name, product_unit_price, product_thumbnail_url, status, quantity, sub_total, delivery_date FROM order_details WHERE order_details_id = ?");
//			pst.setInt(1, id);
//			ResultSet rs = pst.executeQuery();
//			if (rs.next()) {
//				OrderDetails a = new OrderDetails();
//				a.setId(rs.getInt(1));
//				a.setOrderId(rs.getInt(2));
//				a.setProductId(rs.getInt(3));
//				a.setSellerId(rs.getInt(4));
//				a.setStoreName(rs.getString(5));
//				a.setProductName(rs.getString(6));
//				a.setProductUnitPrice(rs.getDouble(7));
//				a.setProductThumbnailUrl(rs.getString(8));
//				a.setStatus(rs.getString(9));
//				a.setQuantity(rs.getInt(10));
//				a.setSubTotal(rs.getDouble(11));
//				a.setDeliveryDate(rs.getDate(12));
//				return a;
//			}
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return null;
	}

	public boolean isProductPurchased(int customerId, int productId) {

		return orderDetailsRepository.isProductPurchased(customerId, productId);

//		try {
//			pst = db.get().prepareStatement("""
//						SELECT COUNT(*)
//						FROM order_details
//						JOIN orders USING(order_id)
//						WHERE product_id = ? AND customer_id = ?
//					""");
//			pst.setInt(1, productId);
//			pst.setInt(2, customerId);
//			ResultSet rs = pst.executeQuery();
//			if (rs.next()) {
//				if (rs.getInt(1) > 0) {
//					return true;
//				}
//			}
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return false;
	}

	public List<ProductDto> searchProducts(String q) {
		return productRepository.findActiveProductsByTitle(q).stream().map(ProductMapper::toDto).toList();

//		List<Product> list = new ArrayList<>();
//		try {
//			pst = db.get().prepareStatement(
//					"SELECT product_id, title, thumbnail_url, description, regular_price, sale_price, category, stock_status, stock_count, products.status "
//							+ "FROM products JOIN sellers USING(seller_id)"
//							+ "WHERE products.status = 'Active' AND sellers.status = 'Active' AND title LIKE ?");
//			pst.setString(1, "%".concat(q).concat("%"));
//			ResultSet rs = pst.executeQuery();
//			Product p;
//			while (rs.next()) {
//				p = new Product();
//				p.setId(rs.getInt(1));
//				p.setTitle(rs.getString(2));
//				p.setThumbnailUrl(rs.getString(3));
//				p.setDescription(rs.getString(4));
//				p.setRegularPrice(rs.getString(5));
//				p.setSalePrice(rs.getString(6));
//				p.setCategory(rs.getString(7));
//				p.setStockStatus(rs.getString(8));
//				p.setStockCount(rs.getString(9));
//				p.setStatus(rs.getString(10));
//				list.add(p);
//			}
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return list;
	}

	public boolean sendVerificationCode(CustomerDto a) {
		try {
			Random random = new Random();
			int randomCode = random.nextInt(999999 - 100000 + 1) + 100000;

			if(verificationCodeRepository.existsByCustomerId(a.getId())) {
				verificationCodeRepository.deleteByCustomerId(a.getId());
			}
			VerificationCode verificationCode = new VerificationCode();
			verificationCode.setCustomer(entityManager.find(Customer.class, a.getId()));
			verificationCode.setCode(randomCode);
			verificationCodeRepository.save(verificationCode);

//			pst = db.get().prepareStatement("DELETE FROM verification_code WHERE user_id = ?");
//			pst.setInt(1, a.getId());
//			pst.executeUpdate();
//
//			pst = db.get().prepareStatement("INSERT INTO verification_code (user_id, code) VALUES (?, ?)");
//			pst.setInt(1, a.getId());
//			pst.setInt(2, randomCode);
//			pst.executeUpdate();

			mailer.sendContentEmail("humahfuj@gmail.com", "Verification Code",
					"<h2>Verification code is : " + String.valueOf(randomCode) + "</h2>");

			return true;
		} catch (Exception e) {
			System.out.println(e);
		}
		return false;
	}

	public boolean verifyCode(int userId, int code) {
		VerificationCode verificationCode = verificationCodeRepository.findByCustomerIdAndCode(userId, code);
		if(verificationCode == null) return false;
		mailer.sendContentEmail("humahfuj@gmail.com", "Email Verified",
				"<h2>Email verification is complete</h2>");
		verificationCodeRepository.deleteById(verificationCode.getId());
		Customer customer = verificationCode.getCustomer();
		customer.setEmailVerified(true);
		customerRepository.save(customer);
		return true;

//		try {
//			pst = db.get().prepareStatement("SELECT * FROM verification_code WHERE user_id = ? AND code = ?");
//			pst.setInt(1, userId);
//			pst.setInt(2, code);
//			ResultSet rs = pst.executeQuery();
//			if (rs.next()) {
//				mailer.sendContentEmail("humahfuj@gmail.com", "Email Verified",
//						"<h2>Email verification is complete</h2>");
//
//				pst = db.get().prepareStatement("DELETE FROM verification_code WHERE user_id = ?");
//				pst.setInt(1, userId);
//				pst.executeUpdate();
//
//				pst = db.get().prepareStatement("UPDATE customers SET email_verified = true WHERE customer_id = ?");
//				pst.setInt(1, userId);
//				pst.executeUpdate();
//				return true;
//			}
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return false;
	}
}
