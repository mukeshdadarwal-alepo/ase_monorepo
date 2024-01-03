package com.alepo.se.crm.reseller.processor;

import java.util.List;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.AdminErrorCodes;
import com.alepo.delegate.processor.base.RequestProcessor;
import com.alepo.product.ase.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.utils.SqlQueriesUtil;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

public class ValidateAirtimeReversalPolicyProcessor extends RequestProcessor {

	private static Log logger = LogFactoryUtil.getLog(ValidateAirtimeReversalPolicyProcessor.class);
	private final String associated_Affiliate = "AssociatedAffiliate";
	
	public ValidateAirtimeReversalPolicyProcessor()
			throws AlepoCustomException {
		super(null, false);
		
	}
	@Override
	public DelegateResponse processRequest(DelegateContext ctx) {
		DelegateResponse delegateResponse = new DelegateResponse();
		String primaryKey = ctx.getStringValue("primaryKey");
		delegateResponse.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_SUCCESS);
		try {

			String query = SqlQueriesUtil.getInstance().getQuery(associated_Affiliate);
			query = query.replace("SELECT_CLAUSE", "AFFILIATEINDEX");
			query = query.replace("WHERE_CLAUSE", "airtimereversalpolicyindex=" + primaryKey);
			logger.info("Executing query:" + query);
			List<Object> affiliateCount = CustomQueryLocalServiceUtil.queryResultSet(query, 1);
			if (affiliateCount.size() >= 1) {
				delegateResponse.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.AFFILIATE_LINKED);
			}
		} catch (SystemException e) {
			logger.error("Error occured while deleting Airtime Reversal Policy" + e.getMessage());
		}

		return delegateResponse;
	}

}


