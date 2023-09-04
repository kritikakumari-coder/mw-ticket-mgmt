package com.finnomo.mw.service;

import javax.servlet.http.HttpServletRequest;

public interface AmlCallService {
	public void sendStatusChangeAmlNotification(HttpServletRequest request, Long requestId, Long customerId, String updatedStatus);
}
