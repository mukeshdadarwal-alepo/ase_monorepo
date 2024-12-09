package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.exception.NoSuchTaxTypesExtendedException;
import com.alepo.se.crm.pc.model.TaxTypesExtended;
import com.alepo.se.crm.pc.service.base.TaxTypesExtendedLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import org.osgi.service.component.annotations.Component;


/**
 * The TaxTypesExtendedLocalServiceImpl class provides a concrete implementation of the
 * TaxTypesExtendedLocalServiceBaseImpl. It is used to handle business logic for the
 * TaxTypesExtended entity.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.TaxTypesExtended", service = AopService.class)
public class TaxTypesExtendedLocalServiceImpl extends TaxTypesExtendedLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.TaxTypesExtendedLocalService</code> via injection
     * or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.TaxTypesExtendedLocalServiceUtil</code>.
     */

    /**
     * Retrieves the TaxTypesExtended entity based on the provided tax type index.
     *
     * @param taxTypeIndex The index of the tax type to search for.
     * @return The TaxTypesExtended entity if found, otherwise null.
     *
     * @AIGeneratedComment.
     */
    public TaxTypesExtended findByTaxTypeIndex(long taxTypeIndex)
    {
        try
        {
            return taxTypesExtendedPersistence.findByTaxTypeIndex(taxTypeIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (NoSuchTaxTypesExtendedException | SystemException e)
        {
            return null;
        }
    }
}
