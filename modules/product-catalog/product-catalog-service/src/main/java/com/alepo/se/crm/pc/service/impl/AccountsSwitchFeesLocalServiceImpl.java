package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.model.AccountsSwitchFees;
import com.alepo.se.crm.pc.service.AccountsSwitchFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.AccountsSwitchFeesLocalServiceBaseImpl;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * The AccountsSwitchFeesLocalServiceImpl class provides a concrete implementation of the
 * AccountsSwitchFeesLocalServiceBaseImpl. It is responsible for handling business logic
 * associated with account switching fees within the service layer.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.AccountsSwitchFees", service = AopService.class)
public class AccountsSwitchFeesLocalServiceImpl extends AccountsSwitchFeesLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.AccountsSwitchFeesLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.AccountsSwitchFeesLocalServiceUtil</code>.
     */

    /**
     * Retrieves a list of fees associated with account switching for multiple scenarios.
     * This method compiles fees for different operation codes or conditions based on the
     * provided context, source and destination product indices.
     *
     * @param ctxMap The context map containing additional information required for fee
     *            calculation.
     * @param productIndex The index of the source product.
     * @param destProductIndex The index of the destination product.
     * @param operationCode The operation code that may affect the fee calculation.
     * @return A list of AccountsSwitchFees objects, each representing fees for a
     *         potential account switch scenario.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<AccountsSwitchFees> getAccountsSwitchFeess(Map<String, Object> ctxMap, int productIndex, int destProductIndex, String operationCode)
            throws SystemException
    {
        DynamicQuery dynamicQuery = AccountsSwitchFeesLocalServiceUtil.dynamicQuery();
        if (ctxMap.containsKey("adminImmediate"))
        {
            dynamicQuery = dynamicQuery.add(RestrictionsFactoryUtil.eq("adminImmediate", true));
        }
        else if (operationCode.equalsIgnoreCase("switchProductEOP") && StringPoolExt.SOURCE_WSRC.equalsIgnoreCase(ContextHelperUtil.getSubsystem()))
        {
            dynamicQuery = dynamicQuery.add(RestrictionsFactoryUtil.eq("userPeriodEnd", true));
        }
        else if (operationCode.equalsIgnoreCase("switchProductEOP"))
        {
            dynamicQuery = dynamicQuery.add(RestrictionsFactoryUtil.eq("adminPeriodEnd", true));
        }
        else if (operationCode.equalsIgnoreCase("SwitchProduct") && StringPoolExt.SOURCE_WSRC.equalsIgnoreCase(ContextHelperUtil.getSubsystem()))
        {
            dynamicQuery = dynamicQuery.add(RestrictionsFactoryUtil.eq("userImmediate", true));
        }
        else if (operationCode.equalsIgnoreCase("SwitchProduct"))
        {
            dynamicQuery = dynamicQuery.add(RestrictionsFactoryUtil.eq("adminImmediate", true));
        }
        else if (ctxMap.containsKey("switchType") && "now".equalsIgnoreCase(String.valueOf(ctxMap.get("switchType"))))
        {
            dynamicQuery = dynamicQuery.add(RestrictionsFactoryUtil.eq("userImmediate", true));
        }
        else if (ctxMap.containsKey("switchType") && "eop".equalsIgnoreCase(String.valueOf(ctxMap.get("switchType"))))
        {
            dynamicQuery = dynamicQuery.add(RestrictionsFactoryUtil.eq("userPeriodEnd", true));
        }
        DynamicQuery query = dynamicQuery.add(RestrictionsFactoryUtil.or(PropertyFactoryUtil.forName("origAccountIndex").eq(0),
                PropertyFactoryUtil.forName("origAccountIndex").eq(productIndex)));
        query.add(RestrictionsFactoryUtil.or(PropertyFactoryUtil.forName("destAccountIndex").eq(0),
                PropertyFactoryUtil.forName("destAccountIndex").eq(destProductIndex)));
        List<AccountsSwitchFees> listAccountsSwitchFees = (List) AccountsSwitchFeesLocalServiceUtil.dynamicQuery(query);
        return listAccountsSwitchFees;
    }


    /**
     * Retrieves the fee associated with switching accounts from one product to another.
     * The method uses context information, source and destination product indices, and an
     * operation code to determine the appropriate switching fee.
     *
     * @param ctxMap The context map containing additional information required for fee
     *            calculation.
     * @param productIndex The index of the source product.
     * @param destProductIndex The index of the destination product.
     * @param OperationCode The operation code representing the type of account switch.
     * @return AccountsSwitchFees object representing the calculated fee for the account
     *         switch.
     *
     * @AIGeneratedComment.
     */
    public AccountsSwitchFees getAccountSwithingFee(Map<String, Object> ctxMap, int productIndex, int destProductIndex, String OperationCode)
            throws PortalException, SystemException
    {
        List<AccountsSwitchFees> listAccountsSwitchFees = getAccountsSwitchFeess(ctxMap, productIndex, destProductIndex, OperationCode);
        AccountsSwitchFees accountsSwitchFee = null;
        if (listAccountsSwitchFees.size() == 1)
        {
            accountsSwitchFee = (AccountsSwitchFees) listAccountsSwitchFees.get(0);
        }
        else
        {
            for (AccountsSwitchFees accountsSwitchingFee : listAccountsSwitchFees)
            {
                if (accountsSwitchingFee.getOrigAccountIndex() != 0 && accountsSwitchingFee.getDestAccountIndex() != 0)
                {
                    accountsSwitchFee = accountsSwitchingFee;
                    break;
                }
                else if (accountsSwitchingFee.getOrigAccountIndex() != 0 && accountsSwitchingFee.getDestAccountIndex() == 0)
                {
                    accountsSwitchFee = accountsSwitchingFee;
                    break;
                }
                else if (accountsSwitchingFee.getOrigAccountIndex() == 0 && accountsSwitchingFee.getDestAccountIndex() != 0)
                {
                    accountsSwitchFee = accountsSwitchingFee;
                    break;
                }
                else if (accountsSwitchingFee.getOrigAccountIndex() == 0 && accountsSwitchingFee.getDestAccountIndex() == 0)
                {
                    accountsSwitchFee = accountsSwitchingFee;
                    break;
                }
            }
        }
        return accountsSwitchFee;
    }
}
