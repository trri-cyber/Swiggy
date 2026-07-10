package com.example.swiggy.Services;

import com.example.swiggy.Entity.SwiggyItems;
import com.example.swiggy.Entity.SwiggyOrders;
import com.example.swiggy.Repository.SwiggyItemRepository;
import com.example.swiggy.Repository.SwiggyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SwiggyServices {


    private final SwiggyRepository swiggyRepository;
    private final SwiggyItemRepository swiggyItemRepository;

    public SwiggyServices(
            SwiggyRepository swiggyRepository,
            SwiggyItemRepository swiggyItemRepository) {

        this.swiggyRepository = swiggyRepository;
        this.swiggyItemRepository = swiggyItemRepository;
    }

    public SwiggyOrders createOrder(
            SwiggyOrders swiggyOrders) {

        return swiggyRepository.save(swiggyOrders);
    }

    public List<SwiggyOrders> getAllOrders() {
        return swiggyRepository.findAll();
    }

    public void deleteOrder(Long id) {
        swiggyRepository.deleteById(id);
    }

    public SwiggyItems createItem(
            SwiggyItems swiggyItem) {

        return swiggyItemRepository.save(swiggyItem);
    }

    public List<SwiggyItems> getAllItems() {
        return swiggyItemRepository.findAll();
    }

    public void deleteItem(Long id) {
        swiggyItemRepository.deleteById(id);
    }


}
