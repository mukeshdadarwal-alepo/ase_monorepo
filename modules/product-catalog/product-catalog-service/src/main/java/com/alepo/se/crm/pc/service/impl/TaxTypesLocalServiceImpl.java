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
 * Provides a concrete implementation of local service for managing TaxTypes. This service
 * allows for creating, retrieving, updating, and deleting tax type records.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.TaxTypes", service = AopService.class)
public class TaxTypesLocalServiceImpl extends TaxTypesLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.TaxTypesLocalService</code> via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.TaxTypesLocalServiceUtil</code>.
     */

    private static Log logger = LogFactoryUtil.getLog(TaxTypesLocalServiceImpl.class);


    /**
     * Adds a new TaxTypes object to the database.
     *
     * @param taxTypes The TaxTypes object to add.
     * @return The TaxTypes object that was added to the database.
     * @throws SystemException if there is a system-level error during the addition
     *             operation.
     *
     * @AIGeneratedComment.
     */
    public TaxTypes addTaxTypes(TaxTypes taxTypes) throws SystemException
    {
        logger.info("Adding " + taxTypes + "tax policy into the system");
        taxTypes = super.addTaxTypes(taxTypes);
        return getTaxTypes(taxTypes.getName());
    }


    /**
     * Deletes the specified TaxTypes object from the database.
     *
     * @param taxTypes The TaxTypes object to delete.
     * @return The deleted TaxTypes object.
     * @throws SystemException if there is a system-level error during the delete
     *             operation.
     * @throws AlepoRollBackException if there is a rollback condition met during the
     *             delete operation.
     *
     * @AIGeneratedComment.
     */
    public TaxTypes deleteTaxTypes(TaxTypes taxTypes) throws SystemException, AlepoRollBackException
    {
        logger.info("Checking" + taxTypes + " Tax Types association with billing policy before deletion");
        DependentCheckUtil.getInstance().validateDependencies("taxTypes", taxTypes.getName(), taxTypes);
        return taxTypesPersistence.remove(taxTypes);
    }


    /**
     * Retrieves a TaxTypes object based on the given name.
     *
     * @param name The name of the tax type to retrieve.
     * @return The TaxTypes object associated with the specified name, or null if not
     *         found.
     * @throws SystemException if there is an issue with the underlying system or database
     *             access.
     *
     * @AIGeneratedComment.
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
