package com.finnomo.mw.utility;

import java.io.IOException;
import java.net.InetAddress;
import java.util.Base64;
import java.util.Optional;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.core.enums.TransactionSubType;
import com.finnomo.mw.core.model.CustomerProfile.UserType;
import com.finnomo.mw.dto.SearchUserTicketDTO;
import com.finnomo.mw.enums.Channel;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class Utility {

	@Value("${kahramaa.reversal.time}")
	private static Integer kahramaaReversalTime;

	@Value("${qatar.cool.reversal.time}")
	private static Integer qatarCoolReversalTime;

	@Value("${karawa.reversal.time}")
	private static Integer karawaReversalTime;

	@Value("${prepaid.reversal.time}")
	private static Integer prepaidReversalTime;

	@Value("${postpaid.reversal.time}")
	private static Integer  postpaidReversalTime;

	private static ObjectMapper objectMapper = new ObjectMapper();

	static {
		objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
	}

	private Utility() {
	}

	public static String getAgentId(HttpServletRequest request) {
		String agentId = null;
		try {
			agentId = (String) Optional.ofNullable(request.getAttribute(ApplicationConstants.AGENT_ID)).orElse(null);
			if (agentId == null) {
				agentId = request.getHeader(ApplicationConstants.AGENT_ID);
			}
		} catch (Exception e) {
			log.error("Error while retreiving customerId from Request  attribute {}", e.getMessage());
		}
		return agentId;
	}

	public static Channel getChannel(HttpServletRequest request) {
		try {
			return Channel.getChannel(request.getHeader(ApplicationConstants.CHANNEL));
		} catch (Exception e) {
			return null;
		}
	}

	public static <T> T getObjectFromTicketData(String data, Class<T> elementClass) {
		try {
			log.info("ticketData : {} , className : {}", data, elementClass.getSimpleName());
			byte[] decordedData = One97PayWalletWebEncription.decrypt(data).getBytes();
			return objectMapper.readValue(decordedData, elementClass);
		} catch (IOException e) {
			log.info("error while converting String to Object, reason: {}", e.getMessage());
		}
		return null;
	}
	
	


	public static <T> T getTicketData(String data, Class<T> elementClass) {
		try {
			log.info("ticketData : {} , className : {}", data, elementClass.getSimpleName());
			return objectMapper.readValue(data, elementClass);
		} catch (IOException e) {
			log.info("error while converting String to Object, reason: {}", e.getMessage());
		}
		return null;
	}

	public static String valueOf(Object o) {
		return o == null ? null : String.valueOf(o);
	}

	public static String getLanguage(HttpServletRequest request) {
		String appLang = request.getHeader(ApplicationConstants.APP_LANG);
		return StringUtils.isBlank(appLang) ? ApplicationConstants.EN : appLang;
	}

	public static String getFullLanguage(HttpServletRequest request) {
		String language = getLanguage(request);
		switch (language) {
		case ApplicationConstants.HI:
			return ApplicationConstants.HINDI;
		case ApplicationConstants.AR:
			return ApplicationConstants.ARABIC;
		default:
			return ApplicationConstants.ENGLISH;
		}
	}

	public static Long getCustomerId(HttpServletRequest request) {

		if (request.getAttribute(ApplicationConstants.CUSTOMER_ID) == null) {
			String customerId = request.getHeader(ApplicationConstants.CUSTOMER_ID);
			if (customerId != null)
				return Long.valueOf(customerId);
			return null;
		}

		return (Long) request.getAttribute(ApplicationConstants.CUSTOMER_ID);
	}

	public static UserType getUserType(HttpServletRequest request) {
		try {
			String userType = request.getHeader(ApplicationConstants.USER_TYPE);
			if (userType != null && !userType.isEmpty())
				return UserType.valueOf(userType);
		} catch (Exception e) {
			log.info("Errors while processing getUserType : {}", e.getMessage());
		}
		return null;
	}

	public static Long getRequestId(HttpServletRequest request) {
		return (Long) request.getAttribute(ApplicationConstants.REQUEST_ID);
	}

	public static void setRequestId(HttpServletRequest request, Long requestId) {
		request.setAttribute(ApplicationConstants.REQUEST_ID, requestId);
	}

	public static void setCustomrId(HttpServletRequest request, Long customerId) {
		request.setAttribute(ApplicationConstants.CUSTOMER_ID, customerId);
	}

	public static String getString(Object object) {
		try {
			if (object == null)
				return "";
			return objectMapper.writeValueAsString(object);
		} catch (Exception e) {
			log.error("error while getString method : {}", e.getMessage());
		}
		return null;
	}

	public static <T> T getObject(String data, Class<T> elementClass) {
		try {
			if (StringUtils.isBlank(data))
				return null;
			return objectMapper.readValue(data, elementClass);
		} catch (Exception e) {
			log.error("error while getObject method : {}", e.getMessage());
		}
		return null;
	}

	public static String getServerId() {
		try {
			String ip = InetAddress.getLocalHost().getHostAddress();
			return ip.substring(ip.lastIndexOf(".") + 1);
		} catch (Exception e) {
			return "";
		}
	}


	public String getCorrelationIdForNextCall(String microServiceName) {
		String token = MDC.get(ApplicationConstants.CORRELATION_ID_FOR_LOGGING);
		if (token == null) {
			token = UUID.randomUUID().toString();
			MDC.put(ApplicationConstants.CORRELATION_ID_FOR_LOGGING, token);
		}
		log.info("microservice called is : {} with correlation id to pass  in next call is : {}", microServiceName,
				token);
		return token;
	}
	
	public static String encrypt(String object) {
		return Base64.getEncoder().encodeToString(object.getBytes());
	}

	public static String decrypt(String object) {
		return new String(Base64.getDecoder().decode(object.getBytes()));
	}

	public static SearchUserTicketDTO decryptSearchUserTicketDTO (String encryptedDTO) {
		log.info("Encrypted value receieved>>>> : {}", encryptedDTO);
		encryptedDTO = encryptedDTO.replace(" ", "+");
		String jsonString = One97PayWalletWebEncription.decrypt(encryptedDTO);
		log.info("Value after web request decryption>>>> : {}", jsonString);

		if (null == jsonString) {
			log.info("Error In decryption>>>> : {}", encryptedDTO);
		}
		ObjectMapper obj = new ObjectMapper();
        try {
			SearchUserTicketDTO searchUserTicketDTO = obj.readValue(jsonString, SearchUserTicketDTO.class);
			log.info("DTO values after json map>>>> : {}", searchUserTicketDTO);
			return searchUserTicketDTO;
		} catch (JsonProcessingException e) {
			log.error("error while converting json string to object, reason: {}", e.getMessage());
			return null;
        }
	}

   	public static Integer getConfiguredDaysForVendor(TransactionSubType transactionSubType) {
		switch (transactionSubType) {
			case RECHARGE_POSTPAID:
			case RECHARGE_POSTPAID_MERCHANT:
				return postpaidReversalTime;
			case RECHARGE_PREPAID:
			case RECHARGE_PREPAID_MERCHANT:
				return prepaidReversalTime;
			case QATAR_COOL:
				return qatarCoolReversalTime;
			case KAHRAMAA:
				return kahramaaReversalTime;
			case UTILITY_KARAWA:
				return karawaReversalTime;
			default:
				return null;
		}
	}
}
