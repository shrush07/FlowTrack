package com.example.demo.repository;

import com.example.demo.model.Workflow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface WorkflowRepository extends JpaRepository<Workflow, Long> {

    @Modifying
    @Transactional
    @Query(value = "ALTER TABLE workflow ALTER COLUMN id RESTART WITH 1", nativeQuery = true)
    void resetAutoIncrement();
}
