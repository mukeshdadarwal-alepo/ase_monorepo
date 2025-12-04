package com.alepo.se.crm.subscriber.pojo;

import java.util.Date;

/**
 * The RefillBank class serves as a container for managing service identifiers
 * related to refilling operations.
 *
 * This class provides methods to set and retrieve service identifier names and
 * values, which are crucial for tracking and processing refill transactions
 * within a service-oriented system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class RefillBank {

	private double balance = 0;
	private double creditLimit = 0;
	private int isUnlimited = 0;
	private String validityUnit = "seconds";
	private long validity = 0;
	private long subscriptionIndex;
	private String crmSystemId;
	private long servicesTransactionIndex;
	private String bankName;
	private Date contexDate;
	private boolean maxValidity = true;
	private String serviceIdentifierName;
	private String serviceIdentifierValue;
	private Date fixedStartDate;
	private Date fixedValidityDate;
	private String features;
	private int priorityLevel;
	private int validityDays;
	private String pcOfferName;

	/**
	 * Retrieves the service identifier's name for this RefillBank instance. The
	 * name provides a human-readable identifier for the service and can be used in
	 * user interfaces. If no name has been set, this method may return null or a
	 * default name.
	 *
	 * @return The current name of the service identifier.
	 *
	 * @AIGeneratedComment.
	 */
	public String getServiceIdentifierName() {
		return serviceIdentifierName;
	}

	/**
	 * Sets the name of the service identifier for this RefillBank instance. The
	 * service identifier name is a human-readable name that corresponds to the
	 * service provided. This name is used for display purposes and may also be used
	 * in logs or reports.
	 *
	 * @param serviceIdentifierName The name to be set for the service identifier.
	 *
	 * @AIGeneratedComment.
	 */
	public void setServiceIdentifierName(String serviceIdentifierName) {
		this.serviceIdentifierName = serviceIdentifierName;
	}

	/**
	 * Retrieves the service identifier's value for this RefillBank instance. The
	 * service identifier value is used to uniquely identify a service within the
	 * refill system. If no value has been set, this method may return null or a
	 * default identifier.
	 *
	 * @return The current value of the service identifier.
	 *
	 * @AIGeneratedComment.
	 */
	public String getServiceIdentifierValue() {
		return serviceIdentifierValue;
	}

	/**
	 * Sets the service identifier value for the account. This identifier can be
	 * used to associate the account with a specific service or account type.
	 *
	 * @param serviceIdentifierValue The service identifier to set.
	 *
	 * @AIGeneratedComment.
	 */
	public void setServiceIdentifierValue(String serviceIdentifierValue) {
		this.serviceIdentifierValue = serviceIdentifierValue;
	}

	/**
	 * Checks if the account has maximum validity. This status can be used to
	 * determine if the account is subject to certain expiration policies.
	 *
	 * @return True if the account has maximum validity, false otherwise.
	 *
	 * @AIGeneratedComment.
	 */
	public boolean isMaxValidity() {
		return maxValidity;
	}

	/**
	 * Sets the maximum validity status for the account. This flag indicates whether
	 * the account has maximum validity, which may affect account expiration
	 * policies.
	 *
	 * @param maxValidity The maximum validity status to set.
	 *
	 * @AIGeneratedComment.
	 */
	public void setMaxValidity(boolean maxValidity) {
		this.maxValidity = maxValidity;
	}

	/**
	 * Retrieves the name of the bank associated with the account. The bank name is
	 * used to identify the financial institution managing the account.
	 *
	 * @return The name of the bank as a String.
	 *
	 * @AIGeneratedComment.
	 */
	public String getBankName() {
		return bankName;
	}

	/**
	 * Retrieves the context date associated with the account. This date could be
	 * used for various date-sensitive operations or calculations.
	 *
	 * @return The context date as a Date object.
	 *
	 * @AIGeneratedComment.
	 */
	public Date getContexDate() {
		return contexDate;
	}

	/**
	 * Sets the context date for the account to the provided date. The context date
	 * may be used for calculations such as interest accrual or determining account
	 * validity.
	 *
	 * @param contexDate The date to set as the context date.
	 *
	 * @AIGeneratedComment.
	 */
	public void setContexDate(Date contexDate) {
		this.contexDate = contexDate;
	}

	/**
	 * Sets the name of the bank to the provided value. This name is used to
	 * identify the financial institution managing the account.
	 *
	 * @param bankName The name of the bank to set.
	 *
	 * @AIGeneratedComment.
	 */
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	/**
	 * Retrieves the current balance of the account. This represents the amount of
	 * funds available in the account.
	 *
	 * @return The current account balance as a double.
	 *
	 * @AIGeneratedComment.
	 */
	public double getBalance() {
		return balance;
	}

	/**
	 * Sets the account balance to the specified value. The balance is the current
	 * amount of money in the account.
	 *
	 * @param balance The new balance to set for the account.
	 *
	 * @AIGeneratedComment.
	 */
	public void setBalance(double balance) {
		this.balance = balance;
	}

	/**
	 * Retrieves the credit limit for the account associated with this object. The
	 * credit limit is the maximum amount that the account holder can borrow.
	 *
	 * @return The credit limit as a double value.
	 *
	 * @AIGeneratedComment.
	 */
	public double getCreditLimit() {
		return creditLimit;
	}

	/**
	 * Sets the credit limit for this account. The credit limit is the maximum
	 * allowable credit that an account can have at any given time.
	 * 
	 * @param creditLimit The credit limit value to be set for the account.
	 *
	 * @AIGeneratedComment.
	 */
	public void setCreditLimit(double creditLimit) {
		this.creditLimit = creditLimit;
	}

	/**
	 * Retrieves the flag indicating whether this account or subscription has
	 * unlimited access. This method returns a value that signifies if the account
	 * or subscription is unlimited (1) or not (0).
	 * 
	 * @return The flag as an integer representing the unlimited access status.
	 *
	 * @AIGeneratedComment.
	 */
	public int getIsUnlimited() {
		return isUnlimited;
	}

	/**
	 * Sets the flag indicating whether this account or subscription has unlimited
	 * access. A value of 1 typically indicates unlimited access, whereas 0
	 * indicates that there are restrictions.
	 * 
	 * @param isUnlimited The flag value to be set indicating unlimited access
	 *                    status.
	 *
	 * @AIGeneratedComment.
	 */
	public void setIsUnlimited(int isUnlimited) {
		this.isUnlimited = isUnlimited;
	}

	/**
	 * Retrieves the unit of measurement for the validity period of this account or
	 * subscription. This can help to understand the scale of the validity value
	 * (e.g., days, months).
	 * 
	 * @return The unit of time as a string representing the validity period.
	 *
	 * @AIGeneratedComment.
	 */
	public String getValidityUnit() {
		return validityUnit;
	}

	/**
	 * Sets the unit of measurement for the validity period of this account or
	 * subscription. Validity units could be days, months, or any other agreed
	 * measure of time.
	 * 
	 * @param validityUnit The unit of time to be set for the validity period.
	 *
	 * @AIGeneratedComment.
	 */
	public void setValidityUnit(String validityUnit) {
		this.validityUnit = validityUnit;
	}

	/**
	 * Retrieves the validity period of this account or subscription. The validity
	 * period is the duration for which the account or subscription remains active
	 * before a renewal is needed.
	 * 
	 * @return The number of time units representing the validity period.
	 *
	 * @AIGeneratedComment.
	 */
	public long getValidity() {
		return validity;
	}

	/**
	 * Sets the validity period for this account or subscription. The validity
	 * defines the duration for which the account or subscription is active before
	 * renewal is required.
	 * 
	 * @param validity The number of time units for the validity period to be set.
	 *
	 * @AIGeneratedComment.
	 */
	public void setValidity(long validity) {
		this.validity = validity;
	}

	/**
	 * Retrieves the subscription index associated with this account. The
	 * subscription index is a unique numerical identifier for a subscription in the
	 * system.
	 * 
	 * @return The subscription index as a long value.
	 *
	 * @AIGeneratedComment.
	 */
	public long getSubscriptionIndex() {
		return subscriptionIndex;
	}

	/**
	 * Sets the subscription index for this account. The subscription index is a
	 * numerical value that uniquely identifies a subscription within the system.
	 * 
	 * @param subscriptionIndex The new subscription index to be set.
	 *
	 * @AIGeneratedComment.
	 */
	public void setSubscriptionIndex(long subscriptionIndex) {
		this.subscriptionIndex = subscriptionIndex;
	}

	/**
	 * Retrieves the CRM system identifier associated with this account. The CRM
	 * system ID is a unique identifier used to integrate with the Customer
	 * Relationship Management system.
	 * 
	 * @return The CRM system ID as a string.
	 *
	 * @AIGeneratedComment.
	 */
	public String getCrmSystemId() {
		return crmSystemId;
	}

	/**
	 * Sets the CRM system identifier for the entity.
	 *
	 * @param crmSystemId A string representing the CRM system identifier to be
	 *                    assigned to the entity.
	 *
	 * @AIGeneratedComment.
	 */
	public void setCrmSystemId(String crmSystemId) {
		this.crmSystemId = crmSystemId;
	}

	/**
	 * Retrieves the services transaction index associated with the entity.
	 *
	 * @return The long value representing the services transaction index.
	 *
	 * @AIGeneratedComment.
	 */
	public long getServicesTransactionIndex() {
		return servicesTransactionIndex;
	}

	/**
	 * Assigns a unique transaction index for services related to the entity.
	 *
	 * @param servicesTransactionIndex A long value that represents the transaction
	 *                                 index to be set.
	 *
	 * @AIGeneratedComment.
	 */
	public void setServicesTransactionIndex(long servicesTransactionIndex) {
		this.servicesTransactionIndex = servicesTransactionIndex;
	}

	/**
	 * Provides a string representation of the current state of the object. This
	 * typically includes a concatenation of all significant fields.
	 *
	 * @return A string that textually represents the object.
	 *
	 * @AIGeneratedComment.
	 */
	@Override
	public String toString() {
		return "RefillBank [balance=" + balance + ", creditLimit=" + creditLimit + ", isUnlimited=" + isUnlimited
				+ ", validityUnit=" + validityUnit + ", validity=" + validity + ", subscriptionIndex="
				+ subscriptionIndex + ", crmSystemId=" + crmSystemId + ", servicesTransactionIndex="
				+ servicesTransactionIndex + ", bankName=" + bankName + ", contexDate=" + contexDate + ", maxValidity="
				+ maxValidity + ", serviceIdentifierName=" + serviceIdentifierName + ", serviceIdentifierValue="
				+ serviceIdentifierValue + ", features=" + features + ", priorityLevel=" + priorityLevel
				+ ", pcOfferName=" + pcOfferName + "]";
	}

	/**
	 * Retrieves the fixed validity date of an entity.
	 *
	 * @return The Date object representing the validity date of the entity.
	 *
	 * @AIGeneratedComment.
	 */
	public Date getFixedValidityDate() {
		return fixedValidityDate;
	}

	/**
	 * Sets the fixed validity date of an entity to the provided date.
	 *
	 * @param fixedValidityDate The Date object representing the validity date to be
	 *                          set.
	 *
	 * @AIGeneratedComment.
	 */
	public void setFixedValidityDate(Date fixedValidityDate) {
		this.fixedValidityDate = fixedValidityDate;
	}

	/**
	 * Gets the fixed start date of an entity.
	 *
	 * @return The Date object representing the start date of the entity.
	 *
	 * @AIGeneratedComment.
	 */
	public Date getFixedStartDate() {
		return fixedStartDate;
	}

	/**
	 * Sets the fixed start date of an entity to the provided date.
	 *
	 * @param fixedStartDate The Date object representing the start date to be set.
	 *
	 * @AIGeneratedComment.
	 */
	public void setFixedStartDate(Date fixedStartDate) {
		this.fixedStartDate = fixedStartDate;
	}

	/**
	 * Retrieves the string value of the features attribute.
	 *
	 * @return A string containing the descriptive features of an object.
	 *
	 * @AIGeneratedComment.
	 */
	public String getFeatures() {
		return features;
	}

	/**
	 * Sets the features attribute with a string value that represents the specific
	 * features of an object.
	 *
	 * @param features A string containing the descriptive features to be set.
	 *
	 * @AIGeneratedComment.
	 */
	public void setFeatures(String features) {
		this.features = features;
	}

	/**
	 * Retrieves the priority level for the specified bank from the delegate
	 * context.
	 *
	 * @param bankName The name of the bank for which the priority level is
	 *                 required.
	 * @param ctx      The delegate context containing the priority level
	 *                 information.
	 * @return The priority level for the bank, or 0 if not set.
	 */
	public int getPriorityLevel() {
		return priorityLevel;
	}

	/**
	 * Sets the priority level for the specified bank from the delegate context.
	 *
	 * @param priorityLevel The priority level to be set for the bank.
	 */
	public void setPriorityLevel(int priorityLevel) {
		this.priorityLevel = priorityLevel;
	}

	/**
	 * Retrieves the validity days for the specified bank from the delegate context.
	 *
	 * @param bankName The name of the bank for which the validity days are
	 *                 required.
	 * @param ctx      The delegate context containing the validity days
	 *                 information.
	 * @return The validity days for the bank, or 0 if not set.
	 */
	public int getValidityDays() {
		return validityDays;
	}

	/**
	 * Sets the validity days for the specified bank from the delegate context.
	 *
	 * @param validityDays The validity days to be set for the bank.
	 */
	public void setValidityDays(int validityDays) {
		this.validityDays = validityDays;
	}

	/**
	 * Retrieves the PC offer name associated with this refill bank transaction.
	 *
	 * @return The PC offer name as a string, or null if not set.
	 *
	 * @AIGeneratedComment.
	 */
	public String getPcOfferName() {
		return pcOfferName;
	}

	/**
	 * Sets the PC offer name for this refill bank transaction.
	 *
	 * @param pcOfferName The name of the PC offer to be set.
	 *
	 * @AIGeneratedComment.
	 */
	public void setPcOfferName(String pcOfferName) {
		this.pcOfferName = pcOfferName;
	}
}
