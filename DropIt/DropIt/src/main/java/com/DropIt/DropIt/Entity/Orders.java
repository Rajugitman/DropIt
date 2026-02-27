package com.DropIt.DropIt.Entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class Orders {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private long orderId;

    private Double totalAmount;
    private String orderStatus;
    private LocalDateTime createdAt = LocalDateTime.now();

    // Orders placed (Customer)
    @JoinColumn(name = "ordersPlaced")
    @ManyToOne
    private User ordersPlaced;

    // Orders picked (Picker)
    @JoinColumn(name = "ordersPicked")
    @ManyToOne
    private User ordersPicked;

    // Orders delivered (Rider)
    @JoinColumn(name = "ordersDelivered")
    @ManyToOne
    private User ordersDelivered;
    
    //@JoinColumn(name = "listOfProductsInOrders")
    @ManyToMany
    private List<Store_Product> listOfProductsInOrders;

    @JoinColumn(name = "paymentInOrders")
    @OneToOne(mappedBy = "orderIdInPayment", cascade = CascadeType.ALL)
    private Payment paymentInOrders;
    
}
