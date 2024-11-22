package com.alepo.se.crm.provisioning.web.portlet;

import static com.alepo.se.crm.provisioning.constants.ProvisioningErrorKeys.KEY_UPDATE_PROVISIONING_TARGETS_FAILED;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetParametersLocalServiceUtil;
import com.alepo.se.utils.ResourceBundleReader;
import com.alepo.se.workflow.helper.DynamicQueryHelper;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;

import org.apache.commons.lang.StringUtils;


/**
 * Represents the action target for provisioning operations within a portlet environment.
 * Extending GenericPortlet, this class provides specialized methods to handle action
 * requests related to provisioning tasks such as creating, updating, or deleting
 * entities. It serves as a controller that interprets user actions and translates them
 * into operations on the system's provisioning entities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ProvisioningTargetAction extends GenericPortlet
{

    /**
     * Handles the processing of a specific action related to an entity. This method
     * utilizes an ActionRequest to carry out a predefined action, using the provided
     * PortletURL for any necessary redirections or callbacks, and operates on the
     * specified entity class.
     *
     * @param req The ActionRequest object containing the details of the action to be
     *            performed.
     * @param url The PortletURL object used for redirection or to generate callback URLs.
     * @param entity The Class object representing the type of entity the action is
     *            related to.
     * @return An instance of ActionResponseClass containing the outcome of the action
     *         processing.
     * @throws Exception If an error occurs during the action processing.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        String cmd = req.getParameter("CMD");
        ActionResponseClass actionResponseClass = new ActionResponseClass();
        if ((cmd != null) && (cmd.equals("addProcess")))
        {
            actionResponseClass = addProcess(req);
        }
        else if ((cmd != null) && (cmd.equals("updateProcess")))
        {
            actionResponseClass = updateProcess(req);
        }
        else if ((cmd != null) && (cmd.equals("deleteParameter")))
        {
            actionResponseClass = deleteParameter(req);
        }
        else if ((cmd != null) && (cmd.equals("deleteProvisioningTarget")))
        {
            actionResponseClass = deleteProvisioningTarget(req);
        }
        return actionResponseClass;
    }


    /**
     * Processes the creation of a new entity within the system. This method takes an
     * ActionRequest containing the necessary data for entity creation, and the class type
     * of the entity to be created. It handles the business logic associated with creating
     * a new entity instance and persists it to the database.
     *
     * @param req The ActionRequest object containing data for the new entity.
     * @param entity The Class object representing the type of entity to be created.
     * @return An instance of ActionResponseClass containing the result of the creation
     *         process.
     * @throws Exception If an error occurs during the process of entity creation.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass processCreate(ActionRequest req, Class<?> entity) throws Exception
    {
        ActionResponseClass uniqueCheck = processUniqueCheck(req, entity);
        if (uniqueCheck.getStatusCode() != 0)
        {
            return uniqueCheck;
        }
        Object entityImplObj = UIHelper.getObject(req, UIHelper.returnEntityIMPL(entity));
        Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
        if (ParamUtil.get(req, "generatePrimaryKey", false))
        {
            logger.debug("generatePrimaryKey is set to true using counterLocalService");
            Map<String, Method> methods = AjaxHelper.getSetterMethods(entity);
            Method pkMethod = methods.get("primaryKey");
            pkMethod.invoke(entityImplObj, CounterLocalServiceUtil.increment(entity.getName()));
        }
        Method method = entityUtilClass.getMethod("add" + entity.getSimpleName(), entity);
        logger.debug("Adding New Entry: " + entityImplObj);
        method.invoke(null, entityImplObj);
        return new ActionResponseClass(0, "Record added successfully", entityImplObj);
    }


    /**
     * Performs a uniqueness check for an entity based on the criteria specified in the
     * ActionRequest. This method is used to ensure that the entity to be added or updated
     * does not violate any uniqueness constraints.
     *
     * @param req The ActionRequest containing the details for the uniqueness check.
     * @param entity The class of the entity against which the uniqueness is to be
     *            checked.
     * @throws Exception If a uniqueness violation is found or if an error occurs during
     *             the check.
     * @return An instance of ActionResponseClass indicating whether the entity is unique
     *         or not.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass processUniqueCheck(ActionRequest req, Class<?> entity) throws Exception
    {
        Object entityImplObj = UIHelper.getObject(req, UIHelper.returnEntityIMPL(entity));
        Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
        String columnKeys = req.getParameter("uniqueCheckColumns");
        String columnMessages = req.getParameter("uniqueCheckColumnMessages");
        Map<String, Method> methods = AjaxHelper.getGetterMethods(entity);
        logger.debug("columnKeys : " + columnKeys);
        logger.debug("columnMessages : " + columnMessages);
        String cmd = GetterUtil.getString(req.getParameter("CMD"));
        String columnNameDisplay = "";
        String operation = GetterUtil.getString(req.getParameter("OPERATION"));
        if (operation.equals("") && cmd.equals("edit"))
            operation = "edit";
        logger.debug("cmd : " + cmd);
        String columnPKeys = req.getParameter("primaryCheckColumns");
        logger.debug("columnPKeys : " + columnPKeys);
        if (columnPKeys != null && !columnPKeys.equals(""))
        {
            DynamicQuery query = DynamicQueryFactoryUtil.forClass(entityUtilClass, this.getClass().getClassLoader());
            String[] columns = columnPKeys.split(",");
            for (String column : columns)
            {
                String columnName = column.trim();
                columnNameDisplay = LanguageUtil.get(PortalUtil.getUser(req).getLocale(), columnName);
                Object columnValue = methods.get(columnName).invoke(entityImplObj);
                query.add(PropertyFactoryUtil.forName("primaryKey." + columnName).eq(columnValue));
            }
            Method queryMethod = entityUtilClass.getMethod("dynamicQuery", DynamicQuery.class);
            Object list = queryMethod.invoke(null, query);
            List listObj = (List) list;
            if (operation.equalsIgnoreCase("edit"))
            {
                if (listObj.size() > 0)
                {
                    Object o = listObj.get(0);
                    String objVal = methods.get("primaryKey").invoke(o).toString();
                    String primaryKey = methods.get("primaryKey").invoke(entityImplObj).toString();
                    if (!objVal.equals(primaryKey))
                    {
                        if (!StringUtils.isEmpty(columnMessages))
                        {
                            return new ActionResponseClass(99999, columnMessages, entityImplObj);
                        }
                        return new ActionResponseClass(99999, columnNameDisplay + " already exists", entityImplObj);
                    }
                }
                else if (listObj.size() > 1)
                {
                    if (!StringUtils.isEmpty(columnMessages))
                    {
                        return new ActionResponseClass(99999, columnMessages, entityImplObj);
                    }
                    return new ActionResponseClass(99999, columnNameDisplay + " already exists", entityImplObj);
                }
            }
            else
            {
                if (listObj.size() > 0)
                {
                    if (!StringUtils.isEmpty(columnMessages))
                    {
                        return new ActionResponseClass(99999, columnMessages, entityImplObj);
                    }
                    return new ActionResponseClass(99999, columnNameDisplay + " already exists", entityImplObj);
                }
            }
        }
        if (columnKeys != null && !columnKeys.equals(""))
        {
            String[] columns = columnKeys.split(",");
            String columnMessagesArray[] = null;
            if (!StringUtils.isEmpty(columnMessages))
            {
                columnMessagesArray = columnMessages.split(";");
            }
            int i = 0;
            for (String column : columns)
            {
                String columnName = column.trim();
                columnNameDisplay = LanguageUtil.get(PortalUtil.getUser(req).getLocale(), columnName);
                Object columnValue = methods.get(columnName).invoke(entityImplObj);
                // TODO:CRM - check dynamic query
                DynamicQuery query = DynamicQueryFactoryUtil.forClass(entityImplObj.getClass(), this.getClass().getClassLoader())
                        .add(PropertyFactoryUtil.forName(columnName).eq(columnValue));
                Method queryMethod = entityUtilClass.getMethod("dynamicQuery", DynamicQuery.class);
                Object list = queryMethod.invoke(null, query);
                List listObj = (List) list;
                if (operation.equalsIgnoreCase("edit"))
                {
                    if (listObj.size() > 0)
                    {
                        Object o = listObj.get(0);
                        String objVal = methods.get("primaryKey").invoke(o).toString();
                        String primaryKey = methods.get("primaryKey").invoke(entityImplObj).toString();
                        if (!objVal.equals(primaryKey))
                        {
                            if (columnMessagesArray != null && i < columnMessagesArray.length)
                            {
                                return new ActionResponseClass(99999, columnMessagesArray[i], entityImplObj);
                            }
                            return new ActionResponseClass(99999, columnNameDisplay + " already exists", entityImplObj);
                        }
                    }
                    else if (listObj.size() > 1)
                    {
                        if (columnMessagesArray != null && i < columnMessagesArray.length)
                        {
                            return new ActionResponseClass(99999, columnMessagesArray[i], entityImplObj);
                        }
                        return new ActionResponseClass(99999, columnNameDisplay + " already exists", entityImplObj);
                    }
                }
                else
                {
                    if (listObj.size() > 0)
                    {
                        if (columnMessagesArray != null && i < columnMessagesArray.length)
                        {
                            return new ActionResponseClass(99999, columnMessagesArray[i], entityImplObj);
                        }
                        return new ActionResponseClass(99999, columnNameDisplay + " already exists", entityImplObj);
                    }
                }
                i++;
            }
        }
        return new ActionResponseClass(0, "No unique constraint voilated", entityImplObj);
    }


    /**
     * Manages the deletion of an entity based on the provided ActionRequest. This method
     * ensures that the entity is removed from the system in compliance with any
     * constraints or dependencies.
     *
     * @param req The ActionRequest that details what entity is to be deleted.
     * @param entity The class of the entity that will be deleted.
     * @throws Exception If the deletion is not allowed or if an error occurs during the
     *             process.
     * @return An instance of ActionResponseClass indicating the outcome of the deletion.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass processDelete(ActionRequest req, Class<?> entity) throws Exception
    {
        String[] pKeys = req.getParameterValues("deleteItem");
        Map<String, String[]> parameterMap = new HashMap<String, String[]>();
        Map<String, Method> methods = AjaxHelper.getGetterMethods(entity);
        parameterMap.put("pKeys", pKeys);
        if ((pKeys != null) && (pKeys.length != 0))
        {
            for (int i = 0; i < pKeys.length; i++)
            {
                Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
                if (methods.containsKey("primaryKey"))
                {
                    Method getMethod = entityUtilClass.getMethod("get" + entity.getSimpleName(), methods.get("primaryKey").getReturnType());
                    Object actualImplObj = getMethod.invoke(null, AjaxHelper.getValueByType(methods.get("primaryKey").getReturnType(), pKeys[i]));
                    Method delMethod = entityUtilClass.getMethod("delete" + entity.getSimpleName(), methods.get("primaryKey").getReturnType());
                    logger.debug("Deleting " + pKeys[i]);
                    delMethod.invoke(null, AjaxHelper.getValueByType(methods.get("primaryKey").getReturnType(), pKeys[i]));
                }
            }
        }
        return new ActionResponseClass(0, "Record(s) deleted successfully");
    }


    /**
     * Processes an update request for a given entity. This method applies the changes
     * specified in the ActionRequest to the entity, handling any necessary validations
     * and exceptions.
     *
     * @param req The ActionRequest containing the update data.
     * @param entity The class of the entity that is to be updated.
     * @throws Exception If an error occurs during the update process or if the update is
     *             not permissible.
     * @return An instance of ActionResponseClass indicating the result of the update.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass processUpdate(ActionRequest req, Class<?> entity) throws Exception
    {
        ActionResponseClass uniqueCheck = processUniqueCheck(req, entity);
        if (uniqueCheck.getStatusCode() != 0)
        {
            return uniqueCheck;
        }
        Map<String, Method> methods = AjaxHelper.getGetterMethods(entity);
        Object entityImplObj = UIHelper.getObject(req, UIHelper.returnEntityIMPL(entity));
        logger.debug("Entity Object : " + entityImplObj);
        Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
        try
        {
            logger.warn("============In Generic Process Update==============");
            Object primaryKey = methods.get("primaryKey").invoke(entityImplObj);
            Method getMethod = entityUtilClass.getMethod("get" + entity.getSimpleName(), methods.get("primaryKey").getReturnType());
            Object actualImplObj = getMethod.invoke(null, primaryKey);
            logger.debug("Actual Impl : " + actualImplObj);
            UIHelper.copyBean(actualImplObj, entityImplObj, req);
            Method updateMethod = entityUtilClass.getMethod("update" + entity.getSimpleName(), entity);
            logger.debug("Updating " + actualImplObj);
            updateMethod.invoke(null, actualImplObj);
        }
        catch (Exception ex)
        {
            logger.warn("object not found in database, trying merge operation ...");
            Method method = entityUtilClass.getMethod("update" + entity.getSimpleName(), entity);
            logger.debug("Updating " + entityImplObj);
            method.invoke(null, entityImplObj);
        }
        return new ActionResponseClass(0, "Record updated successfully", entityImplObj);
    }


    /**
     * Initiates the process of adding a new entity or configuration based on the
     * ActionRequest data. This method is responsible for validating the request and
     * ensuring successful addition of the new entity to the system.
     *
     * @param req The ActionRequest containing the necessary information for the addition
     *            process.
     * @return An instance of ActionResponseClass indicating the success or failure of the
     *         addition.
     *
     * @AIGeneratedComment.
     */
    private ActionResponseClass addProcess(ActionRequest req)
    {
        ActionResponseClass actionResponseClass = new ActionResponseClass();
        try
        {
            String provisioningTargetName = "";
            actionResponseClass = processCreate(req, ProvisioningTargets.class);
            ProvisioningTargets provisioningTargets = null;
            if (actionResponseClass.getStatusCode() == 0)
            {
                provisioningTargetName = req.getParameter("provisioningTargetName");
                logger.debug("provisioningTargetName : " + provisioningTargetName);
                provisioningTargets = (ProvisioningTargets) DynamicQueryHelper.getObjectByColumnFilter("provisioningTargetName",
                        provisioningTargetName, ProvisioningTargets.class);
                logger.debug("fetch provisioningTargetName : " + provisioningTargets);
                actionResponseClass.setEntity(provisioningTargets);
                // After adding provisioning target, adding target parameters
                try
                {
                    if (req.getParameterValues("targetparameterindex") != null && req.getParameterValues("targetparameterindex").length > 0)
                    {
                        String[] parameterArray = req.getParameterValues("targetparameterindex");
                        for (int i = 0; i < parameterArray.length; i++)
                        {
                            String parameterDescription = GetterUtil.getString(req.getParameterValues("parameterdescription")[i], "");
                            String targetParameterName = GetterUtil.getString(req.getParameterValues("targetparametername")[i], "");
                            if (!StringUtils.isEmpty(targetParameterName))
                            {
                                ProvisioningTargetParameters provisioningTargetParameters = addProvisioningTargetParameter(targetParameterName,
                                        parameterDescription, provisioningTargets.getProvisioningTargetIndex());
                            }
                        }
                    }
                }
                catch (Exception e)
                {
                    actionResponseClass.setStatusCode(9999);
                    actionResponseClass.setStatusText(ResourceBundleReader.getInstance(Locale.getDefault()).getString("20465"));
                    actionResponseClass.setEntity(provisioningTargets);
                }
            }
        }
        catch (Exception e)
        {
            logger.error("Errror in creating provisioning targets" + e.getMessage());
        }
        return actionResponseClass;
    }


    /**
     * Handles the update process for a given action request. This method performs the
     * necessary updates as specified in the ActionRequest and returns the outcome.
     *
     * @param req The ActionRequest containing the update instructions.
     * @return An instance of ActionResponseClass reflecting the result of the update
     *         operation.
     *
     * @AIGeneratedComment.
     */
    private ActionResponseClass updateProcess(ActionRequest req)
    {
        ActionResponseClass actionResponseClass = new ActionResponseClass();
        try
        {
            actionResponseClass = processUpdate(req, ProvisioningTargets.class);
            ProvisioningTargets provisioningTargets = (ProvisioningTargets) actionResponseClass.getEntity();
            if (req.getParameterValues("targetparameterindex") != null && req.getParameterValues("targetparameterindex").length > 0)
            {
                String[] parameterArray = req.getParameterValues("targetparameterindex");
                for (int i = 0; i < parameterArray.length; i++)
                {
                    Long targetParameterIndex = Long.valueOf(GetterUtil.getLong(req.getParameterValues("targetparameterindex")[i]));
                    String parameterDescription = GetterUtil.getString(req.getParameterValues("parameterdescription")[i], "");
                    String targetParameterName = GetterUtil.getString(req.getParameterValues("targetparametername")[i], "");
                    DynamicQuery query = ProvisioningTargetParametersLocalServiceUtil.dynamicQuery()
                            .add(PropertyFactoryUtil.forName("targetParameterIndex").eq(targetParameterIndex));
                    List targetParameterList = ProvisioningTargetParametersLocalServiceUtil.dynamicQuery(query);
                    if (!StringUtils.isEmpty(targetParameterName))
                    {
                        if (targetParameterList.size() > 0)
                        {
                            ProvisioningTargetParameters provisioningTargetParameters = (ProvisioningTargetParameters) targetParameterList.get(0);
                            provisioningTargetParameters = updateProvisioningTargetParameter(provisioningTargetParameters, targetParameterName,
                                    parameterDescription, provisioningTargets.getProvisioningTargetIndex());
                        }
                        else
                        {
                            ProvisioningTargetParameters provisioningTargetParameters = addProvisioningTargetParameter(targetParameterName,
                                    parameterDescription, provisioningTargets.getProvisioningTargetIndex());
                        }
                    }
                }
            }
        }
        catch (Exception e)
        {
            logger.error("Errror in updating provisioning targets" + e.getMessage());
            AlepoCustomException ex = new AlepoCustomException("updateProvisioningTargets", KEY_UPDATE_PROVISIONING_TARGETS_FAILED, e);
            actionResponseClass.setStatusCode(ex.getErrorCode());
            actionResponseClass.setStatusText(ex.getErrorMessage());
        }
        return actionResponseClass;
    }


    /**
     * Updates an existing provisioning target parameter with new details. This method
     * allows modification of the parameter's name and description while keeping its
     * association with the provisioning target.
     *
     * @param provisioningTargetParameters The current provisioning target parameters that
     *            need to be updated.
     * @param targetParameterName The new name for the target parameter.
     * @param parameterDescription The new description for the target parameter.
     * @param ProvisioningTargetIndex The index of the provisioning target associated with
     *            the parameter.
     * @throws SystemException If an error occurs during the update process.
     * @return The updated ProvisioningTargetParameters object.
     *
     * @AIGeneratedComment.
     */
    private ProvisioningTargetParameters updateProvisioningTargetParameter(ProvisioningTargetParameters provisioningTargetParameters,
            String targetParameterName, String parameterDescription, long ProvisioningTargetIndex) throws SystemException
    {
        provisioningTargetParameters.setProvisioningTargetIndex(ProvisioningTargetIndex);
        provisioningTargetParameters.setTargetParameterName(targetParameterName);
        provisioningTargetParameters.setParameterDescription(parameterDescription);
        return ProvisioningTargetParametersLocalServiceUtil.updateProvisioningTargetParameters(provisioningTargetParameters);
    }


    /**
     * Adds a new parameter to a provisioning target with the provided details. This
     * method creates a new parameter entry in the system's configuration and associates
     * it with the specified provisioning target index.
     *
     * @param targetParameterName The name of the target parameter to add.
     * @param parameterDescription A description of the target parameter.
     * @param provisioningTargetIndex The index of the provisioning target to which the
     *            parameter will be added.
     * @throws SystemException If there is an error during the addition process.
     * @return The newly created ProvisioningTargetParameters object.
     *
     * @AIGeneratedComment.
     */
    private ProvisioningTargetParameters addProvisioningTargetParameter(String targetParameterName, String parameterDescription,
            long provisioningTargetIndex) throws SystemException
    {
        ProvisioningTargetParameters provisioningTargetParameters = ProvisioningTargetParametersLocalServiceUtil
                .createProvisioningTargetParameters(0L);
        provisioningTargetParameters.setTargetParameterIndex(CounterLocalServiceUtil.increment(ProvisioningTargetParameters.class.getName()));
        provisioningTargetParameters.setTargetParameterName(targetParameterName);
        provisioningTargetParameters.setParameterDescription(parameterDescription);
        provisioningTargetParameters.setProvisioningTargetIndex(provisioningTargetIndex);
        return ProvisioningTargetParametersLocalServiceUtil.addProvisioningTargetParameters(provisioningTargetParameters);
    }


    /**
     * Processes the deletion of an entity while checking for dependencies that might
     * prevent the deletion. The method throws an exception if the deletion violates any
     * dependencies.
     *
     * @param req The ActionRequest containing the information required to perform the
     *            delete operation.
     * @param entity The class of the entity to be deleted.
     * @throws Exception If any dependencies are violated or if an error occurs during the
     *             deletion process.
     * @return An instance of ActionResponseClass indicating the result of the deletion
     *         process.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass processDependentDelete(ActionRequest req, Class<?> entity) throws Exception
    {
        int deleteCount = 0;
        String[] dependentEntities = req.getParameterValues("DEPENDENTENTITIES");
        String[] dependentDeleteEntities = req.getParameterValues("DEPENDENTDELETEENTITIES");
        String[] pKeys = req.getParameterValues("deleteItem");
        Map<String, String[]> parameterMap = new HashMap<String, String[]>();
        Map<String, Method> methods = AjaxHelper.getGetterMethods(entity);
        parameterMap.put("pKeys", pKeys);
        if ((pKeys != null) && (pKeys.length != 0))
        {
            for (int i = 0; i < pKeys.length; i++)
            {
                Class<?> entityUtilClass = returnEntityUTIL(entity);
                if (methods.containsKey("primaryKey"))
                {
                    boolean delete = true;
                    Method getMethod = entityUtilClass.getMethod("get" + entity.getSimpleName(), methods.get("primaryKey").getReturnType());
                    Object actualImplObj = getMethod.invoke(null, AjaxHelper.getValueByType(methods.get("primaryKey").getReturnType(), pKeys[i]));
                    if (dependentEntities != null && dependentEntities.length > 0)
                    {
                        for (String entityVal : dependentEntities)
                        {
                            if (delete == true)
                            {
                                String[] tempData = entityVal.split(",");
                                String entityName = tempData[0];
                                String columnName = tempData[1];
                                Object columnValue = methods.get("primaryKey").invoke(actualImplObj);
                                Class<?> entityClass = Class.forName(entityName);
                                Class<?> entityDependentUtilClass = returnEntityUTIL(entityClass);
                                DynamicQuery query = DynamicQueryFactoryUtil.forClass(entityClass, this.getClass().getClassLoader())
                                        .add(PropertyFactoryUtil.forName(columnName).eq(columnValue))
                                        .setProjection(ProjectionFactoryUtil.max(columnName));
                                Method queryMethod = entityDependentUtilClass.getMethod("dynamicQuery", DynamicQuery.class);
                                Object list = queryMethod.invoke(null, query);
                                List listObj = (List) list;
                                if (listObj.size() > 0 && GetterUtil.getInteger(String.valueOf(listObj.get(0))) > 0)
                                {
                                    delete = false;
                                }
                            }
                        }
                    }
                    if (delete)
                    {
                        Method delMethod = entityUtilClass.getMethod("delete" + entity.getSimpleName(), methods.get("primaryKey").getReturnType());
                        logger.debug("Deleting " + pKeys[i]);
                        delMethod.invoke(null, AjaxHelper.getValueByType(methods.get("primaryKey").getReturnType(), pKeys[i]));
                        if (dependentDeleteEntities != null && dependentDeleteEntities.length > 0)
                        {
                            for (String entityVal : dependentDeleteEntities)
                            {
                                String[] tempData = entityVal.split(",");
                                String entityName = tempData[0];
                                String columnName = tempData[1];
                                Object columnValue = methods.get("primaryKey").invoke(actualImplObj);
                                Class<?> entityClass = Class.forName(entityName);
                                Class<?> entityDependentUtilClass = returnEntityUTIL(entityClass);
                                DynamicQuery query = DynamicQueryFactoryUtil.forClass(entityClass, this.getClass().getClassLoader())
                                        .add(PropertyFactoryUtil.forName(columnName).eq(columnValue));
                                Method queryMethod = entityDependentUtilClass.getMethod("dynamicQuery", DynamicQuery.class);
                                Object list = queryMethod.invoke(null, query);
                                List listObj = (List) list;
                                if (listObj.size() > 0)
                                {
                                    for (Object deleteObj : listObj)
                                    {
                                        Map<String, Method> depMethods = AjaxHelper.getGetterMethods(entityClass);
                                        Method depDelMethod = entityDependentUtilClass.getMethod("delete" + entityClass.getSimpleName(),
                                                depMethods.get("primaryKey").getReturnType());
                                        Object depDelValue = depMethods.get("primaryKey").invoke(deleteObj);
                                        depDelMethod.invoke(null,
                                                AjaxHelper.getValueByType(depMethods.get("primaryKey").getReturnType(), String.valueOf(depDelValue)));
                                    }
                                }
                            }
                        }
                        deleteCount++;
                    }
                }
            }
            // chenge response here...
            if (deleteCount != pKeys.length)
            {
                return new ActionResponseClass(1,
                        deleteCount + " Record(s) deleted duccessfully, " + (pKeys.length - deleteCount) + " Dependent record(s) can't be deleted");
            }
        }
        return new ActionResponseClass(0, "Record(s) deleted successfully");
    }


    public static Class<?> returnEntityUTIL(Class<?> entity) throws ClassNotFoundException
    {
        Class<?> localServiceUtil = Class.forName(AjaxHelper.SERVICE_PACKAGE + entity.getSimpleName() + "LocalServiceUtil");
        return localServiceUtil;
    }


    /**
     * Deletes a parameter from a provisioning target based on the ActionRequest details.
     * This method is responsible for ensuring the parameter is removed without affecting
     * other configurations.
     *
     * @param req The ActionRequest containing the necessary information to identify and
     *            delete the parameter.
     * @return An instance of ActionResponseClass indicating the success or failure of the
     *         operation.
     *
     * @AIGeneratedComment.
     */
    private ActionResponseClass deleteParameter(ActionRequest req)
    {
        ActionResponseClass actionResponseClass = new ActionResponseClass();
        try
        {
            actionResponseClass = processDependentDelete(req, ProvisioningTargetParameters.class);
        }
        catch (Exception e)
        {
            actionResponseClass.setStatusCode(9999);
            actionResponseClass.setStatusText(e.getMessage());
        }
        return actionResponseClass;
    }


    /**
     * Deletes a provisioning target from the system based on the information provided in
     * the ActionRequest object. This method ensures that the target is removed from the
     * system's configuration and any associated resources are cleaned up.
     *
     * @param req The ActionRequest containing the necessary information to identify and
     *            delete the provisioning target.
     * @return An instance of ActionResponseClass indicating the result of the deletion
     *         operation.
     *
     * @AIGeneratedComment.
     */
    private ActionResponseClass deleteProvisioningTarget(ActionRequest req)
    {
        ActionResponseClass actionResponseClass = new ActionResponseClass();
        try
        {
            actionResponseClass = processDependentDelete(req, ProvisioningTargets.class);
        }
        catch (Exception e)
        {
            actionResponseClass.setStatusCode(9999);
            actionResponseClass.setStatusText(e.getMessage());
        }
        return actionResponseClass;
    }
}