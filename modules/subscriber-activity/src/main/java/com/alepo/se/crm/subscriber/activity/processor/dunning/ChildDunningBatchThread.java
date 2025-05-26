package com.alepo.se.crm.subscriber.activity.processor.dunning;

import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.pojo.Subsystem;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;

import java.util.List;
import java.util.Optional;

import org.apache.commons.lang.StringUtils;


/**
 * The ChildDunningBatchThread class represents a thread of execution in a dunning
 * process. It implements the Runnable interface, allowing instances of this class to be
 * executed by a Thread. The class is designed to handle a portion of the dunning batch
 * work in parallel with other threads.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ChildDunningBatchThread implements Runnable
{

    private static Log logger = LogFactoryUtil.getLog(ChildDunningBatchThread.class);
    List<Subscriber> subSetOfChilds;
    String operationName, operationType, action, transactionId;
    private UserThreadObject userThreadObject;
    private long companyId;


    ChildDunningBatchThread(List<Subscriber> subSetOfChilds, String operationName, String operationType, String action, String transactionId,
            UserThreadObject userThreadObject, long companyId)
    {
        this.subSetOfChilds = subSetOfChilds;
        this.operationName = operationName;
        this.operationType = operationType;
        this.action = action;
        this.transactionId = transactionId;
        //
        this.userThreadObject = userThreadObject;
        this.companyId = companyId;
    }


    /**
     * Executes the main processing logic of the thread. This method is invoked when the
     * thread is started using the Thread.start() method. It defines the operations to be
     * performed by this particular thread.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        try
        {
            MDCHelper.put("RequestId", this.transactionId);
            MDCHelper.put("instanceId", Subsystem.INSTANCE_ID);
            MDCHelper.put("companyId", Long.toString(companyId));
            Optional.ofNullable(companyId).filter(id -> id > 0).map(CompanyLocalServiceUtil::fetchCompany).map(Company::getWebId)
                    .ifPresent(webId -> MDCHelper.put("webId", webId));
            CompanyThreadLocal.setCompanyId(companyId);
            UserObjectThreadLocal.setObject(this.userThreadObject);
            for (Subscriber childSubscriber : subSetOfChilds)
            {
                try
                {
                    logger.info("ChildSubscriber :" + childSubscriber.getSubscriberId() + " transactionId: " + this.transactionId);
                    SubscriberDetail childSubscriberDetail = childSubscriber.fetchSubscriberDetail();
                    if (!childSubscriberDetail.isPaymentResponsible())
                    {
                        DelegateContext childDunningCtx = new DelegateContext();
                        childDunningCtx.setOperationCode(operationName);
                        childDunningCtx.setValue("subscriberId", childSubscriber.getSubscriberId());
                        childDunningCtx.setValue("operationCommand", operationType);
                        childDunningCtx.setValue("operationComment", "Dunning operation called for " + operationType);
                        childDunningCtx.setValue("transactionId", this.transactionId);
                        if (StringUtils.isNotEmpty(action))
                        {
                            childDunningCtx.setValue("action", action);
                        }
                        DelegateHandler.getInstance().process(childDunningCtx, "setChildDunningStatus");
                    }
                }
                catch (PortalException | SystemException e)
                {
                    logger.error(" Error occurred while processing child subscriber");
                    logger.debug(" Child Subscriber Dunning Failed For : " + childSubscriber.getSubscriberId());
                }
            }
        }
        finally
        {
            this.companyId = 0;
            this.userThreadObject = null;
            this.subSetOfChilds = null;
            this.operationName = null;
            this.operationType = null;
            this.action = null;
            this.transactionId = null;
            CompanyThreadLocal.setCompanyId(0L);
            UserObjectThreadLocal.remove();
        }
    }
}
