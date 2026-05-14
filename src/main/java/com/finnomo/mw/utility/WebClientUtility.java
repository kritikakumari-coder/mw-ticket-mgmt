package com.finnomo.mw.utility;

import java.lang.reflect.InvocationTargetException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient.Builder;
import org.springframework.web.util.DefaultUriBuilderFactory;
import org.springframework.web.util.UriBuilder;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.constants.APIConstants;
import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentAccessRightsFilterRequest;
import com.finnomo.mw.dto.AllocateIbanRequestDTO;
import com.finnomo.mw.dto.DormancyHistory;
import com.finnomo.mw.dto.ManualWpsSubmitReqDTO;
import com.finnomo.mw.dto.OcrJourney;
import com.finnomo.mw.dto.OrgCC;
import com.finnomo.mw.dto.R2PRequestDto;
import com.finnomo.mw.dto.ResolveTicketDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.SearchTicketCategoryDto;
import com.finnomo.mw.dto.SearchUserTicketDTO;
import com.finnomo.mw.dto.UpdateAndSaveCCDTO;
import com.finnomo.mw.dto.ViewTicketCategoryDto;
import com.finnomo.mw.exception.WebClientException;
import com.netflix.hystrix.contrib.javanica.annotation.HystrixCommand;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class WebClientUtility {

	@Autowired
	private ObjectMapper objectMapper;
	@Autowired
	private Builder webClientBuilder;
	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Value("${core.ticket.url}")
	private String ticketingSystemUrl;

	@Value("${core.profile.url}")
	private String coreProfileBaseUrl;

	@Value("${core.onboard.url}")
	private String coreOnboardBaseUrl;
	
	@Value("${registration.url}")
	String mwRegBaseUrl;

	@Value("${qcb.deregister.url}")
	protected String qcbDeregisterURL;

	@Value("${registration.url}")
	private String regBaseUrl;

	@Value("${iban.auto.allocation}")
	private Boolean ibanAutoAllocation;

	@Value("${mw.payment.url}")
	private String mwPaymentUrl;


	@Value("${mw.account.profile.url}")
	private String mwProfileBaseUrl;

	public static final String PAGE = "page";
	public static final String SIZE = "size";
	public static final String SORT = "sort";
	public static final String ASC = "asc";
	public static final String DESC = "desc";

	@HystrixCommand(fallbackMethod = "coreServiceFallback")
	public ResponseDTO searchTicket(String url, SearchUserTicketDTO data, Map<String, String> urlParams) {

		URI uri;
		if (urlParams != null && !urlParams.isEmpty()) {
			uri = new DefaultUriBuilderFactory(ticketingSystemUrl).builder().path(url)
					.queryParam("pageNo", urlParams.get("pageNo")).queryParam("pageSize", urlParams.get("pageSize"))
					.build();
		} else {
			uri = new DefaultUriBuilderFactory(ticketingSystemUrl).builder().path(url).build();
		}
		ResponseDTO responseDTO = webClientBuilder.build().post().uri(uri).bodyValue(data).retrieve()
				.bodyToMono(ResponseDTO.class).block();
		checkCoreException(responseDTO);
		return responseDTO;

	}
	
	

	@HystrixCommand(fallbackMethod = "coreServiceFallback")
	public ResponseEntity<Object> viewTicket(String url, Long ticketId) {

		URI uri = new DefaultUriBuilderFactory(ticketingSystemUrl).builder().path(url).build(ticketId);
		return webClientBuilder.build().get().uri(uri).retrieve().toEntity(Object.class).block();

	}

	@HystrixCommand(fallbackMethod = "coreServiceFallback")
	public ResponseEntity<Object> getAllTicketCategoryInfo(ViewTicketCategoryDto viewTicketCategoryDto) {

		URI uri = new DefaultUriBuilderFactory(ticketingSystemUrl.concat(CoreConstants.CATEGORY)).builder().build();
		return webClientBuilder.build().method(HttpMethod.GET).uri(uri).bodyValue(viewTicketCategoryDto).retrieve()
				.toEntity(Object.class).block();
	}

	@HystrixCommand(fallbackMethod = "coreServiceFallback")
	public ResponseEntity<Object> getAllTicketCategoryInfo(SearchTicketCategoryDto searchTicketCategoryDto) {

		URI uri = new DefaultUriBuilderFactory(ticketingSystemUrl.concat(CoreConstants.CATEGORY)).builder()
				.path(CoreConstants.GET).build();
		return webClientBuilder.build().post().uri(uri).bodyValue(searchTicketCategoryDto).retrieve()
				.toEntity(Object.class).block();
	}

	@HystrixCommand(fallbackMethod = "coreServiceFallback")
	@SuppressWarnings("unchecked")
	public <T> T getTicketDetails(String url, Long ticketId, Class<T> elementClass) {
		try {
			URI uri = new DefaultUriBuilderFactory(ticketingSystemUrl).builder().path(url).build(ticketId);
			ResponseDTO responseDTO = webClientBuilder.build().get().uri(uri).retrieve().bodyToMono(ResponseDTO.class)
					.block();
			checkCoreException(responseDTO);
			if (responseDTO.getData() == null)
				return null;
			Map<String, Object> map = (Map<String, Object>) responseDTO.getData();
			return getAnInstance(map, elementClass);

		} catch (Exception e) {
			log.info("Exception caught in getTicketDetails(), exception: {}", e.getMessage());
			throw new WebClientException(e.getMessage());
		}
	}

	@HystrixCommand(fallbackMethod = "coreServiceFallback")
	@SuppressWarnings("unchecked")
	public <T> T updateTicketDetails(String url, Ticket ticket, Class<T> elementClass) {
		try {
			URI uri = buildCoreUrl(ticketingSystemUrl, url, null);
			ResponseDTO responseDTO = webClientBuilder.build().put().uri(uri).bodyValue(ticket).retrieve()
					.bodyToMono(ResponseDTO.class).block();
			checkCoreException(responseDTO);

			Map<String, Object> map = (Map<String, Object>) responseDTO.getData();
			return getAnInstance(map, elementClass);

		} catch (Exception e) {
			log.info("Exception caught in updateTicketDetails(), exception: {}", e.getMessage());
			throw new WebClientException(e.getMessage());
		}
	}

	@HystrixCommand(fallbackMethod = "coreServiceFallback")
	@SuppressWarnings("unchecked")
	public <T> T saveTicketDetails(String url, Ticket ticket, Class<T> elementClass) {
		try {
			URI uri = buildCoreUrl(ticketingSystemUrl, url, null);
			ResponseDTO responseDTO = webClientBuilder.build().post().uri(uri).bodyValue(ticket).retrieve()
					.bodyToMono(ResponseDTO.class).block();
			checkCoreException(responseDTO);

			Map<String, Object> map = (Map<String, Object>) responseDTO.getData();
			return getAnInstance(map, elementClass);

		} catch (Exception e) {
			log.info("Exception caught in updateTicketDetails(), exception: {}", e.getMessage());
			throw new WebClientException(e.getMessage());
		}
	}

	@HystrixCommand(fallbackMethod = "coreServiceFallback")
	public ResponseEntity<Object> saveTicketDetails(String url, Ticket ticket) {
		try {
			URI uri = buildCoreUrl(ticketingSystemUrl, url, null);

			return webClientBuilder.build().post().uri(uri).bodyValue(ticket).retrieve().toEntity(Object.class).block();

		} catch (Exception e) {
			log.info("Exception caught in saveTicketDetails(), exception: {}", e.getMessage());
			throw new WebClientException(e.getMessage());
		}
	}

	public void checkCoreException(ResponseDTO responseDTO) {
		if (responseDTO == null) {
			log.info("response is null from CORE");
			throw new WebClientException("response is null from CORE");
		}
		if (responseDTO.getStatusCode() == ResponseCodeConstants.EXCEPTION_CODE || responseDTO.getStatusCode() == 500) {
			log.info("Exception in CORE: {}", responseDTO.getMessage());
			throw new WebClientException(responseDTO.getMessage());
		}
	}

	private <T> T getAnInstance(Map<String, Object> map, Class<T> elementClass)
			throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException,
			NoSuchMethodException, SecurityException, JsonMappingException {
		T t = elementClass.getDeclaredConstructor().newInstance();
		objectMapper.updateValue(t, map);
		log.info("converting to class : {}", elementClass.getSimpleName());
		return t;
	}

	@HystrixCommand(fallbackMethod = "coreServiceFallback")
	public ResponseDTO getDataFromCoreWithCriteria(String url, List<SearchCriteria> criteria,
			Map<String, Object> params) {

		URI uri = buildCoreUrl(coreProfileBaseUrl, url, params);
		log.info("getDataFromCoreWithCriteria(), uri: {}", uri);
		ResponseDTO responseDTO = webClientBuilder.build().post().uri(uri).bodyValue(criteria).retrieve()
				.bodyToMono(ResponseDTO.class).block();
		checkCoreException(responseDTO);
		return responseDTO;

	}

	@SuppressWarnings("rawtypes")
	private URI buildCoreUrl(String baseUrl, String url, Map<String, Object> queryParams) {
		UriBuilder uriBuilder = new DefaultUriBuilderFactory(baseUrl).builder().path(url);
		if (queryParams == null)
			return uriBuilder.build();
		for (Entry<String, Object> queryParam : queryParams.entrySet()) {
			if (queryParam.getValue() instanceof Collection)
				uriBuilder.queryParam(queryParam.getKey(), (Collection) queryParam.getValue());
			else
				uriBuilder.queryParam(queryParam.getKey(), queryParam.getValue());
		}
		return uriBuilder.build();
	}

	@SuppressWarnings("unchecked")
	public <T> T getFirstInstance(ResponseDTO responseDTO, Class<T> elementClass) {
		try {
			if (responseDTO.getData() == null)
				return null;
			if (responseDTO.getData() instanceof List) {
				List<Map<String, Object>> list = (List<Map<String, Object>>) responseDTO.getData();
				if (CollectionUtils.isEmpty(list))
					return null;
				return getAnInstance(list.get(0), elementClass);
			}
			else if (responseDTO.getData() instanceof LinkedHashMap<?, ?>) {
                LinkedHashMap<?, ?> data = (LinkedHashMap<?, ?>) responseDTO.getData();
                if (data == null)
                    return null;
                if (data.get("data") == null)
                    return getAnInstance(data, elementClass);
                return getAnInstance(data.get("data"), elementClass);
            }
			Map<String, Object> map = (Map<String, Object>) responseDTO.getData();
			return getAnInstance(map, elementClass);
		} catch (Exception e) {
			log.info("Exception cought in getInstance(), exception: {}", e.getMessage());
			throw new WebClientException(e.getMessage());
		}
	}

	@HystrixCommand(fallbackMethod = "coreServiceFallback")
	public ResponseDTO saveCore(String url, Object data) {

		URI uri = buildCoreUrl(coreOnboardBaseUrl, url, null);
		log.info("saveCore(), uri: {}", uri);

		ResponseDTO responseDTO = webClientBuilder.build().post().uri(uri).bodyValue(data).retrieve()
				.bodyToMono(ResponseDTO.class).block();
		checkCoreException(responseDTO);
		return responseDTO;

	}

	@HystrixCommand(fallbackMethod = "coreServiceFallback")
	@SuppressWarnings("unchecked")
	public <T> T saveCore(String url, Object data, Class<T> elementClass) {
		try {
			URI uri = buildCoreUrl(coreOnboardBaseUrl, url, null);
			log.info("saveCore(), uri: {}", uri);

			ResponseDTO responseDTO = webClientBuilder.build().post().uri(uri).bodyValue(data).retrieve()
					.bodyToMono(ResponseDTO.class).block();
			checkCoreException(responseDTO);

			Map<String, Object> map = (Map<String, Object>) responseDTO.getData();
			return getAnInstance(map, elementClass);
		} catch (Exception e) {
			log.info("Exception caught in saveCore(), exception: {}", e.getMessage());
			throw new WebClientException(e.getMessage());
		}
	}

	@HystrixCommand(fallbackMethod = "coreServiceFallback")
	@SuppressWarnings("unchecked")
	public <T> T updateCore(String url, Map<String, Object> updateParams, Class<T> elementClass) {
		try {
			URI uri = buildCoreUrl(coreProfileBaseUrl, url, null);
			log.info("updateCore(), uri: {}", uri);

			ResponseDTO responseDTO = webClientBuilder.build().patch().uri(uri).bodyValue(updateParams).retrieve()
					.bodyToMono(ResponseDTO.class).block();
			if (responseDTO == null)
				throw new WebClientException("CORE SERVICE is not working, uri: " + uri);
			checkCoreException(responseDTO);
			Map<String, Object> map = (Map<String, Object>) responseDTO.getData();
			return getAnInstance(map, elementClass);

		} catch (Exception e) {
			log.info("Exception cought in updateCore(), exception: {}", e.getMessage());
			throw new WebClientException(e.getMessage());
		}
	}

	@HystrixCommand(fallbackMethod = "coreServiceFallback")
	public ResponseDTO deleteCore(String url) {

		URI uri = buildCoreUrl(coreProfileBaseUrl, url, null);
		log.info("deteteCore(), uri: {}", uri);

		ResponseDTO responseDTO = webClientBuilder.build().delete().uri(uri).retrieve().bodyToMono(ResponseDTO.class)
				.block();
		checkCoreException(responseDTO);
		return responseDTO;

	}

	@SuppressWarnings("unchecked")
	public <T> List<T> getInstances(ResponseDTO responseDTO, Class<T> elementClass) {
		try {
			if (responseDTO.getData() == null)
				return Collections.emptyList();
			if (responseDTO.getData() instanceof List) {
				List<Map<String, Object>> list = (List<Map<String, Object>>) responseDTO.getData();
				List<T> result = new ArrayList<>();
				for (Map<String, Object> map : list)
					result.add(getAnInstance(map, elementClass));
				return result;
			}
		} catch (Exception e) {
			log.info("Exception caught in getInstance(), exception: {}", e.getMessage());
			throw new WebClientException(e.getMessage());
		}
		log.info("CORE response is not in List");
		throw new WebClientException("CORE response is not in List");
	}

	public ResponseDTO coreServiceFallback(String url, SearchUserTicketDTO data,
			Map<String, String> urlParams) {
		log.info(ApplicationConstants.FALLBACK_LOG, url, data, urlParams);
		return null;
	}

	public ResponseEntity<Object> coreServiceFallback(SearchTicketCategoryDto searchTicketCategoryDto) {
		log.info(ApplicationConstants.FALLBACK_LOG, searchTicketCategoryDto);
		return null;
	}

	public ResponseEntity<Object> coreServiceFallback(ViewTicketCategoryDto viewTicketCategoryDto) {
		log.info(ApplicationConstants.FALLBACK_LOG, viewTicketCategoryDto);
		return null;
	}

	public ResponseEntity<Object> coreServiceFallback(String url, Long ticketId) {
		log.info(ApplicationConstants.FALLBACK_LOG, url, ticketId);
		return null;
	}

	public ResponseEntity<Object> coreServiceFallback(String url, Ticket ticket) {
		log.info(ApplicationConstants.FALLBACK_LOG, url, ticket);
		return null;
	}

	public <T> T coreServiceFallback(String url, Long ticketId, Class<T> elementClass) {
		log.info(ApplicationConstants.FALLBACK_LOG, url, ticketId, elementClass);
		return null;
	}

	public <T> T coreServiceFallback(String url, Ticket ticket, Class<T> elementClass) {
		log.info(ApplicationConstants.FALLBACK_LOG, url, ticket, elementClass);
		return null;
	}

	public ResponseDTO coreServiceFallback(String url, List<SearchCriteria> criteria, Map<String, Object> params) {
		log.info(ApplicationConstants.FALLBACK_LOG, url, criteria, params);
		return null;
	}

	public ResponseDTO coreServiceFallback(String url, Object data) {
		log.info(ApplicationConstants.FALLBACK_LOG, url, data);
		return null;
	}

	public <T> T coreServiceFallback(String url, Object data, Class<T> elementClass) {
		log.info(ApplicationConstants.FALLBACK_LOG, url, data, elementClass);
		return null;
	}

	public <T> T coreServiceFallback(String url, Map<String, Object> updateParams, Class<T> elementClass) {
		log.info(ApplicationConstants.FALLBACK_LOG, url, updateParams, elementClass);
		return null;
	}

	public ResponseDTO coreServiceFallback(String url) {
		log.info(ApplicationConstants.FALLBACK_LOG, url);
		return null;
	}

	public ResponseEntity<InputStreamResource> downlaodAllTickets(Object data, String url) {

		try {
			URI uri = new DefaultUriBuilderFactory(ticketingSystemUrl).builder().path(url).build();
			log.info("downlaodAllTickets(), uri: {}", uri);
			return webClientBuilder.build().post().uri(uri).bodyValue(data).retrieve()
					.toEntity(InputStreamResource.class).block();
		} catch (Exception e) {
			log.error("Exception cought in downlaodAllTickets(), exception: {}", e.getMessage());
			throw new WebClientException(e.getMessage());
		}
	}

	public ResponseDTO callCorePost(String fullUrl, Object bodyData, Map<String, String> passingheaders) {
		log.info("callCorePost(), fullUrl: {}, bodyData: {}, passingheaders: {}", fullUrl, bodyData, passingheaders);
		return webClientBuilder.build().post().uri(fullUrl).bodyValue(bodyData).headers(httpHeaders -> {
			if (MapUtils.isNotEmpty(passingheaders)) {
				for (Entry<String, String> entry : passingheaders.entrySet()) {
					httpHeaders.set(entry.getKey(), entry.getValue());
				}
			}
		}).retrieve().bodyToMono(ResponseDTO.class).block();
	}
	
	public <T> T getAnInstance(Object object, Class<T> elementClass)
            throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException,
            NoSuchMethodException, SecurityException, JsonMappingException {
        T t = elementClass.getDeclaredConstructor().newInstance();
        objectMapper.updateValue(t, object);
        log.info("converting to class : {}", elementClass.getSimpleName());
        return t;
    }
	
	@HystrixCommand(fallbackMethod = "coreServiceFallback")
	public ResponseDTO getDataFromCoreWithCriteria(String baseUrl, String url, List<SearchCriteria> criteria,
			Map<String, Object> params) {

		URI uri = buildCoreUrl(baseUrl, url, params);
		log.info("getDataFromCoreWithCriteria(), uri: {}", uri);
		ResponseDTO responseDTO = webClientBuilder.build().post().uri(uri).bodyValue(criteria).retrieve()
				.bodyToMono(ResponseDTO.class).block();
		checkCoreException(responseDTO);
		return responseDTO;

	}
	
	public ResponseDTO coreServiceFallback(String baseUrl, String url, List<SearchCriteria> criteria,
			Map<String, Object> params) {
		log.info("HYSTRIX fallBack method called for url: {}, criteria: {}, params: {}", url, criteria, params);
		return null;

	}
	
	public ResponseDTO updateAndSaveCC(List<OrgCC> orgCCListToUpdate, List<OrgCC> existingOrgCCList) {
		try {
			UpdateAndSaveCCDTO updateAndSaveCCDTO=UpdateAndSaveCCDTO.builder()
					.existingOrgCCList(existingOrgCCList)
					.orgCCListToUpdate(orgCCListToUpdate)
					.build();
			String uri=mwRegBaseUrl+"/v1/updateAndSaveCC";
			log.info("Inside updateAndSaveCC, calling reg with url : {}",uri);
			ResponseDTO responseDTO = webClientBuilder.build().post().uri(uri).bodyValue(updateAndSaveCCDTO).retrieve().bodyToMono(ResponseDTO.class).block();
			log.info("responseDTO : {}",responseDTO);
			if(ResponseCodeConstants.SUCCESS_CODE!=responseDTO.getStatusCode())
			{
				log.info("unable to updateAndSaveCC.");
				return responseDTO;
			}
			log.info("update successfull.");
			return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);

		} catch (Exception e) {
			log.error("Exception caught in updateAndSaveCC(), exception: {}", ExceptionUtils.getStackTrace(e));
			return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
		}
	}
	
	@Async
	public void manualWpsSubmit(HttpServletRequest request, OrgCC orgCC) {
		Long requestId=Utility.getRequestId(request);
		try
		{
			ManualWpsSubmitReqDTO manualWpsSubmitReqDTO = ManualWpsSubmitReqDTO.builder().ccNo(orgCC.getCcNo()).build();
			log.info("Inside WpsUtility's manualWpsSubmit with requestId : {} and ManualWpsSubmitReqDTO : {]",requestId,manualWpsSubmitReqDTO);
			RestTemplate restTemplate = new RestTemplate();
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
			headers.add("Channel", "WEB");
			HttpEntity<Object> entity = new HttpEntity<>(manualWpsSubmitReqDTO, headers);
			String url = mwRegBaseUrl + APIConstants.API_VERSIONING + APIConstants.MANUAL_WPS_SUBMIT ;
			log.info("Hitting registration's manualWpsSubmit with url : {} and request : {}", url,entity);
			ResponseEntity<ResponseDTO> responseEntity = restTemplate.postForEntity(url, entity, ResponseDTO.class);
			log.info("response from registration's manualWpsSubmit : {}", responseEntity);
		}
		catch(Exception e)
		{
			log.error("Inside WpsUtility's manualWpsSubmit with requestId : {} . Exception occurred : {}",requestId,ExceptionUtils.getStackTrace(e));

		}

	}

	@Async
	public void checkAndUpdateM2PEntities(HttpServletRequest request, Long customerId) {
		try
		{
			ManualWpsSubmitReqDTO manualWpsSubmitReqDTO = ManualWpsSubmitReqDTO.builder().orgId(customerId).build();
			log.info("Inside WpsUtility's checkAndUpdateM2PEntities with ManualWpsSubmitReqDTO : {}",manualWpsSubmitReqDTO);
			RestTemplate restTemplate = new RestTemplate();
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
			headers.add("Channel", "WEB");
			HttpEntity<Object> entity = new HttpEntity<>(manualWpsSubmitReqDTO, headers);
			String url = mwRegBaseUrl + APIConstants.API_VERSIONING + APIConstants.API_WEB_VERSIONING +APIConstants.UPDATE_M2P_ENTITIES;
			log.info("Hitting registration's checkAndUpdateM2PEntities with url : {} and request : {}", url,entity);
			ResponseEntity<ResponseDTO> responseEntity = restTemplate.postForEntity(url, entity, ResponseDTO.class);
			log.info("response from registration's checkAndUpdateM2PEntities : {}", responseEntity);
		}
		catch(Exception e)
		{
			log.error("Inside WpsUtility's checkAndUpdateM2PEntities, Exception occurred : {}",ExceptionUtils.getStackTrace(e));
		}

	}

	public ResponseDTO callMwPayment(String fullUrl, Object bodyData, Map<String, String> passingheaders) {
		return webClientBuilder.build().post().uri(fullUrl).bodyValue(bodyData).headers(httpHeaders -> {
			if (MapUtils.isNotEmpty(passingheaders)) {
				for (Entry<String, String> entry : passingheaders.entrySet()) {
					httpHeaders.set(entry.getKey(), entry.getValue());
				}
			}
		}).retrieve().bodyToMono(ResponseDTO.class).block();
	}
	public void createOcrJourneyForKyc(OcrJourney ocrJourney ) {

		try
		{
			String uri=regBaseUrl+APIConstants.OCR_JOURNEY_FOR_KYC;
			log.info("calling : {} with ocrJourney : {}" , uri,ocrJourney);
			ResponseDTO responseDTO = webClientBuilder.build().post().uri(uri).bodyValue(ocrJourney).retrieve()
					.bodyToMono(ResponseDTO.class).block();
			log.info("response from reg's createOcrJourneyForKyc : {}" ,responseDTO);
		}
		catch (Exception e) {
			log.info("Exception occurred in createOcrJourneyForKyc : {}",ExceptionUtils.getStackTrace(e));
		}
	}
	
	public ResponseDTO callNotificationService(String uri) {
        ResponseDTO responseDTO = webClientBuilder.build().get().uri(uri)
                .retrieve().bodyToMono(ResponseDTO.class).block();
        checkCoreException(responseDTO);
        return responseDTO;
    }

	//pdd59
	@Async
	public void allocateIban(CustomerProfile customerProfile, String corrId) {
		MDC.put(ApplicationConstants.CORRELATION_ID_FOR_LOGGING, corrId);
		log.info("inside allocateIban with corrId : {}", corrId);
		log.info("ibanAutoAllocation : {}", ibanAutoAllocation);
		if (Boolean.TRUE.equals(ibanAutoAllocation)) {
			try {
				String uri = regBaseUrl + APIConstants.ALLOCATE_IBAN;
				AllocateIbanRequestDTO allocateIbanRequestDTO = AllocateIbanRequestDTO.builder()
						.customerProfile(customerProfile)
						.isAutoAllocation(ibanAutoAllocation)
						.build();
				log.info("calling : {} with allocateIbanRequestDTO : {}", uri, allocateIbanRequestDTO);
				ResponseDTO responseDTO = webClientBuilder.build().post().uri(uri).bodyValue(allocateIbanRequestDTO).retrieve()
						.bodyToMono(ResponseDTO.class).block();
				log.info("response from reg's allocateIban : {}", responseDTO);
			} catch (Exception e) {
				log.error("Exception occurred in allocateIban : {}", ExceptionUtils.getStackTrace(e));
			}
		}
	}

	public ResponseDTO allocateIban(AllocateIbanRequestDTO allocateIbanRequestDTO) {
		log.info("inside allocateIban with allocateIbanRequestDTO : {}", allocateIbanRequestDTO);
		try {
			String uri = regBaseUrl + APIConstants.ALLOCATE_IBAN;
			log.info("calling : {} ", uri);
			ResponseDTO responseDTO = webClientBuilder.build().post().uri(uri).bodyValue(allocateIbanRequestDTO)
					.retrieve()
					.bodyToMono(ResponseDTO.class).block();
			log.info("response from reg's allocateIban : {}", responseDTO);
			return responseDTO;
		} catch (Exception e) {
			log.error("Exception occurred in allocateIban : {}", ExceptionUtils.getStackTrace(e));
			return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
		}
	}

	public ResponseDTO completeTransaction(HttpServletRequest request, AllocateIbanRequestDTO allocateIbanRequestDTO) {
		try {
			String uri = mwPaymentUrl + APIConstants.COMPLETE_IBAN_REQUEST_TXN;
			log.info("calling : {} with allocateIbanRequestDTO : {}", uri, allocateIbanRequestDTO);
			ResponseDTO responseDTO = webClientBuilder.build().post().uri(uri)
					.headers(httpHeaders -> {
						// Copy headers from the original request
						Enumeration<String> headerNames = request.getHeaderNames();
						while (headerNames.hasMoreElements()) {
							String headerName = headerNames.nextElement();
							String headerValue = request.getHeader(headerName);
							httpHeaders.add(headerName, headerValue);
						}
					})
					.bodyValue(allocateIbanRequestDTO)
					.retrieve()
					.bodyToMono(ResponseDTO.class).block();
			log.info("response from payment's completeTransaction : {}", responseDTO);
			return responseDTO;
		} catch (Exception e) {
			log.error("Exception occurred in completeTransaction : {}", ExceptionUtils.getStackTrace(e));
			return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
		}
	}

	@HystrixCommand(fallbackMethod = "coreServiceFallback")
	public ResponseDTO getTransactionHistoryDataFromCoreWithCriteria(String baseUrl, String url,
			List<SearchCriteria> criteria,
			Map<String, Object> params) {

		URI uri = buildCoreUrl(baseUrl, url, params);
		log.info("getDataFromCoreWithCriteria(), uri: {}", uri);
		ResponseDTO responseDTO = webClientBuilder.build().post().uri(uri).bodyValue(criteria).retrieve()
				.bodyToMono(ResponseDTO.class).block();
		checkCoreException(responseDTO);
		return responseDTO;

	}

	public ResponseDTO updateVibanAllocationStatus(Long customerId, String status) {
		try {

			String uri = regBaseUrl + APIConstants.UPDATE_IBAN_ALLOCATION_STATUS +
					"?customerId=" + customerId + "&status=" + status;
			log.info("calling : {} with customerId : {} and status : {}", uri, customerId, status);
			ResponseDTO responseDTO = webClientBuilder.build()
					.put()
					.uri(uri)
					.retrieve()
					.bodyToMono(ResponseDTO.class)
					.block();
			log.info("response from reg's updateVibanAllocationStatus : {}", responseDTO);
			return responseDTO;
		} catch (Exception e) {
			log.error("Exception occurred in updateVibanAllocationStatus : {}", ExceptionUtils.getStackTrace(e));
            return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
        }
    }


	public ResponseDTO updateTransactionStatusForPendingLinkStatus(String apiPath, R2PRequestDto dto) {
		try {
			String uri = mwProfileBaseUrl.concat(apiPath);
			log.info("uri: {}", uri);
			ResponseDTO responseDto =  webClientBuilder.build().post().uri(uri).bodyValue(
							dto).retrieve()
					.bodyToMono(ResponseDTO.class).block();
			log.info("received response from account profile service {}", responseDto);
			return responseDto;
		} catch (Exception e) {
			log.error("Exception caught in updateTransactionStatusForPendingLinkStatus(), exception: {}", e.getMessage());
			throw new WebClientException(e.getMessage());
		}
	}

    @HystrixCommand(fallbackMethod = "coreServiceFallback")
    public ResponseEntity<Object> resolveTicket(String url, ResolveTicketDTO userTicketDTO) {
        try {
            URI uri = buildCoreUrl(ticketingSystemUrl, url, null);

            return webClientBuilder.build().post().uri(uri).bodyValue(userTicketDTO).retrieve().toEntity(Object.class).block();

        } catch (Exception e) {
            log.info("Exception caught in resolveTicket(), exception: {}", e.getMessage());
            throw new WebClientException(e.getMessage());
        }
    }

    public ResponseEntity<Object> coreServiceFallback(String url, ResolveTicketDTO userTicketDTO) {
        log.info(ApplicationConstants.FALLBACK_LOG, url, userTicketDTO);
        return null;
    }

	@HystrixCommand(fallbackMethod = "agentAccessFilterFallback")
	public ResponseDTO getAgentDetailByAccessRights(AgentAccessRightsFilterRequest filterRequest) {
		try {
			URI uri = new DefaultUriBuilderFactory(coreProfileBaseUrl)
					.builder()
					.path(CoreConstants.AGENT_ACCESS + CoreConstants.AGENT_ACCESS_FILTER)
					.build();
			log.info("getAgentDetailByAccessRights() - Calling filter API, uri: {}, module: {}, makerCheckerList size: {}",
					uri, filterRequest.getModule(), 
					filterRequest.getMakerCheckerList() != null ? filterRequest.getMakerCheckerList().size() : 0);
			ResponseDTO responseDTO = webClientBuilder.build()
					.post()
					.uri(uri)
					.bodyValue(filterRequest)
					.retrieve()
					.bodyToMono(ResponseDTO.class)
					.block();
			checkCoreException(responseDTO);
			log.info("getAgentDetailByAccessRights() - Response received, statusCode: {}", 
					responseDTO != null ? responseDTO.getStatusCode() : null);
			return responseDTO;
		} catch (Exception e) {
			log.error("Exception in getAgentDetailByAccessRights(): {}", e.getMessage(), e);
			throw new WebClientException("Failed to fetch agent detail by access rights: " + e.getMessage());
		}
	}

	public ResponseDTO agentAccessFilterFallback(AgentAccessRightsFilterRequest filterRequest) {
		log.warn("Fallback triggered for getAgentDetailByAccessRights, module: {}", filterRequest.getModule());
		return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
	}

	public ResponseDTO logout(Long userDetailId) {
		try {
			log.info("going to delete token for userDetailId: {}", userDetailId);
			String uri = regBaseUrl + "/v1/logout?userDetailId=" + userDetailId;
			log.info("calling : {} with userDetailId : {}", uri, userDetailId);
			ResponseDTO responseDTO = webClientBuilder.build().get().uri(uri).retrieve().bodyToMono(ResponseDTO.class)
					.block();
			log.info("response from reg's logout : {}", responseDTO);
			return responseDTO;
		} catch (Exception e) {
			log.error("Exception occurred in logout : {}", ExceptionUtils.getStackTrace(e));
			return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
		}
	}

	public ResponseDTO updateDormancyHistory(HttpServletRequest request, DormancyHistory dormancyHistory) {
		try {
			String uri = regBaseUrl + "/v1/update-dormancy-history";
			log.info("calling : {} with dormancyHistory : {}", uri, dormancyHistory);
			ResponseDTO responseDTO = webClientBuilder.build().patch().uri(uri).bodyValue(dormancyHistory).retrieve()
					.bodyToMono(ResponseDTO.class).block();
			log.info("response from reg's updateDormancyHistory : {}", responseDTO);
			return responseDTO;
		} catch (Exception e) {
			log.error("Exception occurred in updateDormancyHistory : {}", ExceptionUtils.getStackTrace(e));
			return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
		}
	}

	// pdd76
	public void notifyCustomerStatus(Long customerId, String ecrStatus) {
		try {
			String uri = regBaseUrl + APIConstants.NOTIFY_CUSTOMER + "?customerId=" + customerId + "&status="
					+ ecrStatus;
			log.info("calling : {} with customerId : {} and status : {}", uri, customerId, ecrStatus);
			ResponseDTO responseDTO = webClientBuilder.build().get().uri(uri).retrieve().bodyToMono(ResponseDTO.class)
					.block();
			log.info("response from reg's notifyCustomerStatus : {}", responseDTO);
		} catch (Exception e) {
			log.error("Exception occurred in notifyCustomerStatus : {}", ExceptionUtils.getStackTrace(e));
		}
	}
}