package com.alepo.se.crm.subscriber.activity.porcessor.chatbotlog;

import java.util.Date;
import java.util.UUID;

import org.apache.commons.lang.StringUtils;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.NoSuchSubscriberException;
import com.alepo.product.ase.model.ChatbotLogs;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.ChatbotLogsLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.liferay.counter.service.CounterLocalServiceUtil;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

public class ChatbotLogProcessor implements Runnable {

	private final static Log logger = LogFactoryUtil.getLog(ChatbotLogProcessor.class);
	private DelegateContext context;
	private DelegateResponse response;

	public ChatbotLogProcessor(DelegateContext context, DelegateResponse response) {
		this.context = context;
		this.response = response;
	}

	@Override
	public void run() {
		try {
			logger.info("Invoked ChatbotLogProcessor");
			createAndSaveChatbotLogs(context);
			logger.info("Done ChatbotLog Processing");
		} catch (SystemException | NoSuchSubscriberException e) {
			logger.error("Error while saving chatbot logs into database", e);
		}
	}

	private void createAndSaveChatbotLogs(DelegateContext context) throws SystemException, NoSuchSubscriberException {
		Subscriber subscriber = (Subscriber) context.getValue(Subscriber.class.getName());
		if (subscriber == null && context.containsKey("subscriberId")) {
			subscriber = SubscriberLocalServiceUtil.getSubscriber(context.getStringValue("subscriberId"));
		}
		if (subscriber != null) {
			long counter = CounterLocalServiceUtil.increment(ChatbotLogs.class.getName());
			ChatbotLogs model = ChatbotLogsLocalServiceUtil.createChatbotLogs(counter);
			model.setSubscriberId(subscriber.getSubscriberId());
			model.setSubscriberIndex(subscriber.getSubscriberIndex());
			model.setOperationName(context.getOperationCode());
			model.setTimestamp(new Date());
			model.setStatus(response.getStatusCode() == 0 ? 0 : 1);
			if (context.containsKey("transactionid") && !StringUtils.isEmpty(context.getStringValue("transactionid"))) {
				model.setTransactionId(context.getStringValue("transactionid"));
			} else {
				model.setTransactionId(UUID.randomUUID().toString());
			}
			ChatbotLogsLocalServiceUtil.addChatbotLogs(model);
		} else {
			logger.error("Subscriber not found, cannot log operation into chatbot logs");
		}
	}

}
