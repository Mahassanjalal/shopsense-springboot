package com.shopsense.dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.shopsense.entity.Coupon;
import com.shopsense.repository.CouponRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CouponDA {

	@Autowired
	CouponRepository couponRepository;

	public Coupon checkCoupon(String code) {
		return couponRepository. findByCouponCode(code);

//		Coupon c = null;
//		try {
//			pst = db.get().prepareStatement(
//					"SELECT coupon_id, coupon_code, coupon_value, coupon_type FROM coupons WHERE coupon_code = ? AND status = 'Active'");
//			pst.setString(1, code);
//			ResultSet rs = pst.executeQuery();
//			if (rs.next()) {
//				c = new Coupon();
//				c.setId(rs.getInt(1));
//				c.setCouponCode(rs.getString(2));
//				c.setCouponValue(rs.getInt(3));
//				c.setCouponType(rs.getString(4));
//			}
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		return c;
	}

	public List<Coupon> getAllCoupons() {
		return couponRepository.findAll();
	}

	public Coupon createCoupon(Coupon c) {
		return couponRepository.save(c);
	}

	public boolean updateCoupon(Coupon c) {
		if(couponRepository.existsById(c.getId())) {
			couponRepository.save(c);
			return true;
		}
		return false;
	}

	public boolean deleteCoupon(int couponId) {
		if(couponRepository.existsById(couponId)) {
			couponRepository.deleteById(couponId);
			return true;
		}
		return false;
	}
}
