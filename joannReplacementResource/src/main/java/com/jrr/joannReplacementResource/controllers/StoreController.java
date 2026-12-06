package com.jrr.joannReplacementResource.controllers;

import com.jrr.joannReplacementResource.models.Store;
import com.jrr.joannReplacementResource.repositories.StoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/stores")
public class StoreController {

    @Autowired
    StoreRepository storeRepository;

    @GetMapping("")
    public List<?> getAllStores() {
        return storeRepository.findAll();
    }

    @GetMapping("/details/{storeId}")
    public Store getStoreById(@PathVariable int storeId) {
        return storeRepository.findById(storeId).orElse(null);
    }

    @PostMapping("/add")
    public String addNewStore(@RequestParam String name, String website, String email, int phone, String address) {
        Store newStore = new Store(name, website, email, phone, address);
        storeRepository.save(newStore);
        return "Store added: " + newStore;
    }

}
