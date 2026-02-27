package com.DropIt.DropIt.Entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class User {
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private int userId;
	private String userName;
	private String email;
	private String password;
	private long phone;
	private String address;
	private boolean activeStatus;
	private LocalDateTime createdAt=LocalDateTime.now();
	
	@ManyToOne
	@JoinColumn(name = "role_id")
	private Role role;
	
	//@JoinColumn(name = "listOfOrdersCustomer")
	@OneToMany(mappedBy = "ordersPlaced")
	private List<Orders> listOfOrdersCustomer;
	
	//@JoinColumn(name = "listOfOrdersPicker")
	@OneToMany(mappedBy = "ordersPicked")
	private List<Orders> listOfOrdersPicker;
	
	//@JoinColumn(name = "listOfOrdersRider")
	@OneToMany(mappedBy = "ordersDelivered")
	private List<Orders> listOfOrdersRider;
	
	//@JoinColumn(name = "listOfProductsAdmin")
	@OneToMany(mappedBy = "adminIdInProduct")
	private List<Product> listOfProductsAdmin;
	
	//@JoinColumn(name = "listOfProductsLoader")
	@OneToMany(mappedBy = "loaderId")
	private List<Store_Product> listOfProductsLoader;
}
