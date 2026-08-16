package com.harsh.collegemanagementsystem.service;

import com.harsh.collegemanagementsystem.model.Complaint;
import com.harsh.collegemanagementsystem.repository.ComplaintRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComplaintService {

    private final ComplaintRepository complaintRepository;

    public List<Complaint> getComplaints(String rid) {
        return complaintRepository.findByRegistrationId(rid);
    }

    public void addComplaint(String rid, String issue) {
        Complaint c = new Complaint();
        c.setRegistrationId(rid);
        c.setIssue(issue);
        c.setStatus("PENDING");

        complaintRepository.save(c);
    }
}