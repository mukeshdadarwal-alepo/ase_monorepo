package com.alepo.se.crm.subscriber.model.impl;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang.StringUtils;

import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.petra.string.StringPool;


/**
 * The extended model implementation for the SwitchProductConfigEOPDetails service.
 * Represents a row in the &quot;switchproductconfigeopdetails&quot; database table, with
 * each column mapped to a property of this class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods
 * are added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
@SuppressWarnings("serial")
public class SwitchProductConfigEOPDetailsImpl extends SwitchProductConfigEOPDetailsBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a switch product
     * config eop details model instance should use the {@link
     * com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails} interface instead.
     */

    public SwitchProductConfigEOPDetailsImpl()
    {
    }


    public SwitchProductConfigEOPDetails deepClone()
    {
        SwitchProductConfigEOPDetails transaction;
        try
        {
            transaction = (SwitchProductConfigEOPDetails) BeanUtils.cloneBean(this);
            return transaction;
        }
        catch (Exception e)
        {
            return null;
        }
    }


    public void updateTokens(ServiceOptions serviceOption) throws PortalException, SystemException, AlepoRollBackException
    {
        StringBuilder serviceTokens = new StringBuilder();
        serviceTokens.append(serviceOption.getProvidesTokens());
        if (StringUtils.isNotBlank(serviceOption.getProvidesTokens()) && StringUtils.isNotBlank(serviceOption.fetchCreditLimitToken()))
        {
            serviceTokens.append(StringPool.COMMA);
        }
        serviceTokens.append(serviceOption.fetchCreditLimitToken());
        setServiceTokens(serviceTokens.toString());
        evaluateRatingTokens(serviceOption);
    }


    private void evaluateRatingTokens(ServiceOptions serviceOption) throws SystemException, PortalException, AlepoRollBackException
    {
        Services service = serviceOption.fetchService();
        String ratingTokens = serviceOption.calculateRatingTokens();
        if (service.getServiceType() == 3)
        {
            String priorityTokens = ServiceOptionsLocalServiceUtil.getPriorityTokensJSON(getEndDate(), serviceOption);
            setPriorityTokens(priorityTokens);
        }
        else
        {
            setRatingTokens(ratingTokens);
        }
    }


    public ServiceOptions fetchServiceOption() throws PortalException, SystemException
    {
        return ServiceOptionsLocalServiceUtil.getServiceOptions((long) getServiceOptionIndex());
    }


    public Services fetchService() throws PortalException, SystemException
    {
        return ServicesLocalServiceUtil.getServices((long) getServiceIndex());
    }
}