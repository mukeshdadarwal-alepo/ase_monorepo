package com.alepo.se.administrator.web.portlet;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.SystemConfigurations;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.service.persistence.SystemConfigurationsPK;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Layout;
import com.liferay.portal.kernel.service.LayoutLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletException;
import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;


/**
 * The SystemConfigurationPortlet class represents a portlet that is used to manage system
 * configurations. It extends the GenericPortlet class and provides specific functionality
 * for viewing and updating system settings through the portlet interface. This class
 * handles the lifecycle of portlet requests and renders the appropriate views for
 * configuration management.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class SystemConfigurationPortlet extends GenericPortlet
{

    protected final static Log logger = LogFactoryUtil.getLog(SystemConfigurationPortlet.class);


    /**
     * Processes a specific action request for an entity and returns a response
     * encapsulated in an ActionResponseClass. This method deals with custom action
     * requests, handling them according to the business logic defined for the entity.
     * 
     * @param req The action request object with details about the client's request.
     * @param url The portlet URL to which the response should be directed.
     * @param entity The class of the entity associated with the action request.
     * @return An instance of ActionResponseClass containing the outcome of the action
     *         processing.
     * @throws AlepoCustomException If a custom exception occurs during the action
     *             processing.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws AlepoCustomException
    {
        try
        {
            String cmd = ParamUtil.getString(req, StringPoolExt.CMD, StringPool.BLANK);
            if ("clone".equalsIgnoreCase(ParamUtil.getString(req, "clone")))
            {
                String[] subSystemIndexArray = ParamUtil.getStringValues(req, "subSystemIndex");
                String requestSubSystemIndex = subSystemIndexArray.length > 0 ? subSystemIndexArray[0] : "";
                DynamicQuery dynamicQuery = SystemConfigurationsLocalServiceUtil.dynamicQuery()
                        .add(PropertyFactoryUtil.forName("primaryKey.subSystemIndex").eq(Long.valueOf(requestSubSystemIndex)));
                List<SystemConfigurations> existingConfigurations = SystemConfigurationsLocalServiceUtil.dynamicQuery(dynamicQuery);
                if (existingConfigurations != null && !existingConfigurations.isEmpty())
                {
                    throw new AlepoCustomException("addSystemConfiguration", AdminErrorCodes.KEY_ALREADY_EXISTS);
                }
            }
            if ("updateGroup".equalsIgnoreCase(cmd))
            {
                String[] subsystemIndex = ParamUtil.getStringValues(req, "subsystemIndex");
                String[] configKey = ParamUtil.getStringValues(req, "configKey");
                String[] configGroup = ParamUtil.getStringValues(req, "configGroup");
                String[] configValue = ParamUtil.getStringValues(req, "configValue");
                logger.debug("From request subsystemIndex=" + Arrays.toString(subsystemIndex) + ", configKey=" + Arrays.toString(configKey)
                        + ", configGroup=" + Arrays.toString(configGroup) + ", configValue" + Arrays.toString(configValue));
                SystemConfigurationsPK systemConfigurationsPK = new SystemConfigurationsPK();
                for (int i = 0; i < configKey.length; i++)
                {
                    systemConfigurationsPK.setSubSystemIndex(GetterUtil.getLong(subsystemIndex[i]));
                    systemConfigurationsPK.setConfigGroup(configGroup[i]);
                    systemConfigurationsPK.setConfigKey(configKey[i]);
                    SystemConfigurations config = SystemConfigurationsLocalServiceUtil.getSystemConfigurations(systemConfigurationsPK);
                    if (configValue[i] != null)
                    {
                        if (!configValue[i].equals(config.getConfigValue()))
                        {
                            config.setConfigValue(configValue[i]);
                            SystemConfigurationsLocalServiceUtil.updateSystemConfigurations(config);
                        }
                    }
                    // For Handling Menu Hide/Show
                    if ("EDRMENU".equalsIgnoreCase(configGroup[i]))
                    {
                        updateLayout(config);
                    }
                }
                SystemConfigurationsLocalServiceUtil.clearCache();
                return new ActionResponseClass("updateGroupConfiguration", AdminErrorCodes.KEY_SUCCESS);
            }
            else if (StringPoolExt.DELETE.equals(cmd))
            {
                return processDelete(req, entity);
            }
            else
            {
                return super.processSpecific(req, url, entity);
            }
        }
        catch (AlepoCustomException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            throw new AlepoCustomException("updateGroupConfiguration", AdminErrorCodes.KEY_FAILED, e, e.getMessage());
        }
    }


    /**
     * Updates the layout configuration based on the provided system configuration
     * parameters. This method applies new layout settings to the system, potentially
     * altering the user interface and user experience based on the given configurations.
     * 
     * @param config The system configurations containing the new layout parameters.
     * @throws AlepoCustomException If an error occurs during the update process.
     *
     * @AIGeneratedComment.
     */
    private void updateLayout(SystemConfigurations config) throws AlepoCustomException
    {
        if ("AAAEnabled".equalsIgnoreCase(config.getConfigKey()))
        {
            updateMenuVisibility("/aaa-sessions", "0".equalsIgnoreCase(config.getConfigValue()));
            updateMenuVisibility("/cdr", "0".equalsIgnoreCase(config.getConfigValue()));
        }
        else if ("OCSEnabled".equalsIgnoreCase(config.getConfigKey()))
        {
            updateMenuVisibility("/ocs-sessions", "0".equalsIgnoreCase(config.getConfigValue()));
            updateMenuVisibility("/view-ocs-edrs", "0".equalsIgnoreCase(config.getConfigValue()));
        }
        else if ("PCRFEnabled".equalsIgnoreCase(config.getConfigKey()))
        {
            updateMenuVisibility("/pcrf-sessions", "0".equalsIgnoreCase(config.getConfigValue()));
            updateMenuVisibility("/view-session-calls", "0".equalsIgnoreCase(config.getConfigValue()));
        }
    }


    /**
     * Updates the visibility of a menu item based on the provided friendly URL. This
     * method toggles the visibility of a specific menu item in the navigation, allowing
     * for dynamic changes to the user interface based on the application state or user
     * permissions.
     * 
     * @param friendlyURL The friendly URL of the menu item to be updated.
     * @param visibility The desired visibility state of the menu item (true for visible,
     *            false for hidden).
     * @throws AlepoCustomException If an error occurs while updating the menu visibility.
     *
     * @AIGeneratedComment.
     */
    private void updateMenuVisibility(String friendlyURL, boolean visibility) throws AlepoCustomException
    {
        try
        {
            DynamicQuery aaa_sessions_layout = LayoutLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("friendlyURL").eq(friendlyURL));
            List<Object> aaa_sessionsMenuList = LayoutLocalServiceUtil.dynamicQuery(aaa_sessions_layout);
            Layout aaaSessionsLayout = (Layout) aaa_sessionsMenuList.get(0);
            aaaSessionsLayout.setHidden(visibility);
            LayoutLocalServiceUtil.updateLayout(aaaSessionsLayout);
        }
        catch (SystemException e)
        {
            throw new AlepoCustomException("updateMenu", BasicErrorCodes.KEY_FRIENDLY_URL_DOES_NOT_EXIST, friendlyURL);
        }
        catch (NullPointerException e)
        {
            throw new AlepoCustomException("updateMenu", BasicErrorCodes.KEY_FRIENDLY_URL_DOES_NOT_EXIST, friendlyURL);
        }
    }


    /**
     * Processes the deletion of an entity from the database. This method is responsible
     * for handling the deletion request and ensuring the entity is removed. If the
     * process encounters issues, it throws a custom exception to be handled by the
     * caller.
     * 
     * @param req The action request object with information about the delete action.
     * @param entity The class of the entity that is to be deleted.
     * @return An instance of ActionResponseClass containing the result of the deletion
     *         process.
     * @throws AlepoCustomException If a custom exception occurs during processing.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass processDelete(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        try
        {
            SystemConfigurationsLocalServiceUtil.clearCache();
            String[] pKeys = ParamUtil.getStringValues(req, StringPoolExt.DELETEITEM);
            logger.info("Deleting configurations for " + Arrays.toString(pKeys));
            Map<String, String[]> parameterMap = new HashMap<String, String[]>();
            parameterMap.put("pKeys", pKeys);
            SystemConfigurationsPK systemConfigurationsPK = new SystemConfigurationsPK();
            for (int i = 0; i < pKeys.length; i++)
            {
                String[] pks = pKeys[i].split(",");
                logger.info("systemConfigurationsPK " + Arrays.toString(pks));
                systemConfigurationsPK.setSubSystemIndex(Long.parseLong(pks[0]));
                systemConfigurationsPK.setConfigGroup(pks[1]);
                systemConfigurationsPK.setConfigKey(pks[2]);
                SystemConfigurations systemConfigurations = SystemConfigurationsLocalServiceUtil.getSystemConfigurations(systemConfigurationsPK);
                SystemConfigurationsLocalServiceUtil.deleteSystemConfigurations(systemConfigurations);
                logger.info("Deleting " + pKeys[i]);
            }
            SystemConfigurationsLocalServiceUtil.clearCache();
            return new ActionResponseClass("deleteConfiguration", AdminErrorCodes.KEY_RECORD_DELETED_SUCCESSFULLY);
        }
        catch (Exception e)
        {
            throw new AlepoCustomException("deleteConfiguration", AdminErrorCodes.KEY_FAIELD_TO_DELETE, e, e.getMessage());
        }
    }


    /**
     * Handles the rendering of portlet content specific to the current portlet mode and
     * user selections. This method is called within the portlet lifecycle to generate the
     * HTML content of the portlet.
     * 
     * @param request The render request object containing the client's request
     *            information.
     * @param response The render response object used to define the output for the
     *            client.
     * @throws IOException If an input or output exception occurs.
     * @throws PortletException If a portlet processing error occurs.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void renderSpecific(RenderRequest request, RenderResponse response) throws IOException, PortletException
    {
        String cmd = GetterUtil.getString(request.getParameter(StringPoolExt.CMD), StringPool.BLANK);
        logger.info("CMD" + cmd);
        if ("form".equals(cmd))
        {
            logger.info("CMD...." + cmd);
        }
        super.renderSpecific(request, response);
    }
}