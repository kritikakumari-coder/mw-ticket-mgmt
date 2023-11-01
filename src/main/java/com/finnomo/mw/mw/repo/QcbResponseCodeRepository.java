package com.finnomo.mw.mw.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.finnomo.mw.entity.QcbResponseCodeMaster;

@Repository
public interface QcbResponseCodeRepository extends JpaRepository<QcbResponseCodeMaster, Long>{

    QcbResponseCodeMaster findFirstByResponseCode(String responseCode);

	QcbResponseCodeMaster findByResponseCode(String responseCode);

}
