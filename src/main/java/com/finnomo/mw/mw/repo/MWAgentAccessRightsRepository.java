package com.finnomo.mw.mw.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finnomo.mw.mw.model.MWAgentAccessRights;

public interface MWAgentAccessRightsRepository extends JpaRepository<MWAgentAccessRights, Long> {

	MWAgentAccessRights findFirstByModuleIgnoreCaseAndUserId(String module, String userId);

}
