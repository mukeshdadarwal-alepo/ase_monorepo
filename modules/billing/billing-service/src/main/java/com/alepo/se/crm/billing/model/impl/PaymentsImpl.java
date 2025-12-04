package com.alepo.se.crm.billing.model.impl;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.DateParserHelper;

import java.text.DecimalFormat;
import java.util.Map;


/**
 * The PaymentsImpl class provides an implementation for handling payment-related
 * operations. It extends PaymentsBaseImpl to inherit base functionality and may override
 * some methods to provide specific implementations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class PaymentsImpl extends PaymentsBaseImpl
{

    protected Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    /**
     * The 'df' field holds a DecimalFormat instance initialized with a currency format
     * pattern obtained from 'constantsMap'. It is used to format numerical values into a
     * locale-specific currency string.
     *
     * @AIGeneratedComment.
     */
    protected String currencySymbol = constantsMap.get("CurrencySymbol");
    protected DecimalFormat df = new DecimalFormat(constantsMap.get("currencyFormat"));


    /**
     * Retrieves the creation date of the payment as a formatted string. The formatting
     * details are encapsulated within the method and depend on the implementation.
     *
     * @return The creation date of the payment in a String format.
     *
     * @AIGeneratedComment.
     */
    public String getCreateDateString()
    {
        if (getCreateDate() != null)
        {
            return DateParserHelper.getInstance().getFormattedDateTime(getCreateDate());
        }
        return "";
    }


    /**
     * Retrieves a string representation of the payment amount formatted according to the
     * currency format. The actual number formatting is performed by the DecimalFormat
     * instance 'df' which is initialized with a currency format pattern.
     *
     * @return The formatted amount string.
     *
     * @AIGeneratedComment.
     */
    public String getAmountString()
    {
        return currencySymbol + " " + df.format(super.getAmount());
    }
}
