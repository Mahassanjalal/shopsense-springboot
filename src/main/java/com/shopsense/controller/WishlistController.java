package com.shopsense.controller;

import java.util.List;

import com.shopsense.dto.WishlistDetailDto;
import com.shopsense.model.WishListDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shopsense.service.WishlistService;

@RestController
@RequestMapping("/wishlist")
public class WishlistController {

	@Autowired
	WishlistService ws;

	@PostMapping("/add")
	public boolean addToWishlist(@RequestBody WishListDto wishlist) {
		return ws.addToWishlist(wishlist);
	}

	@PostMapping("/remove")
	public boolean removeFromWishlist(@RequestBody WishListDto wishlist) {
		return ws.removeFromWishlist(wishlist);
	}

	@PostMapping("/check")
	public boolean isWishlisted(@RequestBody WishListDto wishlist) {
		return ws.isWishlisted(wishlist);
	}

	@GetMapping
	public List<WishlistDetailDto> findAllByCustomerId(@RequestParam int customerId) {
		return ws.findAllByCustomerId(customerId);
	}
}
