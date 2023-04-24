package com.finnomo.mw.mw.model;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "mw_agent_access_rights")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MWAgentAccessRights {

	@Id
	@Column(name = "id", nullable = false, unique = true)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "id_Sequence")
	@SequenceGenerator(name = "id_Sequence", sequenceName = "ID_SEQ")
	private Long id;

	@Column(name = "is_allowed")
	private boolean isAllowed;

	@Column(name = "maker_checker")
	private String makerChecker;

	@Column(name = "module")
	private String module;

	@Column(name = "parent_module")
	private String parentModule;

	@Column(name = "user_id")
	private String userId;

	@UpdateTimestamp
	@Column(name = "updated_timestamp", nullable = false)
	private Timestamp updatedTimestamp;

	@CreationTimestamp
	@Column(name = "created_timestamp")
	private Timestamp createdTimestamp;
}
