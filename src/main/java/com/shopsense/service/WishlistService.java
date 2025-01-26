package com.shopsense.service;

import java.util.List;

import com.shopsense.dto.WishlistDetailDto;
import com.shopsense.entity.Customer;
import com.shopsense.entity.Product;
import com.shopsense.mapper.WishListMapper;
import com.shopsense.model.WishListDto;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shopsense.dao.WishlistDA;
import com.shopsense.repository.WishlistRepository;

@Service
public class WishlistService {

	@Autowired
	WishlistRepository wr;
	
	@Autowired
	WishlistDA da;
	@Autowired
	EntityManager em;

	public boolean addToWishlist(WishListDto wishlist) {
		wr.save(WishListMapper.toEntity(wishlist, em.getReference(Customer.class, wishlist.getCustomerId()), em.getReference(Product.class, wishlist.getProductId())));
		return true;
	}

	public boolean removeFromWishlist(WishListDto wishlist) {
		wr.deleteByCustomerIdAndProductId(wishlist.getCustomerId(), wishlist.getProductId());
		return true;
	}

	public boolean isWishlisted(WishListDto wishlist) {
		return wr.existsByCustomerIdAndProductId(wishlist.getCustomerId(), wishlist.getProductId());
	}

	public List<WishlistDetailDto> findAllByCustomerId(int customerId) {
		return da.findAllByCustomerId(customerId);
	}
}
