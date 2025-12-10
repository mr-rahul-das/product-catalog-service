package phasezero.service;

import java.util.List;

import phasezero.model.Product;

public interface ProductService {

	Product addProduct(Product p);

	List<Product> getAllProducts();

	List<Product> search(String text);

	List<Product> filterByCategory(String category);

	List<Product> sortByPrice();

	double getTotalInventoryValue();

}
