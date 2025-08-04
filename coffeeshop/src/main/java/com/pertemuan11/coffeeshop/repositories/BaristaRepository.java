package com.pertemuan11.coffeeshop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pertemuan11.coffeeshop.models.Barista;

public interface BaristaRepository extends JpaRepository<Barista, Integer>{
}