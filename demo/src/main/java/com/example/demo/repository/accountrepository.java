package com.example.demo.repository;

import com.example.demo.entity.accountentity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface accountrepository extends JpaRepository<accountentity, Long> {
}
