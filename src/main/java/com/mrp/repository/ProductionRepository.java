package com.mrp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mrp.entity.Production;

@Repository
public interface ProductionRepository extends JpaRepository<Production, Long>{

}