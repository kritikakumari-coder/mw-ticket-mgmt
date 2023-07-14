package com.finnomo.mw.core.repo;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.core.model.Image;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;
import com.finnomo.mw.utility.WebClientUtility;

/**
 * @author sagar.kalra
 */

@Service
public class ImageRepository {

	@Autowired
	private WebClientUtility webClient;

	private static final String IS_ENABLED = "isEnabled";
	private static final String IMAGE_ID = "imageId";

	public List<Image> findAllByImageIdsAndIsEnabled(List<String> attachmentImageIds, boolean isActive) {
		List<SearchCriteria> criterias = Arrays.asList(new SearchCriteria(IMAGE_ID,
				attachmentImageIds.stream().map(Long::valueOf).collect(Collectors.toList()), SearchOperation.IN),
				new SearchCriteria(IS_ENABLED, isActive, SearchOperation.EQUAL));

		ResponseDTO responseDTO = webClient.getDataFromCoreWithCriteria(CoreConstants.IMAGES, criterias, null);

		return webClient.getInstances(responseDTO, Image.class);
	}

}
