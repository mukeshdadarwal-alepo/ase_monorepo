package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.reseller.constants.AffiliateState;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.reseller.model.AffiliateHierarchy;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliateHierarchyLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.reseller.vo.AffiliateSubscriber;
import com.alepo.se.crm.reseller.vo.AffiliateSubscriberDetail;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.ORMException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.Country;
import com.liferay.portal.kernel.model.Region;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.service.CountryServiceUtil;
import com.liferay.portal.kernel.service.RegionServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The AffiliatesProcessor class is responsible for processing affiliate-related
 * operations. It extends the GenericEntityProcessor to leverage common entity processing
 * functionalities while implementing affiliate-specific business logic.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AffiliatesProcessor extends GenericEntityProcessor
{

    private static Log logger = LogFactoryUtil.getLog(AffiliatesProcessor.class);


    /**
     * Constructs a new AffiliatesProcessor with the specified configuration parameter.
     * This constructor initializes the processor with necessary configurations that
     * dictate its behavior during affiliate processing operations.
     *
     * @param configurationParam The configuration parameter used to set up the processor.
     * @throws Exception if there is an issue with the processor initialization.
     *
     * @AIGeneratedComment.
     */
    public AffiliatesProcessor(String configurationParam) throws Exception
    {
        super(configurationParam);
    }


    /**
     * Processes the creation of a new entity of the specified class within the given
     * context. This method orchestrates the validation, preparation, and persistence of a
     * new entity to ensure it meets all business rules and constraints before adding it
     * to the system.
     *
     * @param ctx The context in which the entity creation is to be processed.
     * @param entity The class of the entity that is to be created.
     * @return A DelegateResponse indicating the outcome of the entity creation process.
     * @throws AlepoCustomException if there is any issue during the creation process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            super.processUniqueCheck(ctx, entity);
            if (!(ctx.containsKey("country") && ctx.containsKey("state")))
            {
                // This case is added only for import Affiliate
                if (ctx.containsKey("countryName") && ctx.containsKey("stateName"))
                {
                    Country country = CountryServiceUtil.getCountryByName(CompanyThreadLocal.getCompanyId(), ctx.getStringValue("countryName"));
                    logger.info("countryId:" + country.getCountryId());
                    ctx.setValue("country", country.getCountryId());
                    List<Region> regions = RegionServiceUtil.getRegions(country.getCountryId(), true);
                    for (Region region : regions)
                    {
                        if (region.getName().equalsIgnoreCase(ctx.getStringValue("stateName")))
                        {
                            logger.info("regionId:" + region.getRegionId());
                            ctx.setValue("state", region.getRegionId());
                            break;
                        }
                    }
                }
                else
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "countryName,stateName");
                }
            }
            // Affiliate Name- space is not allowed
            if (ctx.containsKey("affiliateName"))
            {
                String affiliateName = ctx.getStringValue("affiliateName");
                if (affiliateName != null && affiliateName.contains(" "))
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_VALUE, ctx.getStringValue("affiliateName"),
                            "affilateName" + ": Affilite name cannot contains spaces. ");
                }
            }
            // Email validation - check email format if exists
            if (ctx.containsKey("email"))
            {
                String email = ctx.getStringValue("email");
                if (email != null && !email.isEmpty() && !isValidEmail(email))
                {
                    response.setStatusKey(operation, BasicErrorCodes.KEY_INVALID_VALUE, email, "email");
                    throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_VALUE, email, "email");
                }
            }
            // Validate commission percentage (should be a valid double value)
            if (ctx.containsKey("commission"))
            {
                try
                {
                    double commission = Double.parseDouble(ctx.getStringValue("commission"));
                    if (commission < 0.0 || commission > 100.0)
                    {
                        response.setStatusKey(operation, BasicErrorCodes.KEY_INVALID_VALUE, ctx.getStringValue("commission"), "commission");
                        throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_VALUE, ctx.getStringValue("commission"),
                                "commission");
                    }
                }
                catch (NumberFormatException e)
                {
                    response.setStatusKey(operation, BasicErrorCodes.KEY_INVALID_VALUE, ctx.getStringValue("commission"), "commission");
                    throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_VALUE, ctx.getStringValue("commission"),
                            "commission");
                }
            }
            // Validate noOfChildAllowed (should not be negative)
            if (ctx.containsKey("noOfChildAllowed"))
            {
                try
                {
                    int noOfChildAllowed = Integer.parseInt(ctx.getStringValue("noOfChildAllowed"));
                    if (noOfChildAllowed < 0)
                    {
                        response.setStatusKey(operation, BasicErrorCodes.KEY_INVALID_VALUE, ctx.getStringValue("noOfChildAllowed"),
                                "noOfChildAllowed");
                        throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_VALUE,
                                ctx.getStringValue("noOfChildAllowed"), "noOfChildAllowed");
                    }
                }
                catch (NumberFormatException e)
                {
                    response.setStatusKey(operation, BasicErrorCodes.KEY_INVALID_VALUE, ctx.getStringValue("noOfChildAllowed"), "noOfChildAllowed");
                    throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_VALUE, ctx.getStringValue("noOfChildAllowed"),
                            "noOfChildAllowed");
                }
            }
            validateAffiliateSubType(ctx, ctx.getStringValue("partnerType"));
            Affiliates affiliates = (Affiliates) UIHelper.getObject(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(entity));
            affiliates.setAffiliateIndex(CounterLocalServiceUtil.increment(Affiliates.class.getName()));
            AffiliateSubscriber usersImpl = (AffiliateSubscriber) UIHelper.getObject(ctx.getKeyparamMap(), AffiliateSubscriber.class);
            AffiliateSubscriberDetail userDetailsImpl = (AffiliateSubscriberDetail) UIHelper.getObject(ctx.getKeyparamMap(),
                    AffiliateSubscriberDetail.class);
            String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                    "associateAffiliateWithPlan");
            boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
            logger.info("Associate Affiliate with Plan : " + isAssociateAffiliateWithPlan);
            if (isAssociateAffiliateWithPlan)
            {
                userDetailsImpl.set_address1(ctx.getStringValue("address"));
                userDetailsImpl.set_state(ctx.getStringValue("state"));
                userDetailsImpl.set_mobile(ctx.getStringValue("phone"));
                userDetailsImpl.set_zip(ctx.getStringValue("zip"));
                userDetailsImpl.set_city(ctx.getStringValue("city"));
                userDetailsImpl.set_country(Long.parseLong(ctx.getValue("country").toString()));
                userDetailsImpl.set_email(ctx.getStringValue("email"));
            }
            else
            {
                affiliates.setCreationDate(new Date());
                affiliates.setLastUpdateDate(new Date());
                affiliates.setUserPaymentBalance(usersImpl.get_userPaymentBalance());
            }
            String AffiliateStatusForActivationWorkFlow = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                    "IsAffiliateAutoApprove");
            boolean IsAffiliateAutoApprove = GetterUtil.getBoolean(AffiliateStatusForActivationWorkFlow, true);
            if (getServiceProviderName().equalsIgnoreCase(ctx.getStringValue("affiliateName")))
            {
                affiliates.setAccountStatus(AffiliateState.Active.getIntValue());
            }
            else if (IsAffiliateAutoApprove)
            {
                affiliates.setAccountStatus(AffiliateState.Active.getIntValue());
            }
            else
            {
                affiliates.setAccountStatus(AffiliateState.Unapproved.getIntValue());
            }
            affiliates = AffiliatesLocalServiceUtil.createAffiliates(affiliates, usersImpl, userDetailsImpl);
            response.setValue("entity", affiliates);
            ctx.setValue("affiliateIndex", affiliates.getAffiliateIndex());
            ctx.setValue("affiliateId", affiliates.getAffiliateName());
            response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_SUCCESS);
        }
        catch (AlepoCustomException ae)
        {
            throw ae;
        }
        catch (PortalException e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_FAIL_TO_ADD_AFFILIATE, e);
        }
        catch (AlepoRollBackException e)
        {
            if ("DUPLICATE_SUBSCRIBER_ID".equals(e.getErrorKey()))
            {
                throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_AFFILIATEID_NOT_AVAILABLE, e);
            }
            throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_FAIL_TO_ADD_AFFILIATE, e);
        }
        catch (RuntimeException e)
        {
            if (e.getCause() != null && e.getCause().getMessage() != null && e.getCause().getMessage().contains("UQ_AFFILIATES_PHONE_COMPANY"))
            {
                throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_DUPLICATE_PHONE_NUMBER, e);
            }
            else
            {
                throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_FAIL_TO_ADD_AFFILIATE, e);
            }
        }
        catch (Exception e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_FAIL_TO_ADD_AFFILIATE, e);
        }
        return response;
    }


    private String getServiceProviderName()
    {
        try
        {
            Company company = CompanyLocalServiceUtil.getCompany(CompanyThreadLocal.getCompanyId());
            return (company.getWebId() != null ? company.getWebId() : "root") + "ISP";
        }
        catch (PortalException e)
        {
            logger.error("Error getting service provider name: " + e.getMessage(), e);
            return "rootISP";
        }
    }


    /**
     * Processes the update operation for a given entity class within the specified
     * context. This method applies business logic to update an entity's state and ensures
     * that all necessary validations and state transitions are performed before
     * persisting changes.
     *
     * @param ctx The context in which the update operation is to be processed.
     * @param entityClass_ The class of the entity that is to be updated.
     * @return A DelegateResponse containing the result of the update operation.
     * @throws AlepoCustomException if there is any issue during the update process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processUpdate(DelegateContext ctx, Class<?> entityClass_) throws AlepoCustomException
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            // This case is added only for import Affiliate
            if (ctx.containsKey("countryName") && ctx.containsKey("stateName"))
            {
                Country country = CountryServiceUtil.getCountryByName(CompanyThreadLocal.getCompanyId(), ctx.getStringValue("countryName"));
                logger.info("countryId:" + country.getCountryId());
                ctx.setValue("country", country.getCountryId());
                List<Region> regions = RegionServiceUtil.getRegions(country.getCountryId(), true);
                for (Region region : regions)
                {
                    if (region.getName().equalsIgnoreCase(ctx.getStringValue("stateName")))
                    {
                        logger.info("regionId:" + region.getRegionId());
                        ctx.setValue("state", region.getRegionId());
                        break;
                    }
                }
            }
            boolean validateSubType = true;
            if ("skipValidation".equals(ctx.getStringValue("partnerSubType")))
            {
                ctx.setValue("partnerSubType", "");
                validateSubType = false;
            }
            Affiliates actualAffiliates = AffiliatesLocalServiceUtil.getAffiliates(Long.parseLong(String.valueOf(ctx.getValue("affiliateIndex"))));
            Affiliates affiliates = (Affiliates) UIHelper.getObject(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(entityClass_));
            UIHelper.copyBean(actualAffiliates, affiliates, ctx.getKeyparamMap().keySet().toArray(new String[]{}));
            if (validateSubType)
            {
                validateAffiliateSubType(ctx, String.valueOf(actualAffiliates.getPartnerType()));
            }
            AffiliateSubscriber usersImpl = (AffiliateSubscriber) UIHelper.getObject(ctx.getKeyparamMap(), AffiliateSubscriber.class);
            AffiliateSubscriberDetail userDetailsImpl = (AffiliateSubscriberDetail) UIHelper.getObject(ctx.getKeyparamMap(),
                    AffiliateSubscriberDetail.class);
            String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                    "associateAffiliateWithPlan");
            boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
            logger.info("Associate Affiliate with Plan : " + isAssociateAffiliateWithPlan);
            if (isAssociateAffiliateWithPlan)
            {
                userDetailsImpl.set_address1(ctx.getStringValue("address"));
                userDetailsImpl.set_state(ctx.getStringValue("state"));
                userDetailsImpl.set_mobile(ctx.getStringValue("phone"));
                userDetailsImpl.set_zip(ctx.getStringValue("zip"));
                userDetailsImpl.set_city(ctx.getStringValue("city"));
                userDetailsImpl.set_country(Long.parseLong(ctx.getValue("country").toString()));
                userDetailsImpl.set_email(ctx.getStringValue("email"));
            }
            else
            {
                actualAffiliates.setLastUpdateDate(new Date());
            }
            AffiliatesLocalServiceUtil.updateAffiliates(actualAffiliates, usersImpl, userDetailsImpl);
            int noOfChildAllowed = GetterUtil.getInteger(ctx.getStringValue("noOfChildAllowed"), 0);
            long affiliateIndex = affiliates.getAffiliateIndex();
            AffiliateHierarchy affiliateHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(affiliateIndex);
            if (affiliateHierarchy.getParentAffiliateIndex() > 0)
            {
                Affiliates parentAffiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateHierarchy.getParentAffiliateIndex());
                if (affiliates.getPartnerType() == 1 && parentAffiliate.getPartnerType() == 3)
                {
                    throw new AlepoCustomException(ctx.getOperationCode(),
                            ResellerErrorCode.KEY_INTERNAL_AFFILIATE_CANNOT_BE_CHILD_OF_EXTERNAL_AFFILIATE);
                }
            }
            if (ctx.containsKey("noOfChildAllowed"))
            {
                long currentChildCount = AffiliateHierarchyLocalServiceUtil.getImmediateChildAffiliate(affiliateIndex).size();
                if (currentChildCount <= noOfChildAllowed)
                {
                    affiliateHierarchy.setNoOfChildAllowed(noOfChildAllowed);
                    AffiliateHierarchyLocalServiceUtil.addAffiliateHierarchyForUpdate(affiliateHierarchy);
                }
                else
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_NO_OF_ALLOWED_CHILD_ISSUE,
                            String.valueOf(currentChildCount));
                }
            }
            response.setValue("entity", affiliates);
            response.setValue("status", BasicErrorCodes.KEY_SUCCESS);
            ctx.setValue("affiliateIndex", actualAffiliates.getAffiliateIndex());
            ctx.setValue("affiliateId", actualAffiliates.getAffiliateName());
            response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_SUCCESS);
        }
        catch (ClassNotFoundException e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_FAIL_TO_UPDATE_AFFILIATE, e);
        }
        catch (PortalException e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_FAIL_TO_UPDATE_AFFILIATE, e);
        }
        catch (NumberFormatException e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_FAIL_TO_UPDATE_AFFILIATE, e);
        }
        catch (AlepoRollBackException e)
        {
            throw new AlepoCustomException(e);
        }
        catch (RuntimeException e)
        {
            if (e.getCause() != null && e.getCause().getMessage() != null && e.getCause().getMessage().contains("UQ_AFFILIATES_PHONE_COMPANY"))
            {
                throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_DUPLICATE_PHONE_NUMBER, e);
            }
            else if (e.getCause() != null && e.getCause() instanceof ORMException)
            {
                throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_COLUMN_LEN_ISSUE, e, e.getCause().getMessage());
            }
            else
            {
                throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_FAIL_TO_UPDATE_AFFILIATE, e);
            }
        }
        return response;
    }


    /**
     * Validates the affiliate subtype based on the provided partner type within the given
     * context. This method ensures that the affiliate subtype adheres to the business
     * rules and constraints associated with the partner type. If validation fails, an
     * AlepoCustomException is thrown.
     *
     * @param ctx The context in which the affiliate subtype needs to be validated.
     * @param partnerType The partner type against which the affiliate subtype will be
     *            validated.
     * @throws AlepoCustomException if the affiliate subtype does not meet the required
     *             criteria.
     *
     * @AIGeneratedComment.
     */
    private void validateAffiliateSubType(DelegateContext ctx, String partnerType) throws AlepoCustomException
    {
        try
        {
            if ("skipValidation".equals(ctx.getStringValue("partnerSubType")))
            {
                ctx.setValue("partnerSubType", "");
                return;
            }
            if (ctx.containsKey("partnerSubType"))
            {
                logger.debug("Validating affiliate subtypes..");
                String SubTypes = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "PartnerSubType", partnerType);
                String partnerSubType = ctx.getStringValue("partnerSubType");
                for (String subtype : SubTypes.split(StringPool.COMMA))
                {
                    if (subtype.equals(partnerSubType))
                    {
                        return;
                    }
                }
                throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.AFFILIATE_TYPE_AND_SUBTYPE_NOTLINKED);
            }
        }
        catch (AlepoCustomException ae)
        {
            throw ae;
        }
        catch (Exception e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_FAIL_TO_ADD_AFFILIATE, e);
        }
    }


    /**
     * Validates an email address using regex pattern matching.
     * 
     * @param email The email address to validate
     * @return true if the email is valid, false otherwise
     */
    private boolean isValidEmail(String email)
    {
        if (email == null || email.isEmpty())
        {
            return false;
        }
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return email.matches(emailRegex);
    }
}
