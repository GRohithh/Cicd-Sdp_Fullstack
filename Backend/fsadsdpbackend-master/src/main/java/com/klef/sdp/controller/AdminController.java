package com.klef.sdp.controller;

import com.klef.sdp.model.Admin;
import com.klef.sdp.model.Candidate;
import com.klef.sdp.model.Election;
import com.klef.sdp.model.Voter;
import com.klef.sdp.service.AdminService;
import com.klef.sdp.dto.ElectionDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // ✅ Admin Login
    @PostMapping("/login")
    public ResponseEntity<?> checkAdminLogin(@RequestBody Admin admin) {
        try {
            Admin loggedInAdmin = adminService.checkAdminLogin(admin.getUsername(), admin.getPassword());

            if (loggedInAdmin != null) {
                return ResponseEntity.ok(loggedInAdmin);
            } else {
                return ResponseEntity.status(401).body("Invalid Username or Password");
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Login failed: " + e.getMessage());
        }
    }

    // ✅ Add Election using DTO
    @PostMapping("/addelection")
    public ResponseEntity<String> addElection(@RequestBody ElectionDTO dto) {
        try {
            // 🔍 Log input for debugging
            System.out.println("Received ElectionDTO:");
            System.out.println("Name: " + dto.getName());
            System.out.println("Start Date: " + dto.getStartDate());
            System.out.println("End Date: " + dto.getEndDate());
            System.out.println("Type: " + dto.getElectionType());

            // ✅ Validate required fields
            if (dto.getName() == null || dto.getStartDate() == null || dto.getEndDate() == null || dto.getElectionType() == null) {
                return ResponseEntity.badRequest().body("Missing required election fields.");
            }

            // ✅ Fetch admin by ID
            Admin admin = adminService.getAdminById(dto.getAdmin_id());
            if (admin == null) {
                return ResponseEntity.status(404).body("Admin not found with ID: " + dto.getAdmin_id());
            }

            // ✅ Create and populate Election entity
            Election election = new Election();
            election.setName(dto.getName());
            election.setDescription(dto.getDescription());
            election.setStartDate(dto.getStartDate());
            election.setEndDate(dto.getEndDate());

            // 👉 If ElectionType is Enum, use:
            // election.setElectionType(ElectionType.valueOf(dto.getElectionType().toUpperCase()));
            election.setElectionType(dto.getElectionType());

            election.setCity(dto.getCity());
            election.setStation(dto.getStation());
            election.setAdmin(admin);

            // ✅ Call service to save
            String result = adminService.addElection(election, dto.getAdmin_id());

            return ResponseEntity.ok(result);

        } catch (Exception e) {
            e.printStackTrace();  // for console debugging
            return ResponseEntity.status(500).body("Failed to Add Election: " + e.getMessage());
        }
    }

    // ✅ View all voters
    @GetMapping("/viewallvoters")
    public ResponseEntity<List<Voter>> viewAllVoters() {
        try {
            List<Voter> voters = adminService.viewAllVoters();
            return ResponseEntity.ok(voters);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
    
    @GetMapping("/viewallcandidates")
    public ResponseEntity<List<Candidate>> viewAllCandidates() {
        try {
            List<Candidate> candidates = adminService.viewAllCandidates();
            return ResponseEntity.ok(candidates);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
    
 // ✅ Voter Count
    @GetMapping("/votercount")
    public ResponseEntity<Long> getVoterCount() {
        long count = adminService.getVoterCount();
        return ResponseEntity.ok(count);
    }

    // ✅ Candidate Count
    @GetMapping("/candidatecount")
    public ResponseEntity<Long> getCandidateCount() {
        long count = adminService.getCandidateCount();
        return ResponseEntity.ok(count);
    }

    // ✅ Total Votes Count
    @GetMapping("/totalvotes")
    public ResponseEntity<Long> getTotalVotes() {
        long count = adminService.getTotalVotes();
        return ResponseEntity.ok(count);
    }

}