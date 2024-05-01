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
package com.alepo.se.crm.reseller.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.ActionLogLocalServiceUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.reseller.exception.NoSuchAffiliatesException;
import com.alepo.se.crm.reseller.model.AffiliateAllowances;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliateAllowancesLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliateHierarchyLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.reseller.service.base.AffiliatesLocalServiceBaseImpl;
import com.alepo.se.crm.reseller.vo.AffiliateSubscriber;
import com.alepo.se.crm.reseller.vo.AffiliateSubscriberDetail;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the affiliates local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.reseller.service.AffiliatesLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AffiliatesLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.reseller.model.Affiliates", service = AopService.class)
public class AffiliatesLocalServiceImpl extends AffiliatesLocalServiceBaseImpl
{

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    public Affiliates fetchByMobileNumber(String mobileNumber)
    {
        try
        {
            return affiliatesPersistence.fetchByMobileNumber(mobileNumber);
        }
        catch (SystemException e)
        {
            logger.info("Couldn't find the record for the provided mobile number:" + mobileNumber);
            return null;
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.AffiliatesLocalService#updateAffiliates(com.alepo.
     * product.ase.model.Affiliates, com.alepo.aop.vo.AffiliateSubscriber,
     * com.alepo.aop.vo.AffiliateSubscriberDetail)
     */
    public Affiliates updateAffiliates(Affiliates affiliates, AffiliateSubscriber subscriber, AffiliateSubscriberDetail subscriberDetail)
            throws SystemException, NumberFormatException, PortalException, AlepoRollBackException
    {
        return AffiliatesLocalServiceUtil.updateAffiliates(affiliates);
    }


    /**
     * Adds a new affiliate.
     *
     * @param affiliates the affiliates
     * @param subscriber the subscriber
     * @param subscriberDetail the subscriber detail
     * @return Return refresh object of affiliates
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public Affiliates createAffiliates(Affiliates affiliates, AffiliateSubscriber subscriber, AffiliateSubscriberDetail subscriberDetail)
            throws PortalException, SystemException, AlepoRollBackException
    {
        return AffiliatesLocalServiceUtil.addAffiliates(affiliates);
    }


    /**
     * Deletes the affiliate from system as well as from the subscriber details.
     *
     * @param affiliates the affiliates
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws PortalException the portal exception
     */
    @Override
    public Affiliates deleteAffiliates(Affiliates affiliates) throws SystemException, AlepoRollBackException, PortalException
    {
        DependentCheckUtil.getInstance().validateDependencies("affiliate", affiliates.getAffiliateName(), affiliates);
        long affiliateIndex = affiliates.getAffiliateIndex();
        String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                "associateAffiliateWithPlan");
        boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
        if (!isAssociateAffiliateWithPlan)
        {
            try
            {
                List<AffiliateAllowances> affiliateallowances = AffiliateAllowancesLocalServiceUtil.findByAffiliateIndex(affiliateIndex);
                UserThreadObject userThreadObject = UserObjectThreadLocal.getObject();
                for (Object allowanceObj : affiliateallowances)
                {
                    AffiliateAllowances allowanceData = (AffiliateAllowances) allowanceObj;
                    CustomQueryLocalServiceUtil.queryExecute("DELETE FROM AFFILIATEALLOWANCES WHERE" + " AFFILIATEINDEX = " + affiliateIndex, null);
                    ActionLogLocalServiceUtil.addActionLog(userThreadObject.getUser().getScreenName(), 3, (Object) allowanceData);
                }
            }
            catch (Exception e)
            {
                logger.error("Error occurred while deleting the allowances associated with affiliate", e);
            }
        }
        DynamicQuery query = SystemUserExtendedLocalServiceUtil.dynamicQuery().add(RestrictionsFactoryUtil.eq("affiliateIndex", affiliateIndex));
        List<SystemUserExtended> listOfSystemUser = (List) SystemUserExtendedLocalServiceUtil.dynamicQuery(query);
        if (listOfSystemUser != null && !listOfSystemUser.isEmpty())
        {
            for (SystemUserExtended sysUser : listOfSystemUser)
            {
                SystemUserExtendedLocalServiceUtil.deleteUser(sysUser.getUserId());
            }
        }
        return super.deleteAffiliates(affiliates);
    }


