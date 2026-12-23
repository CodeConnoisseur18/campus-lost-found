package com.campuslostfound.service;
import com.campuslostfound.model.ClaimRequest;
import com.campuslostfound.model.ClaimStatus;
import com.campuslostfound.model.Item;
import com.campuslostfound.model.ItemStatus;
import com.campuslostfound.model.ItemType;
import java.util.*;
public class ClaimService {
    private List<ClaimRequest> claims;
    public ClaimService()
    {
        claims=new ArrayList<>();
    }
}
