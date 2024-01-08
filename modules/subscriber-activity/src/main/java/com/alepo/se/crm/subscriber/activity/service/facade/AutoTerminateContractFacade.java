/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.service.facade;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang.StringUtils;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateHandler;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.service.CustomQueryLocalServiceUtil;
import com.alepo.utils.SqlQueriesUtil;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringPool;


/**
 * @author PratikUpare
 *
 *         The class AutoTerminateContractFacade is used to auto terminate the subscriber contract when schduler runs.
 */
public final class AutoTerminateContractFacade
{

	/** The _log. */
    private Log logger = LogFactoryUtil.getLog(this.getClass());

    private static AutoTerminateContractFacade autoTerminateContractFacade;
    
    private AutoTerminateContractFacade()
    {
    }


    /**
     * provide instance of the this class.
     * 
     * @return
     */
    public static AutoTerminateContractFacade getInstance()
    {
    	if(autoTerminateContractFacade == null)
    		autoTerminateContractFacade = new AutoTerminateContractFacade();
        return autoTerminateContractFacade;
    }

    public void performTerminateContract()
    {
        String queryId = "AUTO_TERMINATECONTRACT.LIST";
        String queryStr = SqlQueriesUtil.getInstance().getQuery(queryId);
        try
        {
            @SuppressWarnings("unchecked")
            List<Object[]> extractedList = (List) CustomQueryLocalServiceUtil.queryResultSet(queryStr, null, null, null, 1000000);
            logger.debug("subscribers count : " + extractedList.size());
            for (Object[] string : extractedList)
            {
                String userId = String.valueOf(string[0]);
                String contractIndex = String.valueOf(string[1]);
                logger.debug("user Id :" + userId);
                logger.debug("contract index :" + contractIndex);
                String tfFeeGLCode = getTerminateContractFeesList(userId,contractIndex);
                terminateContract(userId, tfFeeGLCode);
            }
            
        }
        catch (AlepoRollBackException e)
        {
        	logger.debug("Alepo Roll Back exception : " + e.getCause());
        	logger.error(e);
        }
        catch (SystemException e)
        {
            logger.error(e.getMessage());
        }
    }
    
   
    private String getTerminateContractFeesList(String userId,String contractIndex) throws AlepoRollBackException
    {
    	String glCode = "";
    	DelegateContext getTerminateContractFeesList = new DelegateContext();
        getTerminateContractFeesList.setOperationCode("getTerminateContractFeesList");
        getTerminateContractFeesList.setValue("subscriberId", userId);
        getTerminateContractFeesList.setValue("contractIndex", contractIndex);
        DelegateResponse delegateResponse = DelegateHandler.getInstance().process(getTerminateContractFeesList);
        if (delegateResponse.getStatusCode() != 0)
        {
            try
            {
                throw new AlepoRollBackException(delegateResponse);
            }
            catch (AlepoRollBackException e)
            {
                logger.error(e.getMessage());
            }
        }
        else 
        {
            @SuppressWarnings("unchecked")
			Map<String, String>[] feesListMap = (Map<String, String>[]) delegateResponse.getKeyparamMap().get("rowMap");
            if (delegateResponse.getKeyparamMap().containsKey("rowMap"))
            {
                for (Map<String, String> feesList : feesListMap)
                {
                    if (StringUtils.isNotBlank(feesList.get("glCode")))
                    {
                    	glCode = feesList.get("glCode");
                    	break;
                    }
                }
            }
        }
    	return glCode;
    }
    
    private void terminateContract(String userId,String tfFeeGLCode) throws AlepoRollBackException
    {
    	DelegateContext terminateContract = new DelegateContext();
    	terminateContract.setOperationCode("terminateContract");
    	terminateContract.setValue("subscriberId", userId);
    	terminateContract.setValue("tfFeeGLCode-1-1", tfFeeGLCode);
    	terminateContract.setValue("terminateFeesToBePaid", "0");
    	terminateContract.setValue("remark", "Auto termination");
        DelegateResponse response = DelegateHandler.getInstance().process(terminateContract);
        if (response.getStatusCode() != 0)
        {
            try
            {
                throw new AlepoRollBackException(response);
            }
            catch (AlepoRollBackException e)
            {
                logger.error(e.getMessage());
            }
        }
        else 
        {
            logger.debug("terminate response  :" + response);
        }
    }
}
