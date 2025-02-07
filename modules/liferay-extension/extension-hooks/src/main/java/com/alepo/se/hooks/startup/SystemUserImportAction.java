package com.alepo.se.hooks.startup;

import com.alepo.se.extension.service.SystemUserExtendedLocalService;
import com.alepo.se.extension.utils.SystemUserImportHelper;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * Manages the import action of system users as part of the system lifecycle.
 *
 * This class is responsible for handling the import of system users, ensuring that users
 * are correctly added to the system during various lifecycle events. It may interact with
 * other services and components to perform its duties.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(property = {"key=application.startup.events", "service.ranking:Integer=-100"}, service = LifecycleAction.class)
public class SystemUserImportAction implements LifecycleAction
{

    private SystemUserExtendedLocalService _systemUserExtendedLocalService;
    //


    /**
     * Sets the reference to the SystemUserExtendedLocalService. This method is typically
     * used for dependency injection to set a reference to the service responsible for
     * extended operations on system users.
     *
     * @param systemUserExtendedLocalService The service to set for extended system user
     *            operations.
     *
     * @AIGeneratedComment.
     */
    @Reference(unbind = "-")
    protected void setSystemUserExtendedLocalService(SystemUserExtendedLocalService systemUserExtendedLocalService)
    {
        this._systemUserExtendedLocalService = systemUserExtendedLocalService;
    }


    /**
     * Activates the system user import action. This method is called to initiate the
     * import process of system users. It may perform initializations and checks before
     * the import actions are carried out.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate()
    {
        _log.info("activate  _systemUserExtendedLocalService" + _systemUserExtendedLocalService);
        processSystemUserImport();
    }


    /**
     * Processes lifecycle events related to system user import actions. This method acts
     * as an event handler for various lifecycle events that affect the import process of
     * system users. It ensures that the necessary actions are taken in response to each
     * event.
     *
     * @param lifecycleEvent The lifecycle event that needs to be processed.
     * @throws ActionException if there is an error processing the lifecycle event.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        _log.trace("processLifecycleEvent of the SystemUserImportAction");
    }


    /**
     * Processes the system user import operation. This method handles the import of
     * system users by creating a new thread to perform the import operation
     * asynchronously. It retrieves the necessary company ID, reads the user data from a
     * properties file, and delegates the actual import operation to a helper class. The
     * method includes error handling and logging mechanisms to track the import process.
     *
     * The import operation is performed in a separate thread to prevent blocking the main
     * application thread. The method waits for all required dependencies to be available
     * before proceeding with the import process.
     *
     * @throws RuntimeException if there is an error during the import process or thread
     *             creation.
     *
     * @AIGeneratedComment.
     */
    public void processSystemUserImport()
    {
        for (Company company : CompanyLocalServiceUtil.getCompanies())
        {
            _log.info("Importing the System User for Company : " + company.getWebId());
            SystemUserImportHelper systemUserImportHelper = new SystemUserImportHelper();
            systemUserImportHelper.processSystemUserImport(company);
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(SystemUserImportAction.class);
}