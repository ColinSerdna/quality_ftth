package com.rnum.app.activation.number.constant;

public class PhoneConstant {

	private static final String DATABASE_USER = "MX";
	private static final String REQUEST_TYPE = "MANUAL";

	private PhoneConstant() {
	}

	public static String getDatabaseUser() {
		return DATABASE_USER;
	}

	public static String getRequestType() {
		return REQUEST_TYPE;
	}

}