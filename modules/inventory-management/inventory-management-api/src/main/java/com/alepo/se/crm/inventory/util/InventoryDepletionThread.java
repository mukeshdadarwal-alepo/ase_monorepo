package com.alepo.se.crm.inventory.util;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.Method;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.lang.StringUtils;


/**
 * Represents a thread dedicated to depleting inventory based on an operation code. The
 * InventoryDepletionThread class implements the Runnable interface, allowing it to be
 * executed by a Thread. It is designed to handle inventory depletion in a multi-threaded
 * environment.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class InventoryDepletionThread implements Runnable
{

    private static final Log logger = LogFactoryUtil.getLog(InventoryDepletionThread.class);
    private InventoryRepository inventoryRepository = null;
    private String operationCode = null;
    private long companyId;


    /**
     * Constructs a new InventoryDepletionThread with the specified InventoryRepository
     * and operation code. This constructor is used to initialize the thread with the
     * necessary context to perform inventory depletion.
     *
     * @param inventoryRepository the repository responsible for inventory data access
     * @param operationCode the specific operation code that dictates how inventory should
     *            be depleted
     *
     * @AIGeneratedComment.
     */
    public InventoryDepletionThread(InventoryRepository inventoryRepository, String operationCode, long companyId)
    {
        this.inventoryRepository = inventoryRepository;
        this.operationCode = operationCode;
        this.companyId = companyId;
    }


    /**
     * Executes the core logic of the InventoryDepletionThread when the thread is started.
     * This method is intended to deplete inventory based on the operation code provided
     * during the thread's construction. It interacts with the InventoryRepository to
     * update stock levels and handle any inventory-related operations.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(this.companyId);
            InventoryType inventoryType = InventoryTypeLocalServiceUtil.getInventoryType(Long.valueOf((inventoryRepository.getInventoryTypeIndex())));
            if (inventoryType.getThreshold() != null && inventoryType.getThreshold() > 0)
            {
                // get inventory remaining count....
                String query = SqlQueriesUtil.getInstance().getQuery("inventorydepletion.count.query");
                if (StringUtils.isNotBlank(query))
                {
                    Map<String, Method> methods = AjaxHelper.getGetterMethods(InventoryRepository.class);
                    Iterator<String> iter = methods.keySet().iterator();
                    while (iter.hasNext())
                    {
                        try
                        {
                            Method m = methods.get(iter.next());
                            String fieldName = m.getName();
                            fieldName = UIHelper.firstCharectorToLower(m.getName().replace("get", ""));
                            Class cls = PropertyUtils.getPropertyType(inventoryRepository, fieldName);
                            String value = null;
                            if (cls.getName().endsWith("Date"))
                            {
                                String dateValue = UIHelper.getValue(inventoryRepository, fieldName);
                                Date fieldValue = AjaxHelper.parseDate(dateValue);
                                if (fieldValue != null)
                                {
                                    value = AjaxHelper.getDbDateFormat(AjaxHelper.convertMStoStringDate(String.valueOf(fieldValue.getTime())));
                                }
                            }
                            else
                            {
                                value = String.valueOf(UIHelper.getValue(inventoryRepository, fieldName));
                            }
                            query = query.replaceAll("(?i)\\[" + fieldName.toUpperCase() + "\\]", value);
                        }
                        catch (Exception ex)
                        {
                            logger.trace(ex.getMessage());
                        }
                    }
                    logger.debug("Inventory Depletion Query == " + query);
                    // getInventoryTypeItem
                    int threshold = inventoryType.getThreshold();
                    List<Object> countList = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null, 1);
                    long count = -1;
                    if (countList != null)
                    {
                        Object instance = countList.get(0);
                        if (instance instanceof Object[])
                        {
                            Object[] countObj = (Object[]) instance;
                            count = GetterUtil.getLong(String.valueOf(countObj[0]));
                        }
                        else
                        {
                            count = GetterUtil.getLong(String.valueOf(instance));
                        }
                        if (count != -1 && threshold >= count)
                        {
                            logger.info("inventoryType == " + inventoryType.getInventoryTypeName() + " Deflated");
                            DelegateContext ctx = new DelegateContext();
                            logger.info("Depletion operation code " + ContextHelperUtil.getOpereationCode());
                            ctx.setOperationCode(operationCode);
                            ctx.setValue("inventoryTypeIndex", inventoryRepository.getInventoryTypeIndex() + "");
                            ctx.setValue("inventoryTypeName", inventoryType.getInventoryTypeName());
                            ctx.setValue("currentCount", count + "");
                            DelegateHandler.getInstance().process(ctx, "inventoryDepletion");
                        }
                    }
                }
                else
                {
                    throw new AlepoCustomException("Inventory depletion query not present... Query key ==[inventorydepletion.count.query]");
                }
            }
        }
        catch (Exception ex)
        {
            logger.error(ex.getMessage());
            logger.debug(ex);
        }
        finally
        {
            this.inventoryRepository = null;
            this.operationCode = null;
            this.companyId = 0;
            CompanyThreadLocal.setCompanyId(0L);
        }
    }
}
