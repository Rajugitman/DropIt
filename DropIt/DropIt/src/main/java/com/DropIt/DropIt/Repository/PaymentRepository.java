package com.DropIt.DropIt.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.DropIt.DropIt.Entity.*;

public interface PaymentRepository extends JpaRepository<User, Integer>{
}
