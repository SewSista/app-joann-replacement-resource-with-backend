package com.jrr.joannReplacementResource.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class StoreDTO {

    @NotBlank(message="Store name is required.")
    @Size(min=2, max=80, message="Store name must be 2-80 characters long.")
    String name;
    String website;
    String email;
    String phone;
    String address;
    int[] categoryIds;

    public StoreDTO(String name, String website, String email, String phone, String address, int[] categoryIds) {
        this.name = name;
        this.website = website;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.categoryIds = categoryIds;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int[] getCategoryIds() {
        return categoryIds;
    }

    public void setCategoryIds(int[] categoryIds) {
        this.categoryIds = categoryIds;
    }
}
