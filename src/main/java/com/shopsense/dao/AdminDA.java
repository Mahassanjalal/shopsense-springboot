package com.shopsense.dao;

import java.util.List;
import com.shopsense.entity.*;
import com.shopsense.mapper.*;
import com.shopsense.model.*;
import com.shopsense.repository.*;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.shopsense.dto.StatusUpdate;
import com.shopsense.service.EmailService;

@Service
public class AdminDA {
	@Autowired
	EmailService mailer;
	@Autowired
	AdminRepository adminRepo;
	@Autowired
	SellerRepository sellerRepo;
	@Autowired
	CustomerRepository customerRepository;
	@Autowired
	ProductRepository productRepo;
	@Autowired
	OrderRepository orderRepo;
    @Autowired
    private OrderDetailsRepository orderDetailsRepository;
    @Autowired
    private RevenueProfitRepository revenueProfitRepository;

	@Autowired
	EntityManager entityManager;

	public Admin findByEmail(String email) throws UsernameNotFoundException {
        return adminRepo.findByEmail(email).orElse(null);
	}

	public List<ProductDto> getAllProducts() {
		return productRepo.findAll().stream().map(ProductMapper::toDto).toList();
	}

	public ProductDto updateProduct(ProductDto a) {
		if (productRepo.existsById(a.getId())) {
			// Save (update) the product
			productRepo.save(ProductMapper.toEntity(a, sellerRepo.findById(a.getSellerId()).get(), entityManager.getReference(Category.class, a.getCategoryId())));
		}
		return a;
	}

	public List<SellerDto> getAllSellers() {
		return sellerRepo.findAll().stream().map(SellerMapper::toDto).toList();
	}

	public StatusUpdate updateSeller(StatusUpdate a) {

		Seller seller = sellerRepo.findById(a.getId()).orElse(null);
		if (seller != null) {
			seller.setStatus(a.getStatus());
			sellerRepo.save(seller);
			return a;
		} else {
			return null;
		}

//		try {
//			pst = db.get().prepareStatement("UPDATE sellers SET status = ? WHERE seller_id = ?");
//			pst.setString(1, a.getStatus());
//			pst.setInt(2, a.getId());
//			int x = pst.executeUpdate();
//			if (x != -1) {
//				return a;
//			}
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return null;
	}

	public List<CustomerDto> getAllCustomers() {
		return customerRepository.findAll().stream().map(CustomerMapper::toDto).toList();
	}

	public StatusUpdate updateCustomer(StatusUpdate a) {

		Customer customer = customerRepository.findById(a.getId()).orElse(null);
		if (customer != null) {
			customer.setStatus(a.getStatus());
			customerRepository.save(customer);
			return a;
		} else {
			return null;
		}

//		try {
//			pst = db.get().prepareStatement("UPDATE customers SET status = ? WHERE customer_id = ?");
//			pst.setString(1, a.getStatus());
//			pst.setInt(2, a.getId());
//			int x = pst.executeUpdate();
//			if (x != -1) {
//				return a;
//			}
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return null;
	}

	public List<OrderDto> getOrders() {
		return orderRepo.findAll().stream().map(OrderMapper::toDTO).toList();
//		try {
//			pst = db.get().prepareStatement(
//					"SELECT order_id, order_date, order_total, customer_id, discount, shipping_charge, tax, shipping_street, shipping_city, shipping_post_code, shipping_state, shipping_country, orders.status, orders.sub_total, payment_status, payment_method, card_number, card_cvv, card_holder_name, card_expiry_date, gateway_fee FROM orders JOIN order_details USING(order_id) ORDER BY order_id DESC");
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

	public OrderDto getOrder(int orderId) {
		if(orderRepo.existsById(orderId)) {
			return orderRepo.findById(orderId).map(OrderMapper::toDTO).orElse(null);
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
//						"SELECT order_details_id, order_id, product_id, seller_id, store_name, product_name, product_unit_price, product_thumbnail_url, status, quantity, sub_total, delivery_date FROM order_details WHERE order_id = ?");
//				pst2.setInt(1, orderId);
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

	@Transactional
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
			Order order = orderRepo.findById(o.getOrderId())
					.orElseThrow(() -> new RuntimeException("Order not found with ID: " + o.getOrderId()));
			order.setStatus(overallStatus);
			orderRepo.save(order);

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
				Seller seller = sellerRepo.findById(orderDetails.getSeller().getId())
						.orElseThrow(() -> new RuntimeException("Seller not found with ID: " + orderDetails.getSeller().getId()));
				seller.setBalance(seller.getBalance() + revenueProfit.getSellerProfit());
				sellerRepo.save(seller);
			}

			// Send email notification about the status update
			mailer.sendContentEmail(
					"humahfuj@gmail.com",
					"Order Status Changed",
					"<h1>Update of your order status</h1>" +
							"<h2>Your order #" + o.getOrderId() +
							" is now " + o.getStatus() + "</h2>"
			);

		} else {
			return false;
		}
		return false;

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
//			String status = "Processing";
//			while (rs.next()) {
//				String s = rs.getString(1);
//				if (s.equals("Canceled") || s.equals("Delivered") || s.equals("Refunded")) {
//					status = "Completed";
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
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return success;
	}

	public List<OrderDto> getShippedOrders() {
		return orderRepo.findOrdersWithShippedItems().stream().map(OrderMapper::toDTO).toList();
//		try {
//			pst = db.get().prepareStatement(
//					"SELECT order_id, order_date, order_total, customer_id, discount, shipping_charge, tax, shipping_street, shipping_city, shipping_post_code, shipping_state, shipping_country, orders.status, orders.sub_total, payment_status, payment_method, card_number, card_cvv, card_holder_name, card_expiry_date, gateway_fee FROM orders JOIN order_details USING(order_id) ORDER BY order_id DESC");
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
//
//				// checking any of order details is shipped
//				boolean isShipped = false;
//				PreparedStatement pst2 = db.get()
//						.prepareStatement("SELECT status FROM order_details WHERE order_id = ?");
//				pst2.setInt(1, a.getId());
//				ResultSet rs2 = pst2.executeQuery();
//				while (rs2.next()) {
//					if (rs2.getString(1).equals("Shipped")) {
//						isShipped = true;
//					}
//				}
//
//				// if isShipped is true that mean one of order details is shipped
//				if (isShipped) {
//					o.add(a);
//				}
//			}
//			return o;
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return null;
	}
}
