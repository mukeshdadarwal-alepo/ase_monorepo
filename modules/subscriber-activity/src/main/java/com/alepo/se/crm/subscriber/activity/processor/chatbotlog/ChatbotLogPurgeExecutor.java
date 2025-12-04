package com.alepo.se.crm.subscriber.activity.processor.chatbotlog;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ChatbotLogsLocalServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;


/**
 * The ChatbotLogPurgeExecutor class is responsible for the periodic purging of chatbot
 * logs. It implements the Runnable interface, allowing it to be executed by a thread or
 * thread pool. This class is designed to maintain the chatbot logs at a manageable size
 * by deleting old log entries based on a specified retention period.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ChatbotLogPurgeExecutor implements Runnable
{

    private static Log logger = LogFactoryUtil.getLog(ChatbotLogPurgeExecutor.class);
    private final String CHATBOTLOG_PURGABLE_LIST_QUERY_ID = "CHATBOTLOGPURGABLE.LIST";
    private int offset;
    private int limit;
    private String purgeDays;
    private long companyId;


    /**
     * Constructs a ChatbotLogPurgeExecutor with specified parameters to control log
     * purging. The offset and limit control the batch size of logs to purge, and
     * purgeDays specifies the age of logs to purge.
     *
     * @param offset The starting point for purging logs in a paginated fashion.
     * @param limit The maximum number of log entries to purge in one batch.
     * @param purgeDays The number of days beyond which logs should be purged.
     *
     * @AIGeneratedComment.
     */
    public ChatbotLogPurgeExecutor(int offset, int limit, String purgeDays, long companyId)
    {
        this.offset = offset;
        this.limit = limit;
        this.purgeDays = purgeDays;
        this.companyId = companyId;
    }


    /**
     * The entry point for the thread execution. It triggers the log purge process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        CompanyThreadLocal.setCompanyId(companyId);
        purgeChatbotLogs();
    }


    /**
     * Purges chatbot logs that are older than a certain threshold. This method is
     * intended to be called internally to manage the size of log data.
     *
     * @AIGeneratedComment.
     */
    private void purgeChatbotLogs()
    {
        String query = SqlQueriesUtil.getInstance().getQuery(CHATBOTLOG_PURGABLE_LIST_QUERY_ID);
        query = query.replace("[PURGEDAYS]", purgeDays);
        logger.info("Executing query:" + query);
        try
        {
            List<Object> chatbotLogList = (List) CustomQueryLocalServiceUtil.queryResultSet(query, offset, limit);
            logger.debug("Chatbot log count : " + chatbotLogList.size() + " Offset:Limit : " + offset + ":" + limit);
            for (Object chatbotlog : chatbotLogList)
            {
                Long chatbotLogId = Long.valueOf(String.valueOf(chatbotlog));
                ChatbotLogsLocalServiceUtil.deleteChatbotLogs(chatbotLogId);
            }
        }
        catch (SystemException | PortalException e)
        {
            logger.error("Error while deleting chatbot log", e);
        }
    }
}
