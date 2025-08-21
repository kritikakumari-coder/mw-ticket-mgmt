package com.finnomo.mw.utility;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;

import org.apache.commons.lang3.exception.ExceptionUtils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * @author sagar.kalra
 */

@NoArgsConstructor(access = AccessLevel.PRIVATE)
@Slf4j
public class DateUtility {

	public static final String DD_MM_YYYY = "dd-MM-yyyy";
	public static final String YYYY_MM_DD = "yyyy-MM-dd";
	public static final String DD_MM_YYYY_HH_MM_SS_AA = "dd-MM-yyyy hh:mm:ss aa";

	public static String getDateFromLong(Long longDate, String pattern) {
		String dateString = null;
		try {
			Date d = new Date(longDate);
			SimpleDateFormat format = new SimpleDateFormat(pattern);
			dateString = format.format(d);
		} catch (Exception ex) {
			log.info("Unable to Parse getDateFromLong :{}", longDate);
		}
		return dateString;
	}

	public static Timestamp getTimestampFromLong(Long date) {
		try {
			Date d = new Date(date);
			return new Timestamp(d.getTime());
		} catch (Exception e) {
			log.info("Unable to Parse getTimestampFromLong :{}", date);
		}
		return null;
	}

	public static boolean isLongDateValid(Long date) {
		return date != null && !Long.valueOf(0).equals(date);
	}

	public static String notificationDateTime() {
		Date todayDate = new Date();
		return DateUtility.getDateTimeFromPattern(todayDate, DD_MM_YYYY_HH_MM_SS_AA);
	}

	public static String getDateTimeFromPattern(Date date, String pattern) {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
		return simpleDateFormat.format(date);
	}

	public static Date getDateFromLong(Long date) {
		if (date != null && date != 0L)
			return new Date(date);
		return null;
	}
	public static Timestamp getCurrentTimeStamp() {
		java.sql.Date currentDate = new java.sql.Date(System.currentTimeMillis());
		return new Timestamp(currentDate.getTime());
	}
	
	public static Date getDateFromString(String dateString) {
		try {
			return new SimpleDateFormat(DD_MM_YYYY).parse(dateString);
		} catch (Exception e) {
			log.info("Unable to Parse getDateFromString :{}", dateString);
		}
		return null;
	}
	
	public static Date getDateFromString(String dateString, String pattern) {
		try {
			return new SimpleDateFormat(pattern).parse(dateString);
		} catch (Exception e) {
			log.info("Unable to Parse getDateFromString :{}", dateString);
		}
		return null;
	}
	
	public static java.sql.Date getSqlDateFromUtilDate(Date date) {
		return new java.sql.Date(date.getTime());
	}
	
	public static boolean txnTimeValid(Timestamp transactionDateTime, long thresholdTimeValue) {

		if (transactionDateTime == null)
			return false;

		Long hourDiff = DateUtility.getHourDifference(transactionDateTime.getTime(), System.currentTimeMillis());
		log.info("hour difference is : {}", hourDiff);
		return hourDiff <= thresholdTimeValue;
	}
	
	public static long getHourDifference(Long oldDateStamp, Long newDateStamp) {
		try {
			long timeDiff = newDateStamp - oldDateStamp;
			long hourDiff = (timeDiff / (1000 * 60 * 60));
			log.info("HOUR difference between olddate :{} and new date :{} is --> :{}", oldDateStamp, newDateStamp,
					hourDiff);
			return hourDiff;
		} catch (Exception e) {

			log.error("Error in getHourDifference :{}",e.getMessage());
			log.debug("Error in getHourDifference :{}",ExceptionUtils.getStackTrace(e));
			return 0L;
		}

	}
	

	public static Boolean getDaysDifference(Timestamp transactionDateTime, Integer configuredDaysForVendor) {
		try {
			log.info("getDaysDifference for transactionDateTime:{}, configuredDaysForVendor:{}", transactionDateTime,
					configuredDaysForVendor);
			Timestamp currentTimestamp = new Timestamp(System.currentTimeMillis());
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(currentTimestamp);
			calendar.add(Calendar.DAY_OF_MONTH, -configuredDaysForVendor);
			Timestamp thresholdTimestamp = new Timestamp(calendar.getTimeInMillis());
			return transactionDateTime.after(thresholdTimestamp);
		} catch (Exception e) {
			log.error("Exception while getting days difference : {}", ExceptionUtils.getStackTrace(e));
			return false;
		}
	}

}
