package com.pertemuan11.coffeeshop.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pertemuan11.coffeeshop.models.Coffee;

public interface CoffeeRepository extends JpaRepository<Coffee, Integer> {
    List<Coffee> findByMerkContainingIgnoreCase(String merk);

    List<Coffee> findAllByOrderByMerkAsc();

    List<Coffee> findAllByOrderByMerkDesc();
    
    List<Coffee> findAllByOrderByTypeDesc();
}