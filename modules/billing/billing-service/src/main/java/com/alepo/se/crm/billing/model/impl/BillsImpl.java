package com.alepo.se.crm.billing.model.impl;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.DateParserHelper;

import java.text.DecimalFormat;
import java.util.Map;


/**
 * BillsImpl provides the implementation of the BillsBaseImpl class. This class handles
 * the creation and management of bill records, including formatting of bill totals and
 * dates.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class BillsImpl extends BillsBaseImpl
{

    /**
     * DecimalFormat instance for formatting currency values. It is initialized with the
     * currency format retrieved from the system's constants map.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    private DecimalFormat df = new DecimalFormat(constantsMap.get("currencyFormat"));
    private String currencySymbol = constantsMap.get("CurrencySymbol");


    /**
     * Retrieves a string representation of the bill's creation date. The format for the
     * date string is determined by the system's locale-specific date format settings.
     *
     * @return A formatted string representing the creation date of the bill.
     *
     * @AIGeneratedComment.
     */
    public String getCreateDateString()
    {
        if (super.getCreateDate() != null)
        {
            return DateParserHelper.getInstance().getFormattedDateTime(super.getCreateDate());
        }
        return "";
    }


    /**
     * Retrieves a string representation of the total bill amount. The total amount is
     * formatted according to the currency format specified in the system's constants map.
     *
     * @return A formatted string representing the total bill amount.
     *
     * @AIGeneratedComment.
     */
    public String getTotalString()
    {
        return currencySymbol + " " + df.format(getTotal());
    }
}
