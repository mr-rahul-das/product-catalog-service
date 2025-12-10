package phasezero.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import phasezero.model.Product;
import phasezero.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
	

    @Autowired
    private ProductService productService;
    
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        Product savedProduct = productService.addProduct(product);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Product>> search(@RequestParam String name) {
        List<Product> products = productService.search(name);
        return ResponseEntity.ok(products);
    }
    
    @GetMapping("/filter")
    public ResponseEntity<List<Product>> filterByCategory(@RequestParam String category) {
        List<Product> products = productService.filterByCategory(category);
        return ResponseEntity.ok(products);
    }
    
    @GetMapping("/price")
    public ResponseEntity<List<Product>> sortByPrice() {
        List<Product> products = productService.sortByPrice();
        return ResponseEntity.ok(products);
    }
    
    @GetMapping("/inventory/value")
    public ResponseEntity<Map<String, Double>> getTotalInventoryValue() {
        double totalValue = productService.getTotalInventoryValue();
        Map<String, Double> response = new HashMap<>();
        response.put("totalInventoryValue", totalValue);
        return ResponseEntity.ok(response);
    }
   
    
    
    
    

}
