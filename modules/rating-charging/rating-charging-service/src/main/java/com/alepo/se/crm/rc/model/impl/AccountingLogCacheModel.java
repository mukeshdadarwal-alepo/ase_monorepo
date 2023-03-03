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

package com.alepo.se.crm.rc.model.impl;

import com.alepo.se.crm.rc.model.AccountingLog;
import com.alepo.se.crm.rc.service.persistence.AccountingLogPK;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing AccountingLog in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class AccountingLogCacheModel
	implements CacheModel<AccountingLog>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof AccountingLogCacheModel)) {
			return false;
		}

		AccountingLogCacheModel accountingLogCacheModel =
			(AccountingLogCacheModel)object;

		if (accountingLogPK.equals(accountingLogCacheModel.accountingLogPK)) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, accountingLogPK);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(159);

		sb.append("{alepoEdrId=");
		sb.append(alepoEdrId);
		sb.append(", parentSessionId=");
		sb.append(parentSessionId);
		sb.append(", nasIdentifier=");
		sb.append(nasIdentifier);
		sb.append(", nasPort=");
		sb.append(nasPort);
		sb.append(", acctSessionId=");
		sb.append(acctSessionId);
		sb.append(", acctStatusType=");
		sb.append(acctStatusType);
		sb.append(", acctTimeMark=");
		sb.append(acctTimeMark);
		sb.append(", acctDate=");
		sb.append(acctDate);
		sb.append(", userId=");
		sb.append(userId);
		sb.append(", acctAuthentic=");
		sb.append(acctAuthentic);
		sb.append(", ispService=");
		sb.append(ispService);
		sb.append(", serviceType=");
		sb.append(serviceType);
		sb.append(", framedProtocol=");
		sb.append(framedProtocol);
		sb.append(", framedCompression=");
		sb.append(framedCompression);
		sb.append(", framedAddress=");
		sb.append(framedAddress);
		sb.append(", loginService=");
		sb.append(loginService);
		sb.append(", loginHost=");
		sb.append(loginHost);
		sb.append(", acctDelayTime=");
		sb.append(acctDelayTime);
		sb.append(", acctSessionTime=");
		sb.append(acctSessionTime);
		sb.append(", acctInputOctets=");
		sb.append(acctInputOctets);
		sb.append(", acctOutputOctets=");
		sb.append(acctOutputOctets);
		sb.append(", nasPortType=");
		sb.append(nasPortType);
		sb.append(", acctTerminateCause=");
		sb.append(acctTerminateCause);
		sb.append(", callerId=");
		sb.append(callerId);
		sb.append(", callLeg=");
		sb.append(callLeg);
		sb.append(", calledStationId=");
		sb.append(calledStationId);
		sb.append(", originalUserId=");
		sb.append(originalUserId);
		sb.append(", acctCharge=");
		sb.append(acctCharge);
		sb.append(", timeCharged=");
		sb.append(timeCharged);
		sb.append(", bytesCharged=");
		sb.append(bytesCharged);
		sb.append(", dollarBankDeducted=");
		sb.append(dollarBankDeducted);
		sb.append(", timeBankDeducted=");
		sb.append(timeBankDeducted);
		sb.append(", kbBankDeducted=");
		sb.append(kbBankDeducted);
		sb.append(", userName=");
		sb.append(userName);
		sb.append(", usageSectionCode=");
		sb.append(usageSectionCode);
		sb.append(", supplierId=");
		sb.append(supplierId);
		sb.append(", buyNumberPrefix=");
		sb.append(buyNumberPrefix);
		sb.append(", sellNumberPrefix=");
		sb.append(sellNumberPrefix);
		sb.append(", callSuccess=");
		sb.append(callSuccess);
		sb.append(", buyCharge=");
		sb.append(buyCharge);
		sb.append(", eventTimestamp=");
		sb.append(eventTimestamp);
		sb.append(", rated=");
		sb.append(rated);
		sb.append(", tieredTariffName=");
		sb.append(tieredTariffName);
		sb.append(", loggedByInterimPacket=");
		sb.append(loggedByInterimPacket);
		sb.append(", nasPortId=");
		sb.append(nasPortId);
		sb.append(", authoritative=");
		sb.append(authoritative);
		sb.append(", pdfId=");
		sb.append(pdfId);
		sb.append(", sdfID=");
		sb.append(sdfID);
		sb.append(", cugId=");
		sb.append(cugId);
		sb.append(", volumeQuotaLog=");
		sb.append(volumeQuotaLog);
		sb.append(", nasLocation=");
		sb.append(nasLocation);
		sb.append(", acctPacketsIn=");
		sb.append(acctPacketsIn);
		sb.append(", acctPacketsOut=");
		sb.append(acctPacketsOut);
		sb.append(", acctMultiSessionId=");
		sb.append(acctMultiSessionId);
		sb.append(", customField1=");
		sb.append(customField1);
		sb.append(", customField2=");
		sb.append(customField2);
		sb.append(", customField3=");
		sb.append(customField3);
		sb.append(", customField4=");
		sb.append(customField4);
		sb.append(", customField5=");
		sb.append(customField5);
		sb.append(", customField6=");
		sb.append(customField6);
		sb.append(", customField7=");
		sb.append(customField7);
		sb.append(", customField8=");
		sb.append(customField8);
		sb.append(", customField9=");
		sb.append(customField9);
		sb.append(", customField10=");
		sb.append(customField10);
		sb.append(", framedInterfaceId=");
		sb.append(framedInterfaceId);
		sb.append(", framedIPv6Prefix=");
		sb.append(framedIPv6Prefix);
		sb.append(", bankDeducted=");
		sb.append(bankDeducted);
		sb.append(", sharedBankDeducted=");
		sb.append(sharedBankDeducted);
		sb.append(", serviceidentifier=");
		sb.append(serviceidentifier);
		sb.append(", ratinggroupidentifier=");
		sb.append(ratinggroupidentifier);
		sb.append(", rerated=");
		sb.append(rerated);
		sb.append(", applicationId=");
		sb.append(applicationId);
		sb.append(", connectFee=");
		sb.append(connectFee);
		sb.append(", acctTotalOctets=");
		sb.append(acctTotalOctets);
		sb.append(", ECI=");
		sb.append(ECI);
		sb.append(", originatingPartyAddress=");
		sb.append(originatingPartyAddress);
		sb.append(", destinationPartyAddress=");
		sb.append(destinationPartyAddress);
		sb.append(", numberPrefix=");
		sb.append(numberPrefix);
		sb.append(", chargelabel=");
		sb.append(chargelabel);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public AccountingLog toEntityModel() {
		AccountingLogImpl accountingLogImpl = new AccountingLogImpl();

		if (alepoEdrId == null) {
			accountingLogImpl.setAlepoEdrId("");
		}
		else {
			accountingLogImpl.setAlepoEdrId(alepoEdrId);
		}

		if (parentSessionId == null) {
			accountingLogImpl.setParentSessionId("");
		}
		else {
			accountingLogImpl.setParentSessionId(parentSessionId);
		}

		if (nasIdentifier == null) {
			accountingLogImpl.setNasIdentifier("");
		}
		else {
			accountingLogImpl.setNasIdentifier(nasIdentifier);
		}

		accountingLogImpl.setNasPort(nasPort);

		if (acctSessionId == null) {
			accountingLogImpl.setAcctSessionId("");
		}
		else {
			accountingLogImpl.setAcctSessionId(acctSessionId);
		}

		accountingLogImpl.setAcctStatusType(acctStatusType);
		accountingLogImpl.setAcctTimeMark(acctTimeMark);

		if (acctDate == Long.MIN_VALUE) {
			accountingLogImpl.setAcctDate(null);
		}
		else {
			accountingLogImpl.setAcctDate(new Date(acctDate));
		}

		if (userId == null) {
			accountingLogImpl.setUserId("");
		}
		else {
			accountingLogImpl.setUserId(userId);
		}

		accountingLogImpl.setAcctAuthentic(acctAuthentic);
		accountingLogImpl.setIspService(ispService);
		accountingLogImpl.setServiceType(serviceType);
		accountingLogImpl.setFramedProtocol(framedProtocol);
		accountingLogImpl.setFramedCompression(framedCompression);
		accountingLogImpl.setFramedAddress(framedAddress);
		accountingLogImpl.setLoginService(loginService);
		accountingLogImpl.setLoginHost(loginHost);
		accountingLogImpl.setAcctDelayTime(acctDelayTime);
		accountingLogImpl.setAcctSessionTime(acctSessionTime);
		accountingLogImpl.setAcctInputOctets(acctInputOctets);
		accountingLogImpl.setAcctOutputOctets(acctOutputOctets);
		accountingLogImpl.setNasPortType(nasPortType);
		accountingLogImpl.setAcctTerminateCause(acctTerminateCause);

		if (callerId == null) {
			accountingLogImpl.setCallerId("");
		}
		else {
			accountingLogImpl.setCallerId(callerId);
		}

		accountingLogImpl.setCallLeg(callLeg);

		if (calledStationId == null) {
			accountingLogImpl.setCalledStationId("");
		}
		else {
			accountingLogImpl.setCalledStationId(calledStationId);
		}

		if (originalUserId == null) {
			accountingLogImpl.setOriginalUserId("");
		}
		else {
			accountingLogImpl.setOriginalUserId(originalUserId);
		}

		accountingLogImpl.setAcctCharge(acctCharge);
		accountingLogImpl.setTimeCharged(timeCharged);
		accountingLogImpl.setBytesCharged(bytesCharged);
		accountingLogImpl.setDollarBankDeducted(dollarBankDeducted);
		accountingLogImpl.setTimeBankDeducted(timeBankDeducted);
		accountingLogImpl.setKbBankDeducted(kbBankDeducted);

		if (userName == null) {
			accountingLogImpl.setUserName("");
		}
		else {
			accountingLogImpl.setUserName(userName);
		}

		accountingLogImpl.setUsageSectionCode(usageSectionCode);

		if (supplierId == null) {
			accountingLogImpl.setSupplierId("");
		}
		else {
			accountingLogImpl.setSupplierId(supplierId);
		}

		if (buyNumberPrefix == null) {
			accountingLogImpl.setBuyNumberPrefix("");
		}
		else {
			accountingLogImpl.setBuyNumberPrefix(buyNumberPrefix);
		}

		if (sellNumberPrefix == null) {
			accountingLogImpl.setSellNumberPrefix("");
		}
		else {
			accountingLogImpl.setSellNumberPrefix(sellNumberPrefix);
		}

		accountingLogImpl.setCallSuccess(callSuccess);
		accountingLogImpl.setBuyCharge(buyCharge);
		accountingLogImpl.setEventTimestamp(eventTimestamp);
		accountingLogImpl.setRated(rated);

		if (tieredTariffName == null) {
			accountingLogImpl.setTieredTariffName("");
		}
		else {
			accountingLogImpl.setTieredTariffName(tieredTariffName);
		}

		accountingLogImpl.setLoggedByInterimPacket(loggedByInterimPacket);

		if (nasPortId == null) {
			accountingLogImpl.setNasPortId("");
		}
		else {
			accountingLogImpl.setNasPortId(nasPortId);
		}

		accountingLogImpl.setAuthoritative(authoritative);

		if (pdfId == null) {
			accountingLogImpl.setPdfId("");
		}
		else {
			accountingLogImpl.setPdfId(pdfId);
		}

		if (sdfID == null) {
			accountingLogImpl.setSdfID("");
		}
		else {
			accountingLogImpl.setSdfID(sdfID);
		}

		if (cugId == null) {
			accountingLogImpl.setCugId("");
		}
		else {
			accountingLogImpl.setCugId(cugId);
		}

		accountingLogImpl.setVolumeQuotaLog(volumeQuotaLog);

		if (nasLocation == null) {
			accountingLogImpl.setNasLocation("");
		}
		else {
			accountingLogImpl.setNasLocation(nasLocation);
		}

		accountingLogImpl.setAcctPacketsIn(acctPacketsIn);
		accountingLogImpl.setAcctPacketsOut(acctPacketsOut);

		if (acctMultiSessionId == null) {
			accountingLogImpl.setAcctMultiSessionId("");
		}
		else {
			accountingLogImpl.setAcctMultiSessionId(acctMultiSessionId);
		}

		if (customField1 == null) {
			accountingLogImpl.setCustomField1("");
		}
		else {
			accountingLogImpl.setCustomField1(customField1);
		}

		if (customField2 == null) {
			accountingLogImpl.setCustomField2("");
		}
		else {
			accountingLogImpl.setCustomField2(customField2);
		}

		if (customField3 == null) {
			accountingLogImpl.setCustomField3("");
		}
		else {
			accountingLogImpl.setCustomField3(customField3);
		}

		if (customField4 == null) {
			accountingLogImpl.setCustomField4("");
		}
		else {
			accountingLogImpl.setCustomField4(customField4);
		}

		if (customField5 == null) {
			accountingLogImpl.setCustomField5("");
		}
		else {
			accountingLogImpl.setCustomField5(customField5);
		}

		if (customField6 == null) {
			accountingLogImpl.setCustomField6("");
		}
		else {
			accountingLogImpl.setCustomField6(customField6);
		}

		if (customField7 == null) {
			accountingLogImpl.setCustomField7("");
		}
		else {
			accountingLogImpl.setCustomField7(customField7);
		}

		if (customField8 == null) {
			accountingLogImpl.setCustomField8("");
		}
		else {
			accountingLogImpl.setCustomField8(customField8);
		}

		if (customField9 == null) {
			accountingLogImpl.setCustomField9("");
		}
		else {
			accountingLogImpl.setCustomField9(customField9);
		}

		if (customField10 == null) {
			accountingLogImpl.setCustomField10("");
		}
		else {
			accountingLogImpl.setCustomField10(customField10);
		}

		if (framedInterfaceId == null) {
			accountingLogImpl.setFramedInterfaceId("");
		}
		else {
			accountingLogImpl.setFramedInterfaceId(framedInterfaceId);
		}

		if (framedIPv6Prefix == null) {
			accountingLogImpl.setFramedIPv6Prefix("");
		}
		else {
			accountingLogImpl.setFramedIPv6Prefix(framedIPv6Prefix);
		}

		if (bankDeducted == null) {
			accountingLogImpl.setBankDeducted("");
		}
		else {
			accountingLogImpl.setBankDeducted(bankDeducted);
		}

		if (sharedBankDeducted == null) {
			accountingLogImpl.setSharedBankDeducted("");
		}
		else {
			accountingLogImpl.setSharedBankDeducted(sharedBankDeducted);
		}

		accountingLogImpl.setServiceidentifier(serviceidentifier);
		accountingLogImpl.setRatinggroupidentifier(ratinggroupidentifier);
		accountingLogImpl.setRerated(rerated);
		accountingLogImpl.setApplicationId(applicationId);
		accountingLogImpl.setConnectFee(connectFee);
		accountingLogImpl.setAcctTotalOctets(acctTotalOctets);

		if (ECI == null) {
			accountingLogImpl.setECI("");
		}
		else {
			accountingLogImpl.setECI(ECI);
		}

		if (originatingPartyAddress == null) {
			accountingLogImpl.setOriginatingPartyAddress("");
		}
		else {
			accountingLogImpl.setOriginatingPartyAddress(
				originatingPartyAddress);
		}

		if (destinationPartyAddress == null) {
			accountingLogImpl.setDestinationPartyAddress("");
		}
		else {
			accountingLogImpl.setDestinationPartyAddress(
				destinationPartyAddress);
		}

		if (numberPrefix == null) {
			accountingLogImpl.setNumberPrefix("");
		}
		else {
			accountingLogImpl.setNumberPrefix(numberPrefix);
		}

		if (chargelabel == null) {
			accountingLogImpl.setChargelabel("");
		}
		else {
			accountingLogImpl.setChargelabel(chargelabel);
		}

		accountingLogImpl.resetOriginalValues();

		return accountingLogImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		alepoEdrId = objectInput.readUTF();
		parentSessionId = objectInput.readUTF();
		nasIdentifier = objectInput.readUTF();

		nasPort = objectInput.readInt();
		acctSessionId = objectInput.readUTF();

		acctStatusType = objectInput.readInt();

		acctTimeMark = objectInput.readInt();
		acctDate = objectInput.readLong();
		userId = objectInput.readUTF();

		acctAuthentic = objectInput.readInt();

		ispService = objectInput.readInt();

		serviceType = objectInput.readInt();

		framedProtocol = objectInput.readInt();

		framedCompression = objectInput.readInt();

		framedAddress = objectInput.readLong();

		loginService = objectInput.readInt();

		loginHost = objectInput.readInt();

		acctDelayTime = objectInput.readInt();

		acctSessionTime = objectInput.readInt();

		acctInputOctets = objectInput.readDouble();

		acctOutputOctets = objectInput.readDouble();

		nasPortType = objectInput.readInt();

		acctTerminateCause = objectInput.readInt();
		callerId = objectInput.readUTF();

		callLeg = objectInput.readInt();
		calledStationId = objectInput.readUTF();
		originalUserId = objectInput.readUTF();

		acctCharge = objectInput.readFloat();

		timeCharged = objectInput.readInt();

		bytesCharged = objectInput.readLong();

		dollarBankDeducted = objectInput.readFloat();

		timeBankDeducted = objectInput.readInt();

		kbBankDeducted = objectInput.readInt();
		userName = objectInput.readUTF();

		usageSectionCode = objectInput.readInt();
		supplierId = objectInput.readUTF();
		buyNumberPrefix = objectInput.readUTF();
		sellNumberPrefix = objectInput.readUTF();

		callSuccess = objectInput.readBoolean();

		buyCharge = objectInput.readFloat();

		eventTimestamp = objectInput.readInt();

		rated = objectInput.readInt();
		tieredTariffName = objectInput.readUTF();

		loggedByInterimPacket = objectInput.readInt();
		nasPortId = objectInput.readUTF();

		authoritative = objectInput.readInt();
		pdfId = objectInput.readUTF();
		sdfID = objectInput.readUTF();
		cugId = objectInput.readUTF();

		volumeQuotaLog = objectInput.readInt();
		nasLocation = objectInput.readUTF();

		acctPacketsIn = objectInput.readFloat();

		acctPacketsOut = objectInput.readFloat();
		acctMultiSessionId = objectInput.readUTF();
		customField1 = objectInput.readUTF();
		customField2 = objectInput.readUTF();
		customField3 = objectInput.readUTF();
		customField4 = objectInput.readUTF();
		customField5 = objectInput.readUTF();
		customField6 = objectInput.readUTF();
		customField7 = objectInput.readUTF();
		customField8 = objectInput.readUTF();
		customField9 = objectInput.readUTF();
		customField10 = objectInput.readUTF();
		framedInterfaceId = objectInput.readUTF();
		framedIPv6Prefix = objectInput.readUTF();
		bankDeducted = objectInput.readUTF();
		sharedBankDeducted = objectInput.readUTF();

		serviceidentifier = objectInput.readInt();

		ratinggroupidentifier = objectInput.readInt();

		rerated = objectInput.readInt();

		applicationId = objectInput.readInt();

		connectFee = objectInput.readInt();

		acctTotalOctets = objectInput.readLong();
		ECI = objectInput.readUTF();
		originatingPartyAddress = objectInput.readUTF();
		destinationPartyAddress = objectInput.readUTF();
		numberPrefix = objectInput.readUTF();
		chargelabel = objectInput.readUTF();

		accountingLogPK = new AccountingLogPK(
			alepoEdrId, acctTimeMark, authoritative);
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		if (alepoEdrId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(alepoEdrId);
		}

		if (parentSessionId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(parentSessionId);
		}

		if (nasIdentifier == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(nasIdentifier);
		}

		objectOutput.writeInt(nasPort);

		if (acctSessionId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(acctSessionId);
		}

		objectOutput.writeInt(acctStatusType);

		objectOutput.writeInt(acctTimeMark);
		objectOutput.writeLong(acctDate);

		if (userId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(userId);
		}

		objectOutput.writeInt(acctAuthentic);

		objectOutput.writeInt(ispService);

		objectOutput.writeInt(serviceType);

		objectOutput.writeInt(framedProtocol);

		objectOutput.writeInt(framedCompression);

		objectOutput.writeLong(framedAddress);

		objectOutput.writeInt(loginService);

		objectOutput.writeInt(loginHost);

		objectOutput.writeInt(acctDelayTime);

		objectOutput.writeInt(acctSessionTime);

		objectOutput.writeDouble(acctInputOctets);

		objectOutput.writeDouble(acctOutputOctets);

		objectOutput.writeInt(nasPortType);

		objectOutput.writeInt(acctTerminateCause);

		if (callerId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(callerId);
		}

		objectOutput.writeInt(callLeg);

		if (calledStationId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(calledStationId);
		}

		if (originalUserId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(originalUserId);
		}

		objectOutput.writeFloat(acctCharge);

		objectOutput.writeInt(timeCharged);

		objectOutput.writeLong(bytesCharged);

		objectOutput.writeFloat(dollarBankDeducted);

		objectOutput.writeInt(timeBankDeducted);

		objectOutput.writeInt(kbBankDeducted);

		if (userName == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(userName);
		}

		objectOutput.writeInt(usageSectionCode);

		if (supplierId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(supplierId);
		}

		if (buyNumberPrefix == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(buyNumberPrefix);
		}

		if (sellNumberPrefix == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(sellNumberPrefix);
		}

		objectOutput.writeBoolean(callSuccess);

		objectOutput.writeFloat(buyCharge);

		objectOutput.writeInt(eventTimestamp);

		objectOutput.writeInt(rated);

		if (tieredTariffName == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(tieredTariffName);
		}

		objectOutput.writeInt(loggedByInterimPacket);

		if (nasPortId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(nasPortId);
		}

		objectOutput.writeInt(authoritative);

		if (pdfId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(pdfId);
		}

		if (sdfID == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(sdfID);
		}

		if (cugId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(cugId);
		}

		objectOutput.writeInt(volumeQuotaLog);

		if (nasLocation == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(nasLocation);
		}

		objectOutput.writeFloat(acctPacketsIn);

		objectOutput.writeFloat(acctPacketsOut);

		if (acctMultiSessionId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(acctMultiSessionId);
		}

		if (customField1 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(customField1);
		}

		if (customField2 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(customField2);
		}

		if (customField3 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(customField3);
		}

		if (customField4 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(customField4);
		}

		if (customField5 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(customField5);
		}

		if (customField6 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(customField6);
		}

		if (customField7 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(customField7);
		}

		if (customField8 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(customField8);
		}

		if (customField9 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(customField9);
		}

		if (customField10 == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(customField10);
		}

		if (framedInterfaceId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(framedInterfaceId);
		}

		if (framedIPv6Prefix == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(framedIPv6Prefix);
		}

		if (bankDeducted == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(bankDeducted);
		}

		if (sharedBankDeducted == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(sharedBankDeducted);
		}

		objectOutput.writeInt(serviceidentifier);

		objectOutput.writeInt(ratinggroupidentifier);

		objectOutput.writeInt(rerated);

		objectOutput.writeInt(applicationId);

		objectOutput.writeInt(connectFee);

		objectOutput.writeLong(acctTotalOctets);

		if (ECI == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(ECI);
		}

		if (originatingPartyAddress == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(originatingPartyAddress);
		}

		if (destinationPartyAddress == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(destinationPartyAddress);
		}

		if (numberPrefix == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(numberPrefix);
		}

		if (chargelabel == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(chargelabel);
		}
	}

	public String alepoEdrId;
	public String parentSessionId;
	public String nasIdentifier;
	public int nasPort;
	public String acctSessionId;
	public int acctStatusType;
	public int acctTimeMark;
	public long acctDate;
	public String userId;
	public int acctAuthentic;
	public int ispService;
	public int serviceType;
	public int framedProtocol;
	public int framedCompression;
	public long framedAddress;
	public int loginService;
	public int loginHost;
	public int acctDelayTime;
	public int acctSessionTime;
	public double acctInputOctets;
	public double acctOutputOctets;
	public int nasPortType;
	public int acctTerminateCause;
	public String callerId;
	public int callLeg;
	public String calledStationId;
	public String originalUserId;
	public float acctCharge;
	public int timeCharged;
	public long bytesCharged;
	public float dollarBankDeducted;
	public int timeBankDeducted;
	public int kbBankDeducted;
	public String userName;
	public int usageSectionCode;
	public String supplierId;
	public String buyNumberPrefix;
	public String sellNumberPrefix;
	public boolean callSuccess;
	public float buyCharge;
	public int eventTimestamp;
	public int rated;
	public String tieredTariffName;
	public int loggedByInterimPacket;
	public String nasPortId;
	public int authoritative;
	public String pdfId;
	public String sdfID;
	public String cugId;
	public int volumeQuotaLog;
	public String nasLocation;
	public float acctPacketsIn;
	public float acctPacketsOut;
	public String acctMultiSessionId;
	public String customField1;
	public String customField2;
	public String customField3;
	public String customField4;
	public String customField5;
	public String customField6;
	public String customField7;
	public String customField8;
	public String customField9;
	public String customField10;
	public String framedInterfaceId;
	public String framedIPv6Prefix;
	public String bankDeducted;
	public String sharedBankDeducted;
	public int serviceidentifier;
	public int ratinggroupidentifier;
	public int rerated;
	public int applicationId;
	public int connectFee;
	public long acctTotalOctets;

	public String ECI;

	public String originatingPartyAddress;
	public String destinationPartyAddress;
	public String numberPrefix;
	public String chargelabel;
	public transient AccountingLogPK accountingLogPK;

}