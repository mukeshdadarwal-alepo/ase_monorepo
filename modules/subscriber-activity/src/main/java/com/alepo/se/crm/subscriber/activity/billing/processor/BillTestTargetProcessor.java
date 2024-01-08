package com.alepo.se.crm.subscriber.activity.billing.processor;

import java.util.Date;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.NoSuchBillTestTargetException;
import com.alepo.product.ase.NoSuchBillTestUsersException;
import com.alepo.product.ase.NoSuchSubscriberException;
import com.alepo.product.ase.model.BillTestTarget;
import com.alepo.product.ase.model.BillTestUsers;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.model.impl.BillTestTargetImpl;
import com.alepo.product.ase.model.impl.BillTestUsersImpl;
import com.alepo.product.ase.service.BillTestTargetLocalServiceUtil;
import com.alepo.product.ase.service.BillTestUsersLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessorAbstract;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberManagementErrorKeys;
import com.liferay.counter.service.CounterLocalServiceUtil;
import com.liferay.portal.model.User;


public class BillTestTargetProcessor extends RequestProcessorAbstract
{



    public BillTestTargetProcessor() throws AlepoCustomException
    {
        super(null, false);
        // TODO Auto-generated constructor stub
    }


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
                BillTestTarget newBillTestTarget = new BillTestTargetImpl();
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
                    billTestUsers = new BillTestUsersImpl();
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
