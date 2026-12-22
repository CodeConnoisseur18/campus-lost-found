package com.campuslostfound.model;

import java.time.LocalDate;

public class ClaimRequest {

    private String claimId;
    private String itemId;
    private String studentId;
    private String claimDescription;
    private LocalDate claimDate;
    private ClaimStatus claimStatus;
    public ClaimRequest(String claimId, String itemId,String studentId, String claimDescription,LocalDate claimDate)
    {

    this.claimId = claimId;
    this.itemId = itemId;
    this.studentId = studentId;
    this.claimDescription = claimDescription;
    this.claimDate = claimDate;
    this.claimStatus = ClaimStatus.PENDING;
   }
   public String getClaimId() {
    return claimId;
}

public String getItemId() {
    return itemId;
}

public String getStudentId() {
    return studentId;
}

public String getClaimDescription() {
    return claimDescription;
}

public LocalDate getClaimDate() {
    return claimDate;
}

public ClaimStatus getClaimStatus() {
    return claimStatus;
}

public void setClaimStatus(ClaimStatus claimStatus) {
    this.claimStatus = claimStatus;
}
}