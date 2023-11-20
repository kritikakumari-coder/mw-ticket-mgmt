package com.finnomo.mw.mw.repo;

import java.util.Map;

import org.apache.commons.beanutils.BeanUtilsBean;
import org.apache.commons.beanutils.ConvertUtilsBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.dto.CustomerImageIdMappingDTO;
import com.finnomo.mw.dto.ResponseDTO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class EcrCustomerRepository {

	@Autowired
	WebClient.Builder webClientBuilder;
	
	@Value("${core.profile.url}")
	private String coreProfileBaseUrl;
	
	@Autowired(required = true)
	BeanUtilsBean beanUtilsBean;
	

	public CustomerImageIdMappingDTO findByCustomerId(long customerId) {
		ResponseDTO responseDTO = webClientBuilder.build().post()
				.uri(coreProfileBaseUrl.concat(CoreConstants.ECR_CUST_ID)
						.concat(CoreConstants.SLASH)
						.concat(Long.toString(customerId))).bodyValue(customerId).retrieve()
				.bodyToMono(ResponseDTO.class).block();
		if(responseDTO == null || responseDTO.getData() == null) {
			return null;
		}
		
		try {
			CustomerImageIdMappingDTO response = CustomerImageIdMappingDTO.class.getDeclaredConstructor().newInstance();
			Map<String, Object> responseMap = (Map<String, Object>) (responseDTO.getData());
			beanUtilsBean.populate(response, responseMap);
			
			CustomerImageIdMappingDTO customerImageIdMappingDTO=response;
			log.info("the customerImageIdmappingDto : {}",customerImageIdMappingDTO);
			return  customerImageIdMappingDTO;
		} catch (Exception e) {
			return null;
		}
		
	}

	@Bean
	public BeanUtilsBean getBeanUtilsBean() {
		ConvertUtilsBean convertUtilsBean = new ConvertUtilsBean() {
			@SuppressWarnings({ "unchecked", "rawtypes" })
			@Override
			public Object convert(String value, Class clazz) {
				if (clazz.isEnum())
					return Enum.valueOf(clazz, value);
				return super.convert(value, clazz);
			}
		};

		convertUtilsBean.register(false, false, 0);
		return new BeanUtilsBean(convertUtilsBean);
	}

}
