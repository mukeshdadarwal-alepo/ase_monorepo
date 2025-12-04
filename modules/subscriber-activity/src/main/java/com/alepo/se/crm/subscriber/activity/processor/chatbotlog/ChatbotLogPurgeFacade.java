package com.alepo.se.crm.subscriber.activity.processor.chatbotlog;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


/**
 * The ChatbotLogPurgeFacade class manages the purging of chatbot logs. It provides the
 * functionality to delete old logs from the system using a configurable number of
 * threads.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ChatbotLogPurgeFacade
{

    private final String CHATBOTLOG_PURGABLE_COUNT_QUERY_ID = "CHATBOTLOGPURGABLE.COUNT";
    private static Log logger = LogFactoryUtil.getLog(ChatbotLogPurgeFacade.class);
    private static ChatbotLogPurgeFacade chatbotLogPurgeFacade;
    private String purgeDays;
    private int threadCount;


    /**
     * Constructs a new ChatbotLogPurgeFacade with the specified number of threads for log
     * purging. This constructor initializes the necessary resources and prepares the
     * instance for log purging operations.
     * 
     * @param threadCount The number of threads to be used for log purging operations.
     * @throws AlepoCustomException If the thread count is invalid or if there is a
     *             failure during initialization.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves a singleton instance of ChatbotLogPurgeFacade with the specified number
     * of threads. If an instance does not already exist, it creates one with the given
     * thread count.
     * 
     * @param threadCount The number of threads to be used for log purging operations.
     * @return The singleton instance of ChatbotLogPurgeFacade.
     * @throws AlepoCustomException If the instance creation fails due to invalid thread
     *             count or other initialization issues.
     *
     * @AIGeneratedComment.
     */
    public static ChatbotLogPurgeFacade getInstance(int threadCount) throws AlepoCustomException
    {
        if (chatbotLogPurgeFacade == null)
            chatbotLogPurgeFacade = new ChatbotLogPurgeFacade(threadCount);
        return chatbotLogPurgeFacade;
    }


    /**
     * Initiates the process of purging chatbot logs from the system. This method will
     * remove logs that are no longer needed according to the configured retention policy.
     *
     * @AIGeneratedComment.
     */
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
                    executor.execute(new ChatbotLogPurgeExecutor(i, threadCount, purgeDays, CompanyThreadLocal.getCompanyId()));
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
