package com.jsp.esop.repository;

import com.jsp.esop.entity.GrantEntity;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;

@Transactional
@Repository
public interface GrantRepository extends JpaRepository<GrantEntity,BigInteger> {

    @Query(value = "from GrantEntity where planId=:planId")
    List<GrantEntity> getGrantsByPlanId(BigInteger planId);

    @Query(value = "from GrantEntity where planId=:planId and grantStatus=:grantStatus and alloctionStatus=:alloctonStatus")
    List<GrantEntity> getGrantsByPlanIdAndGrantStatusAndAllocationStatus(@Param("planId")BigInteger planId,
                                                                        @Param("grantStatus") String grantStatus,
                                                                         @Param("allocationStatus") String alloctionStatus);
  @Modifying
  @Transactional
    @Query(value="update GrantEntity set grantStatus=:grantStatus ,grantDate=:grantDate where "+"alt_Key IN: altKeyList ")
    void  updateGrantStautsByAltKey(@Param("grantStatus") String grantStatus,
                                                @Param("grantDate") Date grantDate,
                                    List<BigInteger> altKeyList);
 @Query(value = "update GrantEntity set acceptedValue=:acceptedValue ,AcceptedDate=:AcceptedDate where "+"alt_Key IN: altKeyList ")
  void UpadateIsAcceptedByAltKey(String acceptedValue,
                                 Date AcceptedDate,
                                 List<BigInteger> altKeyList);


}

