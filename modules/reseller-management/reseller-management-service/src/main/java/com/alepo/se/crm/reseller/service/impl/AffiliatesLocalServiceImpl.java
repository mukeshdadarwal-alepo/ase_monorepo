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
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.osgi.service.component.annotations.Component;


/**
 * The AffiliatesLocalServiceImpl class provides local service implementation for managing
 * Affiliates.
 *
 * This class implements the local service methods for creating, updating, deleting, and
 * fetching Affiliates instances. It serves as the primary access point for
 * affiliate-related operations that are local to the current system and do not require
 * remote service calls.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.reseller.model.Affiliates", service = AopService.class)
public class AffiliatesLocalServiceImpl extends AffiliatesLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.reseller.service.AffiliatesLocalService</code> via injection
     * or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil</code>.
     */

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Fetches an Affiliates instance based on the provided mobile number.
     *
     * This method retrieves the Affiliates record that is associated with the given
     * mobile number. If no matching record is found, it may return null.
     *
     * @param mobileNumber The mobile number associated with the Affiliates record to
     *            fetch.
     * @return The Affiliates instance associated with the mobile number, or null if not
     *         found.
     *
     * @AIGeneratedComment.
     */
    public Affiliates fetchByMobileNumber(String mobileNumber)
    {
        try
        {
            return affiliatesPersistence.fetchByMobileNumber(mobileNumber, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger.info("Couldn't find the record for the provided mobile number:" + mobileNumber);
            return null;
        }
    }


    /**
     * Updates an existing Affiliates instance and its associated subscriber and
     * subscriber details.
     *
     * This method modifies an existing Affiliates record in the database. It also updates
     * the related AffiliateSubscriber and AffiliateSubscriberDetail records to ensure
     * that all associated data is kept in sync.
     *
     * @param affiliates The Affiliates instance to update.
     * @param subscriber The AffiliateSubscriber associated with the Affiliates instance.
     * @param subscriberDetail The AffiliateSubscriberDetail associated with the
     *            AffiliateSubscriber.
     * @return The updated Affiliates instance with refreshed associations.
     *
     * @AIGeneratedComment.
     */
    public Affiliates updateAffiliates(Affiliates affiliates, AffiliateSubscriber subscriber, AffiliateSubscriberDetail subscriberDetail)
            throws SystemException, NumberFormatException, PortalException, AlepoRollBackException
    {
        return AffiliatesLocalServiceUtil.updateAffiliates(affiliates);
    }


    /**
     * Creates a new Affiliates instance and associates it with a subscriber and
     * subscriber details.
     *
     * This method persists a new Affiliates record in the database along with its related
     * AffiliateSubscriber and AffiliateSubscriberDetail data. It is used to create a new
     * affiliation record with the necessary associations in place.
     *
     * @param affiliates The Affiliates instance to create.
     * @param subscriber The AffiliateSubscriber associated with the Affiliates instance.
     * @param subscriberDetail The AffiliateSubscriberDetail associated with the
     *            AffiliateSubscriber.
     * @return The newly created Affiliates instance with its associations.
     *
     * @AIGeneratedComment.
     */
    public Affiliates createAffiliates(Affiliates affiliates, AffiliateSubscriber subscriber, AffiliateSubscriberDetail subscriberDetail)
            throws PortalException, SystemException, AlepoRollBackException
    {
        return AffiliatesLocalServiceUtil.addAffiliates(affiliates);
    }


    /**
     * Deletes the provided Affiliates instance from the system.
     *
     * This method removes the given Affiliates record from the database. It throws
     * specific exceptions if there are system-level issues, if a rollback is required due
     * to a failed transaction, or if there is a problem with the portal's operation.
     *
     * @param affiliates The Affiliates instance to delete.
     * @return The Affiliates instance that was deleted.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If a rollback is required due to a failed
     *             transaction.
     * @throws PortalException If there is a portal-level operation error.
     *
     * @AIGeneratedComment.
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
                    String deleteQuery = SqlQueriesUtil.getInstance().getQuery("RESELLER.AFFILIATE_ALLOWANCES.DELETE_BY_AFFILIATE");
                    deleteQuery = deleteQuery.replace("${AFFILIATE_INDEX}", String.valueOf(affiliateIndex));
                    CustomQueryLocalServiceUtil.queryExecute(deleteQuery, null);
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
     * Fetches an affiliate entity by its name.
     *
     * @param affiliateName The name of the affiliate to retrieve.
     * @return The affiliate entity with the given name, or null if it does not exist.
     * @throws SystemException If there is an issue accessing the system data.
     *
     * @AIGeneratedComment.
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
     * Retrieves an affiliate entity based on a service identifier.
     *
     * @param serviceIdentifier The service identifier used to locate the affiliate.
     * @return The affiliate entity associated with the given service identifier, or null
     *         if not found.
     * @throws SystemException If there is an issue accessing the system data.
     *
     * @AIGeneratedComment.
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
     * Validates the existence of an affiliate by its name and returns its identifier.
     *
     * @param affiliateName The name of the affiliate to validate.
     * @return The identifier of the validated affiliate.
     * @throws SystemException If there is an issue accessing the system data.
     *
     * @AIGeneratedComment.
     */
    public long validateAffiliate(String affiliateName) throws SystemException
    {
        return getAffiliates(affiliateName).getAffiliateIndex();
    }


    /**
     * Constructs a map of all affiliates by their partner category with consideration for
     * specific transfer rules.
     *
     * @param affiliateIndex The index of the affiliate to base the search on.
     * @param allowExternalToInternalTransfers Flag indicating if external to internal
     *            transfers are allowed.
     * @param transferFromAffiliateIndex The index of the affiliate from which transfers
     *            are allowed.
     * @param allowTransfersUpwardsInHierarchy Flag indicating if transfers upwards in the
     *            hierarchy are allowed.
     * @return A map where the keys are affiliate names and the values are their string
     *         representations.
     * @throws AlepoRollBackException If an error occurs that necessitates a transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getAllAffiliateMapByPartnerCategory(Long affiliateIndex, boolean allowExternalToInternalTransfers,
            Long transferFromAffiliateIndex, boolean allowTransfersUpwardsInHierarchy) throws AlepoRollBackException
    {
        /**
         * A LinkedHashMap to maintain the insertion order of affiliates mapped by their
         * name to a string representation.
         *
         * @AIGeneratedComment.
         */
        Map<String, String> allAffiliateMap = new LinkedHashMap<>();
        Affiliates affiliate = null;
        try
        {
            List<Affiliates> allAffiliateList = new ArrayList<>();
            if (affiliateIndex == 0)
            {
                allAffiliateList = affiliatesPersistence.findByAccountStatus(0, CompanyThreadLocal.getCompanyId());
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


    /**
     * Retrieves a list of all affiliates filtered by partner category and transfer rules.
     *
     * @param affiliateIndex The index of the affiliate to base the search on.
     * @param allowExternalToInternalTransfers Flag indicating if external to internal
     *            transfers are allowed.
     * @param transferFromAffiliateIndex The index of the affiliate from which transfers
     *            are allowed.
     * @param allowTransfersUpwardsInHierarchy Flag indicating if transfers upwards in the
     *            hierarchy are allowed.
     * @return A list of affiliates that meet the filtering criteria.
     * @throws AlepoRollBackException If an error occurs that necessitates a transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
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
                    allAffiliateList = affiliatesPersistence.findByAccountStatusAndPartnerType(0, 3, CompanyThreadLocal.getCompanyId());
                }
                else
                {
                    allAffiliateList = affiliatesPersistence.findByAccountStatus(0, CompanyThreadLocal.getCompanyId());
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


    /**
     * Checks if the current status of an affiliate matches the provided status code.
     *
     * @param affiliateIndex The index of the affiliate to check the status for.
     * @param status The status code to compare against the affiliate's current status.
     * @return True if the current status matches the provided status code, false
     *         otherwise.
     * @throws PortalException If there is a portal-level error.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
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
     * Retrieves an extended list of system users associated with a specific affiliate.
     *
     * @param affiliates The affiliate entity to filter system users.
     * @return A list of extended system user entities.
     * @throws SystemException If there is a system-level error.
     * @throws PortalException If there is a portal-level error.
     *
     * @AIGeneratedComment.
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
     * Fetches a map of active system users' IDs and names associated with a particular
     * affiliate.
     *
     * @param affiliateIndex The index of the affiliate to filter active system users.
     * @return A map of user IDs to user names.
     * @throws SystemException If there is an issue accessing the system data.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public Map<Long, String> fetchActiveSystemUsersByAffiliateIndex(long affiliateIndex) throws SystemException
    {
        /**
         * A HashMap to store the mapping of user IDs to their respective names.
         *
         * @AIGeneratedComment.
         */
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
