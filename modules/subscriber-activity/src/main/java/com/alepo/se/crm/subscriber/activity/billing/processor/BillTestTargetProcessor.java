package com.alepo.se.crm.subscriber.activity.billing.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchBillTestTargetException;
import com.alepo.se.crm.subscriber.exception.NoSuchBillTestUsersException;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.BillTestTarget;
import com.alepo.se.crm.subscriber.model.BillTestUsers;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.BillTestTargetLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.BillTestUsersLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.model.User;

import java.util.Date;

import org.osgi.service.component.annotations.Component;


/**
 * The BillTestTargetProcessor class is responsible for processing billing-related
 * requests.
 *
 * It extends RequestProcessorAbstract to inherit common request processing capabilities
 * and implements additional logic specific to billing operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class BillTestTargetProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for BillTestTargetProcessor which initializes the processor.
     *
     * This constructor may throw an AlepoCustomException if an error occurs during the
     * initialization process.
     *
     * @throws AlepoCustomException if initialization fails.
     *
     * @AIGeneratedComment.
     */
    public BillTestTargetProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a DelegateResponse.
     *
     * This method handles the request encapsulated within the provided DelegateContext.
     * It performs the necessary business logic and returns the appropriate response.
     *
     * @param ctx The context of the delegate request containing necessary data.
     * @return The response resulting from processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_SUCCESS);
        String userId[] = ((String) ctx.getValue("deleteItem")).split(",");
        long index = 0;
        String targetListName = (String) ctx.getValue("testTargetName");
        logger_.info("userIndex " + ctx.getValue("deleteItem"));
        logger_.info("targetListName " + targetListName);
        User currentLoggedInUser = ctx.getUser();
        try
        {
            BillTestTarget billTestTarget;
            if (ctx.getValue("checkUsers") != null && Boolean.valueOf((String) ctx.getValue("checkUsers")))
            {
                for (String user : userId)
                {
                    try
                    {
                        SubscriberLocalServiceUtil.getSubscriber(user);
                    }
                    catch (NoSuchSubscriberException noSuchSubscriberException)
                    {
                        throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_USER_ID_DOESNOT_EXIST, "subscriberId",
                                user);
                    }
                    logger_.info("check user " + user);
                }
            }
            Date date = new Date();
            try
            {
                billTestTarget = BillTestTargetLocalServiceUtil.getByBillTestTargetName(targetListName);
                billTestTarget.setBillTestTargetDescription((String) ctx.getValue("description"));
                billTestTarget.setUpdatedBy(currentLoggedInUser.getFullName());
                billTestTarget.setUpdatedDate(date);
                index = billTestTarget.getBillTestTargetIndex();
            }
            catch (NoSuchBillTestTargetException noSuchBillTestTargetException)
            {
                logger_.info(noSuchBillTestTargetException.getMessage());
                BillTestTarget newBillTestTarget = BillTestTargetLocalServiceUtil.createBillTestTarget(0L);
                newBillTestTarget.setBillTestTargetIndex(CounterLocalServiceUtil.increment(BillTestTarget.class.getName()));
                newBillTestTarget.setBillTestTargetName(targetListName);
                newBillTestTarget.setBillTestTargetDescription((String) ctx.getValue("description"));
                newBillTestTarget.setCreatedBy(currentLoggedInUser.getFullName());
                newBillTestTarget.setCreatedDate(date);
                newBillTestTarget.setUpdatedBy(currentLoggedInUser.getFullName());
                newBillTestTarget.setUpdatedDate(date);
                billTestTarget = BillTestTargetLocalServiceUtil.addBillTestTarget(newBillTestTarget);
                index = billTestTarget.getBillTestTargetIndex();
            }
            logger_.info("BillTestTarget added with index " + index);
            if (!Boolean.valueOf((String) ctx.getValue("append")))
            {
                for (BillTestUsers billTestUsers : BillTestUsersLocalServiceUtil.getRelationsByTargetIndex(index))
                {
                    BillTestUsersLocalServiceUtil.deleteBillTestUsers(billTestUsers);
                }
            }
            BillTestUsers billTestUsers = null;
            for (String user : userId)
            {
                Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(user);
                try
                {
                    billTestUsers = BillTestUsersLocalServiceUtil.getRelationsByTargetIndexAndUserId(index, subscriber.getSubscriberIndex());
                    logger_.info("userIndex " + user + " already exist in list with index " + index);
                }
                catch (NoSuchBillTestUsersException noSuchBillTestUsersException)
                {
                    billTestUsers = BillTestUsersLocalServiceUtil.createBillTestUsers(0L);
                    billTestUsers.setId(CounterLocalServiceUtil.increment(BillTestUsers.class.getName()));
                    billTestUsers.setBillTestTargetIndex(index);
                    billTestUsers.setUserIndex(subscriber.getSubscriberIndex());
                    BillTestUsersLocalServiceUtil.addBillTestUsers(billTestUsers);
                    logger_.info("userId " + user + " added to list with index " + index);
                }
            }
        }
        catch (AlepoCustomException alepoCustomException)
        {
            response.setStatusKey(ctx.getOperationCode(), alepoCustomException.getErrorMessage(), alepoCustomException.getErrorMessage());
        }
        catch (Exception exception)
        {
            logger_.info(exception.getMessage());
        }
        return response;
    }
}
