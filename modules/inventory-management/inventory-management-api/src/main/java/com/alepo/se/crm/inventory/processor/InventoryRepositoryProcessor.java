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
 * The InventoryRepositoryProcessor class is responsible for processing requests related
 * to inventory repositories. It extends the RequestProcessor class, inheriting its
 * request handling capabilities, and provides additional functionality specific to
 * inventory management operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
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
     * Constructs a new InventoryRepositoryProcessor using the provided configuration
     * parameter. This constructor initializes the processor with necessary configurations
     * that dictate its behavior during inventory operations.
     *
     * @param configurationParam A string parameter used to configure the processor.
     * @throws Exception If an error occurs during the initialization of the processor.
     *
     * @AIGeneratedComment.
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


    /**
     * Processes a request in the context of inventory management. This method acts as a
     * delegate that handles specific operations or transactions related to inventory
     * items based on the provided context.
     *
     * @param ctx The DelegateContext containing information and resources required to
     *            process the request.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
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
     * Obtains a map of parameter names and their corresponding values from an inventory
     * repository. This method is typically used to collect all necessary parameters for
     * processing or displaying inventory items.
     *
     * @param inventoryRepository The inventory repository from which to retrieve
     *            parameter names and values.
     * @return A map where keys are parameter names and values are the corresponding
     *         objects.
     * @throws Exception If an error occurs during the data retrieval from the repository.
     *
     * @AIGeneratedComment.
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
     * Retrieves the name of a parameter specific to a given inventory type. This method
     * is used to abstract the parameter naming conventions used in different inventory
     * types and provide a consistent way to access them.
     *
     * @param inventoryType The type of inventory for which the parameter name is
     *            requested.
     * @param parameter The parameter whose name is to be retrieved.
     * @return The name of the parameter as defined for the given inventoryType.
     * @throws Exception If an error occurs during the retrieval process.
     *
     * @AIGeneratedComment.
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