package com.alepo.se.crm.rc.web.action;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.rc.constants.RatingErrorKeys;
import com.alepo.se.crm.rc.model.ChargeableEvent;
import com.alepo.se.crm.rc.service.ChargeableEventLocalServiceUtil;
import com.alepo.se.crm.rc.utils.AVPUtil;
import com.alepo.se.crm.rc.utils.RatingChargingUtils;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;


/**
 * Handles the CRUD (Create, Read, Update, Delete) operations for chargeable events within
 * a portlet environment. Extends the GenericCRUDPortlet class to provide specific
 * business logic for managing chargeable events.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ChargeableEventAction extends GenericCRUDPortlet
{

    protected final static Log LOGGER = LogFactoryUtil.getLog(ChargeableEventAction.class);
    private static final String CHARGINGEVENT = "CHARGINGEVENT";
    private static final String CHARGINGLUAFILENAME = "CHARGINGLUAFILENAME";
    private static final String OCSCLUSTERNAME = "ocsclustername";
    private static final String LUA_FILE_WRITE_FAILED = "Failed to write lua file :";


    /**
     * Processes a specific type of action request for a given entity. This method may
     * perform actions such as updating, creating, or displaying entity-specific
     * information.
     *
     * @param req The ActionRequest containing the details of the action to be processed.
     * @param url The PortletURL to which the response should be directed.
     * @param entity The class of the entity for which the action is being processed.
     * @return An instance of ActionResponseClass containing the result of the action
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity)
    {
        String cmd = ParamUtil.getString(req, StringPoolExt.CMD, StringPool.BLANK);
        try
        {
            ActionResponseClass response = null;
            if ("changepriority".equals(cmd))
            {
                response = changePriority(req, entity);
                if (response.getStatusCode() == 0)
                {
                    LOGGER.info("Updating lua to the file");
                    AVPUtil.getInstance().generateLuaFile(CHARGINGLUAFILENAME, CHARGINGEVENT);
                    AVPUtil.getInstance().pushFileOnCluster(req, OCSCLUSTERNAME, CHARGINGLUAFILENAME);
                }
                return response;
            }
            else if (cmd.equalsIgnoreCase("processRequestType"))
            {
                return addRequestType(req, entity);
            }
            else if (cmd.equalsIgnoreCase("updateRequestType"))
            {
                return updateRequestType(req, entity);
            }
            else if (cmd.equalsIgnoreCase("deleteEvent"))
            {
                response = processDelete(req, entity);
                if (response.getStatusCode() == 0)
                {
                    LOGGER.info("Updating lua to the file");
                    AVPUtil.getInstance().generateLuaFile(CHARGINGLUAFILENAME, CHARGINGEVENT);
                    AVPUtil.getInstance().pushFileOnCluster(req, OCSCLUSTERNAME, CHARGINGLUAFILENAME);
                }
                return response;
            }
            return super.processSpecific(req, url, entity);
        }
        catch (AlepoCustomException e)
        {
            LOGGER.trace(e);
            return new ActionResponseClass(99999, e.getMessage());
        }
        catch (SystemException e)
        {
            LOGGER.trace(e);
            return new ActionResponseClass(99999, e.getMessage());
        }
        catch (IOException e)
        {
            LOGGER.trace(e);
            return new ActionResponseClass(99999, e.getMessage());
        }
        catch (Exception e)
        {
            LOGGER.trace(e);
            return new ActionResponseClass(99999, e.getMessage());
        }
    }


    /**
     * Processes the delete action for a given entity within an ActionRequest. This method
     * handles the logic required to remove the entity from the system.
     *
     * @param req The ActionRequest containing the entity to be deleted.
     * @param entity The class of the entity to be deleted.
     * @return An instance of ActionResponseClass indicating the outcome of the delete
     *         operation.
     * @throws AlepoCustomException if there is an error during the delete process.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass processDelete(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        try
        {
            String[] pKeys = UIHelper.getStringValues(req, StringPoolExt.DELETEITEM);
            /**
             * Initializes a new HashMap to store parameter names and values as key-value
             * pairs.
             *
             * @AIGeneratedComment.
             */
            Map<String, String[]> parameterMap = new HashMap<String, String[]>();
            Map<String, Method> methods = AjaxHelper.getGetterMethods(entity);
            parameterMap.put("pKeys", pKeys);
            int notDeletedRecords = 0;
            boolean canDeleteFlag = true;
            for (int i = 0; i < pKeys.length; i++)
            {
                try
                {
                    canDeleteFlag = true;
                    ChargeableEvent chargeableEvent = ChargeableEventLocalServiceUtil.getChargeableEvent(Long.parseLong(pKeys[i]));
                    RatingChargingUtils.validateServiceOptionDependencies(chargeableEvent.getChargingEventLabel());
                }
                catch (AlepoRollBackException e)
                {
                    notDeletedRecords++;
                    canDeleteFlag = false;
                }
                if (canDeleteFlag)
                {
                    Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
                    if (methods.containsKey(StringPoolExt.PRIMARYKEY))
                    {
                        Method delMethod = entityUtilClass.getMethod(StringPoolExt.DELETE + entity.getSimpleName(),
                                methods.get(StringPoolExt.PRIMARYKEY).getReturnType());
                        logger.debug("Deleting " + pKeys[i]);
                        delMethod.invoke(null, AjaxHelper.getValueByType(methods.get(StringPoolExt.PRIMARYKEY).getReturnType(), pKeys[i]));
                    }
                }
            }
            AlepoCustomException ae = new AlepoCustomException(AdminErrorCodes.KEY_SUCCESS);
            if (notDeletedRecords == 0)
            {
                ae = new AlepoCustomException("DELETE_" + entity.getSimpleName(), AdminErrorCodes.KEY_SUCCESS);
            }
            else
            {
                ae = new AlepoCustomException("DELETE_" + entity.getSimpleName(), RatingErrorKeys.KEY_SERVICEOPTIONS_DEPENDENT,
                        "Could not delete " + notDeletedRecords + " Records.");
            }
            return new ActionResponseClass(ae.getErrorCode(), ae.getErrorMessage());
        }
        catch (Exception e)
        {
            throw new AlepoCustomException("DELETE_" + entity.getSimpleName(), RatingErrorKeys.KEY_SERVICEOPTIONS_DEPENDENT, e, e.getMessage());
        }
    }


    /**
     * Changes the priority of the specified entity within an ActionRequest. This may
     * involve reordering elements or updating priority metadata.
     *
     * @param req The ActionRequest containing the entity whose priority is to be changed.
     * @param entity The class of the entity for which the priority is changing.
     * @return An instance of ActionResponseClass reflecting the new priority.
     * @throws AlepoCustomException if there is an issue updating the priority.
     *
     * @AIGeneratedComment.
     */
    private ActionResponseClass changePriority(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        List<ChargeableEvent> listChargeableEvent;
        Object entityImplObj = null;
        try
        {
            listChargeableEvent = ChargeableEventLocalServiceUtil.getChargeableEvents(0, ChargeableEventLocalServiceUtil.getChargeableEventsCount());
            entityImplObj = UIHelper.getObject(req, UIHelper.returnEntityIMPL(entity));
            Enumeration<String> requestParameterNames = req.getParameterNames();
            while (requestParameterNames.hasMoreElements())
            {
                String parameterName = requestParameterNames.nextElement();
                for (ChargeableEvent chargeableEvent : listChargeableEvent)
                {
                    if (chargeableEvent.getEventName().equals(parameterName))
                    {
                        int priority = Integer.parseInt(req.getParameter(parameterName));
                        chargeableEvent.setPriority(priority);
                        // TODO:CRM FEATURE_TEST
                        // ChargeableEventLocalServiceUtil.updateChargeableEvent(chargeableEvent,
                        // true);
                        ChargeableEventLocalServiceUtil.updateChargeableEvent(chargeableEvent);
                    }
                }
            }
        }
        catch (ClassNotFoundException e)
        {
            return new ActionResponseClass(99999, "Failed :" + e.getMessage(), entityImplObj);
        }
        catch (SystemException e)
        {
            return new ActionResponseClass(99999, "Failed :" + e.getMessage(), entityImplObj);
        }
        return new ActionResponseClass(0, "Priorities Updated Successfully", entityImplObj);
    }


    /**
     * Adds a new request type for the specified entity to an ActionRequest.
     *
     * @param req The ActionRequest to which the new request type will be added.
     * @param entity The class of the entity for which a request type is being added.
     * @return An instance of ActionResponseClass indicating the outcome of the add
     *         operation.
     *
     * @AIGeneratedComment.
     */
    private ActionResponseClass addRequestType(ActionRequest req, Class<?> entity)
    {
        ActionResponseClass actionResponseClass = null;
        try
        {
            actionResponseClass = processCreate(req, entity);
            LOGGER.info("Adding lua to the file");
            AVPUtil.getInstance().generateLuaFile(CHARGINGLUAFILENAME, CHARGINGEVENT);
            AVPUtil.getInstance().pushFileOnCluster(req, OCSCLUSTERNAME, CHARGINGLUAFILENAME);
        }
        catch (AlepoCustomException e)
        {
            LOGGER.trace(e);
            return new ActionResponseClass(99999, e.getErrorMessage());
        }
        catch (SystemException e)
        {
            LOGGER.trace(e);
            LOGGER.error(LUA_FILE_WRITE_FAILED + e.getMessage());
            return new ActionResponseClass(99999, LUA_FILE_WRITE_FAILED + e.getMessage(), entity);
        }
        catch (IOException e)
        {
            LOGGER.trace(e);
            LOGGER.error(LUA_FILE_WRITE_FAILED + e.getMessage());
            return new ActionResponseClass(99999, LUA_FILE_WRITE_FAILED + e.getMessage(), entity);
        }
        return actionResponseClass;
    }


    /**
     * Updates the request type of the specified entity in an ActionRequest.
     *
     * @param req The ActionRequest containing the data to be updated.
     * @param entity The class of the entity whose request type is being updated.
     * @return An instance of ActionResponseClass indicating the outcome of the update
     *         operation.
     *
     * @AIGeneratedComment.
     */
    private ActionResponseClass updateRequestType(ActionRequest req, Class<?> entity)
    {
        ChargeableEvent eventObj;
        try
        {
            eventObj = ChargeableEventLocalServiceUtil.getChargeableEvent(GetterUtil.getLong(req.getParameter("chargeableEventIndex")));
            eventObj.setEventName(GetterUtil.getString(req.getParameter("eventName")));
            eventObj.setApplicationInterface(GetterUtil.getInteger(req.getParameter("applicationInterface")));
            eventObj.setEventDescription(GetterUtil.getString(req.getParameter("eventDescription")));
            eventObj.setIsActive(GetterUtil.getBoolean(req.getParameter("isActive")));
            eventObj.setCommand(GetterUtil.getInteger(req.getParameter("command")));
            eventObj.setPriority(GetterUtil.getInteger(req.getParameter("priority")));
            eventObj.setService(GetterUtil.getInteger(req.getParameter("service")));
            eventObj.setMessageType(GetterUtil.getString(req.getParameter("messageType")));
            eventObj.setMessageClass(GetterUtil.getString(req.getParameter("messageClass")));
            eventObj.setDirection(GetterUtil.getString(req.getParameter("direction")));
            eventObj.setEventDescription(GetterUtil.getString(req.getParameter("eventDescription")));
            eventObj.setDestCategory(GetterUtil.getString(req.getParameter("destCategory")));
            eventObj.setSubscriberLocation(GetterUtil.getString(req.getParameter("subscriberLocation")));
            eventObj.setChargingEventLabel(GetterUtil.getString(req.getParameter("chargingEventLabel")));
            eventObj.setConfiguredRequest(GetterUtil.getString(req.getParameter("configuredRequest")));
            eventObj.setGeneratedRequestScript(GetterUtil.getString(req.getParameter("generatedRequestScript")));
            eventObj.setModifiedRequestScript(GetterUtil.getString(req.getParameter("modifiedRequestScript")));
            if (GetterUtil.getInteger(req.getParameter("generatedScriptUpdated")) == 1)
            {
                eventObj.setLastUpdatedOn(new Date());
                eventObj.setLastUpdatedBy(GetterUtil.getInteger(req.getParameter("userID")));
                eventObj.setGeneratedScriptHash(eventObj.getClass().hashCode());
            }
            else
            {
                eventObj.setLastUpdatedOn(eventObj.getLastUpdatedOn());
                eventObj.setLastUpdatedBy(eventObj.getLastUpdatedBy());
                eventObj.setGeneratedScriptHash(eventObj.getGeneratedScriptHash());
            }
            if (GetterUtil.getInteger(req.getParameter("modifiedScriptUpdated")) == 1)
            {
                eventObj.setRequestLuaUpdatedOn(new Date());
                eventObj.setRequestLuaUpdatedby(GetterUtil.getInteger(req.getParameter("userID")));
            }
            else
            {
                eventObj.setRequestLuaUpdatedOn(eventObj.getRequestLuaUpdatedOn());
                eventObj.setRequestLuaUpdatedby(eventObj.getRequestLuaUpdatedby());
            }
            ChargeableEventLocalServiceUtil.updateChargeableEvent(eventObj);
            LOGGER.info("Updating lua to the file");
            AVPUtil.getInstance().generateLuaFile(CHARGINGLUAFILENAME, CHARGINGEVENT);
            AVPUtil.getInstance().pushFileOnCluster(req, OCSCLUSTERNAME, CHARGINGLUAFILENAME);
            return new ActionResponseClass(0, "Record Updated Successfully", entity);
        }
        catch (PortalException e)
        {
            LOGGER.trace(e);
            return new ActionResponseClass(99999, e.getMessage());
        }
        catch (SystemException e)
        {
            LOGGER.trace(e);
            return new ActionResponseClass(99999, e.getMessage());
        }
        catch (IOException e)
        {
            LOGGER.trace(e);
            return new ActionResponseClass(99999, e.getMessage());
        }
        catch (AlepoCustomException e)
        {
            LOGGER.trace(e);
            return new ActionResponseClass(99999, e.getMessage());
        }
    }
}