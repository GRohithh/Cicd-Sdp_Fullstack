package com.klef.sdp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.klef.sdp.model.Voter;
import com.klef.sdp.service.VoterService;

@RestController
@RequestMapping("/voter")
@CrossOrigin("*")
public class VoterController 
{
    @Autowired
    private VoterService voterService;

    @PostMapping("/registration")
    public ResponseEntity<String> voterRegistration(@RequestBody Voter voter)
    {
        try {
            String output = voterService.voterregistration(voter);
            return ResponseEntity.ok(output);
        } catch(Exception e) {
            return ResponseEntity.status(500).body("Voter Registration Failed ...");
        }
    }

    @PostMapping("/checkvoterlogin")
    public ResponseEntity<?> checkvoterLogin(@RequestBody Voter voter) 
    {
        try {
            Voter v = voterService.checkvoterlogin(voter.getUsername(), voter.getPassword());
            if (v != null) {
                return ResponseEntity.ok(v);
            } else {
                return ResponseEntity.status(401).body("Invalid Username or Password");
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Login failed: " + e.getMessage());
        }
    }

    @PutMapping("/updatevoterprofile")
    public ResponseEntity<String> updatevoterprofile(@RequestBody Voter voter) {
        try {
            String output = voterService.updatevoterprofile(voter);
            return ResponseEntity.ok(output);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Failed to update Voter profile.");
        }
    }

    // ✅ New Endpoint: Get Total Voter Count
    @GetMapping("/count")
    public ResponseEntity<Long> getVoterCount() {
        try {
            long count = voterService.getVoterCount();
            return ResponseEntity.ok(count);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(0L);
        }
    }
}
