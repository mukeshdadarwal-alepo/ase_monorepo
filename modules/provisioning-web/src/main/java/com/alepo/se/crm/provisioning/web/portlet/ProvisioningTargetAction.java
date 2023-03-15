/*
 * Alepo Copyright
 */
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


// TODO: Auto-generated Javadoc
/**
 * The class ProvisioningTargetAction processes a target action request and provides
 * information based on the input sent in the action request parameters.
 */
public class ProvisioningTargetAction extends GenericPortlet
{

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.se.administrator.portlet.GenericPortlet#processSpecific(ActionRequest,
     * PortletURL, Class)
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
     * Processes an action request and adds a record based on the information sent in the
     * action request parameters.
     *
     * @param req the req
     * @param entity the entity
     * @return the action response class
     * @throws Exception the exception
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
     * Processes an action request and performs unique check based on the information sent
     * in the action request parameters.
     *
     * @param req the req
     * @param entity the entity
     * @return the action response class
     * @throws Exception the exception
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
     * Processes an action request and deletes a record based on the information sent in
     * the action request parameters.
     *
     * @param req the req
     * @param entity the entity
     * @return the action response class
     * @throws Exception the exception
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
     * Processes an action request and updates a record based on the information sent in
     * the action request parameters.
     *
     * @param req the req
     * @param entity the entity
     * @return the action response class
     * @throws Exception the exception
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
     * Processes an action request and adds the process based on the information sent in
     * the action request parameters.
     *
     * @param req the req
     * @return the action response class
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
     * Processes an action request and updates the process based on the information sent
     * in the action request parameters.
     *
     * @param req the req
     * @return the action response class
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
     * Updates the provisioning target parameters.
     *
     * @param provisioningTargetParameters the provisioning target parameters
     * @param targetParameterName the target parameter name
     * @param parameterDescription the parameter description
     * @param ProvisioningTargetIndex the provisioning target index
     * @return the provisioning target parameters
     * @throws SystemException the system exception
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
     * Adds the provisioning target parameters.
     *
     * @param targetParameterName the target parameter name
     * @param parameterDescription the parameter description
     * @param provisioningTargetIndex the provisioning target index
     * @return the provisioning target parameters
     * @throws SystemException the system exception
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
     * Processes an action request and deletes the dependent record based on the
     * information sent in the action request parameters.
     *
     * @param req the req
     * @param entity the entity
     * @return the action response class
     * @throws Exception the exception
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


    /**
     * Returns the entity util.
     *
     * @param entity the entity
     * @return the class
     * @throws ClassNotFoundException the class not found exception
     */
    public static Class<?> returnEntityUTIL(Class<?> entity) throws ClassNotFoundException
    {
        Class<?> localServiceUtil = Class.forName(AjaxHelper.SERVICE_PACKAGE + entity.getSimpleName() + "LocalServiceUtil");
        return localServiceUtil;
    }


    /**
     * Deletes the parameters.
     *
     * @param req the req
     * @return the action response class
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
     * Deletes the provisioning target.
     *
     * @param req the req
     * @return the action response class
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