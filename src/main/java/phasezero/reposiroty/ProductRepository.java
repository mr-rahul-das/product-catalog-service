package phasezero.reposiroty;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import phasezero.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
	
    boolean existsByPartNumber(String partNumber);
    
    Product findByPartNumber(String partNumber);
    
    List<Product> findByPartNameContainingIgnoreCase(String searchText);
    
    List<Product> findByCategoryIgnoreCase(String category);

	List<Product> findAllByOrderByPriceAsc();
	
	@Query("SELECT SUM(prod.price * prod.stock) FROM Product prod")
    Double getTotalInventoryValue();

}
