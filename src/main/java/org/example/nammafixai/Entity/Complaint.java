
package org.example.nammafixai.Entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "complaints")
public class Complaint {

    public enum Category {
        ROAD_POTHOLE, WASTE, WATER,
        STREET_LIGHT, DRAINAGE, OTHER
    }

    public enum Priority {
        LOW, NORMAL, HIGH, URGENT
    }

    public enum Status {
        SUBMITTED, UNDER_REVIEW, ASSIGNED,
        IN_PROGRESS, RESOLVED, REOPENED, REJECTED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "complaint_id")
    private Long complaintId;

    @Column(name = "reference_code", nullable = false)
    private String referenceCode;

    @Column(name = "citizen_id", nullable = false)
    private Long citizenId;

    @Column(name = "department_id")
    private Long departmentId;

    @Enumerated(EnumType.STRING)
    private Category category;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String address;
    private String area;

    private BigDecimal latitude;
    private BigDecimal longitude;

    @Enumerated(EnumType.STRING)
    private Priority priority = Priority.NORMAL;

    @Enumerated(EnumType.STRING)
    private Status status = Status.SUBMITTED;

    @Column(name = "duplicate_of")
    private Long duplicateOf;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    @Column(name = "resolved_at", insertable = false, updatable = false)
    private LocalDateTime resolvedAt;

    public Long getComplaintId() { return complaintId; }
    public String getReferenceCode() { return referenceCode; }
    public Long getCitizenId() { return citizenId; }
    public Long getDepartmentId() { return departmentId; }
    public Category getCategory() { return category; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getAddress() { return address; }
    public String getArea() { return area; }
    public BigDecimal getLatitude() { return latitude; }
    public BigDecimal getLongitude() { return longitude; }
    public Priority getPriority() { return priority; }
    public Status getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setReferenceCode(String v) { referenceCode = v; }
    public void setCitizenId(Long v) { citizenId = v; }
    public void setDepartmentId(Long v) { departmentId = v; }
    public void setCategory(Category v) { category = v; }
    public void setTitle(String v) { title = v; }
    public void setDescription(String v) { description = v; }
    public void setAddress(String v) { address = v; }
    public void setArea(String v) { area = v; }
    public void setLatitude(BigDecimal v) { latitude = v; }
    public void setLongitude(BigDecimal v) { longitude = v; }
    public void setPriority(Priority v) { priority = v; }
    public void setStatus(Status v) { status = v; }
}

