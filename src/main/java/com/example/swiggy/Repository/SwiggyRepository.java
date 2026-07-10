package com.example.swiggy.Repository;

import com.example.swiggy.Entity.SwiggyOrders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SwiggyRepository
        extends JpaRepository<SwiggyOrders, Long> {

}
