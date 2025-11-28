package com.example.elec.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.elec.entity.Elec;

@Repository
public interface ElecRepository extends JpaRepository<Elec, Integer>{
}
