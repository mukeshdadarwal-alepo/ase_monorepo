package com.alepo.se.crm.reseller.processor;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.RequestProcessor;
import com.alepo.product.ase.model.AffiliateAllowances;
import com.alepo.product.ase.model.Affiliates;
import com.alepo.product.ase.service.AffiliateAllowancesLocalServiceUtil;
import com.alepo.product.ase.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

public class AdjustAffiliateBankAllowances extends RequestProcessor {

	private static Log logger = LogFactoryUtil.getLog(AdjustAffiliateBankAllowances.class);
	
	public AdjustAffiliateBankAllowances() throws AlepoCustomException {
		super(null, false);
	}
	
	@Override
	public DelegateResponse processRequest(DelegateContext ctx) 
	{
		DelegateResponse response = DelegateResponse.createResponse();
		String operation = ctx.getOperationCode();
		response.setStatusKey(operation, ResellerErrorCode.KEY_SUCCESS);
		
		String affiliateName = ctx.getStringValue("subscriberId");
		String bankName = ctx.getStringValue("BankName");
		double transactionAmount = Double.parseDouble(ctx.getStringValue("TransactionValue"));
		
		try 
		{
			Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateName);
			long affiliateIndex = affiliate.getAffiliateIndex();
			
			ProvideAffiliateAllowances newObj = new ProvideAffiliateAllowances();	
			String bankTypeIndex = newObj.bankTypeIndexFromBankName(bankName);
			if(bankTypeIndex.length() == 0)
			{
				logger.info("Error while fetching banktypeindex, please pass correct bank name in system configurations or bank not configured.");
				response.setStatusKey(operation, ResellerErrorCode.KEY_ERROR_WHILE_FETCHING_BANKTYPEINDEX, bankName);
				return response;
			}
			
			AffiliateAllowances affiliateAllowances = AffiliateAllowancesLocalServiceUtil.fetchByAffiliateIndexAndBankTypeIndex(affiliateIndex, Long.valueOf(bankTypeIndex));
			affiliateAllowances.setBalance(Double.sum(affiliateAllowances.getBalance(),transactionAmount));
			
			AffiliateAllowancesLocalServiceUtil.updateAffiliateAllowances(affiliateAllowances);
			ctx.overRideOldObjectValue("oldObject", "");
		} 
		catch (SystemException e) 
		{
			logger.info("Error while fetching the affiliate or updating affiliate allowances");
			response.setStatusKey(operation, ResellerErrorCode.KEY_ERROR_WHILE_ADJUSTING_ALLOWANCES, bankName);
			e.printStackTrace();
		}
		catch (AlepoCustomException e) 
		{
			logger.info("Error while fetching the bank type index");
			response.setStatusKey(operation, ResellerErrorCode.KEY_ERROR_WHILE_FETCHING_BANKTYPEINDEX, bankName);
			e.printStackTrace();
		}
		return response;
	}
}


