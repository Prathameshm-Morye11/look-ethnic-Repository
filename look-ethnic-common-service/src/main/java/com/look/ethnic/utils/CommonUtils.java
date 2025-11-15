package com.look.ethnic.utils;

import java.io.File;
import java.nio.charset.Charset;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import lombok.NonNull;

@Component
public class CommonUtils {

	private static final Logger LOGGER = LoggerFactory.getLogger("C2PC_CommonUtils");

	protected static String getShortIdentifier() {
		return LOGGER.getName();

	}

	private static final String unknown = "unknown";

	public static int generateFixedLengthRandomNumber(int length) {
		if (length > 18) {
			throw new IllegalStateException("To many digits");
		}
		int tLen = (int) Math.pow(10, length - 1) * 9;
		int number = (int) (Math.random() * tLen) + (int) Math.pow(10, length - 1) * 1;
		String randomNumber = number + "";
		if (randomNumber.length() != length) {
			throw new IllegalStateException("The random number '" + randomNumber + "' is not '" + length + "' digits");
		}
		return number;
	}

	public static <T> List<T> convertS2L(Set<T> set) {
		return set.stream().collect(Collectors.toList());
	}

	public static String generatePublishId() {

		// length of the string
		int n = 3;
		// length is bounded by 256 Character
		byte[] array = new byte[256];
		new Random().nextBytes(array);

		String randomString = new String(array, Charset.forName("UTF-8"));

		// Create a StringBuffer to store the result
		StringBuffer r = new StringBuffer();

		// remove all spacial char
		String AlphaNumericString = randomString.replaceAll("[^A-Za-z0-9]", "");

		// Append first 20 alphanumeric characters
		// from the generated random String into the result
		for (int k = 0; k < AlphaNumericString.length(); k++) {
			if (Character.isLetter(AlphaNumericString.charAt(k)) && (n > 0)
					|| Character.isDigit(AlphaNumericString.charAt(k)) && (n > 0)) {
				r.append(AlphaNumericString.charAt(k));
				n--;
			}
		}
		// return the resultant string
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(Defaults.DATE_FORMAT_PUBLISH_ID);
		String formatDate = (LocalDateTime.now()).format(formatter);

		return r.toString().toUpperCase() + "-" + formatDate;
	}

	public static <T> List<T> doOffsetLimit(@NonNull List<T> list, int offset, int limit) {
		int size = list.size();
		if (limit == 0 || (limit > size && offset == 0)) {
			return list;
		} else if (offset >= size) {
			return new ArrayList<T>();
		} else if (offset < size && (limit >= size || (offset + limit) > size)) {
			return list.subList(offset, size);
		} else if (offset == 0 && limit < size) {
			return list.subList(offset, limit);
		} else if (offset < size && limit < size) {
			return list.subList(offset, offset + limit);
		}
		return new ArrayList<T>();
	}

	public static String trim60CharString(String str) {
		String finalstr = "";
		if (str.length() > 60) {
			String[] arr = str.trim().split(" ");
			for (String s : arr) {
				if ((finalstr + " " + s).length() < 60)
					finalstr = finalstr + " " + s;
				else
					break;
			}
		} else
			finalstr = str;
		return finalstr = finalstr.trim().replace(",", "");

	}