    /**
     * Returns the affiliate name.
     *
     * @param affiliateName the affiliate name
     * @return affiliate Object
     * @throws SystemException the system exception
     */
    public Affiliates getAffiliates(String affiliateName) throws SystemException
    {
        try
        {
            DynamicQuery query = AffiliatesLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("affiliateName").eq(affiliateName));
            return (Affiliates) AffiliatesLocalServiceUtil.dynamicQuery(query).get(0);
        }
        catch (Exception ex)
        {
            return null;
        }
    }


    /**
     * Returns the affiliate by serviceIdentifier.
     * 
     * @param phoneNumber the affiliate phone
     * @return affiliate Object
     * @throws SystemException the system exception
     */
    public Affiliates getAffiliatesByServiceIdentifier(String serviceIdentifier) throws SystemException
    {
        try
        {
            DynamicQuery query = AffiliatesLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("serviceIdentifier").eq(serviceIdentifier));
            return (Affiliates) AffiliatesLocalServiceUtil.dynamicQuery(query).get(0);
        }
        catch (Exception ex)
        {
            return null;
        }
    }


    /**
     * Validates the affiliate name. Throws exception if affiliate name is not a valid
     * affiliate but if the affiliate name is valid, sets affiliate index in the users
     * details.
     *
     * @param affiliateName the affiliate name
     * @return the long
     * @throws NoSuchAffiliatesException the no such affiliates exception
     * @throws SystemException the system exception
     */
    public long validateAffiliate(String affiliateName) throws SystemException
    {
        return getAffiliates(affiliateName).getAffiliateIndex();
    }


    public Map<String, String> getAllAffiliateMapByPartnerCategory(Long affiliateIndex, boolean allowExternalToInternalTransfers,
            Long transferFromAffiliateIndex, boolean allowTransfersUpwardsInHierarchy) throws AlepoRollBackException
    {
        Map<String, String> allAffiliateMap = new LinkedHashMap<>();
        Affiliates affiliate = null;
        try
        {
            List<Affiliates> allAffiliateList = new ArrayList<>();
            if (affiliateIndex == 0)
            {
                allAffiliateList = affiliatesPersistence.findByAccountStatus(0);
                if (transferFromAffiliateIndex != 0)
                    affiliate = AffiliatesLocalServiceUtil.getAffiliates(transferFromAffiliateIndex);
            }
            else
            {
                affiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
                AffiliateHierarchyLocalServiceUtil.getAllActiveChildAffiliates(affiliateIndex, allAffiliateList);
                allAffiliateList.addAll(AffiliateHierarchyLocalServiceUtil.getCoAffiliateInHierarchy(affiliateIndex));
            }
            if (!allowTransfersUpwardsInHierarchy)
            {
                List<Affiliates> upwardAffiliateList = new ArrayList<>();
                upwardAffiliateList.addAll(AffiliateHierarchyLocalServiceUtil.getUpwardsAffiliateHierarchy(transferFromAffiliateIndex));
                // logger.info(allAffiliateList + " allAffiliateList list before");
                for (Affiliates aff : upwardAffiliateList)
                {
                    logger.info(aff.getAffiliateIndex() + " affilate in upward list");
                    allAffiliateList = allAffiliateList.stream().filter(affiiate -> affiiate.getAffiliateIndex() != aff.getAffiliateIndex())
                            .collect(Collectors.toList());
                }
                // logger.info(allAffiliateList + " allAffiliateList list after");
            }
            else if (affiliateIndex != 0)
            {
                List<Affiliates> upwardAffiliateList = new ArrayList<>();
                upwardAffiliateList.addAll(AffiliateHierarchyLocalServiceUtil.getUpwardsAffiliateHierarchy(transferFromAffiliateIndex));
                for (Affiliates aff : upwardAffiliateList)
                {
                    logger.info(aff.getAffiliateIndex() + " affilate to add in upward list");
                    if (!allAffiliateList.stream().anyMatch(affiiate -> affiiate.getAffiliateIndex() == aff.getAffiliateIndex()))
                    {
                        logger.info(aff.getAffiliateIndex() + " added in list");
                        allAffiliateList.add(aff);
                    }
                }
                logger.info(allAffiliateList + " allAffiliateList list before");
            }
            if (!allowExternalToInternalTransfers && affiliate.getPartnerType() == 3)
            {
                allAffiliateList = allAffiliateList.stream().filter(affiliateEntry -> affiliateEntry.getPartnerType() == 3)
                        .collect(Collectors.toList());
            }
            Integer oldPartnerType = 0;
            for (Affiliates affiliateItem : allAffiliateList)
            {
                try
                {
                    Integer partnerType = affiliateItem.getPartnerType();
                    String partnerTypeValue = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "PartnerType",
                            partnerType + "");
                    if (oldPartnerType.intValue() != partnerType.intValue())
                    {
                        allAffiliateMap.put("PartnerType" + partnerType, partnerTypeValue);
                    }
                    allAffiliateMap.put(String.valueOf(affiliateItem.getAffiliateName()), affiliateItem.getAffiliateName());
                    oldPartnerType = partnerType;
                }
                catch (SystemException e)
                {
                    logger.warn("Error occurred while fetching partner type configuration.");
                }
            }
            if (affiliate != null)
            {
                allAffiliateMap.remove(affiliate.getAffiliateName());
            }
        }
        catch (SystemException | PortalException e)
        {
            logger.warn("Error occurred while fetching affiliate list.");
        }
        return allAffiliateMap;
    }


    public List<Affiliates> getAllAffiliateListByPartnerCategory(Long affiliateIndex, boolean allowExternalToInternalTransfers,
            Long transferFromAffiliateIndex, boolean allowTransfersUpwardsInHierarchy) throws AlepoRollBackException
    {
        List<Affiliates> finalAffiliateList = new ArrayList<>();
        Affiliates affiliate = null;
        try
        {
            List<Affiliates> allAffiliateList = new ArrayList<>();
            if (affiliateIndex == 0)
            {
                if (transferFromAffiliateIndex != 0)
                {
                    affiliate = AffiliatesLocalServiceUtil.getAffiliates(transferFromAffiliateIndex);
                }
                if (!allowExternalToInternalTransfers && affiliate != null && affiliate.getPartnerType() == 3)
                {
                    allAffiliateList = affiliatesPersistence.findByAccountStatusAndPartnerType(0, 3);
                }
                else
                {
                    allAffiliateList = affiliatesPersistence.findByAccountStatus(0);
                }
            }
            else
            {
                affiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
                if (!allowExternalToInternalTransfers && affiliate != null && affiliate.getPartnerType() == 3)
                {
                    AffiliateHierarchyLocalServiceUtil.getAllActiveChildAffiliates(affiliateIndex, allAffiliateList, 3);
                }
                else
                {
                    AffiliateHierarchyLocalServiceUtil.getAllActiveChildAffiliates(affiliateIndex, allAffiliateList);
                }
                allAffiliateList.addAll(AffiliateHierarchyLocalServiceUtil.getCoAffiliateInHierarchy(affiliateIndex));
            }
            if (!allowTransfersUpwardsInHierarchy)
            {
                List<Affiliates> upwardAffiliateList = new ArrayList<>();
                upwardAffiliateList.addAll(AffiliateHierarchyLocalServiceUtil.getUpwardsAffiliateHierarchy(transferFromAffiliateIndex));
                logger.debug(finalAffiliateList.size() + " allAffiliateList list before");
                for (Affiliates aff : allAffiliateList)
                {
                    boolean isAdd = !upwardAffiliateList.parallelStream()
                            .anyMatch((affiiate -> affiiate.getAffiliateIndex() == aff.getAffiliateIndex()));
                    if (isAdd)
                        finalAffiliateList.add(aff);
                }
                logger.debug(finalAffiliateList.size() + " allAffiliateList list after");
            }
            else if (affiliateIndex != 0)
            {
                List<Affiliates> upwardAffiliateList = new ArrayList<>();
                upwardAffiliateList.addAll(AffiliateHierarchyLocalServiceUtil.getUpwardsAffiliateHierarchy(transferFromAffiliateIndex));
                allAffiliateList.addAll(upwardAffiliateList);
                finalAffiliateList.addAll(allAffiliateList);
                logger.debug(finalAffiliateList.size() + " allAffiliateList list ");
            }
            else
            {
                finalAffiliateList.addAll(allAffiliateList);
            }
        }
        catch (SystemException | PortalException e)
        {
            logger.warn("Error occurred while fetching affiliate list.");
        }
        return finalAffiliateList;
    }


    /*
     * (non-Javadoc) returns true if the affiliate have the status passed
     * 
     * @see
     * com.alepo.product.ase.service.AffiliatesLocalService#isCurrentStatus(java.lang.
     * Long, int)
     */
    public boolean isCurrentStatus(Long affiliateIndex, int status) throws PortalException, SystemException
    {
        int currentStatus = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex).getAccountStatus();
        if (currentStatus != status)
        {
            return false;
        }
        return true;
    }


    /**
     * fetches the SystemUserExtended from affiliate Index.
     *
     * @param affiliates the affiliates
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    @Override
    public List<SystemUserExtended> fetchSystemUserExtendedByAffiliateIndex(Affiliates affiliates) throws SystemException, PortalException
    {
        long affiliateIndex = affiliates.getAffiliateIndex();
        DynamicQuery query = SystemUserExtendedLocalServiceUtil.dynamicQuery().add(RestrictionsFactoryUtil.eq("affiliateIndex", affiliateIndex));
        List<SystemUserExtended> listOfSystemUser = (List) SystemUserExtendedLocalServiceUtil.dynamicQuery(query);
        return listOfSystemUser;
    }


    /**
     * fetches the active system users from the affiliate Index.
     *
     * @param affiliateIndex the affiliateIndex
     * @throws SystemException the system exception
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public Map<Long, String> fetchActiveSystemUsersByAffiliateIndex(long affiliateIndex) throws SystemException
    {
        Map<Long, String> idAndNameMap = new HashMap<>();
        int maxResult = Integer.valueOf(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "data.max.fetchsize"));
        String query = SqlQueriesUtil.getInstance().getQuery("getActiveSystemUsersByAffiliateIndex");
        query = query.replace("AFF_INDEX", String.valueOf(affiliateIndex));
        logger.info("Executing Query to fetch the active system users for the affiliate index " + affiliateIndex + ": " + query);
        List<Object[]> userList = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 0, maxResult);
        for (Object[] user : userList)
        {
            idAndNameMap.put(Long.valueOf(String.valueOf(user[0])), String.valueOf(user[1]));
        }
        return idAndNameMap;
    }
}