package com.finnomo.mw.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.CustomerImageMapping;
import com.finnomo.mw.core.model.Image;
import com.finnomo.mw.core.repo.CustomerImageMappingRepository;
import com.finnomo.mw.core.repo.ImageRepository;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.exception.WebClientException;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

/**
 * @author sagar.kalra
 */

@Service
@Slf4j
public class ImageService {

	@Autowired
	private ImageRepository imageRepository;
	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;
	@Autowired
	private CustomerImageMappingRepository customerImageMappingRepository;

	public List<Image> validateImages(List<String> imageIds) {
		if (CollectionUtils.isEmpty(imageIds))
			throw new ValidationException(ResponseCodeConstants.PROVIDE_IMAGES);

		log.info("Inside validateImages");
		List<Image> imagesList = imageRepository.findAllByImageIdsAndIsEnabled(imageIds, true);
		if (imagesList.size() != imageIds.size())
			ValidatorUtility.isNotNull(null, ResponseCodeConstants.ATTACHMENT_IMAGE_DOESNT_EXISTS);
		log.info("validateImages ran successfully");
		return imagesList;
	}

	public ResponseDTO saveCustomerImages(Long customerId, List<String> images) {
		if (CollectionUtils.isEmpty(images))
			return responseDTOBuilder.build(ResponseCodeConstants.PROVIDE_IMAGES);
		log.info("Inside saveCustomerImages", customerId);
		List<CustomerImageMapping> customerImageList = new ArrayList<>();
		for (String imageId : images) {
			customerImageList.add(
					CustomerImageMapping.builder().imageId(Long.parseLong(imageId)).customerId(customerId).build());
		}
		return customerImageMappingRepository.save(customerImageList);
	}

	public List<Image> validateAndMapImages(List<String> imageIds, Long customerId) {
		List<Image> imagesList = imageRepository.findAllByImageIdsAndIsEnabled(imageIds, true);
		if (imagesList.size() != imageIds.size())
			ValidatorUtility.isNotNull(null, ResponseCodeConstants.ATTACHMENT_IMAGE_DOESNT_EXISTS);
		log.info("images validated");
		List<CustomerImageMapping> customerImageList = imageIds.stream().map(imageId -> CustomerImageMapping.builder()
				.imageId(Long.parseLong(imageId)).customerId(customerId).build()).collect(Collectors.toList());
		ResponseDTO responseDTO = customerImageMappingRepository.save(customerImageList);
		if (responseDTO.getStatusCode() < ResponseCodeConstants.SUCCESS_CODE) {
			log.info("error message validateAndMapImages: {}", responseDTO.getMessage());
			throw new WebClientException(responseDTO.getMessage());
		}
		return imagesList;
	}

}
