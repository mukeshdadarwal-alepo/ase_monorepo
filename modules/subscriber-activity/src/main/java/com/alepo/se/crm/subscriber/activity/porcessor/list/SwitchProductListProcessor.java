package com.alepo.se.crm.subscriber.activity.porcessor.list;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.model.AccountsSwitchFees;
import com.alepo.se.crm.pc.service.AccountsSwitchFeesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;


@Component(service = RequestProcessorAbstract.class)
public class SwitchProductListProcessor extends RequestProcessorAbstract
{

    public SwitchProductListProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        boolean userImmediate = false, userPeriodEnd = false, adminPeriodEnd = false, adminImmediate = false;
        String productIndex;
        ctx.setValue("paramTrue", "1");
        /*
         * Check Product Index
         */
        if (StringUtils.isNotEmpty((String) ctx.getValue("origAccountIndex")))
        {
            productIndex = (String) ctx.getValue("origAccountIndex");
        }
        else
        {
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
            return response;
        }
        /*
         * Check for Switch Type
         */
        if (StringUtils.isNotEmpty((String) ctx.getValue("switchType")))
        {
            if (StringUtils.isNotEmpty((String) ctx.getValue("switchType")) && ctx.getValue("switchType").equals("now"))
            {
                if (StringUtils.isNotEmpty((String) ctx.getValue("isAdmin")) && ctx.getValue("isAdmin").equals("1"))
                {
                    adminImmediate = true;
                }
                else
                {
                    userImmediate = true;
                }
            }
            else if (StringUtils.isNotEmpty((String) ctx.getValue("switchType")) && ctx.getValue("switchType").equals("eop"))
            {
                if (StringUtils.isNotEmpty((String) ctx.getValue("isAdmin")) && ctx.getValue("isAdmin").equals("1"))
                {
                    adminPeriodEnd = true;
                }
                else
                {
                    userPeriodEnd = true;
                }
            }
        }
        try
        {
            DynamicQuery accountsSwitchFeesQuery = DynamicQueryFactoryUtil.forClass(AccountsSwitchFees.class)
                    .setProjection(ProjectionFactoryUtil.property("destAccountIndex"));
            accountsSwitchFeesQuery = accountsSwitchFeesQuery
                    .add(RestrictionsFactoryUtil.or(PropertyFactoryUtil.forName("origAccountIndex").eq(Integer.parseInt(productIndex)),
                            PropertyFactoryUtil.forName("origAccountIndex").eq(0)));
            if (userImmediate)
            {
                accountsSwitchFeesQuery = accountsSwitchFeesQuery.add(PropertyFactoryUtil.forName("userImmediate").eq(true));
            }
            if (adminImmediate)
            {
                accountsSwitchFeesQuery = accountsSwitchFeesQuery.add(PropertyFactoryUtil.forName("adminImmediate").eq(true));
            }
            if (userPeriodEnd)
            {
                accountsSwitchFeesQuery = accountsSwitchFeesQuery.add(PropertyFactoryUtil.forName("userPeriodEnd").eq(true));
            }
            if (adminPeriodEnd)
            {
                accountsSwitchFeesQuery = accountsSwitchFeesQuery.add(PropertyFactoryUtil.forName("adminPeriodEnd").eq(true));
            }
            List<Object> destAccountIndexList = AccountsSwitchFeesLocalServiceUtil.dynamicQuery(accountsSwitchFeesQuery);
            logger_.debug("List from acount Switch fee---" + destAccountIndexList);
            /*
             * SET the destination products list as productIndex
             */
            Iterator<Object> productItr = destAccountIndexList.iterator();
            if (destAccountIndexList.isEmpty())
            {
                throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SWITCHING_POLICY_NOT_DEFINED);
            }
            else if (!destAccountIndexList.contains(0))
            {
                response.setValue("productIndex", destAccountIndexList.stream().map(e -> e.toString()).collect(Collectors.joining(",")));
            }
            if (StringUtils.isNotEmpty(ctx.getStringValue("affiliateIndex")))
            {
                List<String> split = new ArrayList<>(Arrays.asList(ctx.getStringValue("affiliateIndex").split(",")));
                split.add("0");
                response.setValue("affiliateIndex", split.stream().collect(Collectors.joining(",")));
            }
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoCustomException e)
        {
            logger_.trace(e);
            logger_.error(e.getMessage());
            response.setStatus(e);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_UNKNOWN_ERROR);
        }
        return response;
    }
}