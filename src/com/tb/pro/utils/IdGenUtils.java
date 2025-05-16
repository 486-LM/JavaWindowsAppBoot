package com.tb.pro.utils;

import java.util.UUID;

public class IdGenUtils {

	public static String uuid() {
		return UUID.randomUUID().toString().replaceAll("-", "").toLowerCase();
	}
}
