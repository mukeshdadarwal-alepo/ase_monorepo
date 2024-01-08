package com.alepo.se.crm.subscriber.activity.porcessor.chatbotlog;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.liferay.portal.kernel.exception.SystemException;


public class ChatbotLogPurgeFacade
{

    private final String CHATBOTLOG_PURGABLE_COUNT_QUERY_ID = "CHATBOTLOGPURGABLE.COUNT";
    private static Log logger = LogFactoryUtil.getLog(ChatbotLogPurgeFacade.class);
    private static ChatbotLogPurgeFacade chatbotLogPurgeFacade;
    private String purgeDays;
    private int threadCount;


    public ChatbotLogPurgeFacade(int threadCount) throws AlepoCustomException
    {
        try
        {
            this.threadCount = threadCount;
            purgeDays = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Chatbot", "chatbotLogsPurgeDays");
        }
        catch (SystemException e)
        {
            logger.error("Error while error while getting purge days from system configurations");
            throw new AlepoCustomException("createInstance", BasicErrorCodes.KEY_PRINTMESSAGE, e);
        }
    }


    public static ChatbotLogPurgeFacade getInstance(int threadCount) throws AlepoCustomException
    {
        if (chatbotLogPurgeFacade == null)
            chatbotLogPurgeFacade = new ChatbotLogPurgeFacade(threadCount);
        return chatbotLogPurgeFacade;
    }


    public void purgeChatbotLogs()
    {
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery(CHATBOTLOG_PURGABLE_COUNT_QUERY_ID);
            query = query.replace("[PURGEDAYS]", purgeDays);
            logger.info("Executing query:" + query);
            List<Object> count = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 0, 10);
            String countString = String.valueOf(count.get(0));
            logger.debug("Count :" + countString);
            Integer maxCount = Integer.valueOf(countString);
            ExecutorService executor = Executors.newFixedThreadPool(threadCount);
            if (maxCount > 0)
            {
                for (int i = 0; i < maxCount; i += threadCount)
                {
                    executor.execute(new ChatbotLogPurgeExecutor(i, threadCount, purgeDays));
                }
            }
            executor.shutdown();
        }
        catch (SystemException e)
        {
            logger.error("Error while fetching subscriber count for mautic update");
            logger.error(e.getMessage());
        }
    }
}
