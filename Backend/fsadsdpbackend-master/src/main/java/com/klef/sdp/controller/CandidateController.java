package com.klef.sdp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.sdp.model.Candidate;
import com.klef.sdp.service.CandidateService;

@RestController
@RequestMapping("/candidate")
@CrossOrigin("*")
public class CandidateController {

    @Autowired
    private CandidateService candidateService;

    @PostMapping("/registration")
    public ResponseEntity<String> registerCandidate(@RequestBody Candidate candidate) {
        try {
            return ResponseEntity.ok(candidateService.registerCandidate(candidate));
        } catch (Exception e) {
            e.printStackTrace();  // log the real issue
            return ResponseEntity.status(500).body("Candidate Registration Failed: " + e.getMessage());
        }

    }

    @PostMapping("/checkcandidatelogin")
    public ResponseEntity<?> checkCandidateLogin(@RequestBody Candidate candidate) {
        try {
            Candidate c = candidateService.checkCandidateLogin(candidate.getUsername(), candidate.getPassword());
            if (c != null) return ResponseEntity.ok(c);
            else return ResponseEntity.status(401).body("Invalid Username or Password.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Login failed: " + e.getMessage());
        }
    }

    @PutMapping("/updateprofile")
    public ResponseEntity<String> updateCandidateProfile(@RequestBody Candidate candidate) {
        try {
            return ResponseEntity.ok(candidateService.updateCandidateProfile(candidate));
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Failed to update Candidate profile.");
        }
    }
}
