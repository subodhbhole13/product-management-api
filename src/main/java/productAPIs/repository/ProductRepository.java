package productAPIs.repository;

import productAPIs.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Select p from Product p where p.name ='' and p.price ;
    Optional<Product> findByNameAndPrice(String name, Double price);

    //    @Query("Select p from Product p ORDER BY p.createdAt DESC LIMIT 1")
//      Product getLatestProduct();
        Product findTopByOrderByCreatedAtDesc();



//    @Query("Select p from Product p where LOWER(p.name) LIKE LOWER (CONCAT('%',:keyword,'%'))")
//    List<Product> searchProductByName(String keyword);

    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Product> searchProductByName(@Param("keyword") String keyword);
}
//    Product findByNameContainingIgnoreCase();

