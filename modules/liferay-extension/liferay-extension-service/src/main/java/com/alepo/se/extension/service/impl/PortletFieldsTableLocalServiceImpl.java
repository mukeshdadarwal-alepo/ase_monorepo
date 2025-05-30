package com.alepo.se.extension.service.impl;

import com.alepo.se.extension.model.PortletFieldsTable;
import com.alepo.se.extension.service.base.PortletFieldsTableLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The PortletFieldsTableLocalServiceImpl class, provides the concrete implementation of
 * the local service for managing PortletFieldsTable entries.
 *
 * This class offers methods to interact with the database to create, retrieve, update,
 * and delete the portlet fields configurations. It is intended to be used within the same
 * JVM where the portal is running.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.extension.model.PortletFieldsTable", service = AopService.class)
public class PortletFieldsTableLocalServiceImpl extends PortletFieldsTableLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.extension.service.PortletFieldsTableLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.extension.service.PortletFieldsTableLocalServiceUtil</code>.
     */

    /**
     * Retrieves a list of PortletFieldsTable entries associated with the specified
     * portlet name. This method is used to fetch all the field configurations for a given
     * portlet. If no entries are found, an empty list is returned.
     *
     * @param portletName The name of the portlet to retrieve the fields configuration.
     * @return A list of PortletFieldsTable objects corresponding to the portlet name
     *         provided.
     * @throws SystemException If there is an issue accessing the data source.
     *
     * @AIGeneratedComment.
     */
    public List<PortletFieldsTable> getByPortletName(String portletName) throws SystemException
    {
        return portletFieldsTablePersistence.findByPortletName(portletName, CompanyThreadLocal.getCompanyId());
    }
}
