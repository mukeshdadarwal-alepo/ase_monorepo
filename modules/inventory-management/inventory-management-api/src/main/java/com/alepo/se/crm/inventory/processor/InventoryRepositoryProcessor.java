/*
 * Alepo Copyright
 */
package com.alepo.se.crm.inventory.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * 
 * This pipeline Processor will fetch Inventory details on the request of any parameter of
 * the requesting inventory.
 *
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class InventoryRepositoryProcessor extends RequestProcessor
{

    private static Log logger = LogFactoryUtil.getLog(InventoryRepositoryProcessor.class);
    private Map<String, String> inventoryTypeMethod = null;
    private String[] configurations = null;
    private String paramater = null;
    private static Map<String, String> states = ConfUtil.getConfiguration("admin", "", "InventoryStatus");


    /**
     * Instantiates a new InventoryRepositoryProcessor processor.
     * 
     * @throws Exception the exception
     */
    public InventoryRepositoryProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
        String newConfiguration = configurationParam;
        paramater = newConfiguration.split(":")[0];
        newConfiguration = newConfiguration.split(":")[1];
        configurations = newConfiguration.split(",");
        logger.trace("paramater" + paramater);
        logger.trace("configurations" + Arrays.toString(configurations));
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(com
     * .alepo .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            InventoryRepository inventoryRepository = null;
            List<InventoryType> inventoryTypes = InventoryTypeLocalServiceUtil.getInventoryTypes(0,
                    InventoryTypeLocalServiceUtil.getInventoryTypesCount());
            for (Iterator<InventoryType> iterator = inventoryTypes.iterator(); iterator.hasNext();)
            {
                InventoryType inventoryType = (InventoryType) iterator.next();
                String paramaterName = getParameterName(inventoryType, paramater);
                logger.trace("paramaterName:" + paramaterName);
                if (StringUtils.isEmpty(paramaterName))
                {
                    continue;
                }
                if (paramaterName.equalsIgnoreCase("inventoryTypeName"))
                {
                    paramaterName = "inventoryItem";
                }
                DynamicQuery query = InventoryRepositoryLocalServiceUtil.dynamicQuery()
                        .add(PropertyFactoryUtil.forName(paramaterName).eq(ctx.getValue(paramater)));
                List<Object> inventoryList = InventoryRepositoryLocalServiceUtil.dynamicQuery(query);
                if (inventoryList.size() > 0)
                {
                    inventoryRepository = (InventoryRepository) inventoryList.get(0);
                    ctx.setValue("newInventory", inventoryRepository);
                }
                if (inventoryRepository != null)
                {
                    if (inventoryRepository.getStatus() == 0 || inventoryRepository.getStatus() == 7)
                    {
                        delegateResponse.putKeyparamMap(getInventoryRepositParameterName(inventoryRepository));
                        delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_SUCCESS);
                    }
                    else
                    {
                        delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_MSISDN_ISSUE);
                    }
                    return delegateResponse;
                }
            }
            delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_MSISDN_ISSUE);
        }
        catch (NoSuchInventoryTypeException | SystemException e)
        {
            logger.error(e.getMessage());
        }
        catch (Exception e)
        {
            logger.error(e.getMessage());
        }
        return delegateResponse;
    }


    /**
     * Returns All the parameters of the Inventory
     * 
     * @param inventoryRepository
     * @return
     * @throws Exception
     */
    public Map<String, Object> getInventoryRepositParameterName(InventoryRepository inventoryRepository) throws Exception
    {
        Map<String, Method> methods = AjaxHelper.getGetterMethods(InventoryRepository.class);
        Map<String, Object> responseMap = new HashMap<String, Object>();
        Iterator<String> iter = methods.keySet().iterator();
        if (!inventoryTypeMethod.containsKey(String.valueOf(inventoryRepository.getInventoryTypeIndex())))
        {
            InventoryType inventoryType = InventoryTypeLocalServiceUtil
                    .getInventoryType(Long.parseLong(String.valueOf(inventoryRepository.getInventoryTypeIndex())));
            getParameterName(inventoryType, paramater);
        }
        while (iter.hasNext())
        {
            try
            {
                Method method = methods.get(iter.next());
                String fieldName = method.getName();
                fieldName = UIHelper.firstCharectorToLower(method.getName().replace("get", ""));
                String value = null;
                value = String.valueOf(UIHelper.getValue(inventoryRepository, fieldName));
                String inventypeMapKey = fieldName + StringPool.UNDERLINE + inventoryRepository.getInventoryTypeIndex();
                if (fieldName.equalsIgnoreCase("status"))
                {
                    responseMap.put(fieldName, states.get(value));
                }
                else if ((fieldName.startsWith("inputData") || fieldName.equals("inventoryItem")) && inventoryTypeMethod.containsKey(inventypeMapKey))
                {
                    responseMap.put(inventoryTypeMethod.get(inventypeMapKey), value);
                }
                else
                {
                    responseMap.put(fieldName, value);
                }
                logger.trace(fieldName + ":" + value);
            }
            catch (Exception ex)
            {
                logger.error(ex.getMessage());
            }
        }
        for (String exclude : configurations)
        {
            if (responseMap.containsKey(exclude))
            {
                responseMap.remove(exclude);
            }
        }
        return responseMap;
    }


    /**
     * Return All InvertoryTypes column Name
     * 
     * @param inventoryType
     * @param parameter
     * @return
     * @throws Exception
     */
    public String getParameterName(InventoryType inventoryType, String parameter) throws Exception
    {
        inventoryTypeMethod = new HashMap<String, String>();
        Map<String, Method> methods = AjaxHelper.getGetterMethods(InventoryType.class);
        Iterator<String> iter = methods.keySet().iterator();
        String msisdnParameter = null;
        inventoryTypeMethod.put(String.valueOf(inventoryType.getInventoryTypeIndex()), String.valueOf(inventoryType.getInventoryTypeIndex()));
        while (iter.hasNext())
        {
            try
            {
                Method method = methods.get(iter.next());
                String fieldName = null;
                fieldName = UIHelper.firstCharectorToLower(method.getName().replace("get", ""));
                String value = null;
                value = String.valueOf(UIHelper.getValue(inventoryType, fieldName));
                if (StringUtils.isNotEmpty(value))
                {
                    if (fieldName.startsWith("inputDataLabel"))
                    {
                        fieldName = fieldName.replaceAll("inputDataLabel", "inputData");
                    }
                    if (value.equalsIgnoreCase(parameter))
                    {
                        msisdnParameter = fieldName;
                    }
                    if (fieldName.equalsIgnoreCase("inventoryTypeName"))
                    {
                        fieldName = "inventoryItem";
                    }
                    fieldName = fieldName + StringPool.UNDERLINE + inventoryType.getInventoryTypeIndex();
                    logger.trace(fieldName + ":" + value);
                    inventoryTypeMethod.put(fieldName, value);
                }
            }
            catch (Exception ex)
            {
                logger.error(ex.getMessage());
            }
        }
        return msisdnParameter;
    }
}