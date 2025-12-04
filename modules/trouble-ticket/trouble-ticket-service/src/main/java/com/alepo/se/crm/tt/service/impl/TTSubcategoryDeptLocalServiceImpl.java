package com.alepo.se.crm.tt.service.impl;

import com.alepo.se.crm.tt.model.TTSubcategoryDept;
import com.alepo.se.crm.tt.service.base.TTSubcategoryDeptLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides a local service implementation for managing TTSubcategoryDept entities. This
 * service handles business logic associated with TTSubcategoryDept entities and interacts
 * with lower-level data access layers.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.tt.model.TTSubcategoryDept", service = AopService.class)
public class TTSubcategoryDeptLocalServiceImpl extends TTSubcategoryDeptLocalServiceBaseImpl
{

    /**
     * Fetches a list of TTSubcategoryDept entities based on the subcategory index
     * provided.
     *
     * @param subcategoryIndex The index of the subcategory for which departments are to
     *            be retrieved.
     * @return A list of TTSubcategoryDept entities related to the given subcategory
     *         index.
     * @throws SystemException if there is a problem with the data access layer.
     *
     * @AIGeneratedComment.
     */
    public List<TTSubcategoryDept> getSubcategoryDept(long subcategoryIndex) throws SystemException
    {
        return this.ttSubcategoryDeptPersistence.findBySubCategoryDepartment(subcategoryIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of TTSubcategoryDept entities associated with a specific category
     * department.
     *
     * @param categoryIndex The index of the category department to search for.
     * @return A list of TTSubcategoryDept entities that belong to the specified category
     *         department.
     * @throws SystemException if there is an error accessing the data source.
     *
     * @AIGeneratedComment.
     */
    public List<TTSubcategoryDept> findByCategoryDepartment(long categoryIndex) throws SystemException
    {
        return this.ttSubcategoryDeptPersistence.findByCategoryDepartment(categoryIndex, CompanyThreadLocal.getCompanyId());
    }
}
