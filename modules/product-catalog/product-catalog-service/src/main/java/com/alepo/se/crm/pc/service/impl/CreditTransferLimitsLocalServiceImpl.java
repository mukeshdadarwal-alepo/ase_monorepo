package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.exception.NoSuchCreditTransferLimitsException;
import com.alepo.se.crm.pc.model.CreditTransferLimits;
import com.alepo.se.crm.pc.service.CreditTransferLimitsLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.CreditTransferLimitsLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing CreditTransferLimits. This class
 * implements the business logic for adding, retrieving, and managing credit transfer
 * limit data. It extends the base service implementation to provide additional
 * functionality specific to credit transfer limits.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.CreditTransferLimits", service = AopService.class)
public class CreditTransferLimitsLocalServiceImpl extends CreditTransferLimitsLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.CreditTransferLimitsLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.CreditTransferLimitsLocalServiceUtil</code>.
     */

    /**
     * Adds a new CreditTransferLimits entity to the system. This method is used to create
     * a new set of credit transfer limits.
     *
     * @param creditTransferLimits The CreditTransferLimits entity to add.
     * @return The newly added CreditTransferLimits entity with generated identifiers and
     *         other auto-generated fields (if any).
     * @throws SystemException if there is an error during the operation.
     *
     * @AIGeneratedComment.
     */
    public CreditTransferLimits addCreditTransferLimits(CreditTransferLimits creditTransferLimits) throws SystemException
    {
        DynamicQuery dynamicQuery = CreditTransferLimitsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("creditTransferPolicyIndex").eq(creditTransferLimits.getCreditTransferPolicyIndex()))
                .add(PropertyFactoryUtil.forName("limitType").eq(creditTransferLimits.getLimitType()))
                .add(PropertyFactoryUtil.forName("bankTypeIndex").eq(creditTransferLimits.getBankTypeIndex()));
        List<CreditTransferLimits> list = (List) CreditTransferLimitsLocalServiceUtil.dynamicQuery(dynamicQuery, 0, 1);
        if (list != null && list.size() > 0)
        {
            throw new SystemException();
        }
        return super.addCreditTransferLimits(creditTransferLimits);
    }


    /**
     * Finds all CreditTransferLimits entities associated with a particular credit
     * transfer policy index. This method is used to retrieve all limit configurations for
     * a given policy.
     *
     * @param creditTransferPolicyIndex The credit transfer policy index to search for.
     * @return A list of CreditTransferLimits entities.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public List<CreditTransferLimits> findByCreditTransferPolicyIndex(long creditTransferPolicyIndex) throws PortalException, SystemException
    {
        return this.creditTransferLimitsPersistence.findByCreditTransferPolicyIndex(creditTransferPolicyIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a CreditTransferLimits entity based on a combination of credit transfer
     * policy index, limit type, and bank type index. This method is useful for obtaining
     * specific limit settings that apply to a particular policy at a given bank.
     *
     * @param creditTransferPolicyIndex The index of the credit transfer policy.
     * @param limitType The type of limit to retrieve (e.g., daily, monthly).
     * @param bankTypeIndex The index of the bank type.
     * @return The CreditTransferLimits entity matching the criteria, or null if not
     *         found.
     *
     * @AIGeneratedComment.
     */
    public CreditTransferLimits findByPolicyLimitypeAndBank(long creditTransferPolicyIndex, int limitType, long bankTypeIndex)
    {
        try
        {
            return this.creditTransferLimitsPersistence.findByPolicyLimitypeAndBank(creditTransferPolicyIndex, limitType, bankTypeIndex,
                    CompanyThreadLocal.getCompanyId());
        }
        catch (NoSuchCreditTransferLimitsException | SystemException e)
        {
            return null;
        }
    }
}
