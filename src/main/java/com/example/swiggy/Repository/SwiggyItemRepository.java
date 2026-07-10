package com.example.swiggy.Repository;

import com.example.swiggy.Entity.SwiggyItems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SwiggyItemRepository
        extends JpaRepository<SwiggyItems, Long> {

}
