package com.alepo.se.crm.rc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.rc.constants.RatingErrorKeys;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Handles the activation and deactivation of bank records.
 *
 * This class extends RequestProcessorAbstract and provides a concrete implementation for
 * processing bank activation and deactivation requests. It manages the business logic
 * associated with changing the active status of bank records in the system.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ActivateDeActivateBankProcessor extends RequestProcessorAbstract
{

    public static final String ACTIVATEBANK = "activateBank";
    public static final String DEACTIVATEBANK = "deActivateBank";


    /**
     * Constructs an ActivateDeActivateBankProcessor with the specified configuration
     * parameter. The constructor initializes the processor with the necessary settings to
     * handle bank activation and deactivation requests.
     *
     * @param configurationParam The configuration parameter used to set up the processor.
     * @throws AlepoCustomException If there is an error in setting up the processor with
     *             the given configuration.
     *
     * @AIGeneratedComment.
     */
    public ActivateDeActivateBankProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    /**
     * Processes a request to either activate or deactivate banks. This method determines
     * the nature of the request and delegates to either activateBanks or deActivateBanks
     * methods accordingly.
     *
     * @param ctx The DelegateContext containing the necessary information to process the
     *            request.
     * @return A DelegateResponse indicating the result of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        String configParam = getConfigurationParamName();
        logger_.trace("OPeration command : " + operation);
        if (configParam.equalsIgnoreCase(ACTIVATEBANK))
        {
            response = activateBanks(ctx);
        }
        else if (configParam.equalsIgnoreCase(DEACTIVATEBANK))
        {
            response = deActivateBanks(ctx);
        }
        return response;
    }


    /**
     * Deactivates bank records based on the context provided. This method is responsible
     * for processing the deactivation of banks and handling any associated business
     * logic.
     *
     * @param ctx The DelegateContext containing the necessary information to process the
     *            deactivation.
     * @return A DelegateResponse indicating the result of the deactivation process.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse deActivateBanks(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        String[] pKeys = UIHelper.getStringValues(ctx.getKeyparamMap(), "activateDeActiveBankTypeIndex");
        int deletedRecords = 0;
        int notDeletedRecords = 0;
        /**
         * Stores error codes and their corresponding messages. This map is used to keep
         * track of errors that occur during the deactivation process of banks.
         *
         * @AIGeneratedComment.
         */
        Map<Integer, String> errorMap = new HashMap<Integer, String>();
        for (String pkey : pKeys)
        {
            try
            {
                boolean flag = BankTypesLocalServiceUtil.deActivateBanks(pkey);
                if (flag)
                {
                    deletedRecords++;
                }
                else
                {
                    notDeletedRecords++;
                }
            }
            catch (SystemException e)
            {
                notDeletedRecords++;
                errorMap.put(999, "DEACTIVATEBANK_FAILED");
            }
        }
        if (deletedRecords == pKeys.length)
        {
            delegateResponse.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_DEACTIVATEBANK_SUCCESS);
        }
        else
        {
            delegateResponse.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_DEACTIVATEBANK_FAILED);
        }
        logger_.info(delegateResponse.printStatusInfo());
        logger_.info(StringUtils.join(errorMap.values(), StringPool.COMMA));
        return delegateResponse;
    }


    /**
     * Activates bank records based on the context provided. This method is responsible
     * for processing the activation of banks and handling any associated business logic.
     *
     * @param ctx The DelegateContext containing the necessary information to process the
     *            activation.
     * @return A DelegateResponse indicating the result of the activation process.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse activateBanks(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_SUCCESS);
        String[] pKeys = UIHelper.getStringValues(ctx.getKeyparamMap(), "activateDeActiveBankTypeIndex");
        int deletedRecords = 0;
        int notDeletedRecords = 0;
        /**
         * Stores error codes and their corresponding messages. This map is used to keep
         * track of errors that occur during the activation process of banks.
         *
         * @AIGeneratedComment.
         */
        Map<Integer, String> errorMap = new HashMap<Integer, String>();
        for (String pkey : pKeys)
        {
            try
            {
                boolean flag = BankTypesLocalServiceUtil.activateBanks(pkey);
                if (flag)
                {
                    deletedRecords++;
                }
                else
                {
                    notDeletedRecords++;
                }
            }
            catch (SystemException e)
            {
                notDeletedRecords++;
                errorMap.put(999, "ACTIVATEBANK_FAILED");
            }
        }
        if (deletedRecords == pKeys.length)
        {
            delegateResponse.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_ACTIVATEBANK_SUCCESS);
        }
        else
        {
            delegateResponse.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_ACTIVATEBANK_FAILED);
        }
        return delegateResponse;
    }
}