package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.exception.NoSuchFeesTypeException;
import com.alepo.se.crm.pc.model.FeesType;
import com.alepo.se.crm.pc.service.base.FeesTypeLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides a concrete implementation of the local service for managing FeesType entities.
 * This class handles business logic associated with FeesType objects, extending the base
 * service implementation.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.FeesType", service = AopService.class)
public class FeesTypeLocalServiceImpl extends FeesTypeLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.FeesTypeLocalService</code> via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.FeesTypeLocalServiceUtil</code>.
     */

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Searches for a FeesType by its name.
     *
     * @param name The name of the FeesType to find.
     * @return The FeesType object with the specified name.
     * @throws NoSuchFeesTypeException If no FeesType with the given name is found.
     * @throws SystemException If a system error occurs.
     *
     * @AIGeneratedComment.
     */
    public FeesType findByName(String name) throws NoSuchFeesTypeException, SystemException
    {
        return this.feesTypePersistence.findByName(name, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Finds a FeesType object by its General Ledger (GL) code.
     *
     * @param glCode The GL code associated with the FeesType.
     * @return The FeesType object with the corresponding GL code, or null if not found.
     *
     * @AIGeneratedComment.
     */
    public FeesType findByGLCode(int glCode)
    {
        try
        {
            return this.feesTypePersistence.findByGLCode(glCode, CompanyThreadLocal.getCompanyId());
        }
        catch (NoSuchFeesTypeException | SystemException e)
        {
            logger.trace(e.getCause());
            return null;
        }
    }


    /**
     * Retrieves a list of FeesType objects based on the fee category.
     *
     * @param category The category of fees to filter by.
     * @return A list of FeesType objects that belong to the specified category.
     *
     * @AIGeneratedComment.
     */
    public List<FeesType> findByFeeCategory(int category)
    {
        try
        {
            return this.feesTypePersistence.findByFeeCategory(category, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger.error("An error occurred while finding FeesType by fee category: " + e.getMessage());
            return null;
        }
    }
}
