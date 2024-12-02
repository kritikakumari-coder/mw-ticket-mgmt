package com.finnomo.mw.enums;

public enum Channel {

	APP, WEB, EXT, CRON, ET, POS , ECR, ATN, M2P, QPAY;

	public static Channel getChannel(String channelValue) {
		Channel type = null;

		for (Channel channelType : values()) {
			if (channelType.toString().equalsIgnoreCase(channelValue)) {
				type = channelType;
				break;
			}
		}
		return type;
	}
}