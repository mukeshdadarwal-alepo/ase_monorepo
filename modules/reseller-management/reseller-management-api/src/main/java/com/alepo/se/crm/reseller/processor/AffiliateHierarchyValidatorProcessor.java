package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.taglib.util.LiferayExtensionHelper;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;


/**
 * The AffiliateHierarchyValidatorProcessor validates if a requested reseller is within
 * the hierarchy of the logged-in user.
 *
 * @author ruhi.sharma
 */
@Component(service = RequestProcessorAbstract.class)
public class AffiliateHierarchyValidatorProcessor extends RequestProcessorAbstract
{

    private static final Log logger = LogFactoryUtil.getLog(AffiliateHierarchyValidatorProcessor.class);


    /**
     * Constructs a new AffiliateHierarchyValidatorProcessor.
     *
     * @throws AlepoCustomException If the initialization fails.
     */
    public AffiliateHierarchyValidatorProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a request for validating if a reseller is within the hierarchy of the
     * logged-in user.
     *
     * @param ctx The context containing details of the request to process.
     * @return The response resulting from the processing of the request.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        try
        {
            long resellerIndex = 0;
            // Check if resellerIndex is in the context
            if (ctx.containsKey("resellerIndex"))
            {
                resellerIndex = GetterUtil.getLong(ctx.getStringValue("resellerIndex"), 0);
            }
            // If resellerIndex not found, check for affiliateName
            else if (ctx.containsKey("affiliateName"))
            {
                String affiliateName = ctx.getStringValue("affiliateName");
                if (StringUtils.isNotEmpty(affiliateName))
                {
                    try
                    {
                        Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateName);
                        if (affiliate != null)
                        {
                            resellerIndex = affiliate.getAffiliateIndex();
                            logger.debug("Found resellerIndex " + resellerIndex + " for affiliateName " + affiliateName);
                        }
                    }
                    catch (SystemException e)
                    {
                        logger.error("Error fetching affiliate by name: " + affiliateName, e);
                        throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_AFFILIATE_NOT_FOUND,
                                Long.toString(resellerIndex));
                    }
                }
            }
            if (resellerIndex == 0)
            {
                throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_AFFILIATE_NOT_FOUND, Long.toString(resellerIndex));
            }
            long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
            if (loggedInAffiliateIndex == 0)
            {
                throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_FAILED);
            }
            if (resellerIndex == loggedInAffiliateIndex)
            {
                response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_SUCCESS);
                return response;
            }
            String hierarchyData = AffiliateHierarchyCollaborator.extractChilds(String.valueOf(loggedInAffiliateIndex));
            if (StringUtils.isNotEmpty(hierarchyData))
            {
                Set<Long> childAffiliates = Arrays.stream(hierarchyData.replaceAll("[()]", "").split(",")).filter(StringUtils::isNotBlank)
                        .map(String::trim).map(Long::parseLong).collect(Collectors.toSet());
                if (childAffiliates.contains(resellerIndex))
                {
                    response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_SUCCESS);
                }
                else
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_AFFILIATE_NOT_FOUND, Long.toString(resellerIndex));
                }
            }
            else
            {
                throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_AFFILIATE_NOT_FOUND, Long.toString(resellerIndex));
            }
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
        }
        catch (Exception e)
        {
            logger.error("Error validating affiliate in hierarchy: " + e.getMessage(), e);
            response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_FAILED, e.getMessage());
        }
        return response;
    }
}