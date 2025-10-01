package com.example.demo.controller;

import com.example.demo.model.Workflow;
import com.example.demo.service.WorkflowService;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/workflows")
@CrossOrigin(origins = "*")
public class WorkflowController {

    @Autowired
    private WorkflowService workflowService;

    @Autowired
    private EntityManager entityManager;

    // GET all workflows
    @GetMapping
    public List<Workflow> getAllWorkflows() {
        return workflowService.getAllWorkflows();
    }

    // POST create a workflow
    @PostMapping
    public Workflow createWorkflow(@RequestBody Workflow workflow) {
        return workflowService.createWorkflow(workflow);
    }

    // PUT trigger a workflow
    @PutMapping("/{id}/trigger")
    public Workflow triggerWorkflow(@PathVariable Long id) {
        return workflowService.triggerWorkflow(id);
    }

    // DELETE workflow
    @DeleteMapping("/{id}")
    public void deleteWorkflow(@PathVariable Long id) {
        workflowService.deleteWorkflow(id);
    }

    // ✅ Reset auto-increment ID
    @Transactional
    @DeleteMapping("/reset")
    public void resetId() {
        entityManager.createNativeQuery("ALTER TABLE workflow ALTER COLUMN id RESTART WITH 1").executeUpdate();
    }
}
