package com.shopsense.dao;

import java.util.List;

import com.shopsense.entity.*;
import com.shopsense.mapper.OrderDetailsMapper;
import com.shopsense.mapper.OrderMapper;
import com.shopsense.mapper.ProductMapper;
import com.shopsense.mapper.SellerMapper;
import com.shopsense.model.*;
import com.shopsense.repository.*;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.shopsense.service.EmailService;

@Service
public class SellerDA {
	@Autowired
	EmailService mailer;
	@Autowired
	SellerRepository sellerRepository;
	@Autowired
	ProductRepository productRepository;
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private OrderDetailsRepository orderDetailsRepository;
	@Autowired
	EntityManager entityManager;
    @Autowired
    private RevenueProfitRepository revenueProfitRepository;

	public Seller findByEmail(String email) throws UsernameNotFoundException {
		return sellerRepository.findByEmail(email).orElse(null);
	}

	public SellerDto login(SellerDto a) {
		return sellerRepository.findByEmailAndPassword(a.getEmail(), a.getPassword())
				.map(SellerMapper::toDto).orElse(null);
	}

	public SellerDto signup(SellerDto a) {
		Seller seller = SellerMapper.toEntity(a);
		Seller savedSeller = sellerRepository.save(seller);
		return SellerMapper.toDto(savedSeller);
	}

	public SellerDto getSeller(int id) {
		return sellerRepository.findById(id).map(SellerMapper::toDto).orElse(null);
	}

	public ProductDto getProduct(int productId) {

		return productRepository.findById(productId).map(ProductMapper::toDto).orElse(null);

//		Product p = null;
//		try {
//			pst = db.get().prepareStatement(
//					"SELECT title, thumbnail_url, description, regular_price, sale_price, category, stock_status, stock_count, status, product_id FROM products WHERE product_id = ?");
//			pst.setInt(1, productId);
//			ResultSet rs = pst.executeQuery();
//			while (rs.next()) {
//				p = new Product();
//				p.setId(rs.getInt(10));
//				p.setTitle(rs.getString(1));
//				p.setThumbnailUrl(rs.getString(2));
//				p.setDescription(rs.getString(3));
//				p.setRegularPrice(rs.getString(4));
//				p.setSalePrice(rs.getString(5));
//				p.setCategory(rs.getString(6));
//				p.setStockStatus(rs.getString(7));
//				p.setStockCount(rs.getString(8));
//				p.setStatus(rs.getString(9));
//			}
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return p;
	}

	public List<ProductDto> getProducts(int sellerId) {

		return productRepository.findBySellerId(sellerId).stream().map(ProductMapper::toDto).toList();

//		List<Product> list = new ArrayList<>();
//		try {
//			pst = db.get().prepareStatement(
//					"SELECT products.title, thumbnail_url, products.description, regular_price, sale_price, categories.title, stock_status, stock_count, status, product_id FROM products JOIN categories ON category = category_id WHERE seller_id = ?");
//			pst.setInt(1, sellerId);
//			ResultSet rs = pst.executeQuery();
//			Product p;
//			while (rs.next()) {
//				p = new Product();
//				p.setId(rs.getInt(10));
//				p.setTitle(rs.getString(1));
//				p.setThumbnailUrl(rs.getString(2));
//				p.setDescription(rs.getString(3));
//				p.setRegularPrice(rs.getString(4));
//				p.setSalePrice(rs.getString(5));
//				p.setCategory(rs.getString(6));
//				p.setStockStatus(rs.getString(7));
//				p.setStockCount(rs.getString(8));
//				p.setStatus(rs.getString(9));
//				list.add(p);
//			}
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return list;
	}

	public ProductDto createProduct(ProductDto a) {
		Seller seller = sellerRepository.findById(a.getSellerId()).orElse(null);
		Product product = ProductMapper.toEntity(a, seller, entityManager.getReference(Category.class, a.getCategoryId()));
		productRepository.save(product);
		return ProductMapper.toDto(product);
//		try {
//			pst = db.get().prepareStatement(
//					"INSERT INTO products (title, thumbnail_url, description, regular_price, sale_price, category, stock_status, stock_count, seller_id, status)"
//							+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
//			pst.setString(1, a.getTitle());
//			pst.setString(2, a.getThumbnailUrl());
//			pst.setString(3, a.getDescription());
//			pst.setString(4, a.getRegularPrice());
//			pst.setString(5, a.getSalePrice());
//			pst.setString(6, a.getCategory());
//			pst.setString(7, a.getStockStatus());
//			pst.setString(8, a.getStockCount());
//			pst.setInt(9, a.getSellerId());
//			pst.setString(10, a.getStatus());
//			int x = pst.executeUpdate();
//			if (x != -1) {
//				return a;
//			}
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return null;
	}

