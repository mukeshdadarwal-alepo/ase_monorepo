package com.alepo.se.crm.reseller.service.impl;

import com.alepo.se.crm.reseller.model.AffiliateAllowances;
import com.alepo.se.crm.reseller.service.base.AffiliateAllowancesLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.Collections;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing AffiliateAllowances.
 *
 * This class implements the business logic for creating, updating, and retrieving
 * AffiliateAllowances entries. It extends the base service implementation to leverage
 * common service functionalities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.reseller.model.AffiliateAllowances", service = AopService.class)
public class AffiliateAllowancesLocalServiceImpl extends AffiliateAllowancesLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.reseller.service.AffiliateAllowancesLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.reseller.service.AffiliateAllowancesLocalServiceUtil</code>.
     */

    protected static final Log logger = LogFactoryUtil.getLog(AffiliateAllowancesLocalServiceImpl.class);


    /**
     * Fetches a single AffiliateAllowances entry based on the affiliate index and bank
     * type index.
     *
     * @param affiliateIndex The index of the affiliate.
     * @param bankTypeIndex The index of the bank type.
     * @return The AffiliateAllowances object if found, or null if not found.
     *
     * @AIGeneratedComment.
     */
    public AffiliateAllowances fetchByAffiliateIndexAndBankTypeIndex(long affiliateIndex, long bankTypeIndex)
    {
        try
        {
            return affiliateAllowancesPersistence.fetchByAffiliateIndexAndBankTypeIndex(affiliateIndex, bankTypeIndex,
                    CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger.info("Couldn't find the record for the provided affiliateIndex:" + affiliateIndex + " and bankTypeIndex:" + bankTypeIndex);
            return null;
        }
    }


    /**
     * Retrieves a list of AffiliateAllowances for a given affiliate index.
     *
     * @param affiliateIndex The index of the affiliate for which allowances are to be
     *            retrieved.
     * @return A list of AffiliateAllowances associated with the specified affiliate
     *         index.
     *
     * @AIGeneratedComment.
     */
    public List<AffiliateAllowances> findByAffiliateIndex(long affiliateIndex)
    {
        try
        {
            return affiliateAllowancesPersistence.findByAffiliateIndex(affiliateIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger.info("Couldn't find the record for the provided affiliateIndex:" + affiliateIndex);
        }
        return Collections.emptyList();
    }
}
