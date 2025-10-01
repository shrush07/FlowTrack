package com.example.demo.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Workflow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "workflow_name")   // optional: match DB column
    private String workflowName;

    private String status;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "workflow")
    private List<WorkflowStep> steps;

    // getters and setters
    public Long getId() {
        return id;
    }

    public String getWorkflowName() {   // ✅ consistent getter
        return workflowName;
    }

    public void setWorkflowName(String workflowName) {   // ✅ consistent setter
        this.workflowName = workflowName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<WorkflowStep> getSteps() {
        return steps;
    }

    public void setSteps(List<WorkflowStep> steps) {
        this.steps = steps;
    }
}