	public boolean updateProduct(ProductDto p) {
		try {
			// Check if the product exists
			if (productRepository.existsById(p.getId())) {
				// Save (update) the product
				productRepository.save(ProductMapper.toEntity(p, sellerRepository.findById(p.getSellerId()).get(), entityManager.getReference(Category.class, p.getCategoryId())));
				return true; // Successfully updated
			} else {
				return false; // Product not found
			}
		} catch (Exception e) {
			e.printStackTrace();
			return false; // Error occurred while updating
		}

//		boolean success = false;
//		try {
//			pst = db.get().prepareStatement(
//					"UPDATE products SET title = ?, thumbnail_url = ?, description = ?, regular_price = ?, sale_price = ?, category = ?, stock_status = ?, stock_count = ? WHERE product_id = ?");
//			pst.setString(1, p.getTitle());
//			pst.setString(2, p.getThumbnailUrl());
//			pst.setString(3, p.getDescription());
//			pst.setString(4, p.getRegularPrice());
//			pst.setString(5, p.getSalePrice());
//			pst.setString(6, p.getCategory());
//			pst.setString(7, p.getStockStatus());
//			pst.setString(8, p.getStockCount());
//			pst.setInt(9, p.getId());
//			int r = pst.executeUpdate();
//			if (r != -1) {
//				success = true;
//			}
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return success;
	}

