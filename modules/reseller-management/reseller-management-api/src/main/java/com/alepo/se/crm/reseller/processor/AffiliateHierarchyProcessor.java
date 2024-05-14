/*
 * Alepo Copyright
 */
package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.reseller.model.AffiliateHierarchy;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliateHierarchyLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;

import org.apache.commons.lang.StringUtils;


/**
 * The class AffiliateHierarchyProcessor extends the generic entity processor to perform
 * functional operations on stream of elements associated with the type "affiliates".
 */
@Component(service = RequestProcessorAbstract.class)
public class AffiliateHierarchyProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(AffiliateHierarchyProcessor.class);
    private String CMD = "";


    public AffiliateHierarchyProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
        CMD = getConfigurationParamName();
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            convertContextKey(ctx);
        }
        catch (AlepoCustomException e)
        {
            response.setStatusKey(ctx.getOperationCode(), e.getErrorKey());
            return response;
        }
        if (CMD.equalsIgnoreCase("ADD"))
        {
            response = createAffiliateHierarchy(ctx);
        }
        else if (CMD.equalsIgnoreCase("UPDATE"))
        {
            response = updateAffiliateHierarchy(ctx);
        }
        else if (CMD.equalsIgnoreCase("DELETE"))
        {
            response = deleteAffiliateHierarchy(ctx);
        }
        else if (CMD.equalsIgnoreCase("GET"))
        {
            response = getAffiliateHierarchy(ctx);
        }
        else if (CMD.equalsIgnoreCase("ELIGIBLE"))
        {
            response = checkEligibleAffiliateHierarchy(ctx);
        }
        return response;
    }


    private void convertContextKey(DelegateContext ctx) throws AlepoCustomException
    {
        String parentAffiliateName = ctx.getStringValue("parentAffiliateName");
        if (StringUtils.isEmpty(parentAffiliateName) || parentAffiliateName.equalsIgnoreCase("0"))
        {
            ctx.setValue("parentAffiliateIndex", "0");
        }
        else
        {
            Affiliates affiliates = null;
            try
            {
                affiliates = AffiliatesLocalServiceUtil.getAffiliates(parentAffiliateName);
            }
            catch (SystemException e)
            {
                logger.info(e.getMessage());
            }
            if (affiliates != null)
            {
                ctx.setValue("parentAffiliateIndex", affiliates.getAffiliateIndex());
            }
            else
            {
                throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_PARENT_AFFILIATE_NOT_FOUND);
            }
        }
    }


    private DelegateResponse getAffiliateHierarchy(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        // Long affiliateIndex = GetterUtil.getLong(ctx.getStringValue("affiliateIndex"),
        // 0);
        try
        {
            Long affiliateIndex = checkMandatoryParamter(ctx);
            logger.debug("affiliateIndex : " + affiliateIndex);
            String childHierarchyData = AffiliateHierarchyLocalServiceUtil.getChildHierarchyData(affiliateIndex);
            childHierarchyData = AffiliateHierarchyCollaborator.getInstance().extractImmediateChildHierarchy(childHierarchyData);
            response.setValue("additional", childHierarchyData);
            try
            {
                AffiliateHierarchy affiliateHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(affiliateIndex);
                Long parentId = affiliateHierarchy.getParentAffiliateIndex();
                Long rootId = affiliateHierarchy.getRootParent();
                logger.info("Parent Id of affiliate " + parentId);
                logger.info("Root Id of affiliate " + rootId);
                if (parentId != 0)
                {
                    AffiliateHierarchy parentHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(parentId);
                    response.setValue("parentId", parentId);
                    response.setValue("parentName", parentHierarchy.getAffiliateName());
                    response.setValue("parentLevel", parentHierarchy.getLevel());
                }
                else
                {
                    response.setValue("parentId", 0);
                    response.setValue("parentName", "");
                    response.setValue("parentLevel", "");
                }
                if (!(rootId.equals(affiliateIndex)))
                {
                    AffiliateHierarchy rootHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(rootId);
                    response.setValue("rootId", rootId);
                    response.setValue("rootName", rootHierarchy.getAffiliateName());
                }
                else
                {
                    response.setValue("rootId", rootId);
                    response.setValue("rootName", "");
                }
            }
            catch (PortalException | SystemException e)
            {
                response.setStatusKey(operation, ResellerErrorCode.KEY_FAILED_TO_GET_AFFILIATE_HIERARCHY);
            }
            response.setStatusKey(operation, ResellerErrorCode.KEY_SUCCESS);
        }
        catch (AlepoRollBackException | AlepoCustomException e)
        {
            response.setStatus(e);
        }
        return response;
    }


    private long checkMandatoryParamter(DelegateContext ctx) throws AlepoCustomException
    {
        Long affiliateIndex = GetterUtil.getLong(ctx.getStringValue("affiliateIndex"), 0);
        if (affiliateIndex == 0)
        {
            logger.info("did not find affiliate Index in context looking for affilaite Name");
            String affiliateName = ctx.getStringValue("affiliateName");
            if (StringUtils.isNotEmpty(affiliateName))
            {
                try
                {
                    Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateName);
                    if (affiliate != null)
                    {
                        affiliateIndex = affiliate.getAffiliateIndex();
                    }
                    else
                    {
                        throw new AlepoCustomException(ResellerErrorCode.KEY_AFFILIATE_NOT_FOUND);
                    }
                }
                catch (SystemException e)
                {
                    throw new AlepoCustomException(ResellerErrorCode.KEY_AFFILIATE_NOT_FOUND);
                }
            }
        }
        return affiliateIndex;
    }


    private DelegateResponse updateAffiliateHierarchy(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            Long affiliateIndex = 0L;
            boolean wasRoot = false;
            if (ctx.containsKey("affiliateIndex"))
            {
                affiliateIndex = GetterUtil.getLong(ctx.getStringValue("affiliateIndex"), 0);
            }
            else
            {
                affiliateIndex = GetterUtil.getLong(ctx.getStringValue("primaryKey"), 0);
            }
            long parentAffiliateIndex = GetterUtil.getLong(ctx.getStringValue("parentAffiliateIndex"), 0);
            int noOfChildAllowed = GetterUtil.getInteger(ctx.getStringValue("noOfChildAllowed"), 0);
            logger.debug("affiliateIndex : " + affiliateIndex);
            AffiliateHierarchy parentAffiliateHierarchy = AffiliateHierarchyLocalServiceUtil.createAffiliateHierarchy(0L);
            if (parentAffiliateIndex > 0)
            {
                parentAffiliateHierarchy = validateParent(parentAffiliateIndex);
            }
            AffiliateHierarchy affiliateHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(affiliateIndex);
            AffiliateHierarchy affiliateHierarchyClone = (AffiliateHierarchy) AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(affiliateIndex)
                    .clone();
            AffiliateHierarchyLocalServiceUtil.deleteAffiliateHierarchyForUpdate(affiliateHierarchy);
            // Create Hierarchy
            affiliateHierarchyClone.setParentAffiliateIndex(parentAffiliateIndex);
            if (ctx.containsKey("noOfChildAllowed"))
            {
                long currentChildCount = AffiliateHierarchyLocalServiceUtil.getImmediateChildAffiliate(affiliateIndex).size();
                if (currentChildCount <= noOfChildAllowed)
                {
                    affiliateHierarchyClone.setNoOfChildAllowed(noOfChildAllowed);
                }
                else
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_NO_OF_ALLOWED_CHILD_ISSUE,
                            String.valueOf(currentChildCount));
                }
            }
            logger.debug("Parent Affiliate Hierarchy" + parentAffiliateHierarchy);
            if (parentAffiliateIndex > 0)
            {
                wasRoot = affiliateHierarchyClone.getIsRoot();
                affiliateHierarchyClone.setIsRoot(false);
            }
            if (parentAffiliateHierarchy != null && parentAffiliateHierarchy.getRootParent() == null)
            {
                affiliateHierarchyClone.setIsRoot(true);
            }
            affiliateHierarchyClone.setRootParent(
                    affiliateHierarchyClone.getIsRoot() ? affiliateHierarchyClone.getAffiliateIndex() : parentAffiliateHierarchy.getRootParent());
            AffiliateHierarchyLocalServiceUtil.addAffiliateHierarchyForUpdate(affiliateHierarchyClone);
            AffiliateHierarchyLocalServiceUtil.updateRootParentOfAllChildren(affiliateHierarchyClone, wasRoot);
            ctx.setValue("affiliateName", affiliateHierarchyClone.getAffiliateName());;
            response.setStatusKey(operation, ResellerErrorCode.KEY_SUCCESS);
        }
        catch (SystemException | PortalException e)
        {
            response.setStatusKey(operation, ResellerErrorCode.KEY_FAILED_TO_UPDATE_AFFILIATE_HIERARCHY);
        }
        catch (AlepoRollBackException e)
        {
            response.setStatus(operation, e);
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
        }
        return response;
    }


    @SuppressWarnings("unchecked")
    private DelegateResponse checkEligibleAffiliateHierarchy(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        response.setStatusKey(operation, ResellerErrorCode.KEY_SUCCESS);
        // loggedInAffiliateId - affiliate name of the logged in affiliate
        // eligibleAffiliateId - affiliate name of the affiliate which to check fall in
        // same hierarchy or not
        final String LOGGED_IN = "loggedInAffiliateId";
        final String ELIGIBLE = "eligibleAffiliateId";
        if (!(ctx.containsKey(LOGGED_IN) && ctx.containsKey(ELIGIBLE)))
        {
            logger_.debug("One Or both affiliate Id missing");
            response.setStatusKey(operation, ResellerErrorCode.KEY_ERROR_ONE_OR_BOTH_AFFILIATE_ID_MISSING);
        }
        else
        {
            Affiliates loggedInAffiliate = null;
            Affiliates eligibleAffiliate = null;
            List<Integer> eligibleIndexList = null;
            try
            {
                loggedInAffiliate = AffiliatesLocalServiceUtil.getAffiliates(ctx.getStringValue(LOGGED_IN));
                eligibleAffiliate = AffiliatesLocalServiceUtil.getAffiliates(ctx.getStringValue(ELIGIBLE));
                if (null == loggedInAffiliate || null == eligibleAffiliate)
                {
                    logger.info("Please pass correct Id for both the Affiliates");
                    response.setStatusKey(operation, ResellerErrorCode.KEY_ERROR_INVALID_ID_FOR_AFFILIATE);
                    return response;
                }
                String checkIndex = String.valueOf(loggedInAffiliate.getAffiliateIndex());
                String checkEligibleAffiliateIndexQuery = "select affiliateIndex from affiliateHierarchy where PARENTAFFILIATEINDEX=" + checkIndex
                        + " or (ROOTPARENT=" + checkIndex + " and PARENTAFFILIATEINDEX not in (" + checkIndex + ",0))";
                logger.info("Executing Query : " + checkEligibleAffiliateIndexQuery);
                eligibleIndexList = (List) CustomQueryLocalServiceUtil.queryResultSet(checkEligibleAffiliateIndexQuery,
                        AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchiesCount());
                logger.info("List of Eligible Indexes : " + eligibleIndexList);
            }
            catch (SystemException e)
            {
                logger.info("Error while executing the query or fetching the data from DB");
                logger.error("Error occurred: " + e.getMessage());
            }
            if (!(eligibleIndexList.contains(Integer.valueOf(String.valueOf(eligibleAffiliate.getAffiliateIndex())))))
            {
                logger.info("The Affiliate doesn't belong to the same hierarchy");
                response.setStatusKey(operation, ResellerErrorCode.KEY_ERROR_NOT_IN_SAME_HIERARCHY);
            }
        }
        return response;
    }


    private DelegateResponse createAffiliateHierarchy(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            long parentAffiliateIndex = GetterUtil.getLong(ctx.getValue("parentAffiliateIndex"), 0);
            boolean isRoot = parentAffiliateIndex == 0 ? true : false;
            int noOfChildAllowed = GetterUtil.getInteger(ctx.getStringValue("noOfChildAllowed"), 0);
            AffiliateHierarchy parentAffiliateHierarchy = AffiliateHierarchyLocalServiceUtil.createAffiliateHierarchy(0L);
            Affiliates affiliate = (Affiliates) ctx.getValue("entity");
            logger.debug("affiliate : " + affiliate);
            if (parentAffiliateIndex > 0)
            {
                parentAffiliateHierarchy = validateParent(parentAffiliateIndex);
            }
            AffiliateHierarchy affiliateHierarchy = AffiliateHierarchyLocalServiceUtil.createAffiliateHierarchy(0L);
            affiliateHierarchy.setAffiliateIndex(affiliate.getAffiliateIndex());
            affiliateHierarchy.setAffiliateName(affiliate.getAffiliateName());
            affiliateHierarchy.setParentAffiliateIndex(parentAffiliateIndex);
            affiliateHierarchy.setRootParent(isRoot ? affiliate.getAffiliateIndex() : parentAffiliateHierarchy.getRootParent());
            affiliateHierarchy.setIsRoot(isRoot);
            affiliateHierarchy.setNoOfChildAllowed(noOfChildAllowed);
            AffiliateHierarchyLocalServiceUtil.addAffiliateHierarchy(affiliateHierarchy);
            ctx.setValue("isRoot", isRoot);
            ctx.setValue("rootParent", affiliateHierarchy.getRootParent());
            response.setStatusKey(operation, ResellerErrorCode.KEY_SUCCESS);
        }
        catch (PortalException | SystemException e)
        {
            response.setStatusKey(operation, ResellerErrorCode.KEY_FAILED_TO_ADD_AFFILIATE_HIERARCHY);
        }
        catch (AlepoRollBackException | AlepoCustomException e)
        {
            response.setStatus(e);
        }
        return response;
    }


    private AffiliateHierarchy validateParent(long parentAffiliateIndex) throws PortalException, SystemException, AlepoCustomException
    {
        AffiliateHierarchy parentAffiliateHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(parentAffiliateIndex);
        int noOfImmediateChild = AffiliateHierarchyLocalServiceUtil.getImmediateChildAffiliate(parentAffiliateIndex).size();
        if (parentAffiliateHierarchy.getNoOfChildAllowed() == 0 || noOfImmediateChild >= parentAffiliateHierarchy.getNoOfChildAllowed())
        {
            throw new AlepoCustomException("createOrUpdateHierarchy", ResellerErrorCode.KEY_NO_OF_ALLOWED_CHILD_EXCEEDED);
        }
        return parentAffiliateHierarchy;
    }


    private DelegateResponse deleteAffiliateHierarchy(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            Long affiliateIndex = 0L;
            if (ctx.containsKey("affiliateIndex"))
            {
                affiliateIndex = GetterUtil.getLong(ctx.getStringValue("affiliateIndex"), 0);
            }
            else
            {
                affiliateIndex = GetterUtil.getLong(ctx.getStringValue("primaryKey"), 0);
            }
            logger.debug("affiliateIndex : " + affiliateIndex);
            AffiliateHierarchy affiliateHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(affiliateIndex);
            AffiliateHierarchyLocalServiceUtil.deleteAffiliateHierarchy(affiliateHierarchy);
            response.setStatusKey(operation, ResellerErrorCode.KEY_SUCCESS);
        }
        catch (SystemException | PortalException e)
        {
            response.setStatusKey(operation, ResellerErrorCode.KEY_FAILED_TO_DELETE_AFFILIATE_HIERARCHY);
        }
        catch (AlepoRollBackException e)
        {
            response.setStatus(ctx.getOperationCode(), e);
        }
        return response;
    }
}
