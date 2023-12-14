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
package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.exception.NoSuchTaxTypesException;
import com.alepo.se.crm.pc.model.TaxTypes;
import com.alepo.se.crm.pc.service.TaxTypesLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.TaxTypesLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the tax types local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.TaxTypesLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TaxTypesLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.TaxTypes", service = AopService.class)
public class TaxTypesLocalServiceImpl extends TaxTypesLocalServiceBaseImpl
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(TaxTypesLocalServiceImpl.class);


    /**
     * Adds the tax policy with given tax policy object.
     *
     * @param taxTypes the tax types
     * @return taxTypes
     * @throws SystemException the system exception
     * @throws NoSuchTaxTypesException the no such tax types exception
     */
    public TaxTypes addTaxTypes(TaxTypes taxTypes) throws SystemException
    {
        logger.info("Adding " + taxTypes + "tax policy into the system");
        taxTypes = super.addTaxTypes(taxTypes);
        return getTaxTypes(taxTypes.getName());
    }


    /**
     * Deletes the tax policy with given tax policy object, if it's not associated with
     * any billing policy.
     *
     * @param taxTypes the tax types
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public TaxTypes deleteTaxTypes(TaxTypes taxTypes) throws SystemException, AlepoRollBackException
    {
        logger.info("Checking" + taxTypes + " Tax Types association with billing policy before deletion");
        DependentCheckUtil.getInstance().validateDependencies("taxTypes", taxTypes.getName(), taxTypes);
        return taxTypesPersistence.remove(taxTypes);
    }


    /*
     * Returns the tax types.
     * 
     * @see
     * com.alepo.product.ase.service.TaxTypesLocalService#getTaxTypes(java.lang.String)
     */
    @Override
    public TaxTypes getTaxTypes(String name) throws SystemException
    {
        try
        {
            DynamicQuery query = TaxTypesLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("name").eq(name));
            return (TaxTypes) TaxTypesLocalServiceUtil.dynamicQuery(query).get(0);
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }
}