package com.shopwave.Repostitory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopwave.entity.Product;

public interface ProductRepo extends JpaRepository<Product,Integer>{

}
