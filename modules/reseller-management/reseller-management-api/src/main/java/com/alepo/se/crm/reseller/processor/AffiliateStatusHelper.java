package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.reseller.constants.AffiliateState;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliateHierarchyLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.workflow.WorkflowConstants;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


/*
 * AffiliateStatusHelper managers affiliate account status operation .
 * 
 * 
 */
public class AffiliateStatusHelper
{

    private static Log _logger = LogFactoryUtil.getLog(AffiliateStatusHelper.class);
    // MAP contains key as allowedstate From and value as list of allowed State to list
    private static Map<Integer, List<Integer>> allowedStateMap = new HashMap<>();
    static
    {
        allowedStateMap.put(AffiliateState.Active.getIntValue(), Arrays.asList(AffiliateState.Inactive.getIntValue()));
        allowedStateMap.put(AffiliateState.Inactive.getIntValue(), Arrays.asList(AffiliateState.Active.getIntValue()));
        allowedStateMap.put(AffiliateState.Unapproved.getIntValue(),
                Arrays.asList(AffiliateState.Active.getIntValue(), AffiliateState.Rejected.getIntValue()));
        allowedStateMap.put(AffiliateState.Rejected.getIntValue(), Arrays.asList(AffiliateState.Unapproved.getIntValue()));
    }


    public static AffiliateStatusHelper getInstance()
    {
        return new AffiliateStatusHelper();
    }


    /*
     * update affiliate account status .
     * 
     * @param DelegateContext the DelegateContext
     * 
     * @returns updated affiliates
     */
    public void updateAffiliateStatus(DelegateContext ctx) throws SystemException, PortalException, AlepoCustomException
    {
        String accountStatus = ctx.getStringValue("accountStatus");
        String affiliateName = ctx.getStringValue("affiliateName");
        Affiliates affiliates = AffiliatesLocalServiceUtil.getAffiliates(affiliateName);
        Affiliates updatedAffiliates = null;
        if (!StringUtils.isEmpty(accountStatus))
        {
            if (affiliates != null)
            {
                if (checkAllowedState(affiliates, accountStatus))
                {
                    if (affiliates.getAccountStatus() == AffiliateState.Active.getIntValue())
                    {
                        boolean isExistStatus = false;
                        if (GetterUtil.getInteger(accountStatus) == AffiliateState.Inactive.getIntValue())
                        {
                            List<Integer> childStatesExist = Arrays.asList(AffiliateState.Unapproved.getIntValue(),
                                    AffiliateState.Active.getIntValue());
                            isExistStatus = AffiliateHierarchyLocalServiceUtil.checkChildAffiliateExistWithStatus(affiliates.getAffiliateIndex(),
                                    childStatesExist);
                        }
                        if (isExistStatus)
                            throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_UNAPPROVED_CHILD_AFFILIATES_EXIST,
                                    affiliateName);
                    }
                    affiliates.setAccountStatus(GetterUtil.getInteger(accountStatus));
                    updatedAffiliates = AffiliatesLocalServiceUtil.updateAffiliates(affiliates);
                    List<SystemUserExtended> listOfSystemUser = AffiliatesLocalServiceUtil.fetchSystemUserExtendedByAffiliateIndex(affiliates);
                    if (listOfSystemUser != null && !listOfSystemUser.isEmpty())
                    {
                        for (SystemUserExtended sysUser : listOfSystemUser)
                        {
                            int userActiveStatus = WorkflowConstants.STATUS_INACTIVE;
                            if (GetterUtil.getInteger(accountStatus) == AffiliateState.Active.getIntValue())
                            {
                                userActiveStatus = WorkflowConstants.STATUS_APPROVED;
                            }
                            UserLocalServiceUtil.updateStatus(sysUser.getUserId(), userActiveStatus, new ServiceContext());
                        }
                    }
                }
                else
                {
                    if (AffiliateState.getAffiliateStateMap().get(GetterUtil.getInteger(accountStatus)) == null)
                    {
                        throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_INVALID_ACCOUNT_STATUS);
                    }
                    throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_ACCOUNT_STATUS_UPDATE_NOT_ALLOWED,
                            AffiliateState.valueOf(affiliates.getAccountStatus()).toString(),
                            AffiliateState.valueOf(GetterUtil.getInteger(accountStatus)).toString());
                }
            }
            else
                throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_AFFILIATE_NOT_FOUND, affiliateName);
        }
        else
        {
            throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "accountStatus");
        }
    }


    /**
     * check account status is it allowed or not .
     * 
     * @param affiliates
     * @param accountStatus
     * @return
     * @throws SystemException
     * @throws AlepoCustomException
     */
    public static boolean checkAllowedState(Affiliates affiliates, String accountStatus) throws SystemException, AlepoCustomException
    {
        int allowedStateFrom = affiliates.getAccountStatus();
        if (!StringUtils.isNumeric(accountStatus))
            return false;
        int allowedStateTo = GetterUtil.getInteger(accountStatus);
        List<Integer> allowedStates = allowedStateMap.get(allowedStateFrom);
        if (allowedStates != null)
            return allowedStates.stream().anyMatch(state -> state.intValue() == allowedStateTo);
        else
            return false;
    }
}
