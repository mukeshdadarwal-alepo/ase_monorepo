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

import com.alepo.se.crm.rc.service.persistence.AccountingLogPK;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * This class is used by SOAP remote services, specifically {@link com.alepo.se.crm.rc.service.http.AccountingLogServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class AccountingLogSoap implements Serializable {

	public static AccountingLogSoap toSoapModel(AccountingLog model) {
		AccountingLogSoap soapModel = new AccountingLogSoap();

		soapModel.setAlepoEdrId(model.getAlepoEdrId());
		soapModel.setParentSessionId(model.getParentSessionId());
		soapModel.setNasIdentifier(model.getNasIdentifier());
		soapModel.setNasPort(model.getNasPort());
		soapModel.setAcctSessionId(model.getAcctSessionId());
		soapModel.setAcctStatusType(model.getAcctStatusType());
		soapModel.setAcctTimeMark(model.getAcctTimeMark());
		soapModel.setAcctDate(model.getAcctDate());
		soapModel.setUserId(model.getUserId());
		soapModel.setAcctAuthentic(model.getAcctAuthentic());
		soapModel.setIspService(model.getIspService());
		soapModel.setServiceType(model.getServiceType());
		soapModel.setFramedProtocol(model.getFramedProtocol());
		soapModel.setFramedCompression(model.getFramedCompression());
		soapModel.setFramedAddress(model.getFramedAddress());
		soapModel.setLoginService(model.getLoginService());
		soapModel.setLoginHost(model.getLoginHost());
		soapModel.setAcctDelayTime(model.getAcctDelayTime());
		soapModel.setAcctSessionTime(model.getAcctSessionTime());
		soapModel.setAcctInputOctets(model.getAcctInputOctets());
		soapModel.setAcctOutputOctets(model.getAcctOutputOctets());
		soapModel.setNasPortType(model.getNasPortType());
		soapModel.setAcctTerminateCause(model.getAcctTerminateCause());
		soapModel.setCallerId(model.getCallerId());
		soapModel.setCallLeg(model.getCallLeg());
		soapModel.setCalledStationId(model.getCalledStationId());
		soapModel.setOriginalUserId(model.getOriginalUserId());
		soapModel.setAcctCharge(model.getAcctCharge());
		soapModel.setTimeCharged(model.getTimeCharged());
		soapModel.setBytesCharged(model.getBytesCharged());
		soapModel.setDollarBankDeducted(model.getDollarBankDeducted());
		soapModel.setTimeBankDeducted(model.getTimeBankDeducted());
		soapModel.setKbBankDeducted(model.getKbBankDeducted());
		soapModel.setUserName(model.getUserName());
		soapModel.setUsageSectionCode(model.getUsageSectionCode());
		soapModel.setSupplierId(model.getSupplierId());
		soapModel.setBuyNumberPrefix(model.getBuyNumberPrefix());
		soapModel.setSellNumberPrefix(model.getSellNumberPrefix());
		soapModel.setCallSuccess(model.isCallSuccess());
		soapModel.setBuyCharge(model.getBuyCharge());
		soapModel.setEventTimestamp(model.getEventTimestamp());
		soapModel.setRated(model.getRated());
		soapModel.setTieredTariffName(model.getTieredTariffName());
		soapModel.setLoggedByInterimPacket(model.getLoggedByInterimPacket());
		soapModel.setNasPortId(model.getNasPortId());
		soapModel.setAuthoritative(model.getAuthoritative());
		soapModel.setPdfId(model.getPdfId());
		soapModel.setSdfID(model.getSdfID());
		soapModel.setCugId(model.getCugId());
		soapModel.setVolumeQuotaLog(model.getVolumeQuotaLog());
		soapModel.setNasLocation(model.getNasLocation());
		soapModel.setAcctPacketsIn(model.getAcctPacketsIn());
		soapModel.setAcctPacketsOut(model.getAcctPacketsOut());
		soapModel.setAcctMultiSessionId(model.getAcctMultiSessionId());
		soapModel.setCustomField1(model.getCustomField1());
		soapModel.setCustomField2(model.getCustomField2());
		soapModel.setCustomField3(model.getCustomField3());
		soapModel.setCustomField4(model.getCustomField4());
		soapModel.setCustomField5(model.getCustomField5());
		soapModel.setCustomField6(model.getCustomField6());
		soapModel.setCustomField7(model.getCustomField7());
		soapModel.setCustomField8(model.getCustomField8());
		soapModel.setCustomField9(model.getCustomField9());
		soapModel.setCustomField10(model.getCustomField10());
		soapModel.setFramedInterfaceId(model.getFramedInterfaceId());
		soapModel.setFramedIPv6Prefix(model.getFramedIPv6Prefix());
		soapModel.setBankDeducted(model.getBankDeducted());
		soapModel.setSharedBankDeducted(model.getSharedBankDeducted());
		soapModel.setServiceidentifier(model.getServiceidentifier());
		soapModel.setRatinggroupidentifier(model.getRatinggroupidentifier());
		soapModel.setRerated(model.getRerated());
		soapModel.setApplicationId(model.getApplicationId());
		soapModel.setConnectFee(model.getConnectFee());
		soapModel.setAcctTotalOctets(model.getAcctTotalOctets());
		soapModel.setECI(model.getECI());
		soapModel.setOriginatingPartyAddress(
			model.getOriginatingPartyAddress());
		soapModel.setDestinationPartyAddress(
			model.getDestinationPartyAddress());
		soapModel.setNumberPrefix(model.getNumberPrefix());
		soapModel.setChargelabel(model.getChargelabel());

		return soapModel;
	}

	public static AccountingLogSoap[] toSoapModels(AccountingLog[] models) {
		AccountingLogSoap[] soapModels = new AccountingLogSoap[models.length];

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModel(models[i]);
		}

		return soapModels;
	}

	public static AccountingLogSoap[][] toSoapModels(AccountingLog[][] models) {
		AccountingLogSoap[][] soapModels = null;

		if (models.length > 0) {
			soapModels = new AccountingLogSoap[models.length][models[0].length];
		}
		else {
			soapModels = new AccountingLogSoap[0][0];
		}

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModels(models[i]);
		}

		return soapModels;
	}

	public static AccountingLogSoap[] toSoapModels(List<AccountingLog> models) {
		List<AccountingLogSoap> soapModels = new ArrayList<AccountingLogSoap>(
			models.size());

		for (AccountingLog model : models) {
			soapModels.add(toSoapModel(model));
		}

		return soapModels.toArray(new AccountingLogSoap[soapModels.size()]);
	}

	public AccountingLogSoap() {
	}

	public AccountingLogPK getPrimaryKey() {
		return new AccountingLogPK(_alepoEdrId, _acctTimeMark, _authoritative);
	}

	public void setPrimaryKey(AccountingLogPK pk) {
		setAlepoEdrId(pk.alepoEdrId);
		setAcctTimeMark(pk.acctTimeMark);
		setAuthoritative(pk.authoritative);
	}

	public String getAlepoEdrId() {
		return _alepoEdrId;
	}

	public void setAlepoEdrId(String alepoEdrId) {
		_alepoEdrId = alepoEdrId;
	}

	public String getParentSessionId() {
		return _parentSessionId;
	}

	public void setParentSessionId(String parentSessionId) {
		_parentSessionId = parentSessionId;
	}

	public String getNasIdentifier() {
		return _nasIdentifier;
	}

	public void setNasIdentifier(String nasIdentifier) {
		_nasIdentifier = nasIdentifier;
	}

	public int getNasPort() {
		return _nasPort;
	}

	public void setNasPort(int nasPort) {
		_nasPort = nasPort;
	}

	public String getAcctSessionId() {
		return _acctSessionId;
	}

	public void setAcctSessionId(String acctSessionId) {
		_acctSessionId = acctSessionId;
	}

	public int getAcctStatusType() {
		return _acctStatusType;
	}

	public void setAcctStatusType(int acctStatusType) {
		_acctStatusType = acctStatusType;
	}

	public int getAcctTimeMark() {
		return _acctTimeMark;
	}

	public void setAcctTimeMark(int acctTimeMark) {
		_acctTimeMark = acctTimeMark;
	}

	public Date getAcctDate() {
		return _acctDate;
	}

	public void setAcctDate(Date acctDate) {
		_acctDate = acctDate;
	}

	public String getUserId() {
		return _userId;
	}

	public void setUserId(String userId) {
		_userId = userId;
	}

	public int getAcctAuthentic() {
		return _acctAuthentic;
	}

	public void setAcctAuthentic(int acctAuthentic) {
		_acctAuthentic = acctAuthentic;
	}

	public int getIspService() {
		return _ispService;
	}

	public void setIspService(int ispService) {
		_ispService = ispService;
	}

	public int getServiceType() {
		return _serviceType;
	}

	public void setServiceType(int serviceType) {
		_serviceType = serviceType;
	}

	public int getFramedProtocol() {
		return _framedProtocol;
	}

	public void setFramedProtocol(int framedProtocol) {
		_framedProtocol = framedProtocol;
	}

	public int getFramedCompression() {
		return _framedCompression;
	}

	public void setFramedCompression(int framedCompression) {
		_framedCompression = framedCompression;
	}

	public long getFramedAddress() {
		return _framedAddress;
	}

	public void setFramedAddress(long framedAddress) {
		_framedAddress = framedAddress;
	}

	public int getLoginService() {
		return _loginService;
	}

	public void setLoginService(int loginService) {
		_loginService = loginService;
	}

	public int getLoginHost() {
		return _loginHost;
	}

	public void setLoginHost(int loginHost) {
		_loginHost = loginHost;
	}

	public int getAcctDelayTime() {
		return _acctDelayTime;
	}

	public void setAcctDelayTime(int acctDelayTime) {
		_acctDelayTime = acctDelayTime;
	}

	public int getAcctSessionTime() {
		return _acctSessionTime;
	}

	public void setAcctSessionTime(int acctSessionTime) {
		_acctSessionTime = acctSessionTime;
	}

	public double getAcctInputOctets() {
		return _acctInputOctets;
	}

	public void setAcctInputOctets(double acctInputOctets) {
		_acctInputOctets = acctInputOctets;
	}

	public double getAcctOutputOctets() {
		return _acctOutputOctets;
	}

	public void setAcctOutputOctets(double acctOutputOctets) {
		_acctOutputOctets = acctOutputOctets;
	}

	public int getNasPortType() {
		return _nasPortType;
	}

	public void setNasPortType(int nasPortType) {
		_nasPortType = nasPortType;
	}

	public int getAcctTerminateCause() {
		return _acctTerminateCause;
	}

	public void setAcctTerminateCause(int acctTerminateCause) {
		_acctTerminateCause = acctTerminateCause;
	}

	public String getCallerId() {
		return _callerId;
	}

	public void setCallerId(String callerId) {
		_callerId = callerId;
	}

	public int getCallLeg() {
		return _callLeg;
	}

	public void setCallLeg(int callLeg) {
		_callLeg = callLeg;
	}

	public String getCalledStationId() {
		return _calledStationId;
	}

	public void setCalledStationId(String calledStationId) {
		_calledStationId = calledStationId;
	}

	public String getOriginalUserId() {
		return _originalUserId;
	}

	public void setOriginalUserId(String originalUserId) {
		_originalUserId = originalUserId;
	}

	public float getAcctCharge() {
		return _acctCharge;
	}

	public void setAcctCharge(float acctCharge) {
		_acctCharge = acctCharge;
	}

	public int getTimeCharged() {
		return _timeCharged;
	}

	public void setTimeCharged(int timeCharged) {
		_timeCharged = timeCharged;
	}

	public long getBytesCharged() {
		return _bytesCharged;
	}

	public void setBytesCharged(long bytesCharged) {
		_bytesCharged = bytesCharged;
	}

	public float getDollarBankDeducted() {
		return _dollarBankDeducted;
	}

	public void setDollarBankDeducted(float dollarBankDeducted) {
		_dollarBankDeducted = dollarBankDeducted;
	}

	public int getTimeBankDeducted() {
		return _timeBankDeducted;
	}

	public void setTimeBankDeducted(int timeBankDeducted) {
		_timeBankDeducted = timeBankDeducted;
	}

	public int getKbBankDeducted() {
		return _kbBankDeducted;
	}

	public void setKbBankDeducted(int kbBankDeducted) {
		_kbBankDeducted = kbBankDeducted;
	}

	public String getUserName() {
		return _userName;
	}

	public void setUserName(String userName) {
		_userName = userName;
	}

	public int getUsageSectionCode() {
		return _usageSectionCode;
	}

	public void setUsageSectionCode(int usageSectionCode) {
		_usageSectionCode = usageSectionCode;
	}

	public String getSupplierId() {
		return _supplierId;
	}

	public void setSupplierId(String supplierId) {
		_supplierId = supplierId;
	}

	public String getBuyNumberPrefix() {
		return _buyNumberPrefix;
	}

	public void setBuyNumberPrefix(String buyNumberPrefix) {
		_buyNumberPrefix = buyNumberPrefix;
	}

	public String getSellNumberPrefix() {
		return _sellNumberPrefix;
	}

	public void setSellNumberPrefix(String sellNumberPrefix) {
		_sellNumberPrefix = sellNumberPrefix;
	}

	public boolean getCallSuccess() {
		return _callSuccess;
	}

	public boolean isCallSuccess() {
		return _callSuccess;
	}

	public void setCallSuccess(boolean callSuccess) {
		_callSuccess = callSuccess;
	}

	public float getBuyCharge() {
		return _buyCharge;
	}

	public void setBuyCharge(float buyCharge) {
		_buyCharge = buyCharge;
	}

	public int getEventTimestamp() {
		return _eventTimestamp;
	}

	public void setEventTimestamp(int eventTimestamp) {
		_eventTimestamp = eventTimestamp;
	}

	public int getRated() {
		return _rated;
	}

	public void setRated(int rated) {
		_rated = rated;
	}

	public String getTieredTariffName() {
		return _tieredTariffName;
	}

	public void setTieredTariffName(String tieredTariffName) {
		_tieredTariffName = tieredTariffName;
	}

	public int getLoggedByInterimPacket() {
		return _loggedByInterimPacket;
	}

	public void setLoggedByInterimPacket(int loggedByInterimPacket) {
		_loggedByInterimPacket = loggedByInterimPacket;
	}

	public String getNasPortId() {
		return _nasPortId;
	}

	public void setNasPortId(String nasPortId) {
		_nasPortId = nasPortId;
	}

	public int getAuthoritative() {
		return _authoritative;
	}

	public void setAuthoritative(int authoritative) {
		_authoritative = authoritative;
	}

	public String getPdfId() {
		return _pdfId;
	}

	public void setPdfId(String pdfId) {
		_pdfId = pdfId;
	}

	public String getSdfID() {
		return _sdfID;
	}

	public void setSdfID(String sdfID) {
		_sdfID = sdfID;
	}

	public String getCugId() {
		return _cugId;
	}

	public void setCugId(String cugId) {
		_cugId = cugId;
	}

	public int getVolumeQuotaLog() {
		return _volumeQuotaLog;
	}

	public void setVolumeQuotaLog(int volumeQuotaLog) {
		_volumeQuotaLog = volumeQuotaLog;
	}

	public String getNasLocation() {
		return _nasLocation;
	}

	public void setNasLocation(String nasLocation) {
		_nasLocation = nasLocation;
	}

	public float getAcctPacketsIn() {
		return _acctPacketsIn;
	}

	public void setAcctPacketsIn(float acctPacketsIn) {
		_acctPacketsIn = acctPacketsIn;
	}

	public float getAcctPacketsOut() {
		return _acctPacketsOut;
	}

	public void setAcctPacketsOut(float acctPacketsOut) {
		_acctPacketsOut = acctPacketsOut;
	}

	public String getAcctMultiSessionId() {
		return _acctMultiSessionId;
	}

	public void setAcctMultiSessionId(String acctMultiSessionId) {
		_acctMultiSessionId = acctMultiSessionId;
	}

	public String getCustomField1() {
		return _customField1;
	}

	public void setCustomField1(String customField1) {
		_customField1 = customField1;
	}

	public String getCustomField2() {
		return _customField2;
	}

	public void setCustomField2(String customField2) {
		_customField2 = customField2;
	}

	public String getCustomField3() {
		return _customField3;
	}

	public void setCustomField3(String customField3) {
		_customField3 = customField3;
	}

	public String getCustomField4() {
		return _customField4;
	}

	public void setCustomField4(String customField4) {
		_customField4 = customField4;
	}

	public String getCustomField5() {
		return _customField5;
	}

	public void setCustomField5(String customField5) {
		_customField5 = customField5;
	}

	public String getCustomField6() {
		return _customField6;
	}

	public void setCustomField6(String customField6) {
		_customField6 = customField6;
	}

	public String getCustomField7() {
		return _customField7;
	}

	public void setCustomField7(String customField7) {
		_customField7 = customField7;
	}

	public String getCustomField8() {
		return _customField8;
	}

	public void setCustomField8(String customField8) {
		_customField8 = customField8;
	}

	public String getCustomField9() {
		return _customField9;
	}

	public void setCustomField9(String customField9) {
		_customField9 = customField9;
	}

	public String getCustomField10() {
		return _customField10;
	}

	public void setCustomField10(String customField10) {
		_customField10 = customField10;
	}

	public String getFramedInterfaceId() {
		return _framedInterfaceId;
	}

	public void setFramedInterfaceId(String framedInterfaceId) {
		_framedInterfaceId = framedInterfaceId;
	}

	public String getFramedIPv6Prefix() {
		return _framedIPv6Prefix;
	}

	public void setFramedIPv6Prefix(String framedIPv6Prefix) {
		_framedIPv6Prefix = framedIPv6Prefix;
	}

	public String getBankDeducted() {
		return _bankDeducted;
	}

	public void setBankDeducted(String bankDeducted) {
		_bankDeducted = bankDeducted;
	}

	public String getSharedBankDeducted() {
		return _sharedBankDeducted;
	}

	public void setSharedBankDeducted(String sharedBankDeducted) {
		_sharedBankDeducted = sharedBankDeducted;
	}

	public int getServiceidentifier() {
		return _serviceidentifier;
	}

	public void setServiceidentifier(int serviceidentifier) {
		_serviceidentifier = serviceidentifier;
	}

	public int getRatinggroupidentifier() {
		return _ratinggroupidentifier;
	}

	public void setRatinggroupidentifier(int ratinggroupidentifier) {
		_ratinggroupidentifier = ratinggroupidentifier;
	}

	public int getRerated() {
		return _rerated;
	}

	public void setRerated(int rerated) {
		_rerated = rerated;
	}

	public int getApplicationId() {
		return _applicationId;
	}

	public void setApplicationId(int applicationId) {
		_applicationId = applicationId;
	}

	public int getConnectFee() {
		return _connectFee;
	}

	public void setConnectFee(int connectFee) {
		_connectFee = connectFee;
	}

	public long getAcctTotalOctets() {
		return _acctTotalOctets;
	}

	public void setAcctTotalOctets(long acctTotalOctets) {
		_acctTotalOctets = acctTotalOctets;
	}

	public String getECI() {
		return _ECI;
	}

	public void setECI(String ECI) {
		_ECI = ECI;
	}

	public String getOriginatingPartyAddress() {
		return _originatingPartyAddress;
	}

	public void setOriginatingPartyAddress(String originatingPartyAddress) {
		_originatingPartyAddress = originatingPartyAddress;
	}

	public String getDestinationPartyAddress() {
		return _destinationPartyAddress;
	}

	public void setDestinationPartyAddress(String destinationPartyAddress) {
		_destinationPartyAddress = destinationPartyAddress;
	}

	public String getNumberPrefix() {
		return _numberPrefix;
	}

	public void setNumberPrefix(String numberPrefix) {
		_numberPrefix = numberPrefix;
	}

	public String getChargelabel() {
		return _chargelabel;
	}

	public void setChargelabel(String chargelabel) {
		_chargelabel = chargelabel;
	}

	private String _alepoEdrId;
	private String _parentSessionId;
	private String _nasIdentifier;
	private int _nasPort;
	private String _acctSessionId;
	private int _acctStatusType;
	private int _acctTimeMark;
	private Date _acctDate;
	private String _userId;
	private int _acctAuthentic;
	private int _ispService;
	private int _serviceType;
	private int _framedProtocol;
	private int _framedCompression;
	private long _framedAddress;
	private int _loginService;
	private int _loginHost;
	private int _acctDelayTime;
	private int _acctSessionTime;
	private double _acctInputOctets;
	private double _acctOutputOctets;
	private int _nasPortType;
	private int _acctTerminateCause;
	private String _callerId;
	private int _callLeg;
	private String _calledStationId;
	private String _originalUserId;
	private float _acctCharge;
	private int _timeCharged;
	private long _bytesCharged;
	private float _dollarBankDeducted;
	private int _timeBankDeducted;
	private int _kbBankDeducted;
	private String _userName;
	private int _usageSectionCode;
	private String _supplierId;
	private String _buyNumberPrefix;
	private String _sellNumberPrefix;
	private boolean _callSuccess;
	private float _buyCharge;
	private int _eventTimestamp;
	private int _rated;
	private String _tieredTariffName;
	private int _loggedByInterimPacket;
	private String _nasPortId;
	private int _authoritative;
	private String _pdfId;
	private String _sdfID;
	private String _cugId;
	private int _volumeQuotaLog;
	private String _nasLocation;
	private float _acctPacketsIn;
	private float _acctPacketsOut;
	private String _acctMultiSessionId;
	private String _customField1;
	private String _customField2;
	private String _customField3;
	private String _customField4;
	private String _customField5;
	private String _customField6;
	private String _customField7;
	private String _customField8;
	private String _customField9;
	private String _customField10;
	private String _framedInterfaceId;
	private String _framedIPv6Prefix;
	private String _bankDeducted;
	private String _sharedBankDeducted;
	private int _serviceidentifier;
	private int _ratinggroupidentifier;
	private int _rerated;
	private int _applicationId;
	private int _connectFee;
	private long _acctTotalOctets;

	private String _ECI;

	private String _originatingPartyAddress;
	private String _destinationPartyAddress;
	private String _numberPrefix;
	private String _chargelabel;

}