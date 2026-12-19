
package org.example.nammafixai.Service;

import org.example.nammafixai.DTO.ComplaintRequest;
import org.example.nammafixai.Entity.Complaint;
import org.example.nammafixai.Respositary.ComplaintRespositary;
import org.example.nammafixai.Respositary.UserRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ComplaintService {

    private final ComplaintRespositary complaintRespositary;
    private final UserRepository userRepository;

    public ComplaintService(
            ComplaintRespositary complaintRespositary,
            UserRepository userRepository) {

        this.complaintRespositary = complaintRespositary;
        this.userRepository = userRepository;
    }

    // 1. SUBMIT COMPLAINT
    public Complaint submitComplaint(ComplaintRequest request) {

        if (!userRepository.existsById(request.getCitizenId())) {
            throw new RuntimeException("Citizen not found");
        }

        Complaint complaint = new Complaint();

        complaint.setCitizenId(request.getCitizenId());
        complaint.setDepartmentId(request.getDepartmentId());
        complaint.setCategory(request.getCategory());
        complaint.setTitle(request.getTitle());
        complaint.setDescription(request.getDescription());
        complaint.setAddress(request.getAddress());
        complaint.setArea(request.getArea());
        complaint.setLatitude(request.getLatitude());
        complaint.setLongitude(request.getLongitude());

        complaint.setPriority(
                request.getPriority() == null
                        ? Complaint.Priority.NORMAL
                        : request.getPriority()
        );

        complaint.setStatus(Complaint.Status.SUBMITTED);

        complaint.setReferenceCode(
                "NMF-" +
                        UUID.randomUUID()
                                .toString()
                                .substring(0, 8)
                                .toUpperCase()
        );

        return complaintRespositary.save(complaint);
    }

    // 2. VIEW CITIZEN COMPLAINTS
    public List<Complaint> getCitizenComplaints(Long citizenId) {

        return complaintRespositary
                .findByCitizenIdOrderByCreatedAtDesc(citizenId);
    }

    // 3. VIEW ALL COMPLAINTS
    public List<Complaint> getAllComplaints() {

        return complaintRespositary.findAll();
    }

    // 4. UPDATE COMPLAINT STATUS
    public Complaint updateStatus(
            Long id, Complaint.Status status) {

        Complaint complaint = complaintRespositary
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Complaint not found"));

        complaint.setStatus(status);

        return complaintRespositary.save(complaint);
    }
}
