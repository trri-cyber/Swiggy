package com.example.swiggy.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "orders")
@Getter
@Setter
public class SwiggyOrders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    private String name;

    private int quantity;

    @ManyToOne
    @JoinColumn(name = "item_id")
    private SwiggyItems item;

}
