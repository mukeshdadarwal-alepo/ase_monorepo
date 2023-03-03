/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package com.alepo.se.crm.rc.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * This class is a wrapper for {@link AccountingLog}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AccountingLog
 * @generated
 */
public class AccountingLogWrapper
	extends BaseModelWrapper<AccountingLog>
	implements AccountingLog, ModelWrapper<AccountingLog> {

	public AccountingLogWrapper(AccountingLog accountingLog) {
		super(accountingLog);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("alepoEdrId", getAlepoEdrId());
		attributes.put("parentSessionId", getParentSessionId());
		attributes.put("nasIdentifier", getNasIdentifier());
		attributes.put("nasPort", getNasPort());
		attributes.put("acctSessionId", getAcctSessionId());
		attributes.put("acctStatusType", getAcctStatusType());
		attributes.put("acctTimeMark", getAcctTimeMark());
		attributes.put("acctDate", getAcctDate());
		attributes.put("userId", getUserId());
		attributes.put("acctAuthentic", getAcctAuthentic());
		attributes.put("ispService", getIspService());
		attributes.put("serviceType", getServiceType());
		attributes.put("framedProtocol", getFramedProtocol());
		attributes.put("framedCompression", getFramedCompression());
		attributes.put("framedAddress", getFramedAddress());
		attributes.put("loginService", getLoginService());
		attributes.put("loginHost", getLoginHost());
		attributes.put("acctDelayTime", getAcctDelayTime());
		attributes.put("acctSessionTime", getAcctSessionTime());
		attributes.put("acctInputOctets", getAcctInputOctets());
		attributes.put("acctOutputOctets", getAcctOutputOctets());
		attributes.put("nasPortType", getNasPortType());
		attributes.put("acctTerminateCause", getAcctTerminateCause());
		attributes.put("callerId", getCallerId());
		attributes.put("callLeg", getCallLeg());
		attributes.put("calledStationId", getCalledStationId());
		attributes.put("originalUserId", getOriginalUserId());
		attributes.put("acctCharge", getAcctCharge());
		attributes.put("timeCharged", getTimeCharged());
		attributes.put("bytesCharged", getBytesCharged());
		attributes.put("dollarBankDeducted", getDollarBankDeducted());
		attributes.put("timeBankDeducted", getTimeBankDeducted());
		attributes.put("kbBankDeducted", getKbBankDeducted());
		attributes.put("userName", getUserName());
		attributes.put("usageSectionCode", getUsageSectionCode());
		attributes.put("supplierId", getSupplierId());
		attributes.put("buyNumberPrefix", getBuyNumberPrefix());
		attributes.put("sellNumberPrefix", getSellNumberPrefix());
		attributes.put("callSuccess", isCallSuccess());
		attributes.put("buyCharge", getBuyCharge());
		attributes.put("eventTimestamp", getEventTimestamp());
		attributes.put("rated", getRated());
		attributes.put("tieredTariffName", getTieredTariffName());
		attributes.put("loggedByInterimPacket", getLoggedByInterimPacket());
		attributes.put("nasPortId", getNasPortId());
		attributes.put("authoritative", getAuthoritative());
		attributes.put("pdfId", getPdfId());
		attributes.put("sdfID", getSdfID());
		attributes.put("cugId", getCugId());
		attributes.put("volumeQuotaLog", getVolumeQuotaLog());
		attributes.put("nasLocation", getNasLocation());
		attributes.put("acctPacketsIn", getAcctPacketsIn());
		attributes.put("acctPacketsOut", getAcctPacketsOut());
		attributes.put("acctMultiSessionId", getAcctMultiSessionId());
		attributes.put("customField1", getCustomField1());
		attributes.put("customField2", getCustomField2());
		attributes.put("customField3", getCustomField3());
		attributes.put("customField4", getCustomField4());
		attributes.put("customField5", getCustomField5());
		attributes.put("customField6", getCustomField6());
		attributes.put("customField7", getCustomField7());
		attributes.put("customField8", getCustomField8());
		attributes.put("customField9", getCustomField9());
		attributes.put("customField10", getCustomField10());
		attributes.put("framedInterfaceId", getFramedInterfaceId());
		attributes.put("framedIPv6Prefix", getFramedIPv6Prefix());
		attributes.put("bankDeducted", getBankDeducted());
		attributes.put("sharedBankDeducted", getSharedBankDeducted());
		attributes.put("serviceidentifier", getServiceidentifier());
		attributes.put("ratinggroupidentifier", getRatinggroupidentifier());
		attributes.put("rerated", getRerated());
		attributes.put("applicationId", getApplicationId());
		attributes.put("connectFee", getConnectFee());
		attributes.put("acctTotalOctets", getAcctTotalOctets());
		attributes.put("ECI", getECI());
		attributes.put("originatingPartyAddress", getOriginatingPartyAddress());
		attributes.put("destinationPartyAddress", getDestinationPartyAddress());
		attributes.put("numberPrefix", getNumberPrefix());
		attributes.put("chargelabel", getChargelabel());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		String alepoEdrId = (String)attributes.get("alepoEdrId");

		if (alepoEdrId != null) {
			setAlepoEdrId(alepoEdrId);
		}

		String parentSessionId = (String)attributes.get("parentSessionId");

		if (parentSessionId != null) {
			setParentSessionId(parentSessionId);
		}

		String nasIdentifier = (String)attributes.get("nasIdentifier");

		if (nasIdentifier != null) {
			setNasIdentifier(nasIdentifier);
		}

		Integer nasPort = (Integer)attributes.get("nasPort");

		if (nasPort != null) {
			setNasPort(nasPort);
		}

		String acctSessionId = (String)attributes.get("acctSessionId");

		if (acctSessionId != null) {
			setAcctSessionId(acctSessionId);
		}

		Integer acctStatusType = (Integer)attributes.get("acctStatusType");

		if (acctStatusType != null) {
			setAcctStatusType(acctStatusType);
		}

		Integer acctTimeMark = (Integer)attributes.get("acctTimeMark");

		if (acctTimeMark != null) {
			setAcctTimeMark(acctTimeMark);
		}

		Date acctDate = (Date)attributes.get("acctDate");

		if (acctDate != null) {
			setAcctDate(acctDate);
		}

		String userId = (String)attributes.get("userId");

		if (userId != null) {
			setUserId(userId);
		}

		Integer acctAuthentic = (Integer)attributes.get("acctAuthentic");

		if (acctAuthentic != null) {
			setAcctAuthentic(acctAuthentic);
		}

		Integer ispService = (Integer)attributes.get("ispService");

		if (ispService != null) {
			setIspService(ispService);
		}

		Integer serviceType = (Integer)attributes.get("serviceType");

		if (serviceType != null) {
			setServiceType(serviceType);
		}

		Integer framedProtocol = (Integer)attributes.get("framedProtocol");

		if (framedProtocol != null) {
			setFramedProtocol(framedProtocol);
		}

		Integer framedCompression = (Integer)attributes.get(
			"framedCompression");

		if (framedCompression != null) {
			setFramedCompression(framedCompression);
		}

		Long framedAddress = (Long)attributes.get("framedAddress");

		if (framedAddress != null) {
			setFramedAddress(framedAddress);
		}

		Integer loginService = (Integer)attributes.get("loginService");

		if (loginService != null) {
			setLoginService(loginService);
		}

		Integer loginHost = (Integer)attributes.get("loginHost");

		if (loginHost != null) {
			setLoginHost(loginHost);
		}

		Integer acctDelayTime = (Integer)attributes.get("acctDelayTime");

		if (acctDelayTime != null) {
			setAcctDelayTime(acctDelayTime);
		}

		Integer acctSessionTime = (Integer)attributes.get("acctSessionTime");

		if (acctSessionTime != null) {
			setAcctSessionTime(acctSessionTime);
		}

		Double acctInputOctets = (Double)attributes.get("acctInputOctets");

		if (acctInputOctets != null) {
			setAcctInputOctets(acctInputOctets);
		}

		Double acctOutputOctets = (Double)attributes.get("acctOutputOctets");

		if (acctOutputOctets != null) {
			setAcctOutputOctets(acctOutputOctets);
		}

		Integer nasPortType = (Integer)attributes.get("nasPortType");

		if (nasPortType != null) {
			setNasPortType(nasPortType);
		}

		Integer acctTerminateCause = (Integer)attributes.get(
			"acctTerminateCause");

		if (acctTerminateCause != null) {
			setAcctTerminateCause(acctTerminateCause);
		}

		String callerId = (String)attributes.get("callerId");

		if (callerId != null) {
			setCallerId(callerId);
		}

		Integer callLeg = (Integer)attributes.get("callLeg");

		if (callLeg != null) {
			setCallLeg(callLeg);
		}

		String calledStationId = (String)attributes.get("calledStationId");

		if (calledStationId != null) {
			setCalledStationId(calledStationId);
		}

		String originalUserId = (String)attributes.get("originalUserId");

		if (originalUserId != null) {
			setOriginalUserId(originalUserId);
		}

		Float acctCharge = (Float)attributes.get("acctCharge");

		if (acctCharge != null) {
			setAcctCharge(acctCharge);
		}

		Integer timeCharged = (Integer)attributes.get("timeCharged");

		if (timeCharged != null) {
			setTimeCharged(timeCharged);
		}

		Long bytesCharged = (Long)attributes.get("bytesCharged");

		if (bytesCharged != null) {
			setBytesCharged(bytesCharged);
		}

		Float dollarBankDeducted = (Float)attributes.get("dollarBankDeducted");

		if (dollarBankDeducted != null) {
			setDollarBankDeducted(dollarBankDeducted);
		}

		Integer timeBankDeducted = (Integer)attributes.get("timeBankDeducted");

		if (timeBankDeducted != null) {
			setTimeBankDeducted(timeBankDeducted);
		}

		Integer kbBankDeducted = (Integer)attributes.get("kbBankDeducted");

		if (kbBankDeducted != null) {
			setKbBankDeducted(kbBankDeducted);
		}

		String userName = (String)attributes.get("userName");

		if (userName != null) {
			setUserName(userName);
		}

		Integer usageSectionCode = (Integer)attributes.get("usageSectionCode");

		if (usageSectionCode != null) {
			setUsageSectionCode(usageSectionCode);
		}

		String supplierId = (String)attributes.get("supplierId");

		if (supplierId != null) {
			setSupplierId(supplierId);
		}

		String buyNumberPrefix = (String)attributes.get("buyNumberPrefix");

		if (buyNumberPrefix != null) {
			setBuyNumberPrefix(buyNumberPrefix);
		}

		String sellNumberPrefix = (String)attributes.get("sellNumberPrefix");

		if (sellNumberPrefix != null) {
			setSellNumberPrefix(sellNumberPrefix);
		}

		Boolean callSuccess = (Boolean)attributes.get("callSuccess");

		if (callSuccess != null) {
			setCallSuccess(callSuccess);
		}

		Float buyCharge = (Float)attributes.get("buyCharge");

		if (buyCharge != null) {
			setBuyCharge(buyCharge);
		}

		Integer eventTimestamp = (Integer)attributes.get("eventTimestamp");

		if (eventTimestamp != null) {
			setEventTimestamp(eventTimestamp);
		}

		Integer rated = (Integer)attributes.get("rated");

		if (rated != null) {
			setRated(rated);
		}

		String tieredTariffName = (String)attributes.get("tieredTariffName");

		if (tieredTariffName != null) {
			setTieredTariffName(tieredTariffName);
		}

		Integer loggedByInterimPacket = (Integer)attributes.get(
			"loggedByInterimPacket");

		if (loggedByInterimPacket != null) {
			setLoggedByInterimPacket(loggedByInterimPacket);
		}

		String nasPortId = (String)attributes.get("nasPortId");

		if (nasPortId != null) {
			setNasPortId(nasPortId);
		}

		Integer authoritative = (Integer)attributes.get("authoritative");

		if (authoritative != null) {
			setAuthoritative(authoritative);
		}

		String pdfId = (String)attributes.get("pdfId");

		if (pdfId != null) {
			setPdfId(pdfId);
		}

		String sdfID = (String)attributes.get("sdfID");

		if (sdfID != null) {
			setSdfID(sdfID);
		}

		String cugId = (String)attributes.get("cugId");

		if (cugId != null) {
			setCugId(cugId);
		}

		Integer volumeQuotaLog = (Integer)attributes.get("volumeQuotaLog");

		if (volumeQuotaLog != null) {
			setVolumeQuotaLog(volumeQuotaLog);
		}

		String nasLocation = (String)attributes.get("nasLocation");

		if (nasLocation != null) {
			setNasLocation(nasLocation);
		}

		Float acctPacketsIn = (Float)attributes.get("acctPacketsIn");

		if (acctPacketsIn != null) {
			setAcctPacketsIn(acctPacketsIn);
		}

		Float acctPacketsOut = (Float)attributes.get("acctPacketsOut");

		if (acctPacketsOut != null) {
			setAcctPacketsOut(acctPacketsOut);
		}

		String acctMultiSessionId = (String)attributes.get(
			"acctMultiSessionId");

		if (acctMultiSessionId != null) {
			setAcctMultiSessionId(acctMultiSessionId);
		}

		String customField1 = (String)attributes.get("customField1");

		if (customField1 != null) {
			setCustomField1(customField1);
		}

		String customField2 = (String)attributes.get("customField2");

		if (customField2 != null) {
			setCustomField2(customField2);
		}

		String customField3 = (String)attributes.get("customField3");

		if (customField3 != null) {
			setCustomField3(customField3);
		}

		String customField4 = (String)attributes.get("customField4");

		if (customField4 != null) {
			setCustomField4(customField4);
		}

		String customField5 = (String)attributes.get("customField5");

		if (customField5 != null) {
			setCustomField5(customField5);
		}

		String customField6 = (String)attributes.get("customField6");

		if (customField6 != null) {
			setCustomField6(customField6);
		}

		String customField7 = (String)attributes.get("customField7");

		if (customField7 != null) {
			setCustomField7(customField7);
		}

		String customField8 = (String)attributes.get("customField8");

		if (customField8 != null) {
			setCustomField8(customField8);
		}

		String customField9 = (String)attributes.get("customField9");

		if (customField9 != null) {
			setCustomField9(customField9);
		}

		String customField10 = (String)attributes.get("customField10");

		if (customField10 != null) {
			setCustomField10(customField10);
		}

		String framedInterfaceId = (String)attributes.get("framedInterfaceId");

		if (framedInterfaceId != null) {
			setFramedInterfaceId(framedInterfaceId);
		}

		String framedIPv6Prefix = (String)attributes.get("framedIPv6Prefix");

		if (framedIPv6Prefix != null) {
			setFramedIPv6Prefix(framedIPv6Prefix);
		}

		String bankDeducted = (String)attributes.get("bankDeducted");

		if (bankDeducted != null) {
			setBankDeducted(bankDeducted);
		}

		String sharedBankDeducted = (String)attributes.get(
			"sharedBankDeducted");

		if (sharedBankDeducted != null) {
			setSharedBankDeducted(sharedBankDeducted);
		}

		Integer serviceidentifier = (Integer)attributes.get(
			"serviceidentifier");

		if (serviceidentifier != null) {
			setServiceidentifier(serviceidentifier);
		}

		Integer ratinggroupidentifier = (Integer)attributes.get(
			"ratinggroupidentifier");

		if (ratinggroupidentifier != null) {
			setRatinggroupidentifier(ratinggroupidentifier);
		}

		Integer rerated = (Integer)attributes.get("rerated");

		if (rerated != null) {
			setRerated(rerated);
		}

		Integer applicationId = (Integer)attributes.get("applicationId");

		if (applicationId != null) {
			setApplicationId(applicationId);
		}

		Integer connectFee = (Integer)attributes.get("connectFee");

		if (connectFee != null) {
			setConnectFee(connectFee);
		}

		Long acctTotalOctets = (Long)attributes.get("acctTotalOctets");

		if (acctTotalOctets != null) {
			setAcctTotalOctets(acctTotalOctets);
		}

		String ECI = (String)attributes.get("ECI");

		if (ECI != null) {
			setECI(ECI);
		}

		String originatingPartyAddress = (String)attributes.get(
			"originatingPartyAddress");

		if (originatingPartyAddress != null) {
			setOriginatingPartyAddress(originatingPartyAddress);
		}

		String destinationPartyAddress = (String)attributes.get(
			"destinationPartyAddress");

		if (destinationPartyAddress != null) {
			setDestinationPartyAddress(destinationPartyAddress);
		}

		String numberPrefix = (String)attributes.get("numberPrefix");

		if (numberPrefix != null) {
			setNumberPrefix(numberPrefix);
		}

		String chargelabel = (String)attributes.get("chargelabel");

		if (chargelabel != null) {
			setChargelabel(chargelabel);
		}
	}

	/**
	 * Returns the acct authentic of this accounting log.
	 *
	 * @return the acct authentic of this accounting log
	 */
	@Override
	public int getAcctAuthentic() {
		return model.getAcctAuthentic();
	}

	/**
	 * Returns the acct charge of this accounting log.
	 *
	 * @return the acct charge of this accounting log
	 */
	@Override
	public float getAcctCharge() {
		return model.getAcctCharge();
	}

	/**
	 * Returns the acct date of this accounting log.
	 *
	 * @return the acct date of this accounting log
	 */
	@Override
	public Date getAcctDate() {
		return model.getAcctDate();
	}

	/**
	 * Returns the acct delay time of this accounting log.
	 *
	 * @return the acct delay time of this accounting log
	 */
	@Override
	public int getAcctDelayTime() {
		return model.getAcctDelayTime();
	}

	/**
	 * Returns the acct input octets of this accounting log.
	 *
	 * @return the acct input octets of this accounting log
	 */
	@Override
	public double getAcctInputOctets() {
		return model.getAcctInputOctets();
	}

	/**
	 * Returns the acct multi session ID of this accounting log.
	 *
	 * @return the acct multi session ID of this accounting log
	 */
	@Override
	public String getAcctMultiSessionId() {
		return model.getAcctMultiSessionId();
	}

	/**
	 * Returns the acct output octets of this accounting log.
	 *
	 * @return the acct output octets of this accounting log
	 */
	@Override
	public double getAcctOutputOctets() {
		return model.getAcctOutputOctets();
	}

	/**
	 * Returns the acct packets in of this accounting log.
	 *
	 * @return the acct packets in of this accounting log
	 */
	@Override
	public float getAcctPacketsIn() {
		return model.getAcctPacketsIn();
	}

	/**
	 * Returns the acct packets out of this accounting log.
	 *
	 * @return the acct packets out of this accounting log
	 */
	@Override
	public float getAcctPacketsOut() {
		return model.getAcctPacketsOut();
	}

	/**
	 * Returns the acct session ID of this accounting log.
	 *
	 * @return the acct session ID of this accounting log
	 */
	@Override
	public String getAcctSessionId() {
		return model.getAcctSessionId();
	}

	/**
	 * Returns the acct session time of this accounting log.
	 *
	 * @return the acct session time of this accounting log
	 */
	@Override
	public int getAcctSessionTime() {
		return model.getAcctSessionTime();
	}

	/**
	 * Returns the acct status type of this accounting log.
	 *
	 * @return the acct status type of this accounting log
	 */
	@Override
	public int getAcctStatusType() {
		return model.getAcctStatusType();
	}

	/**
	 * Returns the acct terminate cause of this accounting log.
	 *
	 * @return the acct terminate cause of this accounting log
	 */
	@Override
	public int getAcctTerminateCause() {
		return model.getAcctTerminateCause();
	}

	/**
	 * Returns the acct time mark of this accounting log.
	 *
	 * @return the acct time mark of this accounting log
	 */
	@Override
	public int getAcctTimeMark() {
		return model.getAcctTimeMark();
	}

	/**
	 * Returns the acct total octets of this accounting log.
	 *
	 * @return the acct total octets of this accounting log
	 */
	@Override
	public long getAcctTotalOctets() {
		return model.getAcctTotalOctets();
	}

	/**
	 * Returns the alepo edr ID of this accounting log.
	 *
	 * @return the alepo edr ID of this accounting log
	 */
	@Override
	public String getAlepoEdrId() {
		return model.getAlepoEdrId();
	}

	/**
	 * Returns the application ID of this accounting log.
	 *
	 * @return the application ID of this accounting log
	 */
	@Override
	public int getApplicationId() {
		return model.getApplicationId();
	}

	/**
	 * Returns the authoritative of this accounting log.
	 *
	 * @return the authoritative of this accounting log
	 */
	@Override
	public int getAuthoritative() {
		return model.getAuthoritative();
	}

	/**
	 * Returns the bank deducted of this accounting log.
	 *
	 * @return the bank deducted of this accounting log
	 */
	@Override
	public String getBankDeducted() {
		return model.getBankDeducted();
	}

	/**
	 * Returns the buy charge of this accounting log.
	 *
	 * @return the buy charge of this accounting log
	 */
	@Override
	public float getBuyCharge() {
		return model.getBuyCharge();
	}

	/**
	 * Returns the buy number prefix of this accounting log.
	 *
	 * @return the buy number prefix of this accounting log
	 */
	@Override
	public String getBuyNumberPrefix() {
		return model.getBuyNumberPrefix();
	}

	/**
	 * Returns the bytes charged of this accounting log.
	 *
	 * @return the bytes charged of this accounting log
	 */
	@Override
	public long getBytesCharged() {
		return model.getBytesCharged();
	}

	/**
	 * Returns the called station ID of this accounting log.
	 *
	 * @return the called station ID of this accounting log
	 */
	@Override
	public String getCalledStationId() {
		return model.getCalledStationId();
	}

	/**
	 * Returns the caller ID of this accounting log.
	 *
	 * @return the caller ID of this accounting log
	 */
	@Override
	public String getCallerId() {
		return model.getCallerId();
	}

	/**
	 * Returns the call leg of this accounting log.
	 *
	 * @return the call leg of this accounting log
	 */
	@Override
	public int getCallLeg() {
		return model.getCallLeg();
	}

	/**
	 * Returns the call success of this accounting log.
	 *
	 * @return the call success of this accounting log
	 */
	@Override
	public boolean getCallSuccess() {
		return model.getCallSuccess();
	}

	/**
	 * Returns the chargelabel of this accounting log.
	 *
	 * @return the chargelabel of this accounting log
	 */
	@Override
	public String getChargelabel() {
		return model.getChargelabel();
	}

	/**
	 * Returns the connect fee of this accounting log.
	 *
	 * @return the connect fee of this accounting log
	 */
	@Override
	public int getConnectFee() {
		return model.getConnectFee();
	}

	/**
	 * Returns the cug ID of this accounting log.
	 *
	 * @return the cug ID of this accounting log
	 */
	@Override
	public String getCugId() {
		return model.getCugId();
	}

	/**
	 * Returns the custom field1 of this accounting log.
	 *
	 * @return the custom field1 of this accounting log
	 */
	@Override
	public String getCustomField1() {
		return model.getCustomField1();
	}

	/**
	 * Returns the custom field10 of this accounting log.
	 *
	 * @return the custom field10 of this accounting log
	 */
	@Override
	public String getCustomField10() {
		return model.getCustomField10();
	}

	/**
	 * Returns the custom field2 of this accounting log.
	 *
	 * @return the custom field2 of this accounting log
	 */
	@Override
	public String getCustomField2() {
		return model.getCustomField2();
	}

	/**
	 * Returns the custom field3 of this accounting log.
	 *
	 * @return the custom field3 of this accounting log
	 */
	@Override
	public String getCustomField3() {
		return model.getCustomField3();
	}

	/**
	 * Returns the custom field4 of this accounting log.
	 *
	 * @return the custom field4 of this accounting log
	 */
	@Override
	public String getCustomField4() {
		return model.getCustomField4();
	}

	/**
	 * Returns the custom field5 of this accounting log.
	 *
	 * @return the custom field5 of this accounting log
	 */
	@Override
	public String getCustomField5() {
		return model.getCustomField5();
	}

	/**
	 * Returns the custom field6 of this accounting log.
	 *
	 * @return the custom field6 of this accounting log
	 */
	@Override
	public String getCustomField6() {
		return model.getCustomField6();
	}

	/**
	 * Returns the custom field7 of this accounting log.
	 *
	 * @return the custom field7 of this accounting log
	 */
	@Override
	public String getCustomField7() {
		return model.getCustomField7();
	}

	/**
	 * Returns the custom field8 of this accounting log.
	 *
	 * @return the custom field8 of this accounting log
	 */
	@Override
	public String getCustomField8() {
		return model.getCustomField8();
	}

	/**
	 * Returns the custom field9 of this accounting log.
	 *
	 * @return the custom field9 of this accounting log
	 */
	@Override
	public String getCustomField9() {
		return model.getCustomField9();
	}

	/**
	 * Returns the destination party address of this accounting log.
	 *
	 * @return the destination party address of this accounting log
	 */
	@Override
	public String getDestinationPartyAddress() {
		return model.getDestinationPartyAddress();
	}

	/**
	 * Returns the dollar bank deducted of this accounting log.
	 *
	 * @return the dollar bank deducted of this accounting log
	 */
	@Override
	public float getDollarBankDeducted() {
		return model.getDollarBankDeducted();
	}

	/**
	 * Returns the eci of this accounting log.
	 *
	 * @return the eci of this accounting log
	 */
	@Override
	public String getECI() {
		return model.getECI();
	}

	/**
	 * Returns the event timestamp of this accounting log.
	 *
	 * @return the event timestamp of this accounting log
	 */
	@Override
	public int getEventTimestamp() {
		return model.getEventTimestamp();
	}

	/**
	 * Returns the framed address of this accounting log.
	 *
	 * @return the framed address of this accounting log
	 */
	@Override
	public long getFramedAddress() {
		return model.getFramedAddress();
	}

	/**
	 * Returns the framed compression of this accounting log.
	 *
	 * @return the framed compression of this accounting log
	 */
	@Override
	public int getFramedCompression() {
		return model.getFramedCompression();
	}

	/**
	 * Returns the framed interface ID of this accounting log.
	 *
	 * @return the framed interface ID of this accounting log
	 */
	@Override
	public String getFramedInterfaceId() {
		return model.getFramedInterfaceId();
	}

	/**
	 * Returns the framed i pv6 prefix of this accounting log.
	 *
	 * @return the framed i pv6 prefix of this accounting log
	 */
	@Override
	public String getFramedIPv6Prefix() {
		return model.getFramedIPv6Prefix();
	}

	/**
	 * Returns the framed protocol of this accounting log.
	 *
	 * @return the framed protocol of this accounting log
	 */
	@Override
	public int getFramedProtocol() {
		return model.getFramedProtocol();
	}

	/**
	 * Returns the isp service of this accounting log.
	 *
	 * @return the isp service of this accounting log
	 */
	@Override
	public int getIspService() {
		return model.getIspService();
	}

	/**
	 * Returns the kb bank deducted of this accounting log.
	 *
	 * @return the kb bank deducted of this accounting log
	 */
	@Override
	public int getKbBankDeducted() {
		return model.getKbBankDeducted();
	}

	/**
	 * Returns the logged by interim packet of this accounting log.
	 *
	 * @return the logged by interim packet of this accounting log
	 */
	@Override
	public int getLoggedByInterimPacket() {
		return model.getLoggedByInterimPacket();
	}

	/**
	 * Returns the login host of this accounting log.
	 *
	 * @return the login host of this accounting log
	 */
	@Override
	public int getLoginHost() {
		return model.getLoginHost();
	}

	/**
	 * Returns the login service of this accounting log.
	 *
	 * @return the login service of this accounting log
	 */
	@Override
	public int getLoginService() {
		return model.getLoginService();
	}

	/**
	 * Returns the nas identifier of this accounting log.
	 *
	 * @return the nas identifier of this accounting log
	 */
	@Override
	public String getNasIdentifier() {
		return model.getNasIdentifier();
	}

	/**
	 * Returns the nas location of this accounting log.
	 *
	 * @return the nas location of this accounting log
	 */
	@Override
	public String getNasLocation() {
		return model.getNasLocation();
	}

	/**
	 * Returns the nas port of this accounting log.
	 *
	 * @return the nas port of this accounting log
	 */
	@Override
	public int getNasPort() {
		return model.getNasPort();
	}

	/**
	 * Returns the nas port ID of this accounting log.
	 *
	 * @return the nas port ID of this accounting log
	 */
	@Override
	public String getNasPortId() {
		return model.getNasPortId();
	}

	/**
	 * Returns the nas port type of this accounting log.
	 *
	 * @return the nas port type of this accounting log
	 */
	@Override
	public int getNasPortType() {
		return model.getNasPortType();
	}

	/**
	 * Returns the number prefix of this accounting log.
	 *
	 * @return the number prefix of this accounting log
	 */
	@Override
	public String getNumberPrefix() {
		return model.getNumberPrefix();
	}

	/**
	 * Returns the original user ID of this accounting log.
	 *
	 * @return the original user ID of this accounting log
	 */
	@Override
	public String getOriginalUserId() {
		return model.getOriginalUserId();
	}

	/**
	 * Returns the originating party address of this accounting log.
	 *
	 * @return the originating party address of this accounting log
	 */
	@Override
	public String getOriginatingPartyAddress() {
		return model.getOriginatingPartyAddress();
	}

	/**
	 * Returns the parent session ID of this accounting log.
	 *
	 * @return the parent session ID of this accounting log
	 */
	@Override
	public String getParentSessionId() {
		return model.getParentSessionId();
	}

	/**
	 * Returns the pdf ID of this accounting log.
	 *
	 * @return the pdf ID of this accounting log
	 */
	@Override
	public String getPdfId() {
		return model.getPdfId();
	}

	/**
	 * Returns the primary key of this accounting log.
	 *
	 * @return the primary key of this accounting log
	 */
	@Override
	public com.alepo.se.crm.rc.service.persistence.AccountingLogPK
		getPrimaryKey() {

		return model.getPrimaryKey();
	}

	/**
	 * Returns the rated of this accounting log.
	 *
	 * @return the rated of this accounting log
	 */
	@Override
	public int getRated() {
		return model.getRated();
	}

	/**
	 * Returns the ratinggroupidentifier of this accounting log.
	 *
	 * @return the ratinggroupidentifier of this accounting log
	 */
	@Override
	public int getRatinggroupidentifier() {
		return model.getRatinggroupidentifier();
	}

	/**
	 * Returns the rerated of this accounting log.
	 *
	 * @return the rerated of this accounting log
	 */
	@Override
	public int getRerated() {
		return model.getRerated();
	}

	/**
	 * Returns the sdf ID of this accounting log.
	 *
	 * @return the sdf ID of this accounting log
	 */
	@Override
	public String getSdfID() {
		return model.getSdfID();
	}

	/**
	 * Returns the sell number prefix of this accounting log.
	 *
	 * @return the sell number prefix of this accounting log
	 */
	@Override
	public String getSellNumberPrefix() {
		return model.getSellNumberPrefix();
	}

	/**
	 * Returns the serviceidentifier of this accounting log.
	 *
	 * @return the serviceidentifier of this accounting log
	 */
	@Override
	public int getServiceidentifier() {
		return model.getServiceidentifier();
	}

	/**
	 * Returns the service type of this accounting log.
	 *
	 * @return the service type of this accounting log
	 */
	@Override
	public int getServiceType() {
		return model.getServiceType();
	}

	/**
	 * Returns the shared bank deducted of this accounting log.
	 *
	 * @return the shared bank deducted of this accounting log
	 */
	@Override
	public String getSharedBankDeducted() {
		return model.getSharedBankDeducted();
	}

	/**
	 * Returns the supplier ID of this accounting log.
	 *
	 * @return the supplier ID of this accounting log
	 */
	@Override
	public String getSupplierId() {
		return model.getSupplierId();
	}

	/**
	 * Returns the tiered tariff name of this accounting log.
	 *
	 * @return the tiered tariff name of this accounting log
	 */
	@Override
	public String getTieredTariffName() {
		return model.getTieredTariffName();
	}

	/**
	 * Returns the time bank deducted of this accounting log.
	 *
	 * @return the time bank deducted of this accounting log
	 */
	@Override
	public int getTimeBankDeducted() {
		return model.getTimeBankDeducted();
	}

	/**
	 * Returns the time charged of this accounting log.
	 *
	 * @return the time charged of this accounting log
	 */
	@Override
	public int getTimeCharged() {
		return model.getTimeCharged();
	}

	/**
	 * Returns the usage section code of this accounting log.
	 *
	 * @return the usage section code of this accounting log
	 */
	@Override
	public int getUsageSectionCode() {
		return model.getUsageSectionCode();
	}

	/**
	 * Returns the user ID of this accounting log.
	 *
	 * @return the user ID of this accounting log
	 */
	@Override
	public String getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this accounting log.
	 *
	 * @return the user name of this accounting log
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the volume quota log of this accounting log.
	 *
	 * @return the volume quota log of this accounting log
	 */
	@Override
	public int getVolumeQuotaLog() {
		return model.getVolumeQuotaLog();
	}

	/**
	 * Returns <code>true</code> if this accounting log is call success.
	 *
	 * @return <code>true</code> if this accounting log is call success; <code>false</code> otherwise
	 */
	@Override
	public boolean isCallSuccess() {
		return model.isCallSuccess();
	}

	@Override
	public void persist() {
		model.persist();
	}

	/**
	 * Sets the acct authentic of this accounting log.
	 *
	 * @param acctAuthentic the acct authentic of this accounting log
	 */
	@Override
	public void setAcctAuthentic(int acctAuthentic) {
		model.setAcctAuthentic(acctAuthentic);
	}

	/**
	 * Sets the acct charge of this accounting log.
	 *
	 * @param acctCharge the acct charge of this accounting log
	 */
	@Override
	public void setAcctCharge(float acctCharge) {
		model.setAcctCharge(acctCharge);
	}

	/**
	 * Sets the acct date of this accounting log.
	 *
	 * @param acctDate the acct date of this accounting log
	 */
	@Override
	public void setAcctDate(Date acctDate) {
		model.setAcctDate(acctDate);
	}

	/**
	 * Sets the acct delay time of this accounting log.
	 *
	 * @param acctDelayTime the acct delay time of this accounting log
	 */
	@Override
	public void setAcctDelayTime(int acctDelayTime) {
		model.setAcctDelayTime(acctDelayTime);
	}

	/**
	 * Sets the acct input octets of this accounting log.
	 *
	 * @param acctInputOctets the acct input octets of this accounting log
	 */
	@Override
	public void setAcctInputOctets(double acctInputOctets) {
		model.setAcctInputOctets(acctInputOctets);
	}

	/**
	 * Sets the acct multi session ID of this accounting log.
	 *
	 * @param acctMultiSessionId the acct multi session ID of this accounting log
	 */
	@Override
	public void setAcctMultiSessionId(String acctMultiSessionId) {
		model.setAcctMultiSessionId(acctMultiSessionId);
	}

	/**
	 * Sets the acct output octets of this accounting log.
	 *
	 * @param acctOutputOctets the acct output octets of this accounting log
	 */
	@Override
	public void setAcctOutputOctets(double acctOutputOctets) {
		model.setAcctOutputOctets(acctOutputOctets);
	}

	/**
	 * Sets the acct packets in of this accounting log.
	 *
	 * @param acctPacketsIn the acct packets in of this accounting log
	 */
	@Override
	public void setAcctPacketsIn(float acctPacketsIn) {
		model.setAcctPacketsIn(acctPacketsIn);
	}

	/**
	 * Sets the acct packets out of this accounting log.
	 *
	 * @param acctPacketsOut the acct packets out of this accounting log
	 */
	@Override
	public void setAcctPacketsOut(float acctPacketsOut) {
		model.setAcctPacketsOut(acctPacketsOut);
	}

	/**
	 * Sets the acct session ID of this accounting log.
	 *
	 * @param acctSessionId the acct session ID of this accounting log
	 */
	@Override
	public void setAcctSessionId(String acctSessionId) {
		model.setAcctSessionId(acctSessionId);
	}

	/**
	 * Sets the acct session time of this accounting log.
	 *
	 * @param acctSessionTime the acct session time of this accounting log
	 */
	@Override
	public void setAcctSessionTime(int acctSessionTime) {
		model.setAcctSessionTime(acctSessionTime);
	}

	/**
	 * Sets the acct status type of this accounting log.
	 *
	 * @param acctStatusType the acct status type of this accounting log
	 */
	@Override
	public void setAcctStatusType(int acctStatusType) {
		model.setAcctStatusType(acctStatusType);
	}

	/**
	 * Sets the acct terminate cause of this accounting log.
	 *
	 * @param acctTerminateCause the acct terminate cause of this accounting log
	 */
	@Override
	public void setAcctTerminateCause(int acctTerminateCause) {
		model.setAcctTerminateCause(acctTerminateCause);
	}

	/**
	 * Sets the acct time mark of this accounting log.
	 *
	 * @param acctTimeMark the acct time mark of this accounting log
	 */
	@Override
	public void setAcctTimeMark(int acctTimeMark) {
		model.setAcctTimeMark(acctTimeMark);
	}

	/**
	 * Sets the acct total octets of this accounting log.
	 *
	 * @param acctTotalOctets the acct total octets of this accounting log
	 */
	@Override
	public void setAcctTotalOctets(long acctTotalOctets) {
		model.setAcctTotalOctets(acctTotalOctets);
	}

	/**
	 * Sets the alepo edr ID of this accounting log.
	 *
	 * @param alepoEdrId the alepo edr ID of this accounting log
	 */
	@Override
	public void setAlepoEdrId(String alepoEdrId) {
		model.setAlepoEdrId(alepoEdrId);
	}

	/**
	 * Sets the application ID of this accounting log.
	 *
	 * @param applicationId the application ID of this accounting log
	 */
	@Override
	public void setApplicationId(int applicationId) {
		model.setApplicationId(applicationId);
	}

	/**
	 * Sets the authoritative of this accounting log.
	 *
	 * @param authoritative the authoritative of this accounting log
	 */
	@Override
	public void setAuthoritative(int authoritative) {
		model.setAuthoritative(authoritative);
	}

	/**
	 * Sets the bank deducted of this accounting log.
	 *
	 * @param bankDeducted the bank deducted of this accounting log
	 */
	@Override
	public void setBankDeducted(String bankDeducted) {
		model.setBankDeducted(bankDeducted);
	}

	/**
	 * Sets the buy charge of this accounting log.
	 *
	 * @param buyCharge the buy charge of this accounting log
	 */
	@Override
	public void setBuyCharge(float buyCharge) {
		model.setBuyCharge(buyCharge);
	}

	/**
	 * Sets the buy number prefix of this accounting log.
	 *
	 * @param buyNumberPrefix the buy number prefix of this accounting log
	 */
	@Override
	public void setBuyNumberPrefix(String buyNumberPrefix) {
		model.setBuyNumberPrefix(buyNumberPrefix);
	}

	/**
	 * Sets the bytes charged of this accounting log.
	 *
	 * @param bytesCharged the bytes charged of this accounting log
	 */
	@Override
	public void setBytesCharged(long bytesCharged) {
		model.setBytesCharged(bytesCharged);
	}

	/**
	 * Sets the called station ID of this accounting log.
	 *
	 * @param calledStationId the called station ID of this accounting log
	 */
	@Override
	public void setCalledStationId(String calledStationId) {
		model.setCalledStationId(calledStationId);
	}

	/**
	 * Sets the caller ID of this accounting log.
	 *
	 * @param callerId the caller ID of this accounting log
	 */
	@Override
	public void setCallerId(String callerId) {
		model.setCallerId(callerId);
	}

	/**
	 * Sets the call leg of this accounting log.
	 *
	 * @param callLeg the call leg of this accounting log
	 */
	@Override
	public void setCallLeg(int callLeg) {
		model.setCallLeg(callLeg);
	}

	/**
	 * Sets whether this accounting log is call success.
	 *
	 * @param callSuccess the call success of this accounting log
	 */
	@Override
	public void setCallSuccess(boolean callSuccess) {
		model.setCallSuccess(callSuccess);
	}

	/**
	 * Sets the chargelabel of this accounting log.
	 *
	 * @param chargelabel the chargelabel of this accounting log
	 */
	@Override
	public void setChargelabel(String chargelabel) {
		model.setChargelabel(chargelabel);
	}

	/**
	 * Sets the connect fee of this accounting log.
	 *
	 * @param connectFee the connect fee of this accounting log
	 */
	@Override
	public void setConnectFee(int connectFee) {
		model.setConnectFee(connectFee);
	}

	/**
	 * Sets the cug ID of this accounting log.
	 *
	 * @param cugId the cug ID of this accounting log
	 */
	@Override
	public void setCugId(String cugId) {
		model.setCugId(cugId);
	}

	/**
	 * Sets the custom field1 of this accounting log.
	 *
	 * @param customField1 the custom field1 of this accounting log
	 */
	@Override
	public void setCustomField1(String customField1) {
		model.setCustomField1(customField1);
	}

	/**
	 * Sets the custom field10 of this accounting log.
	 *
	 * @param customField10 the custom field10 of this accounting log
	 */
	@Override
	public void setCustomField10(String customField10) {
		model.setCustomField10(customField10);
	}

	/**
	 * Sets the custom field2 of this accounting log.
	 *
	 * @param customField2 the custom field2 of this accounting log
	 */
	@Override
	public void setCustomField2(String customField2) {
		model.setCustomField2(customField2);
	}

	/**
	 * Sets the custom field3 of this accounting log.
	 *
	 * @param customField3 the custom field3 of this accounting log
	 */
	@Override
	public void setCustomField3(String customField3) {
		model.setCustomField3(customField3);
	}

	/**
	 * Sets the custom field4 of this accounting log.
	 *
	 * @param customField4 the custom field4 of this accounting log
	 */
	@Override
	public void setCustomField4(String customField4) {
		model.setCustomField4(customField4);
	}

	/**
	 * Sets the custom field5 of this accounting log.
	 *
	 * @param customField5 the custom field5 of this accounting log
	 */
	@Override
	public void setCustomField5(String customField5) {
		model.setCustomField5(customField5);
	}

	/**
	 * Sets the custom field6 of this accounting log.
	 *
	 * @param customField6 the custom field6 of this accounting log
	 */
	@Override
	public void setCustomField6(String customField6) {
		model.setCustomField6(customField6);
	}

	/**
	 * Sets the custom field7 of this accounting log.
	 *
	 * @param customField7 the custom field7 of this accounting log
	 */
	@Override
	public void setCustomField7(String customField7) {
		model.setCustomField7(customField7);
	}

	/**
	 * Sets the custom field8 of this accounting log.
	 *
	 * @param customField8 the custom field8 of this accounting log
	 */
	@Override
	public void setCustomField8(String customField8) {
		model.setCustomField8(customField8);
	}

	/**
	 * Sets the custom field9 of this accounting log.
	 *
	 * @param customField9 the custom field9 of this accounting log
	 */
	@Override
	public void setCustomField9(String customField9) {
		model.setCustomField9(customField9);
	}

	/**
	 * Sets the destination party address of this accounting log.
	 *
	 * @param destinationPartyAddress the destination party address of this accounting log
	 */
	@Override
	public void setDestinationPartyAddress(String destinationPartyAddress) {
		model.setDestinationPartyAddress(destinationPartyAddress);
	}

	/**
	 * Sets the dollar bank deducted of this accounting log.
	 *
	 * @param dollarBankDeducted the dollar bank deducted of this accounting log
	 */
	@Override
	public void setDollarBankDeducted(float dollarBankDeducted) {
		model.setDollarBankDeducted(dollarBankDeducted);
	}

	/**
	 * Sets the eci of this accounting log.
	 *
	 * @param ECI the eci of this accounting log
	 */
	@Override
	public void setECI(String ECI) {
		model.setECI(ECI);
	}

	/**
	 * Sets the event timestamp of this accounting log.
	 *
	 * @param eventTimestamp the event timestamp of this accounting log
	 */
	@Override
	public void setEventTimestamp(int eventTimestamp) {
		model.setEventTimestamp(eventTimestamp);
	}

	/**
	 * Sets the framed address of this accounting log.
	 *
	 * @param framedAddress the framed address of this accounting log
	 */
	@Override
	public void setFramedAddress(long framedAddress) {
		model.setFramedAddress(framedAddress);
	}

	/**
	 * Sets the framed compression of this accounting log.
	 *
	 * @param framedCompression the framed compression of this accounting log
	 */
	@Override
	public void setFramedCompression(int framedCompression) {
		model.setFramedCompression(framedCompression);
	}

	/**
	 * Sets the framed interface ID of this accounting log.
	 *
	 * @param framedInterfaceId the framed interface ID of this accounting log
	 */
	@Override
	public void setFramedInterfaceId(String framedInterfaceId) {
		model.setFramedInterfaceId(framedInterfaceId);
	}

	/**
	 * Sets the framed i pv6 prefix of this accounting log.
	 *
	 * @param framedIPv6Prefix the framed i pv6 prefix of this accounting log
	 */
	@Override
	public void setFramedIPv6Prefix(String framedIPv6Prefix) {
		model.setFramedIPv6Prefix(framedIPv6Prefix);
	}

	/**
	 * Sets the framed protocol of this accounting log.
	 *
	 * @param framedProtocol the framed protocol of this accounting log
	 */
	@Override
	public void setFramedProtocol(int framedProtocol) {
		model.setFramedProtocol(framedProtocol);
	}

	/**
	 * Sets the isp service of this accounting log.
	 *
	 * @param ispService the isp service of this accounting log
	 */
	@Override
	public void setIspService(int ispService) {
		model.setIspService(ispService);
	}

	/**
	 * Sets the kb bank deducted of this accounting log.
	 *
	 * @param kbBankDeducted the kb bank deducted of this accounting log
	 */
	@Override
	public void setKbBankDeducted(int kbBankDeducted) {
		model.setKbBankDeducted(kbBankDeducted);
	}

	/**
	 * Sets the logged by interim packet of this accounting log.
	 *
	 * @param loggedByInterimPacket the logged by interim packet of this accounting log
	 */
	@Override
	public void setLoggedByInterimPacket(int loggedByInterimPacket) {
		model.setLoggedByInterimPacket(loggedByInterimPacket);
	}

	/**
	 * Sets the login host of this accounting log.
	 *
	 * @param loginHost the login host of this accounting log
	 */
	@Override
	public void setLoginHost(int loginHost) {
		model.setLoginHost(loginHost);
	}

	/**
	 * Sets the login service of this accounting log.
	 *
	 * @param loginService the login service of this accounting log
	 */
	@Override
	public void setLoginService(int loginService) {
		model.setLoginService(loginService);
	}

	/**
	 * Sets the nas identifier of this accounting log.
	 *
	 * @param nasIdentifier the nas identifier of this accounting log
	 */
	@Override
	public void setNasIdentifier(String nasIdentifier) {
		model.setNasIdentifier(nasIdentifier);
	}

	/**
	 * Sets the nas location of this accounting log.
	 *
	 * @param nasLocation the nas location of this accounting log
	 */
	@Override
	public void setNasLocation(String nasLocation) {
		model.setNasLocation(nasLocation);
	}

	/**
	 * Sets the nas port of this accounting log.
	 *
	 * @param nasPort the nas port of this accounting log
	 */
	@Override
	public void setNasPort(int nasPort) {
		model.setNasPort(nasPort);
	}

	/**
	 * Sets the nas port ID of this accounting log.
	 *
	 * @param nasPortId the nas port ID of this accounting log
	 */
	@Override
	public void setNasPortId(String nasPortId) {
		model.setNasPortId(nasPortId);
	}

	/**
	 * Sets the nas port type of this accounting log.
	 *
	 * @param nasPortType the nas port type of this accounting log
	 */
	@Override
	public void setNasPortType(int nasPortType) {
		model.setNasPortType(nasPortType);
	}

	/**
	 * Sets the number prefix of this accounting log.
	 *
	 * @param numberPrefix the number prefix of this accounting log
	 */
	@Override
	public void setNumberPrefix(String numberPrefix) {
		model.setNumberPrefix(numberPrefix);
	}

	/**
	 * Sets the original user ID of this accounting log.
	 *
	 * @param originalUserId the original user ID of this accounting log
	 */
	@Override
	public void setOriginalUserId(String originalUserId) {
		model.setOriginalUserId(originalUserId);
	}

	/**
	 * Sets the originating party address of this accounting log.
	 *
	 * @param originatingPartyAddress the originating party address of this accounting log
	 */
	@Override
	public void setOriginatingPartyAddress(String originatingPartyAddress) {
		model.setOriginatingPartyAddress(originatingPartyAddress);
	}

	/**
	 * Sets the parent session ID of this accounting log.
	 *
	 * @param parentSessionId the parent session ID of this accounting log
	 */
	@Override
	public void setParentSessionId(String parentSessionId) {
		model.setParentSessionId(parentSessionId);
	}

	/**
	 * Sets the pdf ID of this accounting log.
	 *
	 * @param pdfId the pdf ID of this accounting log
	 */
	@Override
	public void setPdfId(String pdfId) {
		model.setPdfId(pdfId);
	}

	/**
	 * Sets the primary key of this accounting log.
	 *
	 * @param primaryKey the primary key of this accounting log
	 */
	@Override
	public void setPrimaryKey(
		com.alepo.se.crm.rc.service.persistence.AccountingLogPK primaryKey) {

		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the rated of this accounting log.
	 *
	 * @param rated the rated of this accounting log
	 */
	@Override
	public void setRated(int rated) {
		model.setRated(rated);
	}

	/**
	 * Sets the ratinggroupidentifier of this accounting log.
	 *
	 * @param ratinggroupidentifier the ratinggroupidentifier of this accounting log
	 */
	@Override
	public void setRatinggroupidentifier(int ratinggroupidentifier) {
		model.setRatinggroupidentifier(ratinggroupidentifier);
	}

	/**
	 * Sets the rerated of this accounting log.
	 *
	 * @param rerated the rerated of this accounting log
	 */
	@Override
	public void setRerated(int rerated) {
		model.setRerated(rerated);
	}

	/**
	 * Sets the sdf ID of this accounting log.
	 *
	 * @param sdfID the sdf ID of this accounting log
	 */
	@Override
	public void setSdfID(String sdfID) {
		model.setSdfID(sdfID);
	}

	/**
	 * Sets the sell number prefix of this accounting log.
	 *
	 * @param sellNumberPrefix the sell number prefix of this accounting log
	 */
	@Override
	public void setSellNumberPrefix(String sellNumberPrefix) {
		model.setSellNumberPrefix(sellNumberPrefix);
	}

	/**
	 * Sets the serviceidentifier of this accounting log.
	 *
	 * @param serviceidentifier the serviceidentifier of this accounting log
	 */
	@Override
	public void setServiceidentifier(int serviceidentifier) {
		model.setServiceidentifier(serviceidentifier);
	}

	/**
	 * Sets the service type of this accounting log.
	 *
	 * @param serviceType the service type of this accounting log
	 */
	@Override
	public void setServiceType(int serviceType) {
		model.setServiceType(serviceType);
	}

	/**
	 * Sets the shared bank deducted of this accounting log.
	 *
	 * @param sharedBankDeducted the shared bank deducted of this accounting log
	 */
	@Override
	public void setSharedBankDeducted(String sharedBankDeducted) {
		model.setSharedBankDeducted(sharedBankDeducted);
	}

	/**
	 * Sets the supplier ID of this accounting log.
	 *
	 * @param supplierId the supplier ID of this accounting log
	 */
	@Override
	public void setSupplierId(String supplierId) {
		model.setSupplierId(supplierId);
	}

	/**
	 * Sets the tiered tariff name of this accounting log.
	 *
	 * @param tieredTariffName the tiered tariff name of this accounting log
	 */
	@Override
	public void setTieredTariffName(String tieredTariffName) {
		model.setTieredTariffName(tieredTariffName);
	}

	/**
	 * Sets the time bank deducted of this accounting log.
	 *
	 * @param timeBankDeducted the time bank deducted of this accounting log
	 */
	@Override
	public void setTimeBankDeducted(int timeBankDeducted) {
		model.setTimeBankDeducted(timeBankDeducted);
	}

	/**
	 * Sets the time charged of this accounting log.
	 *
	 * @param timeCharged the time charged of this accounting log
	 */
	@Override
	public void setTimeCharged(int timeCharged) {
		model.setTimeCharged(timeCharged);
	}

	/**
	 * Sets the usage section code of this accounting log.
	 *
	 * @param usageSectionCode the usage section code of this accounting log
	 */
	@Override
	public void setUsageSectionCode(int usageSectionCode) {
		model.setUsageSectionCode(usageSectionCode);
	}

	/**
	 * Sets the user ID of this accounting log.
	 *
	 * @param userId the user ID of this accounting log
	 */
	@Override
	public void setUserId(String userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this accounting log.
	 *
	 * @param userName the user name of this accounting log
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the volume quota log of this accounting log.
	 *
	 * @param volumeQuotaLog the volume quota log of this accounting log
	 */
	@Override
	public void setVolumeQuotaLog(int volumeQuotaLog) {
		model.setVolumeQuotaLog(volumeQuotaLog);
	}

	@Override
	protected AccountingLogWrapper wrap(AccountingLog accountingLog) {
		return new AccountingLogWrapper(accountingLog);
	}

}