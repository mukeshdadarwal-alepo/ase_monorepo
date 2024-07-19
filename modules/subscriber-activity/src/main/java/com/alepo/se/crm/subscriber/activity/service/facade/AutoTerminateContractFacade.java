package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


/**
 * Manages the automated termination of contracts within the system. This final class
 * encapsulates the logic for the automated termination of contracts, including
 * validation, fee calculation, and execution of termination. It follows the facade design
 * pattern to provide a simplified interface for contract termination operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public final class AutoTerminateContractFacade
{

    private Log logger = LogFactoryUtil.getLog(this.getClass());
    private static AutoTerminateContractFacade autoTerminateContractFacade;


    /**
     * Private constructor to prevent direct instantiation. This constructor is private to
     * enforce the singleton pattern, ensuring that instances of
     * AutoTerminateContractFacade can only be created within the class itself.
     *
     * @AIGeneratedComment.
     */
    private AutoTerminateContractFacade()
    {
    }


    /**
     * Provides access to the singleton instance of AutoTerminateContractFacade. This
     * static method ensures that only one instance of the facade is used throughout the
     * application, following the singleton design pattern.
     *
     * @return The singleton instance of AutoTerminateContractFacade.
     *
     * @AIGeneratedComment.
     */
    public static AutoTerminateContractFacade getInstance()
    {
        if (autoTerminateContractFacade == null)
            autoTerminateContractFacade = new AutoTerminateContractFacade();
        return autoTerminateContractFacade;
    }


    /**
     * Initiates the process of terminating a contract. This public method serves as an
     * entry point to begin the contract termination workflow, which includes validating
     * prerequisites, calculating fees, and executing the termination.
     *
     * @AIGeneratedComment.
     */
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
                String tfFeeGLCode = getTerminateContractFeesList(userId, contractIndex);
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


    /**
     * Retrieves a list of termination fees for a given contract. This method calculates
     * the fees associated with the termination of a contract, identified by the user ID
     * and contract index, and returns them as a string.
     *
     * @param userId The unique identifier of the user whose contract fees are to be
     *            retrieved.
     * @param contractIndex The index or identifier of the contract within the user's
     *            account.
     * @throws AlepoRollBackException if there is an issue retrieving the fees,
     *             necessitating a rollback.
     *
     * @AIGeneratedComment.
     */
    private String getTerminateContractFeesList(String userId, String contractIndex) throws AlepoRollBackException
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


    /**
     * Terminates the contract associated with the given user ID. This method handles the
     * business logic for contract termination including the application of termination
     * fees based on the provided GL code.
     *
     * @param userId The unique identifier of the user whose contract is to be terminated.
     * @param tfFeeGLCode The General Ledger (GL) code for termination fees.
     * @throws AlepoRollBackException if the termination process cannot be completed and
     *             requires a rollback.
     *
     * @AIGeneratedComment.
     */
    private void terminateContract(String userId, String tfFeeGLCode) throws AlepoRollBackException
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
