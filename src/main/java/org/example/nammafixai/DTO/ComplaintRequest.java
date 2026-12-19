package org.example.nammafixai.DTO;
import org.example.nammafixai.Entity.Complaint;
import java.math.BigDecimal;
public class ComplaintRequest {

    private Long citizenId;
    private Long departmentId;
    private Complaint.Category category;
    private String title;
    private String description;
    private String address;
    private String area;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private Complaint.Priority priority;

    public Long getCitizenId() { return citizenId; }
    public Long getDepartmentId() { return departmentId; }
    public Complaint.Category getCategory() { return category; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getAddress() { return address; }
    public String getArea() { return area; }
    public BigDecimal getLatitude() { return latitude; }
    public BigDecimal getLongitude() { return longitude; }
    public Complaint.Priority getPriority() { return priority; }

    public void setCitizenId(Long v) { citizenId = v; }
    public void setDepartmentId(Long v) { departmentId = v; }
    public void setCategory(Complaint.Category v) { category = v; }
    public void setTitle(String v) { title = v; }
    public void setDescription(String v) { description = v; }
    public void setAddress(String v) { address = v; }
    public void setArea(String v) { area = v; }
    public void setLatitude(BigDecimal v) { latitude = v; }
    public void setLongitude(BigDecimal v) { longitude = v; }
    public void setPriority(Complaint.Priority v) { priority = v; }
}

