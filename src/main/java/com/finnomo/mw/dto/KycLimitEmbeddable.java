package com.finnomo.mw.dto;

import java.io.Serializable;

import javax.persistence.Embeddable;

import com.finnomo.mw.core.model.CustomerKyc.KycType;
import com.finnomo.mw.core.model.CustomerProfile.UserSubType;
import com.finnomo.mw.core.model.CustomerProfile.UserType;
import com.finnomo.mw.enums.TransactionType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KycLimitEmbeddable implements Serializable {

	private static final long serialVersionUID = -5292087873491729130L;

	private UserType userType;

	private UserSubType userSubType;

	private KycType kycType;

	private TransactionType transactionType;

}