	public static String trim40CharString(String str) {
		String newString = str.replaceAll("\n", " ");
		String finalstr = "";
		if (newString.length() > 40) {
			String[] arr = newString.trim().split(" ");
			for (String s : arr) {
				if ((finalstr + " " + s).length() < 40)
					finalstr = finalstr + " " + s;
				else
					break;
			}
		} else
			finalstr = newString;
		return finalstr = finalstr.trim().replace(",", "");
	}

//	public static String downloadFile(String s3_url, String basePath, Logger LOGGER) {
//        try {
//            URI fileToBeDownloaded = new URI(s3_url);
//            AmazonS3URI s3URI = new AmazonS3URI(fileToBeDownloaded);
//            InputStream is = FileDataUtils.getInputStreamFromS3Object(s3URI.getBucket(), s3URI.getKey());
//            LOGGER.info("S3_URL is " + s3_url + " for download and attached to mail");
//            ByteArrayOutputStream baos = new ByteArrayOutputStream();
//            int len;
//            final int BUFFER_SIZE = 1024 * 1024;
//            byte[] buffer = new byte[BUFFER_SIZE];
//            while ((len = is.read(buffer, 0, buffer.length)) != -1) {
//                baos.write(buffer, 0, len);
//            }
//            String filePath = basePath + s3URI.getKey();
//            LOGGER.info("S3_URL is " + s3_url + " for download and attached to mail, and path is " + filePath);
//            File file = new File(filePath);
//            if (!file.exists()) {
//                file.getParentFile().mkdirs();
//                file.createNewFile();
//            }
//            OutputStream outputStream = null;
//            outputStream = new FileOutputStream(file);
//            baos.writeTo(outputStream);
//            if (outputStream != null) {
//                outputStream.close();
//            }
//            LOGGER.info("Downloaded successfully! of s3_url : " + s3_url);
//            return filePath;
//        } catch (IOException ex) {
//            LOGGER.error("IOException: " + ex.getMessage());
//        } catch (URISyntaxException ex) {
//            LOGGER.error("URISyntaxException: " + ex.getMessage());
//        }
//
//        return null;
//    }

	public static void deleteFile(String fileFullPath, Logger logger) {
		File file = new File(fileFullPath);
		if (file.delete()) {
			logger.debug("File deleted successfully");
		} else {
			logger.debug("Failed to delete the file");
		}
	}

	/**
	 * @param request
	 * @return
	 */
//    public static String showIPData(HttpServletRequest request) {
//		String ip = request.getHeader("client-ip");
//		if (ip == null || ip.length() == 0 || unknown.equalsIgnoreCase(ip)) {
//			ip = request.getHeader("X-Forwarded-For");
//		}
//		if (ip == null || ip.length() == 0 || unknown.equalsIgnoreCase(ip)) {
//			ip = request.getHeader("Proxy-Client-IP");
//		}
//		if (ip == null || ip.length() == 0 || unknown.equalsIgnoreCase(ip)) {
//			ip = request.getHeader("WL-Proxy-Client-IP");
//		}
//		if (ip == null || ip.length() == 0 || unknown.equalsIgnoreCase(ip)) {
//			ip = request.getHeader("HTTP_X_FORWARDED_FOR");
//		}
//		if (ip == null || ip.length() == 0 || unknown.equalsIgnoreCase(ip)) {
//			ip = request.getHeader("HTTP_X_FORWARDED");
//		}
//		if (ip == null || ip.length() == 0 || unknown.equalsIgnoreCase(ip)) {
//			ip = request.getHeader("HTTP_X_CLUSTER_CLIENT_IP");
//		}
//		if (ip == null || ip.length() == 0 || unknown.equalsIgnoreCase(ip)) {
//			ip = request.getHeader("HTTP_CLIENT_IP");
//		}
//		if (ip == null || ip.length() == 0 || unknown.equalsIgnoreCase(ip)) {
//			ip = request.getHeader("HTTP_FORWARDED_FOR");
//		}
//		if (ip == null || ip.length() == 0 || unknown.equalsIgnoreCase(ip)) {
//			ip = request.getHeader("HTTP_FORWARDED");
//		}
//		if (ip == null || ip.length() == 0 || unknown.equalsIgnoreCase(ip)) {
//			ip = request.getHeader("HTTP_VIA");
//		}
//		if (ip == null || ip.length() == 0 || unknown.equalsIgnoreCase(ip)) {
//			ip = request.getHeader("REMOTE_ADDR");
//		}
//		if (ip == null || ip.length() == 0 || unknown.equalsIgnoreCase(ip)) {
//			ip = request.getRemoteAddr();
//		}
//
//		if (!StringUtils.hasText(ip) && ip.contains(",")) {
//			LOGGER.info("IP address before spliting {}", ip);
//			ip = ip.split(",")[0];
//		}
//		LOGGER.info("Final IP address this request : {}", ip);
//
//		return ip;
//	}

}
