package phasezero.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import phasezero.exceptions.ProductAlreadyExistException;
import phasezero.exceptions.ProductNotFoundException;
import phasezero.model.Product;
import phasezero.reposiroty.ProductRepository;

@Service
public class ProductServiceImp implements ProductService {

	@Autowired
	private ProductRepository repo;

	@Override
	public Product addProduct(Product prod) {

		if (repo.existsByPartNumber(prod.getPartNumber())) {
			throw new ProductAlreadyExistException("partNumber already exists!");
		}

		if (prod.getPrice() < 0 || prod.getStock() < 0) {
			throw new ProductNotFoundException("price and stock cannot be negative!");
		}

		return repo.save(prod);
	}

	@Override
	public List<Product> getAllProducts() {
		return repo.findAll();
	}

	@Override
	public List<Product> search(String text) {
		return repo.findByPartNameContainingIgnoreCase(text);
	}

	@Override
	public List<Product> filterByCategory(String category) {
		return repo.findByCategoryIgnoreCase(category);
	}

	@Override
	public List<Product> sortByPrice() {
		return repo.findAllByOrderByPriceAsc();
	}

	@Override
	public double getTotalInventoryValue() {
		Double totalValue = repo.getTotalInventoryValue();
		return totalValue != null ? totalValue : 0.0;
	}
	
	
	
	

}
