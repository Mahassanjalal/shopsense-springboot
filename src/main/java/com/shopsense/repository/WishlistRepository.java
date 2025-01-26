package com.shopsense.repository;

import java.util.List;

import com.shopsense.dto.WishlistDetailDto;
import org.springframework.data.jpa.repository.JpaRepository;
import com.shopsense.entity.Wishlist;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface WishlistRepository extends JpaRepository<Wishlist, Integer> {

	@Transactional
	void deleteByCustomerIdAndProductId(int customerId, int productId);

	boolean existsByCustomerIdAndProductId(int customerId, int productId);

	List<Wishlist> findAllByCustomerId(int customerId);

	@Query("""
    select new com.shopsense.dto.WishlistDetailDto(
        w.customer.id, 
        w.product.id, 
        p.title, 
        p.thumbnailUrl, 
        p.salePrice, 
        p.stockStatus
    ) 
    from Wishlist w 
    join w.product p 
    where w.customer.id = :customerId
""")
	List<WishlistDetailDto> findAllDetailsByCustomerId(@Param("customerId") int customerId);
}
