/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.service;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;


// TODO: Auto-generated Javadoc
/**
 * The class CheckProvisioningStatusProcessor allows to check the provisioning status for a subscriber.
 */
@Component(service = RequestProcessorAbstract.class)
public class CheckProvisioningStatusProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new processor to check the provisioning status.
     *
     * @throws Exception the exception
     */
    public CheckProvisioningStatusProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * @param provisioningCommand
     * @throws Exception
     */
    public CheckProvisioningStatusProcessor(String provisioningCommand) throws Exception
    {
        super(provisioningCommand, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo.delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        try
        {            
            if (getConfigurationParamName() != null)
            {
                
                checkProvStatusForCommand(getConfigurationParamName(), subscriber);
            }
            else
            {
                checkPreviousProvisiongStatus(subscriber);
            }
            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.trace(e);
            response.setStatus(operation, e);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_CHECK_PROVISIONING_STATUS);
        }
        return response;
    }


    /**
     * Checks the previous provisioning status.
     *
     * @param subscriber the subscriber
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     */
    private void checkPreviousProvisiongStatus(Subscriber subscriber) throws AlepoRollBackException, SystemException
    {
        subscriber.checkProvisioningStatusForSuccess();
    }


    /**
     * Checks the old provisioning status of a subscriber for the given service hook
     * 
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void checkProvStatusForCommand(String provisioningCommand, Subscriber subscriber) throws SystemException, AlepoRollBackException
    {
        List<Object> provisioningParameters = CustomQueryLocalServiceUtil
                .queryResultSet("SELECT PROVISIONINGTARGETINDEX  FROM provisioningtargets where ACTIVE=1", 50);        
        String provisioningStatusQuery = SqlQueriesUtil.getInstance().getQuery("PROVISIONINGSTATUS.COMMAND");
        long subscriberIndex = subscriber.getSubscriberIndex();
        provisioningStatusQuery = provisioningStatusQuery.replace("@USERINDEX@", "" + subscriberIndex);
        provisioningStatusQuery = provisioningStatusQuery.replace("@PROVISIONINGCOMMAND@", provisioningCommand);
        logger_.info(provisioningStatusQuery);
        List<Object> provisioningFailureLogs = CustomQueryLocalServiceUtil.queryResultSet(provisioningStatusQuery, provisioningParameters.size());        
        for (Object object : provisioningFailureLogs)
        {
            Integer errorCode = (Integer) object;
            if (errorCode != 0)
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_PROVISIONING_IS_FAILED);
            }
        }
    }
}
