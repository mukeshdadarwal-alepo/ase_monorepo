package com.alepo.se.crm.subscriber.helper;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.pojo.RefillBank;
import com.alepo.se.crm.subscriber.processor.SubscriberUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.alepo.se.crm.pc.model.PromotionalOffer;
import com.alepo.se.crm.pc.service.PromotionalOfferLocalServiceUtil;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang.StringUtils;


/**
 * The RefillSubscriberMultipleBankUtil class provides utility functions for handling
 * multiple refill banks for subscribers. It contains methods to process, validate, and
 * retrieve information about refill banks within a delegate context. This class is used
 * to encapsulate the business logic associated with subscriber bank refills.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class RefillSubscriberMultipleBankUtil
{

	private static final Log logger = LogFactoryUtil.getLog(RefillSubscriberMultipleBankUtil.class.getName());
	private static final String BANK_PREFIX = "bank_";
	private static final String VALIDITY_SUFIX = "_validity";
	private static final String BALANCE_SUFIX = "_balance";
	private static final String CREDIT_LIMIT_SUFIX = "_creditLimit";
	private static final String FIXED_VALIDITY_DATE = "_fixedValidityDate";
	private static final String FIXED_START_DATE = "_fixedStartDate";
	private static final String FEATURES_SUFIX = "_features";
	private static final String PRIORITY_LEVEL_SUFIX = "_priorityLevel";
	private static final String VALIDITY_STARTS = "_validityStarts";

	/**
	 * Processes the given delegate context to manage refill banks for a subscriber.
	 * This method iterates through the banks in the context, applies business
	 * logic, and returns a list of processed banks. It can throw custom exceptions
	 * if issues are encountered during processing.
	 *
	 * @param ctx The delegate context containing the refill banks to be processed.
	 * @return A list of RefillBank objects that have been processed according to
	 *         business rules.
	 * @throws AlepoRollBackException If a rollback is required during processing
	 *                                due to business constraints.
	 * @throws AlepoCustomException   If a custom business logic error occurs during
	 *                                processing.
	 *
	 * @AIGeneratedComment.
	 */
	public static List<RefillBank> processContext(DelegateContext ctx)
			throws AlepoRollBackException, AlepoCustomException {
		DelegateResponse response = SubscriberUtil.addSubscriberInContext(ctx);
		if (response.getStatusCode() != 0l) {
			throw new AlepoCustomException(ctx.getOperationCode(), response.getStatusKey(),
					response.getStatusMessage());
		}
		Map<String, Object> ctxRequestMap = ctx.getKeyparamMap();
		List<RefillBank> refillBanks = new ArrayList<RefillBank>();
		for (Entry<String, Object> entry : ctxRequestMap.entrySet()) {
			if (PostCreditLineUtil.containsBankName(entry)) {
				RefillBank refillBank = new RefillBank();
				String bankName = StringUtils.replace(entry.getKey(), BANK_PREFIX, "");
				refillBank.setBankName(bankName);
				checkForUnlimitedBank(refillBank, entry, ctx);
				processBankValidity(refillBank, ctx);
				refillBank.setCreditLimit(getCreditLimit(bankName, ctx));
				refillBank.setFeatures(getFeatures(bankName, ctx));
				refillBank.setPriorityLevel(getPriorityLevel(bankName, ctx));
				refillBank.setPcOfferName(getPcOfferName(bankName, ctx));
				refillBanks.add(refillBank);
			}
		}
		if (refillBanks.size() == 0) {
			throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING,
					BANK_PREFIX);
		}
		return refillBanks;
	}

	/**
	 * Validates the validity of the given RefillBank object within the context.
	 * This involves checking if the bank is still valid for refills and has not
	 * expired. If the bank is found to be invalid, an exception is thrown.
	 *
	 * @param refillBank The RefillBank to be validated.
	 * @param ctx        The delegate context that contains information about the
	 *                   bank's validity.
	 * @throws AlepoRollBackException If the bank is determined to be invalid.
	 *
	 * @AIGeneratedComment.
	 */
	private static void processBankValidity(RefillBank refillBank, DelegateContext ctx) throws AlepoRollBackException {
		String validityStarts = (String) ctx.getValue(refillBank.getBankName() + VALIDITY_STARTS);
		if (validityStarts != null && "dynamic".equalsIgnoreCase(validityStarts)) {
			String durationAndDurationUint = (String) ctx.getValue(refillBank.getBankName() + VALIDITY_SUFIX);
			if (durationAndDurationUint != null) {
				String durations[] = durationAndDurationUint.split(" ");
				if (durations.length == 2) {
					refillBank.setValidityDays(Integer.parseInt(durations[0]));
					return;
				}
			}
		}
		String durationAndDurationUint = (String) ctx.getValue(refillBank.getBankName() + VALIDITY_SUFIX);
		if (durationAndDurationUint != null) {
			String durations[] = durationAndDurationUint.split(" ");
			if (durations.length == 2) {
				refillBank.setValidity(Long.parseLong(durations[0]));
				refillBank.setValidityUnit(durations[1]);
				return;
			}
		}
		// Check for fixed start date
		if (ctx.containsKey(refillBank.getBankName() + FIXED_START_DATE)) {
			logger.debug(
					"Fixed validity date passed in the request , it will override the validity duration parameters");
			String fixedStart = StringPool.BLANK;
			try {
				fixedStart = (String) ctx.getValue(refillBank.getBankName() + FIXED_START_DATE);
				Date fixedStartDate = AjaxHelper.parseDate(fixedStart);
				refillBank.setFixedStartDate(fixedStartDate);
			} catch (ParseException e) {
				throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INVALID_DATE_FORMAT, fixedStart);
			}
		}
		// Check for fixed validity date
		if (ctx.containsKey(refillBank.getBankName() + FIXED_VALIDITY_DATE)) {
			logger.debug(
					"Fixed validity date passed in the request , it will override the validity duration parameters");
			String fixedValidity = StringPool.BLANK;
			try {
				fixedValidity = (String) ctx.getValue(refillBank.getBankName() + FIXED_VALIDITY_DATE);
				Date fixedValidityDate = AjaxHelper.parseDate(fixedValidity);
				refillBank.setFixedValidityDate(fixedValidityDate);
				return;
			} catch (ParseException e) {
				throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INVALID_DATE_FORMAT, fixedValidity);
			}
		}
		// If no valid validity parameters found
		if (durationAndDurationUint != null) {
			throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INVALID_VALIDITY,
					durationAndDurationUint);
		} else {
			throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, "validity");
		}
	}

    /**
     * Checks if the provided RefillBank object represents an 'unlimited' bank and applies
     * the necessary logic. This method throws an exception if the bank should not be
     * processed due to its 'unlimited' status.
     *
     * @param refillBank The RefillBank object to check for the 'unlimited' status.
     * @param entry An entry containing additional data that may influence the check.
     * @param ctx The delegate context that might contain relevant data for the check.
     * @throws AlepoRollBackException If the bank is 'unlimited' and should not be
     *             processed.
     *
     * @AIGeneratedComment.
     */
    private static void checkForUnlimitedBank(RefillBank refillBank, Entry<String, Object> entry, DelegateContext ctx) throws AlepoRollBackException
    {
        String isUnlimited = ContextHelperUtil.getString(entry.getValue());
        if (StringUtils.isBlank(isUnlimited))
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_EMPTY_UNLIMITED_VALUE);
        }
        else
        {
            if (isUnlimited.equalsIgnoreCase("1") || isUnlimited.equalsIgnoreCase("0"))
            {
                refillBank.setIsUnlimited(GetterUtil.getInteger(isUnlimited));
                boolean isunlimited = GetterUtil.getBoolean(isUnlimited);
                if (!isunlimited)
                {
                    refillBank.setBalance(getBalance(refillBank.getBankName(), ctx));
                }
            }
            else
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INVALID_UNLIMITED_VALUE);
            }
        }
    }


    /**
     * Obtains the credit limit for a specified bank from the delegate context. This limit
     * is the maximum amount of credit that the bank is willing to extend and is stored in
     * the context.
     *
     * @param bankName The name of the bank for which the credit limit is required.
     * @param ctx The delegate context containing the credit limit information.
     * @return The credit limit for the bank, or 0.0 if no limit is set.
     *
     * @AIGeneratedComment.
     */
    private static double getCreditLimit(String bankName, DelegateContext ctx)
    {
        return GetterUtil.getDouble(String.valueOf(ctx.getValue(bankName + CREDIT_LIMIT_SUFIX)));
    }


    /**
     * Retrieves the current balance for the specified bank from the delegate context. The
     * balance is obtained from the context's data store and it represents the amount of
     * funds available.
     *
     * @param bankName The name of the bank whose balance is being queried.
     * @param ctx The delegate context that holds the bank balance information.
     * @return The balance amount for the specified bank, or 0.0 if the bank's balance is
     *         not found.
     *
     * @AIGeneratedComment.
     */
    private static double getBalance(String bankName, DelegateContext ctx)
    {
        return GetterUtil.getDouble(String.valueOf(ctx.getValue(bankName + BALANCE_SUFIX)));
    }


    /**
     * Retrieves a string containing the features available for the specified bank within
     * the given context. The features are typically specific to the bank and are fetched
     * from the context's data store.
     *
     * @param bankName The name of the bank for which features are to be retrieved.
     * @param ctx The delegate context containing the data store with bank features.
     * @return A string representing the bank's features, or an empty string if no
     *         features are found.
     *
     * @AIGeneratedComment.
     */
    private static String getFeatures(String bankName, DelegateContext ctx)
    {
        return GetterUtil.getString(ctx.getValue(bankName + FEATURES_SUFIX, "").toString());
    }
	/**
	 * Retrieves the priority level for the specified bank from the delegate
	 * context.
	 *
	 * @param bankName The name of the bank for which the priority level is
	 *                 required.
	 * @param ctx      The delegate context containing the priority level
	 *                 information.
	 * @return The priority level for the bank, or 0 if not set.
	 */
	private static int getPriorityLevel(String bankName, DelegateContext ctx) {
		return GetterUtil.getInteger(String.valueOf(ctx.getValue(bankName + PRIORITY_LEVEL_SUFIX)));
	}

	/**
	 * Retrieves the promotional offer name for the specified bank from the delegate
	 * context.
	 *
	 * @param bankName The name of the bank for which the promotional offer name is
	 *                 required.
	 * @param ctx      The delegate context containing the promotional offer name
	 *                 information.
	 * @return The promotional offer name for the bank, or an empty string if not
	 *         set.
	 */
	private static String getPcOfferName(String bankName, DelegateContext ctx) {
		return GetterUtil.getString(ctx.getValue("pcOfferName", "").toString());
	}
}