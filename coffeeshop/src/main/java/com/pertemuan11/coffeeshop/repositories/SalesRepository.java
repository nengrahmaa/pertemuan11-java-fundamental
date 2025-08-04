package com.pertemuan11.coffeeshop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pertemuan11.coffeeshop.models.Sales;

public interface SalesRepository extends JpaRepository<Sales, Integer>{
}