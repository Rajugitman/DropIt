package com.DropIt.DropIt.Entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Store_Product {
	@Id
    private int productId;
    private String productName;
    private int quantity;
    private double price;
    
    @JoinColumn(name = "loaderId")
    @ManyToOne
    private User loaderId;
    
    //@JoinColumn(name = "listOfOrdersInStoreProduct")
    @ManyToMany(mappedBy = "listOfProductsInOrders")
    private List<Orders> listOfOrdersInStoreProduct;
    
}
