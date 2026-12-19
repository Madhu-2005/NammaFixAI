
package org.example.nammafixai.Respositary;

import org.example.nammafixai.Entity.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComplaintRespositary
        extends JpaRepository<Complaint, Long> {

    List<Complaint> findByCitizenIdOrderByCreatedAtDesc(Long citizenId);
}
