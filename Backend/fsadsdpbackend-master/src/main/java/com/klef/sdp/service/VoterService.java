package com.klef.sdp.service;

import com.klef.sdp.model.Voter;

public interface VoterService 
{
    public String voterregistration(Voter voter);
    public Voter checkvoterlogin(String username, String password);
    public Voter getVoterById(int vid);
    public String updatevoterprofile(Voter voter);
    public long getVoterCount();  // ✅ New method
}
