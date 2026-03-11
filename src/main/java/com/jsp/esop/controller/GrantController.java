package com.jsp.esop.controller;


import com.jsp.esop.dto.AppResponseDTO;
import com.jsp.esop.dto.GrantDTO;
import com.jsp.esop.service.GrantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigInteger;
import java.util.List;

@RestController
public class GrantController {
     @Autowired
    private GrantService grantService;

    @Autowired
    @RequestMapping(value = "/uploadGrants")
    public AppResponseDTO uploadGrant(List<GrantDTO> grantDTOList) {
        return grantService.processUploadGrant(grantDTOList);
    }

    @RequestMapping(value = "/getGrants")
    public AppResponseDTO getGrants() {

        return grantService.processGetGrants();
    }

    @RequestMapping(value = "/getGrantById/{altKey}")
    public AppResponseDTO get(List<GrantDTO> grantDTOList) {
        return null;
    }

    @RequestMapping(value = "/getGrantById/{planId}")
    public AppResponseDTO getGrantByPlanId(
            @PathVariable("planId") BigInteger planId) {
        return null;

    }

    @RequestMapping(value = "/getGrantsByPlanIdAndGrantStatusAndAllocationStatus/{planId}/{grantStatus}/{as}")
    public AppResponseDTO getGrantsByPlanIdAndGrantStatusAndAllocationStatus(
            @PathVariable("pId") BigInteger planID,
            @PathVariable("gs") String grantStatus,
            @PathVariable("as") String allocationStatus)
    {
        return null;
    }



    }

