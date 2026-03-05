/**
 * 
 */
package edu.jecrc.sdt.class_object;

/**
 * 
 */
public class Product {
	int id;
	String brand;
	String name;
	double price;
	
	
	public Product(int id, String brand, String name, double price) {
		this.id = id;
		this.brand = brand;
		this.name = name;
		this.price = price;
	}
	
	@Override
	public String toString() {
		return "ID: " + id + ", Brand: " + brand + ", Name: " + name + ", Price: " + price;
	}
	
	@Override
	public boolean equals(Object obj) {
		Product product = (Product) obj;
		if(this.id == id && this.price == price && this.brand.equals(product.brand) && this.name.equals(product.name)) {
			return true;
		}
		else {
			return false;
		}
	}
	
	@Override
	public int hashCode() {
		return java.util.Objects.hash(id,brand,name,price);
	}
}
