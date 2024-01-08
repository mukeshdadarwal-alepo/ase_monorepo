package com.alepo.se.crm.subscriber.activity.porcessor.chatbotlog;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ChatbotLogsLocalServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


public class ChatbotLogPurgeExecutor implements Runnable
{

    private static Log logger = LogFactoryUtil.getLog(ChatbotLogPurgeExecutor.class);
    private final String CHATBOTLOG_PURGABLE_LIST_QUERY_ID = "CHATBOTLOGPURGABLE.LIST";
    private int offset;
    private int limit;
    private String purgeDays;


    public ChatbotLogPurgeExecutor(int offset, int limit, String purgeDays)
    {
        this.offset = offset;
        this.limit = limit;
        this.purgeDays = purgeDays;
    }


    @Override
    public void run()
    {
        purgeChatbotLogs();
    }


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
