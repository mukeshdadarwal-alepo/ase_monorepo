package com.alepo.se.crm.rc.service.impl;

import com.alepo.se.crm.rc.service.MessageAttributesLocalServiceUtil;
import com.alepo.se.crm.rc.service.base.MessageAttributesLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Implements the local service layer for managing message attributes. This class provides
 * concrete implementations of the methods defined in the base service. It is responsible
 * for handling business logic associated with message attributes within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.rc.model.MessageAttributes", service = AopService.class)
public class MessageAttributesLocalServiceImpl extends MessageAttributesLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.rc.service.MessageAttributesLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.rc.service.MessageAttributesLocalServiceUtil</code>.
     */

    /**
     * Retrieves a list of distinct vendors from all forms. This method queries the
     * database to compile a list of all unique vendors without filtering by form. It is
     * useful when a complete list of vendors is required for analysis or reporting
     * purposes.
     *
     * @return A list of distinct vendor objects from all forms.
     * @throws SystemException if there is an error accessing the database.
     *
     * @AIGeneratedComment.
     */
    public List<Object> getDistinctVendorList() throws SystemException
    {
        DynamicQuery query = MessageAttributesLocalServiceUtil.dynamicQuery()
                .setProjection(ProjectionFactoryUtil.distinct(ProjectionFactoryUtil.property("vendorId")));
        return (List) MessageAttributesLocalServiceUtil.dynamicQuery(query);
    }


    /**
     * Retrieves a list of distinct vendors based on the provided form ID. This method
     * queries the database to find all unique vendor entries associated with the
     * specified form. It is useful for generating reports or lists where vendors are
     * categorized by forms.
     *
     * @param formId The ID of the form to filter the vendor list.
     * @return A list of distinct vendor objects associated with the given form ID.
     * @throws SystemException if there is an error accessing the database.
     *
     * @AIGeneratedComment.
     */
    public List<Object> getDistinctVendorListByFormId(int formId) throws SystemException
    {
        DynamicQuery query = MessageAttributesLocalServiceUtil.dynamicQuery()
                .setProjection(ProjectionFactoryUtil.distinct(ProjectionFactoryUtil.property("vendorId")))
                .add(RestrictionsFactoryUtil.eq("formId", formId));
        return (List) MessageAttributesLocalServiceUtil.dynamicQuery(query);
    }
}
