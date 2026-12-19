
package org.example.nammafixai.Controller;

import org.example.nammafixai.DTO.ComplaintRequest;
import org.example.nammafixai.Entity.Complaint;


import org.example.nammafixai.Service.ComplaintService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin(origins = "*")
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    // SUBMIT COMPLAINT
    @PostMapping("/submit")
    public ResponseEntity<?> submit(
            @RequestBody ComplaintRequest request) {

        try {
            return ResponseEntity.ok(
                    complaintService.submitComplaint(request)
            );
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // VIEW CITIZEN COMPLAINTS
    @GetMapping("/citizen/{citizenId}")
    public ResponseEntity<?> getComplaints(
            @PathVariable Long citizenId) {

        return ResponseEntity.ok(
                complaintService.getCitizenComplaints(citizenId)
        );
    }

    // VIEW ALL COMPLAINTS
    @GetMapping("/all")
    public ResponseEntity<?> getAllComplaints() {

        return ResponseEntity.ok(
                complaintService.getAllComplaints()
        );
    }

    // UPDATE COMPLAINT STATUS
    @PutMapping("/update-status/{id}")
    public ResponseEntity<?> updateStatus(
            @PathVariable Long id,
            @RequestParam Complaint.Status status) {

        return ResponseEntity.ok(
                complaintService.updateStatus(id, status)
        );
    }
}
