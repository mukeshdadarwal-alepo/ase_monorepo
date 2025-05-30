package com.alepo.se.crm.tt.service.impl;

import com.alepo.se.crm.tt.model.TroubleTicketSubcategory;
import com.alepo.se.crm.tt.service.TroubleTicketSubcategoryLocalServiceUtil;
import com.alepo.se.crm.tt.service.base.TroubleTicketSubcategoryLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;


/**
 * Provides a concrete implementation of the local service for managing trouble ticket
 * subcategories.
 *
 * This service handles business logic associated with trouble ticket subcategories and
 * interacts with the persistence layer to retrieve and store trouble ticket subcategory
 * data.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.tt.model.TroubleTicketSubcategory", service = AopService.class)
public class TroubleTicketSubcategoryLocalServiceImpl extends TroubleTicketSubcategoryLocalServiceBaseImpl
{

    /**
     * Retrieves the TroubleTicketSubcategory object associated with the given subcategory
     * name.
     *
     * @param ttSubcategoryName The name of the trouble ticket subcategory to retrieve.
     * @return The TroubleTicketSubcategory object if found, otherwise null.
     * @throws SystemException if there is an error accessing the data source.
     *
     * @AIGeneratedComment.
     */
    public TroubleTicketSubcategory getTroubleTicketSubcategory(String ttSubcategoryName) throws SystemException
    {
        try
        {
            DynamicQuery query = TroubleTicketSubcategoryLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("ttSubcategoryName").eq(ttSubcategoryName));
            return (TroubleTicketSubcategory) TroubleTicketSubcategoryLocalServiceUtil.dynamicQuery(query).get(0);
        }
        catch (Exception ex)
        {
            return null;
        }
    }
}
