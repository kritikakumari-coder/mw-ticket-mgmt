package com.finnomo.mw.enums;
public enum NotificationType {

	INAPP, PUSH;

	public static NotificationType getNotificationType(String type) {
		NotificationType nType = null;
		for (NotificationType notificationType : NotificationType.values()) {

			if (type.equalsIgnoreCase(notificationType.toString()))
				nType = notificationType;
		}

		return nType;
	}
}
