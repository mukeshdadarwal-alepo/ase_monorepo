/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.portlet;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.helper.CRUDOperationVO;
import com.alepo.se.workflow.helper.CRUDUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.upload.UploadPortletRequest;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.util.FileImpl;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;

import org.apache.commons.io.FileUtils;


// TODO: Auto-generated Javadoc
/**
 * The class GenericCRUDAction executes the generic action class to process the action
 * request and get the desired result.
 */
public class GenericCRUDPortlet extends GenericPortlet
{

    /** The crud util. */
    private final CRUDUtil crudUtil = new CRUDUtil();


    /*
     * Processes the specific action request.
     * 
     * @see com.alepo.action.GenericAction#processSpecific(javax.portlet.ActionRequest,
     * javax.portlet.PortletURL, java.lang.Class)
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entityClass) throws Exception
    {
        String cmd = ParamUtil.getString(req, StringPoolExt.CMD, StringPool.BLANK);
        if (StringPoolExt.PROCESS.equals(cmd))
        {
            return processCreate(req, entityClass);
        }
        else if (StringPoolExt.DELETE.equals(cmd))
        {
            return processDelete(req, entityClass);
        }
        else if (StringPoolExt.EDIT.equals(cmd))
        {
            return processUpdate(req, entityClass);
        }
        else if (StringPoolExt.FILEUPLOAD.equals(cmd))
        {
            return fileUpload(req);
        }
        else if (StringPoolExt.DELETEFILE.equals(cmd))
        {
            return fileDelete(req);
        }
        else if (StringPoolExt.DELETEDEPENDENTCHECK.equals(cmd))
        {
            return processDependentDelete(req, entityClass);
        }
        return super.processSpecific(req, url, entityClass);
    }


    /**
     * Processes the dependent delete request.
     *
     * @param req the req
     * @param entity the entity
     * @return the action response class
     * @throws AlepoCustomException the alepo custom exception
     */
    public ActionResponseClass processDependentDelete(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        int deleteCount = 0;
        String[] dependentEntities = req.getParameterValues("DEPENDENTENTITIES");
        String[] dependentDeleteEntities = req.getParameterValues("DEPENDENTDELETEENTITIES");
        String[] pKeys = UIHelper.getStringValues(req, StringPoolExt.DELETEITEM);
        Map<String, String[]> parameterMap = new HashMap<String, String[]>();
        try
        {
            Map<String, Method> methods = AjaxHelper.getGetterMethods(entity);
            parameterMap.put("pKeys", pKeys);
            for (int i = 0; i < pKeys.length; i++)
            {
                Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
                if (methods.containsKey(StringPoolExt.PRIMARYKEY))
                {
                    Method getMethod = entityUtilClass.getMethod(StringPoolExt.GET + entity.getSimpleName(),
                            methods.get(StringPoolExt.PRIMARYKEY).getReturnType());
                    Object actualImplObj = getMethod.invoke(null,
                            AjaxHelper.getValueByType(methods.get(StringPoolExt.PRIMARYKEY).getReturnType(), pKeys[i]));
                    if (checkDeleteFlag(methods, actualImplObj, dependentEntities))
                    {
                        Method delMethod = entityUtilClass.getMethod(StringPoolExt.DELETE + entity.getSimpleName(),
                                methods.get(StringPoolExt.PRIMARYKEY).getReturnType());
                        logger.debug("Deleting " + pKeys[i]);
                        delMethod.invoke(null, AjaxHelper.getValueByType(methods.get(StringPoolExt.PRIMARYKEY).getReturnType(), pKeys[i]));
                        if (dependentDeleteEntities != null && dependentDeleteEntities.length > 0)
                        {
                            for (String entityVal : dependentDeleteEntities)
                            {
                                String[] tempData = entityVal.split(",");
                                String entityName = tempData[0];
                                String columnName = tempData[1];
                                Object columnValue = methods.get(StringPoolExt.PRIMARYKEY).invoke(actualImplObj);
                                Class<?> entityClass = Class.forName(entityName);
                                Class<?> entityDependentUtilClass = UIHelper.returnEntityUTIL(entityClass);
                                DynamicQuery query = DynamicQueryFactoryUtil.forClass(entityClass, entityClass.getClassLoader())
                                        .add(PropertyFactoryUtil.forName(columnName).eq(columnValue));
                                Method queryMethod = entityDependentUtilClass.getMethod("dynamicQuery", DynamicQuery.class);
                                Object list = queryMethod.invoke(null, query);
                                List listObj = (List) list;
                                for (Object deleteObj : listObj)
                                {
                                    Map<String, Method> depMethods = AjaxHelper.getGetterMethods(entityClass);
                                    Method depDelMethod = entityDependentUtilClass.getMethod(StringPoolExt.DELETE + entityClass.getSimpleName(),
                                            depMethods.get(StringPoolExt.PRIMARYKEY).getReturnType());
                                    Object depDelValue = depMethods.get(StringPoolExt.PRIMARYKEY).invoke(deleteObj);
                                    depDelMethod.invoke(null, AjaxHelper.getValueByType(depMethods.get(StringPoolExt.PRIMARYKEY).getReturnType(),
                                            String.valueOf(depDelValue)));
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
                String statusMessage = String.format("%s Record(s) deleted successfully, %s Dependent record(s) can't be deleted", deleteCount,
                        pKeys.length - deleteCount);
                return new ActionResponseClass(1, statusMessage);
            }
        }
        catch (Exception e)
        {
            throw new AlepoCustomException("DEPENDANT_DELETE_" + entity.getSimpleName(), AdminErrorCodes.KEY_FAILED, e, e.getMessage());
        }
        return new ActionResponseClass(0, "Record(s) deleted successfully");
    }


    /**
     * Checks the delete flag.
     *
     * @param methods the methods
     * @param actualImplObj the actual impl obj
     * @param dependentEntities the dependent entities
     * @return true, if successful
     * @throws IllegalArgumentException the illegal argument exception
     * @throws IllegalAccessException the illegal access exception
     * @throws InvocationTargetException the invocation target exception
     * @throws ClassNotFoundException the class not found exception
     * @throws SecurityException the security exception
     * @throws NoSuchMethodException the no such method exception
     */
    private boolean checkDeleteFlag(Map<String, Method> methods, Object actualImplObj, String[] dependentEntities) throws IllegalArgumentException,
            IllegalAccessException, InvocationTargetException, ClassNotFoundException, SecurityException, NoSuchMethodException
    {
        boolean deleteFlag = true;
        if (dependentEntities != null && dependentEntities.length > 0)
        {
            for (String entityVal : dependentEntities)
            {
                if (deleteFlag)
                {
                    String[] tempData = entityVal.split(",");
                    String entityName = tempData[0];
                    String columnName = tempData[1];
                    Object columnValue = methods.get(StringPoolExt.PRIMARYKEY).invoke(actualImplObj);
                    Class<?> entityClass = Class.forName(entityName);
                    Class<?> entityDependentUtilClass = UIHelper.returnEntityUTIL(entityClass);
                    DynamicQuery query = DynamicQueryFactoryUtil.forClass(entityClass, entityDependentUtilClass.getClassLoader())
                            .add(PropertyFactoryUtil.forName(columnName).eq(columnValue)).setProjection(ProjectionFactoryUtil.max(columnName));
                    Method queryMethod = entityDependentUtilClass.getMethod("dynamicQuery", DynamicQuery.class);
                    Object list = queryMethod.invoke(null, query);
                    List listObj = (List) list;
                    if (!listObj.isEmpty() && GetterUtil.getInteger(String.valueOf(listObj.get(0))) > 0)
                    {
                        deleteFlag = false;
                    }
                }
            }
        }
        return deleteFlag;
    }


    /**
     * Files the delete request.
     * 
     * @param req the req
     * @return the action response class
     */
    public ActionResponseClass fileDelete(ActionRequest req)
    {
        try
        {
            String filePath = req.getParameter("filePath");
            String fileName = req.getParameter("fileName");
            File fileToDelete = new File(filePath + File.separator + fileName);
            logger.debug("Deleting File: " + fileToDelete.getAbsolutePath());
            FileUtils.forceDelete(fileToDelete);
            return new ActionResponseClass(0, "File Deleted Successfully");
        }
        catch (IOException e)
        {
            logger.error(e.getMessage());
            logger.debug(e);
            logger.warn("Exception In Ajax Call:" + e.getMessage());
            return new ActionResponseClass(99999, "File cannot be deleted now.");
        }
    }


    /**
     * Files the upload request.
     * 
     * @param req the req
     * @return the action response class
     */
    public ActionResponseClass fileUpload(ActionRequest req)
    {
        try
        {
            boolean randomFileName = GetterUtil.getBoolean(req.getParameter("randomFileName"));
            String fileControlName = ParamUtil.getString(req, "fileControlName");
            String filePath = ParamUtil.getString(req, "filePath");
            long maxFileSize = GetterUtil.getLong(PropsUtil.get("com.liferay.portal.upload.UploadServletRequestImpl.max.size"));
            UploadPortletRequest uploadRequest = PortalUtil.getUploadPortletRequest(req);
            StringBuilder fileName = new StringBuilder();
            if (randomFileName)
            {
                fileName.append(System.nanoTime());
                fileName.append(StringPool.UNDERLINE);
                fileName.append(
                        GetterUtil.getString(ParamUtil.getString(req, "fileName"), GetterUtil.getString(uploadRequest.getFileName(fileControlName))));
            }
            else
            {
                fileName.append(
                        GetterUtil.getString(ParamUtil.getString(req, "fileName"), GetterUtil.getString(uploadRequest.getFileName(fileControlName))));
            }
            FileUtils.forceMkdir(new File(filePath));
            File source = uploadRequest.getFile(fileControlName);
            if (source.length() > maxFileSize)
            {
                String statusMessage = String.format("File Size exceeds the Max Limit [Allowed: %s ] - [Requested: %s ]", maxFileSize,
                        source.length());
                logger.error(statusMessage);
                return new ActionResponseClass(9999, statusMessage);
            }
            File f = new File(filePath + File.separator + fileName.toString());
            if (FileImpl.getInstance().exists(f))
            {
                FileImpl.getInstance().delete(f);
            }
            FileImpl.getInstance().copyFile(source, f);
        }
        catch (IOException e)
        {
            logger.error(e);
            return new ActionResponseClass(9999, "File upload failed");
        }
        catch (Exception e)
        {
            logger.error(e);
            return new ActionResponseClass(9999, "File upload failed");
        }
        return new ActionResponseClass(0, "File uploaded successfully");
    }


    /**
     * Processes the create request.
     *
     * @param req the req
     * @param entity the entity
     * @return the action response class
     * @throws AlepoCustomException the alepo custom exception
     */
    public ActionResponseClass processCreate(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        processUniqueCheck(req, entity);
        try
        {
            Object entityImplObj = UIHelper.getObject(req, UIHelper.returnEntityIMPL(entity));
            Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
            if (ParamUtil.get(req, "generatePrimaryKey", false))
            {
                logger.debug("generatePrimaryKey is set to true using counterLocalService");
                Map<String, Method> methods = AjaxHelper.getSetterMethods(entity);
                Method pkMethod = methods.get(StringPoolExt.PRIMARYKEY);
                pkMethod.invoke(entityImplObj, CounterLocalServiceUtil.increment(entity.getName()));
            }
            Method method = entityUtilClass.getMethod(StringPoolExt.ADD + entity.getSimpleName(), entity);
            logger.debug("Adding New Entry: " + entityImplObj);
            method.invoke(null, entityImplObj);
            AlepoCustomException ae = new AlepoCustomException("CREATE_" + entity.getSimpleName(), AdminErrorCodes.KEY_SUCCESS);
            return new ActionResponseClass(ae.getErrorCode(), ae.getErrorMessage(), entityImplObj);
        }
        catch (AlepoCustomException exception)
        {
            throw exception;
        }
        catch (Exception exception)
        {
            throw new AlepoCustomException("CREATE_" + entity.getSimpleName(), AdminErrorCodes.KEY_UNKNOWN_ERROR, exception);
        }
    }


    /**
     * Processes the delete request.
     *
     * @param req the req
     * @param entity the entity
     * @return the action response class
     * @throws AlepoCustomException the alepo custom exception
     */
    public ActionResponseClass processDelete(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        try
        {
            String[] pKeys = UIHelper.getStringValues(req, StringPoolExt.DELETEITEM);
            Map<String, String[]> parameterMap = new HashMap<String, String[]>();
            Map<String, Method> methods = AjaxHelper.getGetterMethods(entity);
            parameterMap.put("pKeys", pKeys);
            for (int i = 0; i < pKeys.length; i++)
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
            AlepoCustomException ae = new AlepoCustomException("DELETE_" + entity.getSimpleName(), AdminErrorCodes.KEY_SUCCESS);
            return new ActionResponseClass(ae.getErrorCode(), ae.getErrorMessage());
        }
        catch (Exception e)
        {
            throw new AlepoCustomException("DELETE_" + entity.getSimpleName(), AdminErrorCodes.KEY_FAIELD_TO_DELETE, e, e.getMessage());
        }
    }


    /**
     * Processes the update request.
     *
     * @param req the req
     * @param entity the entity
     * @return the action response class
     * @throws AlepoCustomException the alepo custom exception
     */
    public ActionResponseClass processUpdate(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        processUniqueCheck(req, entity);
        try
        {
            Map<String, Method> methods = AjaxHelper.getGetterMethods(entity);
            Object entityImplObj = UIHelper.getObject(req, UIHelper.returnEntityIMPL(entity));
            logger.debug("Entity Object : " + entityImplObj);
            Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
            try
            {
                Object primaryKey = methods.get(StringPoolExt.PRIMARYKEY).invoke(entityImplObj);
                Method getMethod = entityUtilClass.getMethod(StringPoolExt.GET + entity.getSimpleName(),
                        methods.get(StringPoolExt.PRIMARYKEY).getReturnType());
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
            AlepoCustomException ae = new AlepoCustomException("UPDATE_" + entity.getSimpleName(), AdminErrorCodes.KEY_SUCCESS);
            return new ActionResponseClass(ae.getErrorCode(), ae.getErrorMessage(), entityImplObj);
        }
        catch (Exception e)
        {
            throw new AlepoCustomException("UPDATE_" + entity.getSimpleName(), AdminErrorCodes.KEY_FAIL_TO_UPADTE, e, e.getMessage());
        }
    }


    /**
     * Processes the unique check request.
     *
     * @param req the req
     * @param entity the entity
     * @throws AlepoCustomException the alepo custom exception
     */
    public void processUniqueCheck(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        try
        {
            Object entityImplObj = UIHelper.getObject(req, UIHelper.returnEntityIMPL(entity));
            String uniqueCheckColumns = req.getParameter("uniqueCheckColumns");
            logger.debug("uniqueCheckColumns : " + uniqueCheckColumns);
            String primaryCheckColumns = req.getParameter("primaryCheckColumns");
            CRUDOperationVO uniqueCheckRequest = new CRUDOperationVO();
            uniqueCheckRequest.setEntity(entity);
            uniqueCheckRequest.setOperationCode("UNIQUECHECK_" + entity.getSimpleName());
            uniqueCheckRequest.setUser(PortalUtil.getUser(req));
            uniqueCheckRequest.setPrimaryCheckColumns(primaryCheckColumns);
            uniqueCheckRequest.setUniqueCheckColumns(uniqueCheckColumns);
            uniqueCheckRequest.setEntityImplObject(entityImplObj);
            if (ParamUtil.getString(req, StringPoolExt.CMD).equalsIgnoreCase(StringPoolExt.EDIT))
            {
                uniqueCheckRequest.setOperationCommand(StringPoolExt.UPDATE);
            }
            else if (ParamUtil.getString(req, StringPoolExt.OPERATION.toUpperCase()).equalsIgnoreCase(StringPoolExt.EDIT))
            {
                uniqueCheckRequest.setOperationCommand(StringPoolExt.UPDATE);
            }
            crudUtil.processUniqueCheck(uniqueCheckRequest);
        }
        catch (AlepoCustomException exception)
        {
            throw exception;
        }
        catch (Exception exception)
        {
            throw new AlepoCustomException("ProcessUniqueCheck", AdminErrorCodes.KEY_FAILED_TO_PROCESS_OPERATION, exception, exception.getMessage());
        }
    }


    public ActionResponseClass processMultipleDependentDelete(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        int deleteCount = 0;
        int noofentities = 0;
        String[] dependentEntities = req.getParameterValues("MULTIPLEDEPENDENTENTITIES");
        String[] pKeys = UIHelper.getStringValues(req, StringPoolExt.DELETEITEM);
        Map<String, String[]> parameterMap = new HashMap<String, String[]>();
        try
        {
            Map<String, Method> methods = AjaxHelper.getGetterMethods(entity);
            parameterMap.put("pKeys", pKeys);
            for (int i = 0; i < pKeys.length; i++)
            {
                int count = 0;
                Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
                if (methods.containsKey(StringPoolExt.PRIMARYKEY))
                {
                    boolean delete = true;
                    Method getMethod = entityUtilClass.getMethod(StringPoolExt.GET + entity.getSimpleName(),
                            methods.get(StringPoolExt.PRIMARYKEY).getReturnType());
                    Object actualImplObj = getMethod.invoke(null,
                            AjaxHelper.getValueByType(methods.get(StringPoolExt.PRIMARYKEY).getReturnType(), pKeys[i]));
                    if (dependentEntities != null && dependentEntities.length > 0)
                    {
                        for (String entityVal : dependentEntities)
                        {
                            if (delete == true)
                            {
                                String[] tempData = entityVal.split(",");
                                noofentities = tempData.length;
                                for (int j = 0; j < tempData.length; j++)
                                {
                                    String[] eachData = tempData[j].split(":");
                                    String entityName = eachData[0];
                                    String columnName = eachData[1];
                                    Object columnValue = methods.get(columnName).invoke(actualImplObj);
                                    Class<?> entityClass = Class.forName(entityName);
                                    Class<?> entityDependentUtilClass = UIHelper.returnEntityUTIL(entityClass);
                                    DynamicQuery query = DynamicQueryFactoryUtil.forClass(entityClass, entityDependentUtilClass.getClassLoader())
                                            .add(PropertyFactoryUtil.forName(columnName).eq(columnValue))
                                            .setProjection(ProjectionFactoryUtil.max(columnName));
                                    Method queryMethod = entityDependentUtilClass.getMethod("dynamicQuery", DynamicQuery.class);
                                    Object list = queryMethod.invoke(null, query);
                                    List listObj = (List) list;
                                    logger.debug("Value = " + GetterUtil.getInteger(String.valueOf(listObj.get(0))));
                                    if (listObj.size() > 0 && (listObj.get(0) != null))
                                    {
                                        delete = false;
                                    }
                                    else
                                    {
                                        count++;
                                    }
                                }
                            }
                        }
                    }
                    if (count == noofentities)
                    {
                        Method delMethod = entityUtilClass.getMethod(StringPoolExt.DELETE + entity.getSimpleName(),
                                methods.get(StringPoolExt.PRIMARYKEY).getReturnType());
                        logger.debug("Deleting " + pKeys[i]);
                        delMethod.invoke(null, AjaxHelper.getValueByType(methods.get(StringPoolExt.PRIMARYKEY).getReturnType(), pKeys[i]));
                        deleteCount++;
                    }
                }
            }
            // chenge response here...
            if (deleteCount != pKeys.length)
            {
                return new ActionResponseClass(1,
                        deleteCount + " Record(s) deleted successfully, " + (pKeys.length - deleteCount) + " Dependent record(s) can't be deleted");
            }
        }
        catch (Exception e)
        {
            throw new AlepoCustomException("DEPENDANT_DELETE_" + entity.getSimpleName(), AdminErrorCodes.KEY_FAILED, e, e.getMessage());
        }
        return new ActionResponseClass(0, deleteCount + " Record(s) deleted successfully");
    }
}
