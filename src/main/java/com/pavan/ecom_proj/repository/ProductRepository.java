package com.pavan.ecom_proj.repository;

import com.pavan.ecom_proj.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {
    @Query("SELECT p from Product p WHERE " +
            "LOWER(p.name) like LOWER(CONCAT('%', :keyword,'%')) OR " +
            "LOWER(p.brand) like LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(p.category) like LOWER(CONCAT('%', :keyword, '%'))")
    public List<Product> searchKeyword(String keyword);
}
