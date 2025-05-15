/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.crm.pc.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ServiceOptions}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptions
 * @generated
 */
public class ServiceOptionsWrapper extends BaseModelWrapper<ServiceOptions> implements ModelWrapper<ServiceOptions>, ServiceOptions
{

    public ServiceOptionsWrapper(ServiceOptions serviceOptions)
    {
        super(serviceOptions);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("serviceOptionIndex", getServiceOptionIndex());
        attributes.put("serviceIndex", getServiceIndex());
        attributes.put("active", isActive());
        attributes.put("autoRenew", isAutoRenew());
        attributes.put("purchaseOption", getPurchaseOption());
        attributes.put("purchaseCount", getPurchaseCount());
        attributes.put("recurringFeeCycle", getRecurringFeeCycle());
        attributes.put("serviceOptionName", getServiceOptionName());
        attributes.put("serviceOptionDisplayName", getServiceOptionDisplayName());
        attributes.put("providesTokens", getProvidesTokens());
        attributes.put("requiredTokens", getRequiredTokens());
        attributes.put("disallowedTokens", getDisallowedTokens());
        attributes.put("validityDays", getValidityDays());
        attributes.put("validityHours", getValidityHours());
        attributes.put("expiresAfterCycles", getExpiresAfterCycles());
        attributes.put("perpetual", isPerpetual());
        attributes.put("ratingTokens", getRatingTokens());
        attributes.put("description", getDescription());
        attributes.put("reactivationAfterDays", getReactivationAfterDays());
        attributes.put("startDate", getStartDate());
        attributes.put("endDate", getEndDate());
        attributes.put("cancelAllowed", isCancelAllowed());
        attributes.put("cancelAllowedAfterDays", getCancelAllowedAfterDays());
        attributes.put("blockAllowed", isBlockAllowed());
        attributes.put("rewardPoint", getRewardPoint());
        attributes.put("setupFeeInstalmentPeriod", getSetupFeeInstalmentPeriod());
        attributes.put("taxPolicyIndex", getTaxPolicyIndex());
        attributes.put("currency", getCurrency());
        attributes.put("updateAllowed", isUpdateAllowed());
        attributes.put("driveAccountValidity", isDriveAccountValidity());
        attributes.put("autoTopUp", isAutoTopUp());
        attributes.put("rewardPointsOnRenewal", getRewardPointsOnRenewal());
        attributes.put("isPlanLevelTaxApplied", isIsPlanLevelTaxApplied());
        attributes.put("isPlanLevelDiscountApplied", isIsPlanLevelDiscountApplied());
        attributes.put("discountPolicyIndexes", getDiscountPolicyIndexes());
        attributes.put("commitmentPeriod", getCommitmentPeriod());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long serviceOptionIndex = (Long) attributes.get("serviceOptionIndex");
        if (serviceOptionIndex != null)
        {
            setServiceOptionIndex(serviceOptionIndex);
        }
        Integer serviceIndex = (Integer) attributes.get("serviceIndex");
        if (serviceIndex != null)
        {
            setServiceIndex(serviceIndex);
        }
        Boolean active = (Boolean) attributes.get("active");
        if (active != null)
        {
            setActive(active);
        }
        Boolean autoRenew = (Boolean) attributes.get("autoRenew");
        if (autoRenew != null)
        {
            setAutoRenew(autoRenew);
        }
        Integer purchaseOption = (Integer) attributes.get("purchaseOption");
        if (purchaseOption != null)
        {
            setPurchaseOption(purchaseOption);
        }
        Integer purchaseCount = (Integer) attributes.get("purchaseCount");
        if (purchaseCount != null)
        {
            setPurchaseCount(purchaseCount);
        }
        Integer recurringFeeCycle = (Integer) attributes.get("recurringFeeCycle");
        if (recurringFeeCycle != null)
        {
            setRecurringFeeCycle(recurringFeeCycle);
        }
        String serviceOptionName = (String) attributes.get("serviceOptionName");
        if (serviceOptionName != null)
        {
            setServiceOptionName(serviceOptionName);
        }
        String serviceOptionDisplayName = (String) attributes.get("serviceOptionDisplayName");
        if (serviceOptionDisplayName != null)
        {
            setServiceOptionDisplayName(serviceOptionDisplayName);
        }
        String providesTokens = (String) attributes.get("providesTokens");
        if (providesTokens != null)
        {
            setProvidesTokens(providesTokens);
        }
        String requiredTokens = (String) attributes.get("requiredTokens");
        if (requiredTokens != null)
        {
            setRequiredTokens(requiredTokens);
        }
        String disallowedTokens = (String) attributes.get("disallowedTokens");
        if (disallowedTokens != null)
        {
            setDisallowedTokens(disallowedTokens);
        }
        Integer validityDays = (Integer) attributes.get("validityDays");
        if (validityDays != null)
        {
            setValidityDays(validityDays);
        }
        Integer validityHours = (Integer) attributes.get("validityHours");
        if (validityHours != null)
        {
            setValidityHours(validityHours);
        }
        Integer expiresAfterCycles = (Integer) attributes.get("expiresAfterCycles");
        if (expiresAfterCycles != null)
        {
            setExpiresAfterCycles(expiresAfterCycles);
        }
        Boolean perpetual = (Boolean) attributes.get("perpetual");
        if (perpetual != null)
        {
            setPerpetual(perpetual);
        }
        String ratingTokens = (String) attributes.get("ratingTokens");
        if (ratingTokens != null)
        {
            setRatingTokens(ratingTokens);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        Integer reactivationAfterDays = (Integer) attributes.get("reactivationAfterDays");
        if (reactivationAfterDays != null)
        {
            setReactivationAfterDays(reactivationAfterDays);
        }
        Date startDate = (Date) attributes.get("startDate");
        if (startDate != null)
        {
            setStartDate(startDate);
        }
        Date endDate = (Date) attributes.get("endDate");
        if (endDate != null)
        {
            setEndDate(endDate);
        }
        Boolean cancelAllowed = (Boolean) attributes.get("cancelAllowed");
        if (cancelAllowed != null)
        {
            setCancelAllowed(cancelAllowed);
        }
        Integer cancelAllowedAfterDays = (Integer) attributes.get("cancelAllowedAfterDays");
        if (cancelAllowedAfterDays != null)
        {
            setCancelAllowedAfterDays(cancelAllowedAfterDays);
        }
        Boolean blockAllowed = (Boolean) attributes.get("blockAllowed");
        if (blockAllowed != null)
        {
            setBlockAllowed(blockAllowed);
        }
        Long rewardPoint = (Long) attributes.get("rewardPoint");
        if (rewardPoint != null)
        {
            setRewardPoint(rewardPoint);
        }
        Integer setupFeeInstalmentPeriod = (Integer) attributes.get("setupFeeInstalmentPeriod");
        if (setupFeeInstalmentPeriod != null)
        {
            setSetupFeeInstalmentPeriod(setupFeeInstalmentPeriod);
        }
        Integer taxPolicyIndex = (Integer) attributes.get("taxPolicyIndex");
        if (taxPolicyIndex != null)
        {
            setTaxPolicyIndex(taxPolicyIndex);
        }
        String currency = (String) attributes.get("currency");
        if (currency != null)
        {
            setCurrency(currency);
        }
        Boolean updateAllowed = (Boolean) attributes.get("updateAllowed");
        if (updateAllowed != null)
        {
            setUpdateAllowed(updateAllowed);
        }
        Boolean driveAccountValidity = (Boolean) attributes.get("driveAccountValidity");
        if (driveAccountValidity != null)
        {
            setDriveAccountValidity(driveAccountValidity);
        }
        Boolean autoTopUp = (Boolean) attributes.get("autoTopUp");
        if (autoTopUp != null)
        {
            setAutoTopUp(autoTopUp);
        }
        Long rewardPointsOnRenewal = (Long) attributes.get("rewardPointsOnRenewal");
        if (rewardPointsOnRenewal != null)
        {
            setRewardPointsOnRenewal(rewardPointsOnRenewal);
        }
        Boolean isPlanLevelTaxApplied = (Boolean) attributes.get("isPlanLevelTaxApplied");
        if (isPlanLevelTaxApplied != null)
        {
            setIsPlanLevelTaxApplied(isPlanLevelTaxApplied);
        }
        Boolean isPlanLevelDiscountApplied = (Boolean) attributes.get("isPlanLevelDiscountApplied");
        if (isPlanLevelDiscountApplied != null)
        {
            setIsPlanLevelDiscountApplied(isPlanLevelDiscountApplied);
        }
        String discountPolicyIndexes = (String) attributes.get("discountPolicyIndexes");
        if (discountPolicyIndexes != null)
        {
            setDiscountPolicyIndexes(discountPolicyIndexes);
        }
        Integer commitmentPeriod = (Integer) attributes.get("commitmentPeriod");
        if (commitmentPeriod != null)
        {
            setCommitmentPeriod(commitmentPeriod);
        }
    }


    /**
     * Calculates priority tokens based on the service end date.
     *
     * @param serviceEndDate The end date of the service for which the priority tokens are
     *            calculated.
     * @return The calculated priority tokens.
     * @throws PortalException If there is a portal-related exception.
     * @throws SystemException If there is a system-related exception.
     * @throws AlepoRollBackException If there is an exception that requires transaction
     *             rollback. @AIGeneratedComment.
     */
    @Override
    public String calaculateProrityTokens(Date serviceEndDate) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.calaculateProrityTokens(serviceEndDate);
    }


