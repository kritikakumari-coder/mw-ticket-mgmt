package com.finnomo.mw.mw.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.finnomo.mw.model.MerchantFunctionality;

@Repository
public interface MerchantFunctionalityRepository extends JpaRepository<MerchantFunctionality, Long> {

	List<MerchantFunctionality> findByOrgId(Long orgId);

	void deleteByOrgId(Long orgId);
}
