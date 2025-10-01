package com.example.demo.service;

import com.example.demo.model.Workflow;
import com.example.demo.model.WorkflowStep;
import com.example.demo.repository.WorkflowRepository;
import jakarta.persistence.EntityManager;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkflowService {

    @Autowired
    private WorkflowRepository workflowRepository;

    @Autowired
    private EntityManager entityManager;

    public Workflow createWorkflow(Workflow workflow) {
        workflow.setStatus("PENDING");
        if (workflow.getSteps() != null) {
            workflow.getSteps().forEach(step -> step.setStatus("PENDING"));
        }
        return workflowRepository.save(workflow);
    }

    public List<Workflow> getAllWorkflows() {
        return workflowRepository.findAll();
    }

    public Workflow triggerWorkflow(Long workflowId) {
        Workflow workflow = workflowRepository.findById(workflowId)
                .orElseThrow(() -> new RuntimeException("Workflow not found"));

        workflow.setStatus("IN_PROGRESS");

        if (workflow.getSteps() != null) {
            workflow.getSteps().forEach(step -> step.setStatus("DONE"));
        }

        workflow.setStatus("COMPLETED");
        return workflowRepository.save(workflow);
    }

    @Transactional
    public void deleteWorkflow(Long id) {
        workflowRepository.deleteById(id);

        // if table is empty, reset auto-increment to 1
        if (workflowRepository.count() == 0) {
            entityManager.createNativeQuery("ALTER TABLE workflow ALTER COLUMN id RESTART WITH 1").executeUpdate();
        }
    }
}