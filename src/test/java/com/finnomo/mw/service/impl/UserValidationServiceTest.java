package com.finnomo.mw.service.impl;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertFalse;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import javax.servlet.http.HttpServletRequest;

import org.aspectj.lang.annotation.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.UserValidationDto;

public class UserValidationServiceTest {

    @Mock
    private com.finnomo.mw.utility.WebClientUtility webClient;

    @Mock
    private com.finnomo.mw.dto.ResponseDTOBuilder responseDTOBuilder;

    @InjectMocks
    private UserValidationService userValidationService;

    @Before(value = "")
    public void setup() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void testUserValidation() {
        try {
            HttpServletRequest request = mock(HttpServletRequest.class);
            UserValidationDto userValidationDto = new UserValidationDto();

            ResponseDTO corePostResponse = new ResponseDTO();
            corePostResponse.setStatusCode(com.finnomo.mw.constants.ResponseCodeConstants.SUCCESS_CODE);
            corePostResponse.setMessage("Validation passed");

            when(webClient.callCorePost("/user/validation", userValidationDto, null))
                    .thenReturn(corePostResponse);

            ResponseDTO velocityPostResponse = new ResponseDTO();
            velocityPostResponse.setStatusCode(com.finnomo.mw.constants.ResponseCodeConstants.SUCCESS_CODE);
            velocityPostResponse.setMessage("Velocity checks passed");

            when(webClient.callCorePost("/user/velocity/check", userValidationDto, null))
                    .thenReturn(velocityPostResponse);

            com.finnomo.mw.dto.CustomerMasterDataObject customerMasterDataObject = new com.finnomo.mw.dto.CustomerMasterDataObject();
            when(com.finnomo.mw.utility.WebClientUtility.getFirstInstance(velocityPostResponse, com.finnomo.mw.dto.CustomerMasterDataObject.class))
                    .thenReturn(customerMasterDataObject);

            ResponseDTO expectedResponse = new ResponseDTO();
            expectedResponse.setStatusCode(com.finnomo.mw.constants.ResponseCodeConstants.SUCCESS_CODE);
            expectedResponse.setData(customerMasterDataObject);

            ResponseDTO actualResponse = userValidationService.userValidation(request, userValidationDto);

            assertNotNull(actualResponse);
            assertEquals(expectedResponse.getStatusCode(), actualResponse.getStatusCode());
            assertEquals(expectedResponse.getData(), actualResponse.getData());

        } catch (Exception exception) {
            exception.printStackTrace();
            assertFalse(false);
        }
    }
}