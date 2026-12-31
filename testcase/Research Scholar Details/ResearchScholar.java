package com.example.MsLab_Demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ResearchScholar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String scholarName;
    private String department;
    private String guide;
    private String researchTopic;
    private Integer joiningYear;

    public ResearchScholar() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getScholarName() { return scholarName; }
    public void setScholarName(String scholarName) { this.scholarName = scholarName; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getGuide() { return guide; }
    public void setGuide(String guide) { this.guide = guide; }

    public String getResearchTopic() { return researchTopic; }
    public void setResearchTopic(String researchTopic) { this.researchTopic = researchTopic; }

    public Integer getJoiningYear() { return joiningYear; }
    public void setJoiningYear(Integer joiningYear) { this.joiningYear = joiningYear; }
}

//api
{
    "scholarName": "Rahul Kumar",
    "department": "Computer Science",
    "guide": "Dr. Ramesh Sharma",
    "researchTopic": "Artificial Intelligence and Machine Learning",
    "joiningYear": 2024
}
