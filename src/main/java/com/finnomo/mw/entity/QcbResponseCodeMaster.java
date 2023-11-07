package com.finnomo.mw.entity;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@Entity
@Table(name = "mw_qcb_response_code_master")
public class QcbResponseCodeMaster {

	public enum ResponseType {
		TECHNICAL, NON_TECHNICAL, NA
	}

	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator = "id_QcbResponseCode_Sequence")
	@SequenceGenerator(name = "id_QcbResponseCode_Sequence", sequenceName = "ID_SEQ")
	@Column(name = "id")
	private Long id;
	
	@Column(name="response_code")
	private String responseCode;
	
	@Column(name="response_reason")
	private String responseReason;
	
	@Column(name="response_category")
	private String responseCategory;
	
	@Enumerated(EnumType.STRING)
	@Column(name="response_type")
	private ResponseType responseType;

	@JsonIgnore
	@UpdateTimestamp
	@Column(name = "update_timestamp", nullable = false, columnDefinition = "timestamp DEFAULT SYSTIMESTAMP")
	Timestamp updateTimestamp;
}
