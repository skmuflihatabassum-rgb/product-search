package com.ecommerce.product_search.repository;

import com.ecommerce.product_search.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    // ===== DERIVED QUERY METHODS =====

    // Find by category
    List<Product> findByCategory(String category);

    // Find by price range
    List<Product> findByPriceBetween(double min, double max);

    // ===== JPQL QUERIES =====

    // Sort all products by price ascending
    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> findAllSortedByPrice();

    // Find products above a price
    @Query("SELECT p FROM Product p WHERE p.price > :price")
    List<Product> findExpensiveProducts(@Param("price") double price);

    // Find by category using JPQL
    @Query("SELECT p FROM Product p WHERE p.category = :category")
    List<Product> findByCategoryJPQL(@Param("category") String category);
}