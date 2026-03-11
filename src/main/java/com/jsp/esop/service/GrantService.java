package com.jsp.esop.service;

import com.jsp.esop.dto.AppResponseDTO;
import com.jsp.esop.dto.GrantDTO;

import java.math.BigInteger;
import java.util.List;

public interface GrantService {

   public AppResponseDTO processUploadGrant(List<GrantDTO> grantDTOList);
 public   AppResponseDTO  processgetGrantById(BigInteger alt_Key);
 public   AppResponseDTO processGetGrants();

    public   AppResponseDTO  processgetGrantByPlanId(BigInteger planId);

    public  AppResponseDTO processgetGrantsByPlanIdAndGrantStatusAndAllocationStatus(
            BigInteger planId, String grantStatus,String allocationStatus);

    public AppResponseDTO   processApprovedGrant(
            List<BigInteger> altKeyLists);
    public AppResponseDTO   processAcceptedGrant(
            List<BigInteger> altKeyLists);
}
