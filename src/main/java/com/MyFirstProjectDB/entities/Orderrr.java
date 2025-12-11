package com.MyFirstProjectDB.entities;

import org.springframework.data.annotation.Id;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity

public class Orderrr {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String ProductName;
	private String ProductPrice;
	private String ProductStatus;
	
	// create constructor
	public Orderrr(int id, String productName, String productPrice, String productStatus) {
		super();
		this.id = id;
		ProductName = productName;
		ProductPrice = productPrice;
		ProductStatus = productStatus;
	}

	
	// constructor with Superclass method
	
	public Orderrr() {
		super();
		// TODO Auto-generated constructor stub
	}


	
	// create two string method
	
	@Override
	public String toString() {
		return "order [id=" + id + ", ProductName=" + ProductName + ", ProductPrice=" + ProductPrice
				+ ", ProductStatus=" + ProductStatus + "]";
	}

	
	// create getters and setters
	
	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getProductName() {
		return ProductName;
	}


	public void setProductName(String productName) {
		ProductName = productName;
	}


	public String getProductPrice() {
		return ProductPrice;
	}


	public void setProductPrice(String productPrice) {
		ProductPrice = productPrice;
	}


	public String getProductStatus() {
		return ProductStatus;
	}


	public void setProductStatus(String productStatus) {
		ProductStatus = productStatus;
	}
	

}
