/*
 * Alepo Copyright
 */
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


// TODO: Auto-generated Javadoc
/**
 * The class ActivateDeActivateBankProcessor extends request processor abstract class to
 * activate and/or de-activate the banks.
 */
@Component(service = RequestProcessorAbstract.class)
public class ActivateDeActivateBankProcessor extends RequestProcessorAbstract
{

    /** The Constant ACTIVATEBANK. */
    public static final String ACTIVATEBANK = "activateBank";
    /** The Constant DEACTIVATEBANK. */
    public static final String DEACTIVATEBANK = "deActivateBank";


    /**
     * Instantiates a new activation and/or de-activation of the bank processor.
     *
     * @param configurationParam the configuration param
     * @throws AlepoCustomException the alepo custom exception
     */
    public ActivateDeActivateBankProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    /*
     * Processes the request.
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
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
     * De-activates the banks.
     *
     * @param ctx the ctx
     * @return the delegate response
     */
    private DelegateResponse deActivateBanks(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        String[] pKeys = UIHelper.getStringValues(ctx.getKeyparamMap(), "activateDeActiveBankTypeIndex");
        int deletedRecords = 0;
        int notDeletedRecords = 0;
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
            delegateResponse.setStatusKey(operation, RatingErrorKeys.KEY_SUCCESS, String.valueOf(deletedRecords));
        }
        else if (notDeletedRecords == pKeys.length)
        {
            delegateResponse.setStatusKey(operation, RatingErrorKeys.KEY_DEACTIVATEBANK_FAILED, String.valueOf(notDeletedRecords));
        }
        else
        {
            delegateResponse.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_DEACTIVATEBANK_FAILED, deletedRecords + StringPool.BLANK,
                    notDeletedRecords + StringPool.BLANK);
        }
        logger_.info(delegateResponse.printStatusInfo());
        logger_.info(StringUtils.join(errorMap.values(), StringPool.COMMA));
        return delegateResponse;
    }


    /**
     * Activates the banks.
     *
     * @param ctx the ctx
     * @return the delegate response
     */
    private DelegateResponse activateBanks(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_SUCCESS);
        String[] pKeys = UIHelper.getStringValues(ctx.getKeyparamMap(), "activateDeActiveBankTypeIndex");
        int deletedRecords = 0;
        int notDeletedRecords = 0;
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
            delegateResponse.setStatusKey(operation, RatingErrorKeys.KEY_SUCCESS, String.valueOf(deletedRecords));
        }
        else if (notDeletedRecords == pKeys.length)
        {
            delegateResponse.setStatusKey(operation, RatingErrorKeys.KEY_ACTIVATEBANK_FAILED, String.valueOf(notDeletedRecords));
        }
        else
        {
            delegateResponse.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_DEACTIVATEBANK_FAILED, deletedRecords + StringPool.BLANK,
                    notDeletedRecords + StringPool.BLANK);
        }
        return delegateResponse;
    }
}