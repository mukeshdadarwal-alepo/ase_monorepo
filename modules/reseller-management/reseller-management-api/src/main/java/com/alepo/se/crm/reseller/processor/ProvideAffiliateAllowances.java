package com.alepo.se.crm.reseller.processor;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.RequestProcessor;
import com.alepo.product.ase.model.AffiliateAllowances;
import com.alepo.product.ase.model.AffiliateHierarchy;
import com.alepo.product.ase.service.AffiliateAllowancesLocalServiceUtil;
import com.alepo.product.ase.service.AffiliateHierarchyLocalServiceUtil;
import com.alepo.product.ase.service.BankTypesLocalServiceUtil;
import com.alepo.product.ase.service.CustomQueryLocalServiceUtil;
import com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.liferay.counter.service.CounterLocalServiceUtil;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

public class ProvideAffiliateAllowances extends RequestProcessor {

	private static Log logger = LogFactoryUtil.getLog(ProvideAffiliateAllowances.class);
	
	public ProvideAffiliateAllowances() throws AlepoCustomException {
		super(null, false);
	}
	
	@Override
	public DelegateResponse processRequest(DelegateContext ctx) 
	{
		DelegateResponse response = DelegateResponse.createResponse();
		String operation = ctx.getOperationCode();
		response.setStatusKey(operation, ResellerErrorCode.KEY_SUCCESS);
		
		String affiliateIndex = ctx.getStringValue("affiliateIndex");
		boolean isRoot = false; 
		try 
		{
			AffiliateHierarchy affiliateHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(Long.valueOf(affiliateIndex));
			isRoot = affiliateHierarchy.getIsRoot();
		} 
		catch (NumberFormatException | PortalException | SystemException e) 
		{
			logger.info("Error while fetching the affiliate hierarchy");
			response.setStatusKey(operation, ResellerErrorCode.KEY_ERROR_WHILE_FETCHING_HIERARCHY);
			e.printStackTrace();
		}
		
		if (isRoot)
		{
			try 
			{
				Map<String, String> banksToProvide = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "AllowancesToRootAffiliateWithoutPlan");
				for (Map.Entry<String,String> entry : banksToProvide.entrySet())
				{
					String bankTypeIndex = bankTypeIndexFromBankName(entry.getKey());
					if(bankTypeIndex.length() == 0)
					{
						logger.info("Error while fetching banktypeindex, please pass correct bank name in system configurations or bank not configured.");
						response.setStatusKey(operation, ResellerErrorCode.KEY_ERROR_WHILE_FETCHING_BANKTYPEINDEX, entry.getKey());
						return response;
					}
					String bankBalance = entry.getValue();
					
					long counter = CounterLocalServiceUtil.increment(AffiliateAllowances.class.getName());
					AffiliateAllowances affiliateAllowance = AffiliateAllowancesLocalServiceUtil.createAffiliateAllowances(counter);
					affiliateAllowance.setAffiliateIndex(Long.valueOf(affiliateIndex));
					affiliateAllowance.setBankTypeIndex(Long.valueOf(bankTypeIndex));
					affiliateAllowance.setBalance(Double.valueOf(bankBalance));
					affiliateAllowance.setStartDate(new Date());
					
					AffiliateAllowancesLocalServiceUtil.addAffiliateAllowances(affiliateAllowance);				
				}
			} 
			catch (SystemException e) 
			{
				logger.info("Error while providing the allowance");
				response.setStatusKey(operation, ResellerErrorCode.KEY_ERROR_WHILE_PROVIDING_ALLOWANCE);
				e.printStackTrace();
			}
		}
		
		return response;
	}
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String bankTypeIndexFromBankName (String bankName)
	{
		String bankTypeIndex = "";
		String bankTypeQuery = "select banktypeindex from banktypes where bankname = '"+bankName+"'";
		logger.info("Executing Query : "+bankTypeQuery);
		try 
		{	
			List<Long> billIndexesList = (List) CustomQueryLocalServiceUtil.queryResultSet(bankTypeQuery, BankTypesLocalServiceUtil.getBankTypesesCount());
			if (billIndexesList.size()>0)
			{
				bankTypeIndex = String.valueOf(billIndexesList.get(0));
			}
			logger.info(bankTypeIndex);
		} 
		catch (SystemException e) 
		{
			logger.info("Error while fetching the bank type index");
			e.printStackTrace();
		}
		return bankTypeIndex;
	}
}


