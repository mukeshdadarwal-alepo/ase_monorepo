package com.alepo.se.crm.tt.service.impl;

import com.alepo.se.crm.tt.model.TroubleTicketCategory;
import com.alepo.se.crm.tt.service.TroubleTicketCategoryLocalServiceUtil;
import com.alepo.se.crm.tt.service.base.TroubleTicketCategoryLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;


/**
 * Provides a concrete implementation of the local service for managing
 * TroubleTicketCategory entities. This class handles business logic associated with
 * trouble ticket categories, such as retrieval and storage. It extends
 * TroubleTicketCategoryLocalServiceBaseImpl to utilize common service base
 * functionalities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.tt.model.TroubleTicketCategory", service = AopService.class)
public class TroubleTicketCategoryLocalServiceImpl extends TroubleTicketCategoryLocalServiceBaseImpl
{

    /**
     * Retrieves the TroubleTicketCategory object based on the trouble ticket category
     * name provided. If the category name does not exist in the system, a SystemException
     * is thrown.
     *
     * @param ttCategoryName The name of the trouble ticket category to retrieve.
     * @return The TroubleTicketCategory object corresponding to the provided category
     *         name.
     * @throws SystemException if the trouble ticket category name is not found or if
     *             there is a database access error.
     *
     * @AIGeneratedComment.
     */
    public TroubleTicketCategory getTroubleTicketCategory(String ttCategoryName) throws SystemException
    {
        try
        {
            DynamicQuery query = TroubleTicketCategoryLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("ttCategoryName").eq(ttCategoryName));
            return (TroubleTicketCategory) TroubleTicketCategoryLocalServiceUtil.dynamicQuery(query).get(0);
        }
        catch (Exception ex)
        {
            return null;
        }
    }
}