    /**
     * Calculates the rating tokens based on current service data.
     *
     * @return The calculated rating tokens.
     * @throws PortalException If there is a portal-related exception.
     * @throws SystemException If there is a system-related exception.
     * @throws AlepoRollBackException If there is an exception that requires transaction
     *             rollback. @AIGeneratedComment.
     */
    @Override
    public String calculateRatingTokens() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.calculateRatingTokens();
    }


    /**
     * Calculates the rating tokens for Closed User Group (CUG) service based on the old
     * rating token and CUG ID.
     *
     * @param oldRatingToken The previous rating token before updating the CUG service.
     * @param cugId The identifier of the CUG service.
     * @return The new calculated rating token for the CUG service. @AIGeneratedComment.
     */
    @Override
    public String calculateRatingTokensForCUGService(String oldRatingToken, String cugId)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return model.calculateRatingTokensForCUGService(oldRatingToken, cugId);
    }


    /**
     * Calculates the service tokens for Closed User Group (CUG) service based on the old
     * service token and CUG ID.
     *
     * @param oldServiceToken The previous service token before updating the CUG service.
     * @param cugId The identifier of the CUG service.
     * @return The new calculated service token for the CUG service. @AIGeneratedComment.
     */
    @Override
    public String calculateServiceTokensForCUGService(String oldServiceToken, String cugId)
    {
        return model.calculateServiceTokensForCUGService(oldServiceToken, cugId);
    }


    /**
     * Fetches the credit limit token from the system.
     *
     * @return The fetched credit limit token.
     * @throws PortalException If there is a portal-related exception.
     * @throws SystemException If there is a system-related
     *             exception. @AIGeneratedComment.
     */
    @Override
    public String fetchCreditLimitToken()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchCreditLimitToken();
    }


    /**
     * Fetches the service associated with the current service options. This method may
     * throw exceptions if there are issues accessing the service.
     *
     * @return The Services object corresponding to the service options, or null if not
     *         found.
     * @throws PortalException if there is an issue with the portal's internal logic.
     * @throws SystemException if there is a system-level error while fetching the
     *             service. @AIGeneratedComment.
     */
    @Override
    public Services fetchService() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchService();
    }


    /**
     * Returns the active of this service options.
     *
     * @return the active of this service options
     */
    @Override
    public boolean getActive()
    {
        return model.getActive();
    }


    /**
     * Returns the auto renew of this service options.
     *
     * @return the auto renew of this service options
     */
    @Override
    public boolean getAutoRenew()
    {
        return model.getAutoRenew();
    }


    /**
     * Returns the auto top up of this service options.
     *
     * @return the auto top up of this service options
     */
    @Override
    public boolean getAutoTopUp()
    {
        return model.getAutoTopUp();
    }


    /**
     * Returns the block allowed of this service options.
     *
     * @return the block allowed of this service options
     */
    @Override
    public boolean getBlockAllowed()
    {
        return model.getBlockAllowed();
    }


    /**
     * Returns the cancel allowed of this service options.
     *
     * @return the cancel allowed of this service options
     */
    @Override
    public boolean getCancelAllowed()
    {
        return model.getCancelAllowed();
    }


    /**
     * Returns the cancel allowed after days of this service options.
     *
     * @return the cancel allowed after days of this service options
     */
    @Override
    public int getCancelAllowedAfterDays()
    {
        return model.getCancelAllowedAfterDays();
    }


    /**
     * Returns the commitment period of this service options.
     *
     * @return the commitment period of this service options
     */
    @Override
    public int getCommitmentPeriod()
    {
        return model.getCommitmentPeriod();
    }


    /**
     * Returns the company ID of this service options.
     *
     * @return the company ID of this service options
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the currency of this service options.
     *
     * @return the currency of this service options
     */
    @Override
    public String getCurrency()
    {
        return model.getCurrency();
    }


    /**
     * Returns the description of this service options.
     *
     * @return the description of this service options
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the disallowed tokens of this service options.
     *
     * @return the disallowed tokens of this service options
     */
    @Override
    public String getDisallowedTokens()
    {
        return model.getDisallowedTokens();
    }


    /**
     * Returns the discount policy indexes of this service options.
     *
     * @return the discount policy indexes of this service options
     */
    @Override
    public String getDiscountPolicyIndexes()
    {
        return model.getDiscountPolicyIndexes();
    }


    /**
     * Returns the drive account validity of this service options.
     *
     * @return the drive account validity of this service options
     */
    @Override
    public boolean getDriveAccountValidity()
    {
        return model.getDriveAccountValidity();
    }


    /**
     * Returns the end date of this service options.
     *
     * @return the end date of this service options
     */
    @Override
    public Date getEndDate()
    {
        return model.getEndDate();
    }


    /**
     * Returns the expires after cycles of this service options.
     *
     * @return the expires after cycles of this service options
     */
    @Override
    public int getExpiresAfterCycles()
    {
        return model.getExpiresAfterCycles();
    }


    /**
     * Returns the is plan level discount applied of this service options.
     *
     * @return the is plan level discount applied of this service options
     */
    @Override
    public boolean getIsPlanLevelDiscountApplied()
    {
        return model.getIsPlanLevelDiscountApplied();
    }


    /**
     * Returns the is plan level tax applied of this service options.
     *
     * @return the is plan level tax applied of this service options
     */
    @Override
    public boolean getIsPlanLevelTaxApplied()
    {
        return model.getIsPlanLevelTaxApplied();
    }


    /**
     * Returns the perpetual of this service options.
     *
     * @return the perpetual of this service options
     */
    @Override
    public boolean getPerpetual()
    {
        return model.getPerpetual();
    }


    /**
     * Returns the primary key of this service options.
     *
     * @return the primary key of this service options
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the provides tokens of this service options.
     *
     * @return the provides tokens of this service options
     */
    @Override
    public String getProvidesTokens()
    {
        return model.getProvidesTokens();
    }


    /**
     * Returns the purchase count of this service options.
     *
     * @return the purchase count of this service options
     */
    @Override
    public Integer getPurchaseCount()
    {
        return model.getPurchaseCount();
    }


    /**
     * Returns the purchase option of this service options.
     *
     * @return the purchase option of this service options
     */
    @Override
    public int getPurchaseOption()
    {
        return model.getPurchaseOption();
    }


    /**
     * Returns the rating tokens of this service options.
     *
     * @return the rating tokens of this service options
     */
    @Override
    public String getRatingTokens()
    {
        return model.getRatingTokens();
    }


    /**
     * Returns the reactivation after days of this service options.
     *
     * @return the reactivation after days of this service options
     */
    @Override
    public int getReactivationAfterDays()
    {
        return model.getReactivationAfterDays();
    }


    /**
     * Returns the recurring fee cycle of this service options.
     *
     * @return the recurring fee cycle of this service options
     */
    @Override
    public int getRecurringFeeCycle()
    {
        return model.getRecurringFeeCycle();
    }


    /**
     * Returns the required tokens of this service options.
     *
     * @return the required tokens of this service options
     */
    @Override
    public String getRequiredTokens()
    {
        return model.getRequiredTokens();
    }


    /**
     * Returns the reward point of this service options.
     *
     * @return the reward point of this service options
     */
    @Override
    public long getRewardPoint()
    {
        return model.getRewardPoint();
    }


    /**
     * Returns the reward points on renewal of this service options.
     *
     * @return the reward points on renewal of this service options
     */
    @Override
    public long getRewardPointsOnRenewal()
    {
        return model.getRewardPointsOnRenewal();
    }


    /**
     * Returns the service index of this service options.
     *
     * @return the service index of this service options
     */
    @Override
    public int getServiceIndex()
    {
        return model.getServiceIndex();
    }


    /**
     * Retrieves the name of the service.
     *
     * @return The name of the service. @AIGeneratedComment.
     */
    @Override
    public String getServiceName()
    {
        return model.getServiceName();
    }


    /**
     * Returns the service option display name of this service options.
     *
     * @return the service option display name of this service options
     */
    @Override
    public String getServiceOptionDisplayName()
    {
        return model.getServiceOptionDisplayName();
    }


    /**
     * Returns the service option index of this service options.
     *
     * @return the service option index of this service options
     */
    @Override
    public long getServiceOptionIndex()
    {
        return model.getServiceOptionIndex();
    }


    /**
     * Returns the service option name of this service options.
     *
     * @return the service option name of this service options
     */
    @Override
    public String getServiceOptionName()
    {
        return model.getServiceOptionName();
    }


    /**
     * Retrieves the type of service option associated with this instance. If the service
     * option type does not exist, a NoSuchServiceOptionsException is thrown.
     *
     * @return The ServiceOptionType enum value representing the type of service option.
     * @throws NoSuchServiceOptionsException if the service option type cannot be found.
     * @throws SystemException if there is a system-level error while performing the
     *             operation. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.constants.ServiceOptionType getServiceOptionType()
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.getServiceOptionType();
    }


    /**
     * Returns the setup fee instalment period of this service options.
     *
     * @return the setup fee instalment period of this service options
     */
    @Override
    public int getSetupFeeInstalmentPeriod()
    {
        return model.getSetupFeeInstalmentPeriod();
    }


    /**
     * Returns the start date of this service options.
     *
     * @return the start date of this service options
     */
    @Override
    public Date getStartDate()
    {
        return model.getStartDate();
    }


    /**
     * Returns the tax policy index of this service options.
     *
     * @return the tax policy index of this service options
     */
    @Override
    public int getTaxPolicyIndex()
    {
        return model.getTaxPolicyIndex();
    }


    /**
     * Returns the update allowed of this service options.
     *
     * @return the update allowed of this service options
     */
    @Override
    public boolean getUpdateAllowed()
    {
        return model.getUpdateAllowed();
    }


    /**
     * Returns the validity days of this service options.
     *
     * @return the validity days of this service options
     */
    @Override
    public int getValidityDays()
    {
        return model.getValidityDays();
    }


    /**
     * Returns the validity hours of this service options.
     *
     * @return the validity hours of this service options
     */
    @Override
    public int getValidityHours()
    {
        return model.getValidityHours();
    }


    /**
     * Checks whether a bank is associated with the service options. This method could
     * throw a SystemException if there is an error accessing the system resources.
     *
     * @return True if a bank is associated, false otherwise.
     * @throws SystemException if there is a system-level error during the
     *             check. @AIGeneratedComment.
     */
    @Override
    public boolean hasBank() throws com.liferay.portal.kernel.exception.SystemException
    {
        return model.hasBank();
    }


    /**
     * Checks if the inventory parameter is set in the current context.
     *
     * @return True if the inventory parameter exists, false
     *         otherwise. @AIGeneratedComment.
     */
    @Override
    public boolean hasInventoryParameter()
    {
        return model.hasInventoryParameter();
    }


    /**
     * Returns <code>true</code> if this service options is active.
     *
     * @return <code>true</code> if this service options is active; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isActive()
    {
        return model.isActive();
    }


    /**
     * Returns <code>true</code> if this service options is auto renew.
     *
     * @return <code>true</code> if this service options is auto renew; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isAutoRenew()
    {
        return model.isAutoRenew();
    }


    /**
     * Returns <code>true</code> if this service options is auto top up.
     *
     * @return <code>true</code> if this service options is auto top up;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isAutoTopUp()
    {
        return model.isAutoTopUp();
    }


    /**
     * Returns <code>true</code> if this service options is block allowed.
     *
     * @return <code>true</code> if this service options is block allowed;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isBlockAllowed()
    {
        return model.isBlockAllowed();
    }


    /**
     * Returns <code>true</code> if this service options is cancel allowed.
     *
     * @return <code>true</code> if this service options is cancel allowed;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isCancelAllowed()
    {
        return model.isCancelAllowed();
    }


    /**
     * Returns <code>true</code> if this service options is drive account validity.
     *
     * @return <code>true</code> if this service options is drive account validity;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isDriveAccountValidity()
    {
        return model.isDriveAccountValidity();
    }


    /**
     * Returns <code>true</code> if this service options is is plan level discount
     * applied.
     *
     * @return <code>true</code> if this service options is is plan level discount
     *         applied; <code>false</code> otherwise
     */
    @Override
    public boolean isIsPlanLevelDiscountApplied()
    {
        return model.isIsPlanLevelDiscountApplied();
    }


    /**
     * Returns <code>true</code> if this service options is is plan level tax applied.
     *
     * @return <code>true</code> if this service options is is plan level tax applied;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isIsPlanLevelTaxApplied()
    {
        return model.isIsPlanLevelTaxApplied();
    }


    /**
     * Returns <code>true</code> if this service options is perpetual.
     *
     * @return <code>true</code> if this service options is perpetual; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isPerpetual()
    {
        return model.isPerpetual();
    }


    /**
     * Returns <code>true</code> if this service options is update allowed.
     *
     * @return <code>true</code> if this service options is update allowed;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isUpdateAllowed()
    {
        return model.isUpdateAllowed();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets whether this service options is active.
     *
     * @param active the active of this service options
     */
    @Override
    public void setActive(boolean active)
    {
        model.setActive(active);
    }


    /**
     * Sets whether this service options is auto renew.
     *
     * @param autoRenew the auto renew of this service options
     */
    @Override
    public void setAutoRenew(boolean autoRenew)
    {
        model.setAutoRenew(autoRenew);
    }


    /**
     * Sets whether this service options is auto top up.
     *
     * @param autoTopUp the auto top up of this service options
     */
    @Override
    public void setAutoTopUp(boolean autoTopUp)
    {
        model.setAutoTopUp(autoTopUp);
    }


    /**
     * Sets whether this service options is block allowed.
     *
     * @param blockAllowed the block allowed of this service options
     */
    @Override
    public void setBlockAllowed(boolean blockAllowed)
    {
        model.setBlockAllowed(blockAllowed);
    }


    /**
     * Sets whether this service options is cancel allowed.
     *
     * @param cancelAllowed the cancel allowed of this service options
     */
    @Override
    public void setCancelAllowed(boolean cancelAllowed)
    {
        model.setCancelAllowed(cancelAllowed);
    }


    /**
     * Sets the cancel allowed after days of this service options.
     *
     * @param cancelAllowedAfterDays the cancel allowed after days of this service options
     */
    @Override
    public void setCancelAllowedAfterDays(int cancelAllowedAfterDays)
    {
        model.setCancelAllowedAfterDays(cancelAllowedAfterDays);
    }


    /**
     * Sets the commitment period of this service options.
     *
     * @param commitmentPeriod the commitment period of this service options
     */
    @Override
    public void setCommitmentPeriod(int commitmentPeriod)
    {
        model.setCommitmentPeriod(commitmentPeriod);
    }


    /**
     * Sets the company ID of this service options.
     *
     * @param companyId the company ID of this service options
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the currency of this service options.
     *
     * @param currency the currency of this service options
     */
    @Override
    public void setCurrency(String currency)
    {
        model.setCurrency(currency);
    }


    /**
     * Sets the description of this service options.
     *
     * @param description the description of this service options
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the disallowed tokens of this service options.
     *
     * @param disallowedTokens the disallowed tokens of this service options
     */
    @Override
    public void setDisallowedTokens(String disallowedTokens)
    {
        model.setDisallowedTokens(disallowedTokens);
    }


    /**
     * Sets the discount policy indexes of this service options.
     *
     * @param discountPolicyIndexes the discount policy indexes of this service options
     */
    @Override
    public void setDiscountPolicyIndexes(String discountPolicyIndexes)
    {
        model.setDiscountPolicyIndexes(discountPolicyIndexes);
    }


    /**
     * Sets whether this service options is drive account validity.
     *
     * @param driveAccountValidity the drive account validity of this service options
     */
    @Override
    public void setDriveAccountValidity(boolean driveAccountValidity)
    {
        model.setDriveAccountValidity(driveAccountValidity);
    }


    /**
     * Sets the end date of this service options.
     *
     * @param endDate the end date of this service options
     */
    @Override
    public void setEndDate(Date endDate)
    {
        model.setEndDate(endDate);
    }


    /**
     * Sets the expires after cycles of this service options.
     *
     * @param expiresAfterCycles the expires after cycles of this service options
     */
    @Override
    public void setExpiresAfterCycles(int expiresAfterCycles)
    {
        model.setExpiresAfterCycles(expiresAfterCycles);
    }


    /**
     * Sets whether this service options is is plan level discount applied.
     *
     * @param isPlanLevelDiscountApplied the is plan level discount applied of this
     *            service options
     */
    @Override
    public void setIsPlanLevelDiscountApplied(boolean isPlanLevelDiscountApplied)
    {
        model.setIsPlanLevelDiscountApplied(isPlanLevelDiscountApplied);
    }


    /**
     * Sets whether this service options is is plan level tax applied.
     *
     * @param isPlanLevelTaxApplied the is plan level tax applied of this service options
     */
    @Override
    public void setIsPlanLevelTaxApplied(boolean isPlanLevelTaxApplied)
    {
        model.setIsPlanLevelTaxApplied(isPlanLevelTaxApplied);
    }


    /**
     * Sets whether this service options is perpetual.
     *
     * @param perpetual the perpetual of this service options
     */
    @Override
    public void setPerpetual(boolean perpetual)
    {
        model.setPerpetual(perpetual);
    }


    /**
     * Sets the primary key of this service options.
     *
     * @param primaryKey the primary key of this service options
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the provides tokens of this service options.
     *
     * @param providesTokens the provides tokens of this service options
     */
    @Override
    public void setProvidesTokens(String providesTokens)
    {
        model.setProvidesTokens(providesTokens);
    }


    /**
     * Sets the purchase count of this service options.
     *
     * @param purchaseCount the purchase count of this service options
     */
    @Override
    public void setPurchaseCount(Integer purchaseCount)
    {
        model.setPurchaseCount(purchaseCount);
    }


    /**
     * Sets the purchase option of this service options.
     *
     * @param purchaseOption the purchase option of this service options
     */
    @Override
    public void setPurchaseOption(int purchaseOption)
    {
        model.setPurchaseOption(purchaseOption);
    }


    /**
     * Sets the rating tokens of this service options.
     *
     * @param ratingTokens the rating tokens of this service options
     */
    @Override
    public void setRatingTokens(String ratingTokens)
    {
        model.setRatingTokens(ratingTokens);
    }


    /**
     * Sets the reactivation after days of this service options.
     *
     * @param reactivationAfterDays the reactivation after days of this service options
     */
    @Override
    public void setReactivationAfterDays(int reactivationAfterDays)
    {
        model.setReactivationAfterDays(reactivationAfterDays);
    }


    /**
     * Sets the recurring fee cycle of this service options.
     *
     * @param recurringFeeCycle the recurring fee cycle of this service options
     */
    @Override
    public void setRecurringFeeCycle(int recurringFeeCycle)
    {
        model.setRecurringFeeCycle(recurringFeeCycle);
    }


    /**
     * Sets the required tokens of this service options.
     *
     * @param requiredTokens the required tokens of this service options
     */
    @Override
    public void setRequiredTokens(String requiredTokens)
    {
        model.setRequiredTokens(requiredTokens);
    }


    /**
     * Sets the reward point of this service options.
     *
     * @param rewardPoint the reward point of this service options
     */
    @Override
    public void setRewardPoint(long rewardPoint)
    {
        model.setRewardPoint(rewardPoint);
    }


    /**
     * Sets the reward points on renewal of this service options.
     *
     * @param rewardPointsOnRenewal the reward points on renewal of this service options
     */
    @Override
    public void setRewardPointsOnRenewal(long rewardPointsOnRenewal)
    {
        model.setRewardPointsOnRenewal(rewardPointsOnRenewal);
    }


    /**
     * Sets the service index of this service options.
     *
     * @param serviceIndex the service index of this service options
     */
    @Override
    public void setServiceIndex(int serviceIndex)
    {
        model.setServiceIndex(serviceIndex);
    }


    /**
     * Sets the service option display name of this service options.
     *
     * @param serviceOptionDisplayName the service option display name of this service
     *            options
     */
    @Override
    public void setServiceOptionDisplayName(String serviceOptionDisplayName)
    {
        model.setServiceOptionDisplayName(serviceOptionDisplayName);
    }


    /**
     * Sets the service option index of this service options.
     *
     * @param serviceOptionIndex the service option index of this service options
     */
    @Override
    public void setServiceOptionIndex(long serviceOptionIndex)
    {
        model.setServiceOptionIndex(serviceOptionIndex);
    }


    /**
     * Sets the service option name of this service options.
     *
     * @param serviceOptionName the service option name of this service options
     */
    @Override
    public void setServiceOptionName(String serviceOptionName)
    {
        model.setServiceOptionName(serviceOptionName);
    }


    /**
     * Sets the setup fee instalment period of this service options.
     *
     * @param setupFeeInstalmentPeriod the setup fee instalment period of this service
     *            options
     */
    @Override
    public void setSetupFeeInstalmentPeriod(int setupFeeInstalmentPeriod)
    {
        model.setSetupFeeInstalmentPeriod(setupFeeInstalmentPeriod);
    }


    /**
     * Sets the start date of this service options.
     *
     * @param startDate the start date of this service options
     */
    @Override
    public void setStartDate(Date startDate)
    {
        model.setStartDate(startDate);
    }


    /**
     * Sets the tax policy index of this service options.
     *
     * @param taxPolicyIndex the tax policy index of this service options
     */
    @Override
    public void setTaxPolicyIndex(int taxPolicyIndex)
    {
        model.setTaxPolicyIndex(taxPolicyIndex);
    }


    /**
     * Sets whether this service options is update allowed.
     *
     * @param updateAllowed the update allowed of this service options
     */
    @Override
    public void setUpdateAllowed(boolean updateAllowed)
    {
        model.setUpdateAllowed(updateAllowed);
    }


    /**
     * Sets the validity days of this service options.
     *
     * @param validityDays the validity days of this service options
     */
    @Override
    public void setValidityDays(int validityDays)
    {
        model.setValidityDays(validityDays);
    }


    /**
     * Sets the validity hours of this service options.
     *
     * @param validityHours the validity hours of this service options
     */
    @Override
    public void setValidityHours(int validityHours)
    {
        model.setValidityHours(validityHours);
    }


    /**
     * Validates the current state of the object.
     *
     * @throws AlepoRollBackException If validation fails and a rollback is
     *             required. @AIGeneratedComment.
     */
    @Override
    public void validate() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        model.validate();
    }


    @Override
    protected ServiceOptionsWrapper wrap(ServiceOptions serviceOptions)
    {
        return new ServiceOptionsWrapper(serviceOptions);
    }
}