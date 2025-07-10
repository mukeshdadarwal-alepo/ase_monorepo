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


/**
 * Handles the checking of provisioning statuses for subscribers in a telecommunications
 * system.
 *
 * This class extends RequestProcessorAbstract and is responsible for validating the
 * provisioning status of subscribers before a provisioning command is executed. It
 * ensures that subscribers are in the correct state for the requested provisioning
 * actions to take place.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class CheckProvisioningStatusProcessor extends RequestProcessorAbstract
{

    /**
     * Default constructor for CheckProvisioningStatusProcessor. This constructor
     * initializes the processor with default settings, typically used when the
     * provisioning command is not known at initialization time and will be set later.
     *
     * @throws Exception If there is an error during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public CheckProvisioningStatusProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Constructor that initializes the CheckProvisioningStatusProcessor with a specific
     * provisioning command. This constructor allows the creation of a processor that is
     * pre-configured with a command to check provisioning status for.
     *
     * @param provisioningCommand The provisioning command to associate with this
     *            processor.
     * @throws Exception If there is an error during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public CheckProvisioningStatusProcessor(String provisioningCommand) throws Exception
    {
        super(provisioningCommand, false);
    }


    /**
     * Processes the incoming request and returns a response. This method is the entry
     * point for handling requests related to provisioning status checks. It delegates the
     * request to appropriate methods and constructs a response based on the outcome.
     *
     * @param ctx The context of the delegate request containing necessary information.
     * @return A DelegateResponse indicating the result of the request processing.
     *
     * @AIGeneratedComment.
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
     * Verifies the previous provisioning status of the given subscriber. This private
     * method is used internally to ensure that the subscriber's previous provisioning
     * operations were completed successfully before proceeding with new ones.
     *
     * @param subscriber The subscriber whose previous provisioning status is to be
     *            verified.
     * @throws AlepoRollBackException If there is an inconsistency in the provisioning
     *             status that requires a rollback.
     * @throws SystemException If there is a system-level error encountered during the
     *             check.
     *
     * @AIGeneratedComment.
     */
    private void checkPreviousProvisiongStatus(Subscriber subscriber) throws AlepoRollBackException, SystemException
    {
        subscriber.checkProvisioningStatusForSuccess();
    }


    /**
     * Checks the provisioning status for a specific command associated with a subscriber.
     * This method ensures that the subscriber's provisioning status is appropriate for
     * the given command and throws an exception if the status is not valid for the
     * operation.
     *
     * @param provisioningCommand The provisioning command to check the status for.
     * @param subscriber The subscriber whose provisioning status is to be checked.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If the provisioning status check fails and requires
     *             a rollback.
     *
     * @AIGeneratedComment.
     */
    public void checkProvStatusForCommand(String provisioningCommand, Subscriber subscriber) throws SystemException, AlepoRollBackException
    {
        String activeTargetsQuery = SqlQueriesUtil.getInstance().getQuery("PROVISIONING.TARGETS.SELECT_ACTIVE");
        List<Object> provisioningParameters = CustomQueryLocalServiceUtil.queryResultSet(activeTargetsQuery, 50);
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
