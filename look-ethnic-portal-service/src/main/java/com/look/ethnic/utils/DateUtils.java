package com.look.ethnic.utils;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;

import org.springframework.data.util.Pair;

import lombok.NonNull;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class DateUtils {

	// public static LocalDateTime getDBDateFromMillis(@NonNull Long millis) {
	// Calendar calendar = Calendar.getInstance();
	// calendar.setTimeInMillis(millis);
	// DateFormat formatter = new SimpleDateFormat(Defaults.DATE_FORMAT_DB_1);
	// return formatter.format(calendar.getTime());
	// }
	//
	// public static LocalDateTime getDBDateFromMillis_2(@NonNull Long millis) {
	// Calendar calendar = Calendar.getInstance();
	// calendar.setTimeInMillis(millis);
	// DateFormat formatter = new SimpleDateFormat(Defaults.DATE_FORMAT_DB_2);
	// return formatter.format(calendar.getTime());
	// }

	// public static LocalDateTime getDateFromString(String strDate) {
	// if (StringUtils.hasLength(strDate)) {
	// return null;
	// }
	//
	// try {
	// DateFormat formatter = new SimpleDateFormat(Defaults.DATE_FORMAT_DB_2);
	// return formatter.parse(strDate);
	// } catch (ParseException e) {
	// log.info(localException.getMessage());
	// return null;
	// }
	// }

	public static String getTodayAsString_Merchant() {
		// return getDBDateFromMillis_2(System.currentTimeMillis());
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat(Defaults.DATE_FORMAT_DB_2);
		return formatter.format(date);
	}
	//
	// public static LocalDate asLocalDate(Date date) {
	// return
	// Instant.ofEpochMilli(date.getTime()).atZone(ZoneId.systemDefault()).toLocalDate();
	// }
	//
	// public static Date asDate(LocalDate localDate) {
	// return
	// Date.from(localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
	// }

	public static String LocalDateTimeToString(LocalDateTime t) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(Defaults.DATE_FORMAT_DB_2);
		return t.format(formatter);
	}

	public static String getTodayAsString_LDT() {
		return LocalDateTimeToString(LocalDateTime.now());
	}

	public static long addDays(Date date, int days) {
		GregorianCalendar cal = new GregorianCalendar();
		cal.setTime(date);
		cal.add(Calendar.DATE, days);

		return cal.getTime().getTime();
	}

	public static String getMerchantApiDate(LocalDateTime localDateTime) {

		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");

		String date = format.format(localDateTime);
		return date;
	}

	public static String getMerchantApiTime(LocalDateTime localDateTime) {

		DateTimeFormatter format = DateTimeFormatter.ofPattern("HH:mm:ss");

		String date = format.format(localDateTime);
		return date;
	}

	public static LocalDateTime getTodayAsDate_LDT() {
		return LocalDateTime.now();
	}

	public static Date convertLocalDateTimeToDate(LocalDateTime t) {

		return Date.from(t.atZone(ZoneId.systemDefault()).toInstant());
	}

	public static String convertDateToStringWithFormat(Date date, String format) {

		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format);

		return simpleDateFormat.format(date);
	}

	public static LocalDateTime getLocalDateTimeFromLocalDate(@NonNull LocalDate localDate) {
		return LocalDateTime.of(localDate, LocalTime.of(0, 0));
	}

	public static LocalDateTime getLocalDateTimeFromLocalDateEnd(@NonNull LocalDate localDate) {
		return LocalDateTime.of(localDate, LocalTime.of(23, 59));
	}

	public static LocalDateTime getFormatterDateLDT() {
		DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		LocalDateTime dateTime = LocalDateTime.parse(format.format(LocalDateTime.now()), format);
		return dateTime;
	}

	public static LocalDateTime getFormatterLDT(String date, String formatter) {
		LocalDateTime dateTemp = LocalDateTime.parse(date);
		return getFormatterLDT(dateTemp, formatter);
	}

	public static LocalDateTime getFormatterLDT(LocalDateTime date, String formatter) {
		DateTimeFormatter format = DateTimeFormatter.ofPattern(formatter);
		return LocalDateTime.parse(date.format(format), format);
	}

	public static LocalDateTime getminusLocalDateTime(int hours, int minutes) {
		LocalDateTime datetime = LocalDateTime.now();
		datetime = datetime.minusHours(hours).minusMinutes(minutes);
		return datetime;
	}

	public static String getFormatterString(LocalDateTime date, String formatter) {
		DateTimeFormatter format = DateTimeFormatter.ofPattern(formatter);
		return format.format(date);
	}

	public static String getFormatterString(String date, String formatter) {
		LocalDateTime dateTemp = LocalDateTime.parse(date);
		return getFormatterString(dateTemp, formatter);
	}

	public static LocalDateTime getSimpleDate() {
		DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyyMMdd");
		LocalDateTime dateTime = LocalDateTime.parse(format.format(LocalDateTime.now()), format);
		return dateTime;
	}

	public static LocalDateTime getMinusDate(int days) {
		LocalDateTime now = LocalDateTime.now();
		LocalDateTime value = now.minus(Period.ofDays(days));
		return value;
	}

	public static LocalDateTime getplusDate(int days) {
		LocalDateTime now = LocalDateTime.now();
		LocalDateTime returnvalue = now.plusDays(days);
		return returnvalue;
	}

	public static LocalDateTime getSimpleDateAndTime(Date date) {
		DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		LocalDateTime ldt = LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
		LocalDateTime dateTime = LocalDateTime.parse(format.format(ldt), format);
		return dateTime;
	}

	public static String getTodaysDateForTransactions() {
		Date dNow = new Date();
		SimpleDateFormat ft = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

		//// System.out.println("Current Date: " + ft.format(dNow));
		return ft.format(dNow);
	}

	public static LocalDateTime getMinusDateFrom(LocalDateTime date, int days) {
		LocalDateTime value = date.minus(Period.ofDays(days));
		return value;
	}

	public static Pair<LocalDateTime, LocalDateTime> getStartEndOfDay() {
		return getStartEndOfDay(LocalDateTime.now());
	}

	public static Pair<LocalDateTime, LocalDateTime> getStartEndOfDay(LocalDateTime date) {
		LocalDate localDate = date.toLocalDate();
//		LocalDateTime startOfDay = localDate.atStartOfDay();
		LocalDateTime startOfDay = LocalTime.MIN.atDate(localDate);
		LocalDateTime endOfDay = LocalTime.MAX.atDate(localDate);
		return Pair.of(startOfDay, endOfDay);
	}

	public static Date getSimpleDate(Date date) {
		SimpleDateFormat ft = new SimpleDateFormat("yyyy-MM-dd");
		return java.sql.Date.valueOf(ft.format(date));
	}

	public static Date getSimpleDate(LocalDateTime date) {
		SimpleDateFormat ft = new SimpleDateFormat("yyyy-MM-dd");
		return java.sql.Date.valueOf(ft.format(date));
	}

	public static Date getSimpleDate(String string) {
		SimpleDateFormat ft = new SimpleDateFormat("yyyy-MM-dd");
		return java.sql.Date.valueOf(ft.format(string));
	}

	public static LocalDate getSimpleLocalDate() {
		DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyyMMdd");
		LocalDate dateTime = LocalDate.parse(format.format(LocalDate.now()), format);
		return dateTime;
	}

	public static LocalDate getMinusLocalDate(int days) {
		LocalDate now = LocalDate.now();
		LocalDate value = now.minus(Period.ofDays(days));
		return value;
	}

	public static LocalDate getPlusLocalDate(int days) {
		LocalDate now = LocalDate.now();
		LocalDate value = now.plusDays(days);
		return value;
	}

	public static LocalDateTime getPlusDate(LocalDateTime date, int days) {
		return getPlusDate(date, 0, days, 0, 0);
	}

	public static LocalDateTime getPlusDate(LocalDateTime date, int months, int days, int minutes, int seconds) {
		LocalDateTime returnvalue = date.plusMonths(months).plusDays(days).plusMinutes(minutes).plusSeconds(seconds);
		return returnvalue;
	}

	public static long getLDTInterval(LocalDateTime from, LocalDateTime to) {
		return ChronoUnit.DAYS.between(from, to);
	}

	public static LocalDateTime addAlternateMonths(Date date, int months) {
		GregorianCalendar calendar = new GregorianCalendar();

		GregorianCalendar calFebruary = (GregorianCalendar) GregorianCalendar.getInstance();

		calFebruary.set(Calendar.MONTH, Calendar.FEBRUARY);

		// if first day of month
		if (calendar.get(Calendar.DAY_OF_MONTH) == 1) {
			calendar.add(Calendar.MONTH, months + 1);
			calendar.set(Calendar.DATE, calendar.getActualMinimum(Calendar.DAY_OF_MONTH));
			java.util.Date nextMonthFirstDay = calendar.getTime();

			// if lastday of month
		} else if ((calendar.getActualMaximum(Calendar.DAY_OF_MONTH) == calendar.get(Calendar.DAY_OF_MONTH))) {

			calendar.add(Calendar.MONTH, months + 1);
			calendar.set(Calendar.DATE, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
			java.util.Date nextMonthLastDay = calendar.getTime();

			// control of february
		} else if (calendar.get(Calendar.MONTH) == Calendar.JANUARY
				&& calendar.get(Calendar.DAY_OF_MONTH) > calFebruary.getActualMaximum(Calendar.DAY_OF_MONTH)) {
			calendar.add(Calendar.MONTH, months + 1);
			calendar.set(Calendar.DATE, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
			java.util.Date nextMonthLastDay = calendar.getTime();

			// any day
		} else {
			calendar.add(Calendar.DATE, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
			java.util.Date theNextDate = calendar.getTime();

		}
		return (calendar).toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
	}

	public static LocalDateTime addDay(Date date, int weekdays) {
		GregorianCalendar cal = new GregorianCalendar();
		cal.setTime(date);
		cal.add(Calendar.DATE, weekdays);

		return (cal).toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();

	}

	public static LocalDateTime addOneMonth(Date date) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		cal.add(Calendar.MONTH, 1);
		return (cal).toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
	}

	public static LocalDateTime addMonths(Date date, int months) {
		GregorianCalendar calendar = new GregorianCalendar();

		GregorianCalendar calFebruary = (GregorianCalendar) GregorianCalendar.getInstance();

		calFebruary.set(Calendar.MONTH, Calendar.FEBRUARY);

		if (calendar.get(Calendar.DAY_OF_MONTH) == 1) {// if first day of month
			calendar.add(Calendar.MONTH, months);
			calendar.set(Calendar.DATE, calendar.getActualMinimum(Calendar.DAY_OF_MONTH));
			java.util.Date nextMonthFirstDay = calendar.getTime();

		} else if ((calendar.getActualMaximum(Calendar.DAY_OF_MONTH) == calendar.get(Calendar.DAY_OF_MONTH))) {
			calendar.add(Calendar.MONTH, months);
			calendar.set(Calendar.DATE, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
			java.util.Date nextMonthLastDay = calendar.getTime();

		} else if (calendar.get(Calendar.MONTH) == Calendar.JANUARY
				&& calendar.get(Calendar.DAY_OF_MONTH) > calFebruary.getActualMaximum(Calendar.DAY_OF_MONTH)) {
			calendar.add(Calendar.MONTH, months);
			calendar.set(Calendar.DATE, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
			java.util.Date nextMonthLastDay = calendar.getTime();

		} else {
			calendar.add(Calendar.DATE, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
			java.util.Date theNextDate = calendar.getTime();
			return (calendar).toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();

		}

		return (calendar).toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
	}

	public static LocalDateTime addAnnual(Date date, int years) {
		GregorianCalendar calendar = new GregorianCalendar();

		GregorianCalendar calFebruary = (GregorianCalendar) GregorianCalendar.getInstance();

		calFebruary.set(Calendar.MONTH, Calendar.FEBRUARY);

		// if first day of month
		if (calendar.get(Calendar.DAY_OF_MONTH) == 1) {
			calendar.add(Calendar.YEAR, years);
			calendar.set(Calendar.DATE, calendar.getActualMinimum(Calendar.DAY_OF_MONTH));

			// if lastday of month
		} else if ((calendar.getActualMaximum(Calendar.DAY_OF_MONTH) == calendar.get(Calendar.DAY_OF_MONTH))) {
			calendar.add(Calendar.YEAR, years);
			calendar.set(Calendar.DATE, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
			java.util.Date nextMonthLastDay = calendar.getTime();

			// control of february
		} else if (calendar.get(Calendar.MONTH) == Calendar.JANUARY
				&& calendar.get(Calendar.DAY_OF_MONTH) > calFebruary.getActualMaximum(Calendar.DAY_OF_MONTH)) {

			calendar.add(Calendar.YEAR, years);
			calendar.set(Calendar.DATE, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
			java.util.Date nextMonthLastDay = calendar.getTime();

			// any day
		} else {
			calendar.add(Calendar.DATE, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
			java.util.Date theNextDate = calendar.getTime();

		}
		return (calendar).toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
	}

	public static LocalDateTime addQuarterlyMonths(Date date, int months) {
		GregorianCalendar calendar = new GregorianCalendar();

		GregorianCalendar calFebruary = (GregorianCalendar) GregorianCalendar.getInstance();

		calFebruary.set(Calendar.MONTH, Calendar.FEBRUARY);

		if (calendar.get(Calendar.DAY_OF_MONTH) == 1) {// if first day of month
			calendar.add(Calendar.MONTH, months + 3);
			calendar.set(Calendar.DATE, calendar.getActualMinimum(Calendar.DAY_OF_MONTH));
			java.util.Date nextMonthFirstDay = calendar.getTime();

			System.out.println(nextMonthFirstDay);
		} else if ((calendar.getActualMaximum(Calendar.DAY_OF_MONTH) == calendar.get(Calendar.DAY_OF_MONTH))) {

			calendar.add(Calendar.MONTH, months + 3);
			calendar.set(Calendar.DATE, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
			java.util.Date nextMonthLastDay = calendar.getTime();

			System.out.println(nextMonthLastDay);
		} else if (calendar.get(Calendar.MONTH) == Calendar.JANUARY
				&& calendar.get(Calendar.DAY_OF_MONTH) > calFebruary.getActualMaximum(Calendar.DAY_OF_MONTH)) {
			calendar.add(Calendar.MONTH, months + 3);
			calendar.set(Calendar.DATE, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
			java.util.Date nextMonthLastDay = calendar.getTime();

			System.out.println(nextMonthLastDay);

		} else {
			calendar.add(Calendar.DATE, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
			java.util.Date theNextDate = calendar.getTime();

			System.out.println(theNextDate);
		}

		return (calendar).toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
	}

	public static LocalDateTime addHalfYearly(Date date, int months) {
		GregorianCalendar calendar = new GregorianCalendar();

		GregorianCalendar calFebruary = (GregorianCalendar) GregorianCalendar.getInstance();

		calFebruary.set(Calendar.MONTH, Calendar.FEBRUARY);

		if (calendar.get(Calendar.DAY_OF_MONTH) == 1) {// if first day of month
			calendar.add(Calendar.MONTH, months + 5);
			calendar.set(Calendar.DATE, calendar.getActualMinimum(Calendar.DAY_OF_MONTH));
			java.util.Date nextMonthFirstDay = calendar.getTime();

			System.out.println(nextMonthFirstDay);
		} else if ((calendar.getActualMaximum(Calendar.DAY_OF_MONTH) == calendar.get(Calendar.DAY_OF_MONTH))) {

			calendar.add(Calendar.MONTH, months + 5);
			calendar.set(Calendar.DATE, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
			java.util.Date nextMonthLastDay = calendar.getTime();

			System.out.println(nextMonthLastDay);
		} else if (calendar.get(Calendar.MONTH) == Calendar.JANUARY
				&& calendar.get(Calendar.DAY_OF_MONTH) > calFebruary.getActualMaximum(Calendar.DAY_OF_MONTH)) {
			calendar.add(Calendar.MONTH, months + 5);
			calendar.set(Calendar.DATE, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
			java.util.Date nextMonthLastDay = calendar.getTime();

			System.out.println(nextMonthLastDay);

		} else {
			calendar.add(Calendar.DATE, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
			java.util.Date theNextDate = calendar.getTime();

			System.out.println(theNextDate);
		}

		return (calendar).toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
	}

	public static String getDateForFileName() throws ParseException {
		SimpleDateFormat ft = new SimpleDateFormat("yyyyMMddhhmmssS");
		return ft.format(new Date());
	}

	public static LocalDate getSimpledate() {
		DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyyMMdd");
		LocalDate dateTime = LocalDate.parse(format.format(LocalDate.now()), format);
		return dateTime;
	}

	public static LocalDateTime getPlusLocalDateTime(int days) {
		LocalDateTime now = LocalDateTime.now();
		LocalDateTime value = now.plusDays(days);
		return value;
	}

	public static String getStringDateAndFormat(LocalDateTime localDateTime, String format) {
		Date date = DateUtils.convertLocalDateTimeToDate(localDateTime);

		return DateUtils.getStringDateAndFormat(date, format);

	}

	public static String getStringDateAndFormat(Date date, String format) {
		return new SimpleDateFormat(format).format(date);
	}

	public static String getYYMMDDHHMMSSFormat(LocalDateTime date) {
		// SimpleDateFormat ft = new SimpleDateFormat("yy-MM-dd-HH-mm-ss");
		DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd-HH-mm-ss");
		String dateFormat = format.format(date);
		return dateFormat;
	}

	public static String getyyyyMMddHHmmssSSS(LocalDateTime date) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");
		String dateTime = formatter.format(date);
		return dateTime;
	}

	public static String getddMMyyy(LocalDateTime date) {

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyy");
		String dateTime = formatter.format(date);
		return dateTime;
	}

	public static List<String> weekStartAndEndDate() {

		List<String> listdate = new ArrayList<>();

		Calendar c = GregorianCalendar.getInstance();
		c.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
		DateFormat df = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
		String startDate = "", endDate = "";
		startDate = df.format(c.getTime());
		c.add(Calendar.DATE, 6);
		endDate = df.format(c.getTime());

		System.out.println("Start Date = " + startDate);
		System.out.println("End Date = " + endDate);

		listdate.add(startDate);
		listdate.add(endDate);

		return listdate;
	}

	public static String getSimpleSWD(LocalDateTime date) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ddMMyy");
		String dateTime = formatter.format(date);
		return dateTime;
	}

	public static String getYYMMDDFormat(Date dNow) {
		SimpleDateFormat ft = new SimpleDateFormat("yyMMdd");
		String dateFormat = ft.format(dNow);
		return dateFormat;
	}

	public static String getYYMMDDFormat(LocalDateTime date) {

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyMMdd");
		String dateTime = formatter.format(date);
		return dateTime;
	}

	public static Date setTime(final Date date, final int hourOfDay, final int minute, final int second, final int ms) {
		final GregorianCalendar gc = new GregorianCalendar();
		gc.setTime(date);
		gc.set(Calendar.HOUR_OF_DAY, hourOfDay);
		gc.set(Calendar.MINUTE, minute);
		gc.set(Calendar.SECOND, second);
		gc.set(Calendar.MILLISECOND, ms);
		return gc.getTime();
	}

	public static Date subtractDay(Date date) {

		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		cal.add(Calendar.DAY_OF_MONTH, -1);
		return cal.getTime();
	}

	public static LocalDateTime convertToLocalDateTimeFromDate(Date dateToConvert) {
		return dateToConvert.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
	}

	public static String getSimpledate(LocalDateTime date) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ddMMyy");
		String dateTime = formatter.format(date);
		return dateTime;
	}

	public static String getyyyyMMdd(LocalDateTime date) {

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
		String dateTime = formatter.format(date);
		return dateTime;
	}

	public static String getyyyyMMddDateFormat(String date) {

		SimpleDateFormat ft = new SimpleDateFormat("yyyyMMdd");
		String dateFormat = "";
		try {
			Date date1 = new SimpleDateFormat("yyyy-MM-dd").parse(date);
			dateFormat = ft.format(date1);
			// dateFormat = fixedLengthStringWithoutJustified(dateFormat, 8);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			log.info(e.getMessage());
		}
		return dateFormat;
	}

	public static String getyyyyMMDDFormat(String date) {

		SimpleDateFormat ft = new SimpleDateFormat("yyyy/MM/dd");
		String dateFormat = "";
		try {
			Date date1 = new SimpleDateFormat("yyyy-MM-dd").parse(date);
			dateFormat = ft.format(date1);
			// dateFormat = fixedLengthStringWithoutJustified(dateFormat, 8);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			log.info(e.getMessage());
		}
		return dateFormat;
	}

	public static String getyyyyMMDDDate(LocalDateTime date) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		String dateFormat = formatter.format(date);
		return dateFormat;

	}

	public static Date getEndOfDay(LocalDateTime date) {

		ZoneId zoneId = ZoneId.systemDefault();
		GregorianCalendar gregorianCalendar = GregorianCalendar.from(date.atZone(zoneId));
		return gregorianCalendar.getTime();
	}

	public static LocalDateTime getyyyyMMDDConvert(String date) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		LocalDateTime localDateTime = LocalDateTime.parse(date, formatter);
		return localDateTime;
	}

	public static String getddmmyyyyConvert(LocalDateTime dateTime) {

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String localDateTime = dateTime.format(formatter);

		return localDateTime;
	}

	public static String getddmmyyyy(String date) {

		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		// Parse and format the date
		LocalDate datestr = LocalDate.parse(date, inputFormatter);
		String formattedDate = datestr.format(outputFormatter);

		return formattedDate;
	}

}