	public boolean deleteProduct(int id) {
		if(productRepository.existsById(id)) {
			productRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}

	// get a seller all orders by seller id
	public List<OrderDto> getOrders(int id) {
		return orderRepository.findOrdersBySellerId(id).stream().map(OrderMapper::toDTO).toList();
//		try {
//			pst = db.get().prepareStatement(
//					"SELECT DISTINCT order_id, order_date, order_total, customer_id, discount, shipping_charge, tax, shipping_street, shipping_city, shipping_post_code, shipping_state, shipping_country, orders.status, orders.sub_total, payment_status, payment_method, card_number, card_cvv, card_holder_name, card_expiry_date, gateway_fee FROM orders JOIN order_details USING(order_id) WHERE seller_id = ? ORDER BY order_id DESC");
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

	// get a order by order id and seller id have in order details
	public OrderDto getOrder(int orderId, int sellerId) {

		try {

			if(orderRepository.existsById(orderId)) {
				OrderDto orderDto = OrderMapper.toDTO(orderRepository.findById(orderId).get());
				List<OrderDetailsDto> orderDetailsDtos = orderDetailsRepository.findByOrderIdAndSellerId(orderId, sellerId).stream().map(OrderDetailsMapper::toDTO).toList();
				orderDto.setOrderDetails(orderDetailsDtos);
				return orderDto;
			} else {
				return null;
			}
		} catch (Exception e) {
			System.out.println("Error fetching order: " + e.getMessage());
		}
		return null;

//		try {
//			pst = db.get().prepareStatement(
//					"SELECT order_id, order_date, order_total, customer_id, discount, shipping_charge, tax, shipping_street, shipping_city, shipping_post_code, shipping_state, shipping_country, status, sub_total, payment_status, payment_method, card_number, card_cvv, card_holder_name, card_expiry_date, gateway_fee FROM orders WHERE order_id = ?");
//			pst.setInt(1, orderId);
//			ResultSet rs = pst.executeQuery();
//			if (rs.next()) {
//				Order a = new Order();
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
//
//				PreparedStatement pst2 = db.get().prepareStatement(
//						"SELECT order_details_id, order_id, product_id, seller_id, store_name, product_name, product_unit_price, product_thumbnail_url, status, quantity, sub_total, delivery_date FROM order_details WHERE order_id = ? AND seller_id = ?");
//				pst2.setInt(1, orderId);
//				pst2.setInt(2, sellerId);
//				ResultSet rs2 = pst2.executeQuery();
//				List<OrderDetails> orderDetails = new ArrayList<>();
//				OrderDetails o;
//				while (rs2.next()) {
//					o = new OrderDetails();
//					o.setId(rs2.getInt(1));
//					o.setOrderId(rs2.getInt(2));
//					o.setProductId(rs2.getInt(3));
//					o.setSellerId(rs2.getInt(4));
//					o.setStoreName(rs2.getString(5));
//					o.setProductName(rs2.getString(6));
//					o.setProductUnitPrice(rs2.getDouble(7));
//					o.setProductThumbnailUrl(rs2.getString(8));
//					o.setStatus(rs2.getString(9));
//					o.setQuantity(rs2.getInt(10));
//					o.setSubTotal(rs2.getDouble(11));
//					o.setDeliveryDate(rs2.getDate(12));
//					orderDetails.add(o);
//				}
//				a.setOrderDetails(orderDetails);
//				return a;
//			}
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return null;
	}

	public boolean updateOrder(OrderDetailsDto o) {
		OrderDetails orderDetails = orderDetailsRepository.findById(o.getId()).orElse(null);
		if(orderDetails != null) {
			orderDetails.setStatus(o.getStatus());
			orderDetailsRepository.save(orderDetails);

			List<OrderDetails> orderDetailsItems = orderDetailsRepository.findByOrderId(o.getOrderId());
			String overallStatus = "Completed";
			for (OrderDetails detail : orderDetailsItems) {
				if ("Pending".equals(detail.getStatus()) || "Processing".equals(detail.getStatus()) || "Shipped".equals(detail.getStatus())) {
					overallStatus = "Processing";
				}
			}
			// Update the main `Order` table's status
			Order order = orderRepository.findById(o.getOrderId())
					.orElseThrow(() -> new RuntimeException("Order not found with ID: " + o.getOrderId()));
			order.setStatus(overallStatus);
			orderRepository.save(order);

			// If the order detail item's status is "Delivered", update revenue and seller balance
			if ("Delivered".equals(o.getStatus())) {
				// Calculate and save revenue and profit
				RevenueProfit revenueProfit = new RevenueProfit();
				revenueProfit.setSeller(entityManager.getReference(Seller.class, orderDetails.getSeller().getId()));
				revenueProfit.setOrder(entityManager.getReference(Order.class, order.getId()));
				revenueProfit.setOrderDetails(entityManager.getReference(OrderDetails.class, orderDetails.getId()));
				revenueProfit.setDeliveryDate(o.getDeliveryDate());
				revenueProfit.setRevenue(o.getSubTotal());
				revenueProfit.setCosts(0);
				revenueProfit.setPlatformProfit(revenueProfit.getRevenue() * 0.02); // 2% platform commission
				revenueProfit.setSellerProfit(revenueProfit.getRevenue() - (revenueProfit.getCosts() + revenueProfit.getPlatformProfit()));

				revenueProfitRepository.save(revenueProfit);

				// Update seller's account balance
				Seller seller = sellerRepository.findById(orderDetails.getSeller().getId())
						.orElseThrow(() -> new RuntimeException("Seller not found with ID: " + orderDetails.getSeller().getId()));
				seller.setBalance(seller.getBalance() + revenueProfit.getSellerProfit());
				sellerRepository.save(seller);
			}

			// Send email notification about the status update
//			mailer.sendContentEmail(
//					"humahfuj@gmail.com",
//					"Order Status Changed",
//					"<h1>Update of your order status</h1>" +
//							"<h2>Your order #" + o.getOrderId() +
//							" is now " + o.getStatus() + "</h2>"
//			);
			return true;

		} else {
			return false;
		}
//		boolean success = false;
//		try {
//			pst = db.get().prepareStatement("UPDATE order_details SET status = ? WHERE order_details_id = ?");
//			pst.setString(1, o.getStatus());
//			pst.setInt(2, o.getId());
//			int r = pst.executeUpdate();
//			if (r != -1) {
//				success = true;
//			}
//
//			// checking any order-details table order is processing or not
//			pst = db.get().prepareStatement("SELECT status FROM order_details WHERE order_id = ?");
//			pst.setInt(1, o.getOrderId());
//			ResultSet rs = pst.executeQuery();
//			String status = "Completed";
//			while (rs.next()) {
//				String s = rs.getString(1);
//				if (s.equals("Pending") || s.equals("Processing") || s.equals("Shipped")) {
//					status = "Processing";
//				}
//			}
//
//			// update main order table status
//			pst = db.get().prepareStatement("UPDATE orders SET status = ? WHERE order_id = ?");
//			pst.setString(1, status);
//			pst.setInt(2, o.getOrderId());
//			pst.executeUpdate();
//
//			// if the orderDetails is delivered then update revenueProfit
//			if (o.getStatus().equals("Delivered")) {
//				RevenueProfit rp = new RevenueProfit();
//				rp.setSellerId(o.getSellerId());
//				rp.setOrderId(o.getOrderId());
//				rp.setDeliveryDate(o.getDeliveryDate());
//				rp.setOrderDetailsId(o.getId());
//				rp.setRevenue(o.getSubTotal());
//				rp.setCosts(0);
//				rp.setPlatformProfit(rp.getRevenue() * .02); // 2% platform commission
//				rp.setSellerProfit(rp.getRevenue() - (rp.getCosts() + rp.getPlatformProfit()));
//
//				pst = db.get().prepareStatement(
//						"INSERT INTO revenue_profit (seller_id, order_id, order_date, order_details_id, revenue, costs, platform_profit, seller_profit) VALUES (?, ?, ?, ?, ?, ?, ?, ?)");
//				pst.setInt(1, rp.getSellerId());
//				pst.setInt(2, rp.getOrderId());
//				pst.setDate(3, rp.getDeliveryDate());
//				pst.setInt(4, rp.getOrderDetailsId());
//				pst.setDouble(5, rp.getRevenue());
//				pst.setDouble(6, rp.getCosts());
//				pst.setDouble(7, rp.getPlatformProfit());
//				pst.setDouble(8, rp.getSellerProfit());
//				pst.executeUpdate();
//
//				// then update seller account balance
//				pst = db.get().prepareStatement("UPDATE sellers SET balance = balance + ? WHERE seller_id = ?");
//				pst.setDouble(1, rp.getSellerProfit());
//				pst.setInt(2, rp.getSellerId());
//				pst.executeUpdate();
//			}
//
//			mailer.sendContentEmail("humahfuj@gmail.com", "Order Status Changed",
//					"<h1>Update of your order status</h1>"
//					+ "<h2>Your order #" + o.getOrderId() + " is now " + o.getStatus() + "</h2>");
//
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return success;
	}
}
