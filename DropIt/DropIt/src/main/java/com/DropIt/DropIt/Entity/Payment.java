package com.DropIt.DropIt.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class Payment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int paymentId;
	private String modeOfPayment;
	private double amount;
	private long transactionId;
	private LocalDateTime paymentAt;
	
	@JoinColumn(name = "orderIdInPayment")
	@OneToOne
	private Orders orderIdInPayment;
}
