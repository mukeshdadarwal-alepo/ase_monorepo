package com.alepo.se.crm.archive.processor;

import com.alepo.se.crm.archive.model.SubscriberDetailHistory;
import com.alepo.se.crm.archive.service.SubscriberDetailHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;


public class EncryptDecryptSubscriberInfoServiceExecutor implements Runnable
{

    private Log logger = LogFactoryUtil.getLog(this.getClass());
    private int limit;
    private int offset;
    private String column;
    private long companyId;


    /**
     * @param startIndex
     * @param endIndex
     * @param column
     */
    public EncryptDecryptSubscriberInfoServiceExecutor(int startIndex, int endIndex, String column, long companyId)
    {
        this.offset = startIndex;
        this.limit = endIndex;
        this.column = column;
        this.companyId = companyId;
    }


    @Override
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(this.companyId);
            if (offset < SubscriberDetailLocalServiceUtil.getSubscriberDetailsCount())
            {
                updateSubscriberDetailsFacade();
            }
            if (offset < SubscriberDetailHistoryLocalServiceUtil.getSubscriberDetailHistoriesCount())
            {
                updateSubscriberDetailsHistoryFacade();
            }
        }
        catch (SystemException e)
        {
            logger.error("Error occurred: " + e.getMessage());
        }
        finally
        {
            this.offset = 0;
            this.limit = 0;
            this.column = null;
            this.companyId = 0;
            CompanyThreadLocal.setCompanyId(0L);
        }
    }


    /**
     * This Utility is used to encrypt and decrypt the subscriber Details based on its
     * configuration.
     */
    private void updateSubscriberDetailsFacade()
    {
        try
        {
            List<SubscriberDetail> subscriberDetailList = SubscriberDetailLocalServiceUtil.getSubscriberDetails(offset, offset + limit);
            for (SubscriberDetail subscriberDetail : subscriberDetailList)
            {
                logger.info("subscriberDetail Object :: " + subscriberDetail);
                Method[] methods = SubscriberDetail.class.getMethods();
                Map<String, Method> getterMethod = UIHelper.getGetterMethodsFromObject(subscriberDetail);
                String field = "set" + column;
                logger.info("Column name check for support : " + column);
                for (Method method : methods)
                {
                    String MethodName = method.getName();
                    if (MethodName.equalsIgnoreCase(field))
                    {
                        Method getFieldMethod = getterMethod.get(column.toUpperCase());
                        String value = (String) getFieldMethod.invoke(subscriberDetail);
                        Class<?> entity = Class.forName("com.alepo.se.crm.subscriber.model.SubscriberDetail");
                        Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
                        Method updateMethod = entityUtilClass.getMethod("update" + entity.getSimpleName(), entity);
                        method.invoke(subscriberDetail, value);
                        updateMethod.invoke(null, subscriberDetail);
                    }
                }
            }
        }
        catch (Exception e)
        {
            logger.error("erorr in updating subscriber fields " + e.getMessage());
        }
    }


    /**
     * This Utility is used to encrypt and decrypt the subscriber Details History based on
     * its configuration.
     */
    private void updateSubscriberDetailsHistoryFacade()
    {
        try
        {
            List<SubscriberDetailHistory> subscriberDetailHistory = (List<SubscriberDetailHistory>) SubscriberDetailHistoryLocalServiceUtil
                    .getSubscriberDetailHistories(offset, offset + limit);
            for (SubscriberDetailHistory subscriberDetail : subscriberDetailHistory)
            {
                logger.info("subscriberDetailHistory Object :: " + subscriberDetail);
                Method[] methods = SubscriberDetailHistory.class.getMethods();
                Map<String, Method> getterMethod = UIHelper.getGetterMethodsFromObject(subscriberDetail);
                String field = "set" + column;
                logger.info("Column name check for support : " + column);
                for (Method method : methods)
                {
                    String MethodName = method.getName();
                    if (MethodName.equalsIgnoreCase(field))
                    {
                        Method getFieldMethod = getterMethod.get(column.toUpperCase());
                        String value = (String) getFieldMethod.invoke(subscriberDetail);
                        Class<?> entity = Class.forName("com.alepo.se.crm.archive.model.SubscriberDetailHistory");
                        Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
                        Method updateMethod = entityUtilClass.getMethod("update" + entity.getSimpleName(), entity);
                        method.invoke(subscriberDetail, value);
                        updateMethod.invoke(null, subscriberDetail);
                    }
                }
            }
        }
        catch (Exception e)
        {
            logger.error("erorr in updating subscriber history fields " + e.getMessage());
        }
    }
}