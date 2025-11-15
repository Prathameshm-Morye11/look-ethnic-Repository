package com.look.ethnic.utils;

import java.security.SecureRandom;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.extern.log4j.Log4j2;

/**
 * @author
 *
 */

@Log4j2
@Component
public class PayGateUtilities {

	@Value("${keyStoreFilePath}")
	private String keyStoreFilePath;

	@Value("${filepassword}")
	private String filepassword;

	@Value("${keyPassword}")
	private String keyPassword;

	@Value("${merchantKeyName}")
	private String merchantKeyName;

	public static final String EMPTY_STRING = "";
	public static String AES_KEY = "";
	public static final String[] EMPTY_STRING_ARRAY = new String[0];

	private static String KEY_STORE_FILE_PATH;
	private static String FILE_PASSWORD;
	private static String KEY_PASSWORD;
	private static String MERCHANT_KEY_NAME;

//    @PostConstruct
//    public void init() {
//        KEY_STORE_FILE_PATH = this.keyStoreFilePath;
//        FILE_PASSWORD = this.filepassword;
//        KEY_PASSWORD = this.keyPassword;
//        MERCHANT_KEY_NAME = this.merchantKeyName;
//    }

	public static String generateFiveDigitId() {

		SecureRandom secureRandom = new SecureRandom();
		int generateNumber = secureRandom.nextInt(100000);
		String captureNumber = String.format("%05d", generateNumber);

		return captureNumber;
	}

	public static final boolean isNotBlank(final String value) {
		return !isBlank(value);
	}

	public static final boolean isBlank(final String value) {
		return value == null || value.trim().length() == 0;
	}

}
