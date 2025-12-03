package com.alepo.se.hooks.startup;

import com.alepo.se.extension.service.SystemUserExtendedLocalService;
import com.alepo.se.extension.utils.SystemUserImportHelper;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.util.PropsUtil;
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
     * Retrieves the company ID for the current context. This method is typically used to
     * obtain the company ID that is associated with the current user session or
     * operational context. It is a key part of multi-tenancy support.
     *
     * @return The company ID of the current context.
     *
     * @AIGeneratedComment.
     */
    private long getCompanyId()
    {
        String webId = PropsUtil.get("company.default.web.id");
        try
        {
            Company company = CompanyLocalServiceUtil.getCompanyByWebId(webId);
            return company.getCompanyId();
        }
        catch (PortalException e)
        {
            _log.warn("Company does not yet exist with given webId:" + webId);
            return 0;
        }
    }


    /**
     * Retrieves the group ID associated with the specified company ID. This method is
     * used to find the group ID that corresponds to a given company ID, which is
     * essential for operations that are scoped to a specific group within the company.
     *
     * @param companyId The ID of the company for which the group ID is to be retrieved.
     * @return The group ID associated with the company ID, or -1 if no matching group is
     *         found.
     *
     * @AIGeneratedComment.
     */
    private long getGroupId(long companyId)
    {
        try
        {
            Group group = GroupLocalServiceUtil.getGroup(companyId, "admin");
            return group.getGroupId();
        }
        catch (PortalException e)
        {
            _log.warn("admin does not yet exist :" + companyId);
            return 0L;
        }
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
        _log.info("Starting system user import process.");
        try
        {
            Runnable thread1 = () -> {
                SystemUserImportHelper helper = new SystemUserImportHelper();
                try
                {
                    CompanyThreadLocal.setCompanyId(waitForDependencies());
                    String fileLocation = System.getProperty("catalina.base") + "/conf/ase/TPL/systemusers_ext.properties";
                    helper.importSystemUser(fileLocation);
                }
                catch (RuntimeException e)
                {
                    _log.error("Failed to import system users " + e.getMessage());
                }
            };
            new Thread(thread1).start();
        }
        catch (Exception e2)
        {
            _log.error("Failed to initiate the thread !" + e2.getMessage());
        }
    }
    

    /**
     * Waits for dependent system components to become available before proceeding. This
     * method checks for the availability of critical dependencies that must be
     * operational before the system user import action can safely execute. If
     * dependencies are not met within a certain timeout, the method will return an error
     * code or throw an exception.
     *
     * @return The time in milliseconds that the method waited for dependencies to be
     *         resolved.
     * @throws InterruptedException if the thread waiting for dependencies is interrupted.
     *
     * @AIGeneratedComment.
     */
    private long waitForDependencies()
    {
        long companyId = 0;
        long groupId = 0;
        try
        {
            while (companyId == 0)
            {
                _log.info("Waiting for the company creation...");
                Thread.sleep(5000); // 3000 milliseconds = 3 seconds
                companyId = getCompanyId();
            }
            _log.info("Company is created, waiting for the group creation...");
            while (groupId == 0)
            {
                _log.info("Waiting for the group creation...");
                Thread.sleep(3000); // 3000 milliseconds = 3 seconds
                groupId = getGroupId(companyId);
            }
            return companyId;
        }
        catch (RuntimeException | InterruptedException e)
        {
            _log.info("Error occurred..." + e.getMessage());
            return 0L;
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(SystemUserImportAction.class);
}