package com.jsp.esop.service;

import com.jsp.esop.dto.AppResponseDTO;
import com.jsp.esop.dto.GrantDTO;
import com.jsp.esop.entity.GrantEntity;
import com.jsp.esop.repository.GrantRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
public class GrantServiceImpl implements GrantService{
     @Autowired
    public GrantRepository grantRepository;

    @Override
    public AppResponseDTO processUploadGrant(List<GrantDTO> grantDTOList) {
        AppResponseDTO appResponseDTO=null;
        try{
            List<GrantEntity> grantEntityList=
                    grantDTOList.stream()
                            .map(GrantEntity::new)
                            .collect(Collectors.toList());
            grantEntityList =grantRepository.saveAll(grantEntityList);
            appResponseDTO=new AppResponseDTO("200",null,"SUCESSS",grantEntityList);

        } catch (Exception exception ) {
            appResponseDTO=new AppResponseDTO("200","ERROR",exception.getMessage(),null);
        }
        return  appResponseDTO;
    }


    @Override
    public AppResponseDTO processgetGrantById(BigInteger altKey) {
        AppResponseDTO appResponseDTO=null;
        try{
            Optional<GrantEntity> grantEntityOptional= grantRepository.findById(altKey);


            appResponseDTO=new AppResponseDTO("200", null ,"SUCCESS", grantEntityOptional.get());

        } catch (Exception exception ) {
            appResponseDTO=new AppResponseDTO("200","ERROR",exception.getMessage(),null);
        }
        return  appResponseDTO;
    }

    @Override
    public AppResponseDTO processGetGrants() {

        return null;
    }

    @Override
    public AppResponseDTO processgetGrantByPlanId(BigInteger planId) {
        AppResponseDTO appResponseDTO = null;
        try {
            List<GrantEntity> grantEntityOptional =
                    grantRepository.getGrantsByPlanId(planId);
            appResponseDTO = new AppResponseDTO("200", "SUCCESS", null, grantEntityOptional);
        } catch (Exception exception) {
            appResponseDTO = new AppResponseDTO("200", "ERROR", exception.getMessage(), null);
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processgetGrantsByPlanIdAndGrantStatusAndAllocationStatus
            (BigInteger planId, String grantStatus, String allocationStatus) {

        AppResponseDTO appResponseDTO=null;
        try{
            List<GrantEntity> grantEntityList= grantRepository.getGrantsByPlanIdAndGrantStatusAndAllocationStatus
                    (planId, grantStatus, allocationStatus);


            appResponseDTO=new AppResponseDTO("200", null ,
                    "SUCCESS", grantEntityList);

        } catch (Exception exception ) {
            appResponseDTO=new AppResponseDTO("200",
                    "ERROR",exception.getMessage(),null);
        }
        return  appResponseDTO;

    }

    @Override
    public AppResponseDTO processApprovedGrant(List<BigInteger> altKeyList) {
        AppResponseDTO appResponseDTO=null;
        try{
             grantRepository.  updateGrantStautsByAltKey
                    ("APPROVED",new Date(),altKeyList);


            appResponseDTO=new AppResponseDTO("200", null ,
                    "SUCCESS", null);

        } catch (Exception exception ) {
            appResponseDTO=new AppResponseDTO("200",
                    "ERROR",exception.getMessage(),null);
        }
        return  appResponseDTO;
    }

    @Override
    public AppResponseDTO processAcceptedGrant(List<BigInteger> altKeyList) {
        AppResponseDTO appResponseDTO=null;
        try{
            grantRepository.  UpadateIsAcceptedByAltKey
                    ("ACCEPTED",new Date(),altKeyList);


            appResponseDTO=new AppResponseDTO("200", null ,
                    "SUCCESS", null);

        } catch (Exception exception ) {
            appResponseDTO=new AppResponseDTO("200",
                    "ERROR",exception.getMessage(),null);
        }
        return  appResponseDTO;
    }
}
