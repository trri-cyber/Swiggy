package com.example.swiggy.Controller;

import com.example.swiggy.Entity.SwiggyItems;
import com.example.swiggy.Entity.SwiggyOrders;
import com.example.swiggy.Services.SwiggyServices;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SwiggyController {


    private final SwiggyServices swiggyServices;

    public SwiggyController(
            SwiggyServices swiggyServices) {

        this.swiggyServices = swiggyServices;
    }

    @PostMapping("/orders")
    public SwiggyOrders createOrder(
            @RequestBody SwiggyOrders swiggyOrders) {

        return swiggyServices.createOrder(swiggyOrders);
    }

    @GetMapping("/orders")
    public List<SwiggyOrders> getAllOrders() {

        return swiggyServices.getAllOrders();
    }
    @GetMapping("/")
    public String home() {
        return "Swiggy API is Running";
    }

    @DeleteMapping("/orders/{id}")
    public String deleteOrder(
            @PathVariable Long id) {

        swiggyServices.deleteOrder(id);

        return "Order Deleted";
    }

    @PostMapping("/items")
    public SwiggyItems createItem(
            @RequestBody SwiggyItems swiggyItem) {

        return swiggyServices.createItem(swiggyItem);
    }

    @GetMapping("/items")
    public List<SwiggyItems> getAllItems() {

        return swiggyServices.getAllItems();
    }

    @DeleteMapping("/items/{id}")
    public String deleteItem(
            @PathVariable Long id) {

        swiggyServices.deleteItem(id);

        return "Item Deleted";
    }


}
