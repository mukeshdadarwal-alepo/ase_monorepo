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
package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.crm.subscriber.service.base.SubscriberDetailLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the subscriber detail local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.SubscriberDetailLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberDetailLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.SubscriberDetail", service = AopService.class)
public class SubscriberDetailLocalServiceImpl extends SubscriberDetailLocalServiceBaseImpl
{

    /** The Constant logger. */
    private static final Log logger = LogFactoryUtil.getLog(SubscriberDetailLocalServiceImpl.class);

    /**
     * Add subscriber detail method is overridden to perform various validations before
     * adding the subscriber details to the database.
     * <ul>
     * <li>validate MBR</li>
     * <li>validate affiliate</li>
     * <li>set the default values or initialize subscriberDetail</li>
     * </ul>
     * .
     * 
     * @param subscriberDetail the subscriber detail
     * @return SubscriberDetail
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public SubscriberDetail addSubscriberDetail(SubscriberDetail subscriberDetail) throws SystemException, PortalException, AlepoRollBackException
    {
        validateMBR(subscriberDetail);
        setAffiliateIndex(subscriberDetail);
        subscriberDetail = setDefaultValue(subscriberDetail);
        subscriberDetail.setLastModify(new Date());
        SubscriberDetail subscriberDetailDb = super.addSubscriberDetail(subscriberDetail);
        return subscriberDetailDb;
    }


    /**
     * Updates the old subscriber details.
     * 
     * @param subscriberDetail
     * @return
     * @throws SystemException
     */
    public SubscriberDetail rollBackSubscriberDetail(SubscriberDetail subscriberDetail) throws SystemException
    {
        // TODO Auto-generated method stub
        return super.updateSubscriberDetail(subscriberDetail);
    }


    /**
     * Validates the subscriber MBR details. If found true, validates its parent
     * subscriber Id.
     * 
     * @param subscriberDetail the subscriber detail
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    protected void validateMBR(SubscriberDetail subscriberDetail) throws PortalException, SystemException
    {
        if (StringUtils.isEmpty(subscriberDetail.getParentUserID()))
        {
            return;
        }
        SubscriberDetail mBRUserDetails = getSubscriberDetails(subscriberDetail.getParentUserID());
        if (mBRUserDetails.isIsMbr())
        {
            subscriberDetail.setMbrUserIndex(mBRUserDetails.getUserIndex().intValue());
        }
    }


    /**
     * Returns the subscriber details via subscriber id.
     * 
     * @param subscriberID the subscriber id
     * @return the subscriber details
     * @throws NoSuchSubscriberException the no such subscriber exception
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public SubscriberDetail getSubscriberDetails(String subscriberID) throws NoSuchSubscriberException, PortalException, SystemException
    {
        Subscriber users = SubscriberLocalServiceUtil.getSubscriber(subscriberID);
        return getSubscriberDetail(users.getSubscriberIndex());
    }


    /**
     * Returns the subscriber details via mobile number.
     * 
     * @param mobile the subscriber id
     * @return the subscriber details
     * @throws NoSuchSubscriberException the no such subscriber exception
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public SubscriberDetail getSubscriberDetailsByMobile(String mobile) throws NoSuchSubscriberException, PortalException, SystemException
    {
        return subscriberDetailPersistence.findByMobile(mobile);
    }


    public SubscriberDetail getSubscriberDetailsByEmail(String email) throws NoSuchSubscriberException, PortalException, SystemException
    {
        return subscriberDetailPersistence.findByEmail(email);
    }


    /**
     * Sets the preferred currency for a subscriber. It reads from system configuration,
     * if found empty, then the default value is set as dollar.
     * 
     * @param subscriberDetail the subscriber detail
     * @return UserDetails
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    protected SubscriberDetail setDefaultValue(SubscriberDetail subscriberDetail) throws PortalException, SystemException
    {
        Iterator<String> keys = ConfUtil.getInstance().getKeyValues("PreferredCurrency", "Message.properties").keySet().iterator();
        String preferredCurrency = String.valueOf(keys.next());
        
        if (subscriberDetail.getCreateDate() == null)
        {
            DelegateContext context = DelegateHandlerThreadLocal.getThreadObect().getContext();
            if (context.containsKey("createDate") && !StringUtils.isEmpty(context.getStringValue("createDate")))
            {
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String dateString = (String) context.getKeyparamMap().get("createDate");
                try
                {
                    Date createDate = dateFormat.parse(dateString);
                    subscriberDetail.setCreateDate(createDate);
                }
                catch (ParseException e)
                {
                    logger.error("Date Parsing Error : " + e.getMessage());
                }
            }
            else
            {
                java.sql.Date d = new java.sql.Date(System.currentTimeMillis());
                subscriberDetail.setCreateDate(d);
            }
        }
        if (subscriberDetail.getUserCategory() == null)
        {
            subscriberDetail.setUserFieldsUpdateFor("0");
        }
        if (StringUtils.isBlank(subscriberDetail.getPreferredCurrency()))
        {
            if (StringUtils.isNotEmpty(preferredCurrency))
            {
                subscriberDetail.setPreferredCurrency(preferredCurrency);
            }
            else
            {
                subscriberDetail.setPreferredCurrency("Dollar");
            }
        }
        return subscriberDetail;
    }


    /**
     * Returns the list of affiliate subscribers.
     * 
     * @param affiliateIndex the affiliate index
     * @return List of affiliate Subscriber
     * @throws SystemException the system exception
     */
    public List<SubscriberDetail> getAffiliateSubscribers(Long affiliateIndex) throws SystemException
    {
        return this.subscriberDetailPersistence.findByAffiliateIndex(affiliateIndex.intValue());
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.SubscriberDetailLocalService#
     * addSubscriberDetailAsAffiliate(com.alepo.product.ase.model.SubscriberDetail)
     */
    public SubscriberDetail addSubscriberDetailAsAffiliate(SubscriberDetail subscriberDetail)
            throws PortalException, SystemException, AlepoRollBackException
    {
        //Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberDetail.getUserIndex());
        setDefaultValue(subscriberDetail);
        return super.addSubscriberDetail(subscriberDetail);
    }


    /**
     * Sets the affiliate index. Throws exception if the affiliate name is not valid and
     * if affiliate is not Active.
     * 
     * @param subscriberDetail the new affiliate index
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     */
    public void setAffiliateIndex(SubscriberDetail subscriberDetail) throws AlepoRollBackException, SystemException, PortalException
    {
        if (StringUtils.isNotEmpty(subscriberDetail.getAffiliateName()))
        {
            try
            {
                Long affiliateIndex = AffiliatesLocalServiceUtil.validateAffiliate(subscriberDetail.getAffiliateName());
                int currentStatus = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex).getAccountStatus();
                if (currentStatus != AffiliateState.Active.getIntValue())
                {
                    throw new AlepoRollBackException(KEY_OPERATION_NOT_ALLOWED_AFFILIATE_NOT_ACTIVE, subscriberDetail.getAffiliateName());
                }
                subscriberDetail.setAffiliateIndex(affiliateIndex.intValue());
            }
            catch (NoSuchAffiliatesException e)
            {
                throw new AlepoRollBackException(AFFILIATE_NOT_PRESENT_FOR_GIVEN_NAME, subscriberDetail.getAffiliateName());
            }
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.SubscriberDetailLocalService#
     * getChlidSubscriberDetails (int)
     */
    public List<SubscriberDetail> getChlidSubscriberDetails(int parentSubscriberIndex) throws SystemException
    {
        return subscriberDetailPersistence.findByChlidSubscribers(parentSubscriberIndex);
    }


    /**
     * Sets the new plan index for EOP switch.
     * 
     * @param subscriberIndex
     * @param productIndex
     * @throws PortalException
     * @throws SystemException
     */
    public void setNewPlanIndexForEOP(long subscriberIndex, int productIndex) throws PortalException, SystemException, AlepoRollBackException
    {
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
        SubscriberType subscriberType = subscriber.getType();
        if (subscriberType == SubscriberType.NON_CYCLIC)
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_EOP_NOT_ALLOEWD_FOR_PREPAID_SUBSCRIBER);
        }
        else
        {
            SubscriberDetail subscriberDetail = getSubscriberDetail(subscriberIndex);
            subscriberDetail.setNewPlanIndex(productIndex);
            subscriberDetail.setOnExpireAction(1);
            updateSubscriberDetail(subscriberDetail);
        }
    }


