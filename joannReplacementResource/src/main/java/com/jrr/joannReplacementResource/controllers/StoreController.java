package com.jrr.joannReplacementResource.controllers;

import com.jrr.joannReplacementResource.dto.StoreDTO;
import com.jrr.joannReplacementResource.models.Category;
import com.jrr.joannReplacementResource.models.Store;
import com.jrr.joannReplacementResource.repositories.CategoryRepository;
import com.jrr.joannReplacementResource.repositories.StoreRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/api/stores")
public class StoreController {

    @Autowired
    StoreRepository storeRepository;

    @Autowired
    CategoryRepository categoryRepository;

    @GetMapping("")
    public ResponseEntity<?> getAllStores() {
        List<Store> allStores = storeRepository.findAll();
        return new ResponseEntity<>(allStores, HttpStatus.OK);
    }

    @GetMapping(value="/details/{storeId}", produces=MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getStoreById(@PathVariable int storeId) throws NoResourceFoundException {
        Store store = storeRepository.findById(storeId).orElse(null);
        if (store == null) {
            String path = "/api/stores/details/" + storeId;
            throw new NoResourceFoundException(HttpMethod.GET, "/api/stores", "/details/" + storeId); //custom handler
        } else {
            return new ResponseEntity<>(store, HttpStatus.OK);
        }
    }

    @PostMapping(value="/add", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> addNewStore(@Valid @RequestBody StoreDTO storeData) {

        List<Category> category = new ArrayList<>();                                                 //loop to iterate through categories to pull into store listings
        for (int categoryId: storeData.getCategoryId()) {
            Category categories = categoryRepository.findById(categoryId).orElse(null);
            if (category != null) {
                category.add(categories);
            }
        }

        Store store = new Store(storeData.getName(), storeData.getWebsite(), storeData.getEmail(), storeData.getPhone(), storeData.getAddress(), category);
        storeRepository.save(store);
        return new ResponseEntity<>(store, HttpStatus.CREATED);
    }

    @PutMapping(value="/update/{storeId}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updateStore(@PathVariable int storeId, @Valid @RequestBody StoreDTO storeData) {

        return storeRepository.findById(storeId)
            .map(store -> {
                List<Category> category = new ArrayList<>();
                for (int categoryId: storeData.getCategoryId()) {
                Category categories = categoryRepository.findById(categoryId).orElse(null);
                if (categories != null) {
                category.add(categories);
                 }
            }
            store.setName(storeData.getName());
            store.setWebsite(storeData.getWebsite());
            store.setEmail(storeData.getEmail());
            store.setPhone(storeData.getPhone());
            store.setAddress(storeData.getAddress());
            store.setCategories(category);

            storeRepository.save(store);
            return ResponseEntity.ok(store);
        })
        .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping (value="/delete/{storeId}")
    public ResponseEntity<?> deleteStore(@PathVariable int storeId) throws NoResourceFoundException {
        Store store = storeRepository.findById(storeId).orElse(null);
        if (store == null) {
            String path = "/api/stores/delete/" + storeId;
            throw new NoResourceFoundException(HttpMethod.DELETE, "/api/stores", "/delete/" + storeId); //custom handler
        } else {
            storeRepository.deleteById(storeId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

}
