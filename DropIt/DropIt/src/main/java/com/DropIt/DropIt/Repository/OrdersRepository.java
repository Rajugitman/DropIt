package com.DropIt.DropIt.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.DropIt.DropIt.Entity.*;

public interface OrdersRepository extends JpaRepository<User, Integer>{
}
