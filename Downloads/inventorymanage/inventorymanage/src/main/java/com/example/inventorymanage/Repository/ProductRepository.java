package com.example.inventorymanage.Repository;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import   com.example.inventorymanage.Model.Product;

import java.util.*;

@Repository
public interface ProductRepository extends JpaRepository<Product ,Long> {



}
