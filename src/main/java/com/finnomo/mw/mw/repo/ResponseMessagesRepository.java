package com.finnomo.mw.mw.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finnomo.mw.entity.ResponseMessages;


public interface ResponseMessagesRepository extends JpaRepository<ResponseMessages, String> {

    ResponseMessages findByCode(String code);

    ResponseMessages findFirstByCode(String code);
}
