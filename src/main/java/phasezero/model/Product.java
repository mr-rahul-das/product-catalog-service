package phasezero.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;

	@Column(nullable = false, unique = true)
	private String partNumber;

	@Column(nullable = false)
	private String partName;

	private String category;

	@Column(nullable = false)
	private double price;

	@Column(nullable = false)
	private int stock;

	public Product() {
	}

	public Product(String partNumber, String partName, String category, double price, int stock) {
		this.partNumber = partNumber;
		this.partName = partName;
		this.category = category;
		this.price = price;
		this.stock = stock;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getPartNumber() {
		return partNumber;
	}

	public void setPartNumber(String partNumber) {
		this.partNumber = partNumber;
	}

	public String getPartName() {
		return partName;
	}

	public void setPartName(String partName) {
		this.partName = partName;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public double getInventoryValue() {
		return price * stock;
	}

	@PrePersist
	@PreUpdate
	public void normalize() {
		this.partName = this.partName.toLowerCase();
	}

	@Override
	public String toString() {
		return "Product [id=" + id + ", partNumber=" + partNumber + ", partName=" + partName + ", category=" + category
				+ ", price=" + price + ", stock=" + stock + "]";
	}

}
