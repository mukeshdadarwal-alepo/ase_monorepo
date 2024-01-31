/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.helper;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


/**
 * The class CRUDUtil.
 */
public class CRUDUtil
{

    /** The logger. */
    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Processes the unique check.
     *
     * @param operationVO the operation vo
     * @throws Exception the exception
     */
    public void processUniqueCheck(CRUDOperationVO operationVO) throws Exception
    {
        Object entityImplObj = operationVO.getEntityImplObject();
        Class<?> entityUtilClass = UIHelper.returnEntityUTIL(operationVO.getEntity());
        Map<String, Method> methods = AjaxHelper.getGetterMethods(operationVO.getEntity());
        String columnNameDisplay = "";
        String columnPKeys = operationVO.getPrimaryCheckColumns();
        logger.debug("columnPKeys : " + columnPKeys);
        String operationCommand = operationVO.getOperationCommand();
        if (StringUtils.isNotBlank(columnPKeys))
        {
            DynamicQuery query = DynamicQueryFactoryUtil.forClass(operationVO.getEntity(), getClass().getClassLoader());
            String[] columns = columnPKeys.split(",");
            // List<String> pKey = new ArrayList<String>();
            Object columnValue = null;
            for (String column : columns)
            {
                String columnName = column.trim();
                columnNameDisplay = LanguageUtil.get(operationVO.getUser().getLocale(), columnName);
                // pKey.add(LanguageUtil.get(operationVO.getUser().getLocale(), column));
                columnValue = methods.get(columnName).invoke(entityImplObj);
                query.add(PropertyFactoryUtil.forName("primaryKey." + columnName).eq(columnValue));
            }
            Method queryMethod = entityUtilClass.getMethod("dynamicQuery", DynamicQuery.class);
            Object list = queryMethod.invoke(null, query);
            List listObj = (List) list;
            if (StringPoolExt.UPDATE.equalsIgnoreCase(operationCommand))
            {
                if (listObj.size() > 0)
                {
                    Object obj = listObj.get(0);
                    String objVal = methods.get(StringPoolExt.PRIMARYKEY).invoke(obj).toString();
                    String primaryKey = methods.get(StringPoolExt.PRIMARYKEY).invoke(entityImplObj).toString();
                    if (!objVal.equals(primaryKey))
                    {
                        throw new AlepoCustomException(operationVO.getOperationCode(), AdminErrorCodes.KEY_ALREADY_EXISTS, columnNameDisplay,
                                String.valueOf(columnValue));
                    }
                }
                else if (listObj.size() > 1)
                {
                    throw new AlepoCustomException(operationVO.getOperationCode(), AdminErrorCodes.KEY_ALREADY_EXISTS, columnNameDisplay,
                            String.valueOf(columnValue));
                }
            }
            else
            {
                if (!listObj.isEmpty())
                {
                    throw new AlepoCustomException(operationVO.getOperationCode(), AdminErrorCodes.KEY_ALREADY_EXISTS, columnNameDisplay,
                            String.valueOf(columnValue));
                }
            }
        }
        // Unique Columns Check
        String uniqueCheckColumns = operationVO.getUniqueCheckColumns();
        if (StringUtils.isNotBlank(uniqueCheckColumns))
        {
            String[] columns = uniqueCheckColumns.split(",");
            for (String column : columns)
            {
                String columnName = column.trim();
                columnNameDisplay = LanguageUtil.get(operationVO.getUser().getLocale(), columnName);
                Object columnValue = methods.get(columnName).invoke(entityImplObj);
                DynamicQuery query = DynamicQueryFactoryUtil.forClass(operationVO.getEntity(), getClass().getClassLoader())
                        .add(PropertyFactoryUtil.forName(columnName).eq(columnValue));
                Method queryMethod = entityUtilClass.getMethod("dynamicQuery", DynamicQuery.class);
                Object list = queryMethod.invoke(null, query);
                List listObj = (List) list;
                if (StringPoolExt.UPDATE.equalsIgnoreCase(operationCommand))
                {
                    if (listObj.size() > 0)
                    {
                        Object obj = listObj.get(0);
                        String objVal = methods.get(StringPoolExt.PRIMARYKEY).invoke(obj).toString();
                        String primaryKey = methods.get(StringPoolExt.PRIMARYKEY).invoke(entityImplObj).toString();
                        if (!objVal.equals(primaryKey))
                        {
                            throw new AlepoCustomException(operationVO.getOperationCode(), AdminErrorCodes.KEY_ALREADY_EXISTS, columnNameDisplay,
                                    GetterUtil.getString(columnValue, StringPoolExt.NULL));
                        }
                    }
                    else if (listObj.size() > 1)
                    {
                        throw new AlepoCustomException(operationVO.getOperationCode(), AdminErrorCodes.KEY_ALREADY_EXISTS, columnNameDisplay,
                                GetterUtil.getString(columnValue, StringPoolExt.NULL));
                    }
                }
                else
                {
                    if (!listObj.isEmpty())
                    {
                        throw new AlepoCustomException(operationVO.getOperationCode(), AdminErrorCodes.KEY_ALREADY_EXISTS, columnNameDisplay,
                                GetterUtil.getString(columnValue, StringPoolExt.NULL));
                    }
                }
            }
        }
        // Composite Unique Columns Check
        String compositeUniqueCheckColumns = operationVO.getCompositeUniqueCheckColumns();
        if (StringUtils.isNotBlank(compositeUniqueCheckColumns))
        {
            String[] columns = compositeUniqueCheckColumns.split(",");
            DynamicQuery query = DynamicQueryFactoryUtil.forClass(operationVO.getEntity(), getClass().getClassLoader());
            for (String column : columns)
            {
                String columnName = column.trim();
                columnNameDisplay = LanguageUtil.get(operationVO.getUser().getLocale(), columnName);
                Object columnValue = methods.get(columnName).invoke(entityImplObj);
                query.add(PropertyFactoryUtil.forName(columnName).eq(columnValue));
            }
            Method queryMethod = entityUtilClass.getMethod("dynamicQuery", DynamicQuery.class);
            Object list = queryMethod.invoke(null, query);
            List listObj = (List) list;
            if (StringPoolExt.UPDATE.equalsIgnoreCase(operationCommand))
            {
                if (listObj.size() > 0)
                {
                    Object obj = listObj.get(0);
                    String objVal = methods.get(StringPoolExt.PRIMARYKEY).invoke(obj).toString();
                    String primaryKey = methods.get(StringPoolExt.PRIMARYKEY).invoke(entityImplObj).toString();
                    if (!objVal.equals(primaryKey))
                    {
                        throw new AlepoCustomException(operationVO.getOperationCode(), AdminErrorCodes.KEY_ALREADY_EXISTS, columnNameDisplay,
                                GetterUtil.getString(columns, StringPoolExt.NULL));
                    }
                }
                else if (listObj.size() > 1)
                {
                    throw new AlepoCustomException(operationVO.getOperationCode(), AdminErrorCodes.KEY_ALREADY_EXISTS, columnNameDisplay,
                            GetterUtil.getString(columns, StringPoolExt.NULL));
                }
            }
            else
            {
                if (!listObj.isEmpty())
                {
                    throw new AlepoCustomException(operationVO.getOperationCode(), AdminErrorCodes.KEY_ALREADY_EXISTS, columnNameDisplay,
                            GetterUtil.getString(columns, StringPoolExt.NULL));
                }
            }
        }
    }
}