    /**
     * Updates the subscriberDetail, sets the new date for each update.
     * 
     * @param subscriberDetail the subscriberDetail
     * @return the subscriberDetail
     * @throws SystemException the system exception
     */
    @Override
    public SubscriberDetail updateSubscriberDetail(SubscriberDetail subscriberDetail) throws SystemException
    {
        subscriberDetail.setLastModify(new Date());
        SubscriberDetail updateSubscriberDetail = super.updateSubscriberDetail(subscriberDetail);       
        return updateSubscriberDetail;
    }


    public void reIndex(SubscriberDetail entry) throws SystemException
    {
        try
        {
            SubscriberIndexer subscriberIndexer = new SubscriberIndexer();
            ExpandoBridge expandoBridge = null;
            subscriberIndexer.updateEntry(entry, expandoBridge);
        }
        catch (SearchException se)
        {
            logger.fatal(se.getMessage());
            logger.debug(se);
        }
    }


    public void resetOnExpirationAction(long subscriberIndex) throws PortalException, SystemException
    {
        SubscriberDetail subscriberDetail = getSubscriberDetail(subscriberIndex);
        subscriberDetail.setOnExpireAction(0);
        updateSubscriberDetail(subscriberDetail);
    }
    
    public String getUserAccountType(long subscriberIndex) {
    	Locale locale = CommonUtils.getUserLocale();
    	String statusMessage = LanguageUtil.get(locale, "ACCOUNT_TYPE_LEVEL1");
    	SubscriberHierarchy subHierarchy = SubscriberHierarchyLocalServiceUtil.findBySubscriberIndex(subscriberIndex);
    	if(subHierarchy != null) {
    		statusMessage = "Level " + subHierarchy.getLevel();
    	}
    	return statusMessage;
    }
}