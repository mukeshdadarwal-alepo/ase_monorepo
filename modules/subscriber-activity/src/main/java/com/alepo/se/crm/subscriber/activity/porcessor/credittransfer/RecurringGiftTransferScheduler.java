package com.alepo.se.crm.subscriber.activity.porcessor.credittransfer;

import java.text.SimpleDateFormat;
import java.text.DateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.product.ase.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.billing.utils.BillingHelper;
import com.alepo.utils.SqlQueriesUtil;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

public class RecurringGiftTransferScheduler {

	private final String QUERY_ID = "RECURRINGGIFTSUBSCRIBERS";
	private static Log logger = LogFactoryUtil.getLog(RecurringGiftTransferScheduler.class);
	private static RecurringGiftTransferScheduler recurringGiftTransferScheduler;

	private int threadCount;

	public RecurringGiftTransferScheduler(int threadCount) throws AlepoCustomException {
		this.threadCount = threadCount;
	}

	public static RecurringGiftTransferScheduler getInstance(int threadCount) throws AlepoCustomException {
		if (recurringGiftTransferScheduler == null)
			recurringGiftTransferScheduler = new RecurringGiftTransferScheduler(threadCount);
		return recurringGiftTransferScheduler;
	}

	private String getGiftingDate(int numberOFDayInAdvance)
    {
        Date giftingDate = BillingHelper.getStartOfDay(new Date(), numberOFDayInAdvance);
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return dateFormat.format(giftingDate);
	}

	public void executeRecurringGiftTransfer(int numberOFDayInAdvance) {
		try {
			String expiryDate = getGiftingDate(numberOFDayInAdvance);
			String query = SqlQueriesUtil.getInstance().getQuery(QUERY_ID);
			query = query.replace("SELECT_CLAUSE", "COUNT(*)");
			query = query.replace("[EXPIRYDATE]", "'" + expiryDate + "'");
			logger.info("Executing query:" + query);
			List<Object> count = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 0, 10);
			String countString = String.valueOf(count.get(0));
			logger.debug("Count :" + countString);
			Integer maxCount = Integer.valueOf(countString);
			ExecutorService executor = Executors.newFixedThreadPool(threadCount);

			if (maxCount > 0) {
				for (int i = 0; i < maxCount; i += threadCount) {
					executor.execute(new RecurringGiftTransferExecutor(i, threadCount, expiryDate));
				}
			}
			executor.shutdown();

		} catch (SystemException e) {
			logger.error("Error while fetching subscriber count", e);
		}
	}
}
