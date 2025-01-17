package com.alepo.se.crm.pc.constants;

import com.alepo.se.crm.pc.model.FeesType;
import com.alepo.se.crm.pc.service.FeesTypeLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


/**
 * Provides constant values and utility methods related to fee categories in a
 * multi-tenant environment.
 */
public final class FeeCategoryConstants
{

    private static final Log logger = LogFactoryUtil.getLog(FeeCategoryConstants.class);
    // Cache to store company-specific fee mappings
    private static final ConcurrentHashMap<Long, Map<Integer, FeeCategory>> COMPANY_FEE_MAPS = new ConcurrentHashMap<>();

    /**
     * Enum defining the fee categories supported by the system
     */
    public enum FeeCategory {
        SERVICE_PERIOD_FEE(1, "periodFees"), SERVICE_SETUP_FEE(2, "setUpFees"), DEPOSIT_FEE(3, "depositFees"), REACTIVATION_FEE(4,
                "reactivationFees");

        private final int category;
        private final String name;


        FeeCategory(int category, String name)
        {
            this.category = category;
            this.name = name;
        }


        public int getCategory()
        {
            return category;
        }


        public String getName()
        {
            return name;
        }


        public long getDefaultTypeIndex()
        {
            try
            {
                return getDefaultTypeIndexForFeeCategory(category);
            }
            catch (SystemException | PortalException e)
            {
                logger.error("Error occcured while fetching the Fees Type Index by category : " + category, e);
            }
            return 0;
        }
    }


    /**
     * Gets the default type index for a fee category in a specific company.
     * 
     * @param feeCategory The fee category
     * @return The default type index for the fee category in the specified company
     */
    public static long getDefaultTypeIndexForFeeCategory(int feeCategory) throws PortalException, SystemException
    {
        try
        {
            // Query the feestype table to get the appropriate fee type for this category
            // and company
            List<FeesType> feeCategoryList = FeesTypeLocalServiceUtil.findByFeeCategory(feeCategory);
            FeesType feesType = feeCategoryList.get(0);
            return feesType != null ? feesType.getFeeTypeIndex() : 0;
        }
        catch (Exception e)
        {
            logger.error("Error getting default type index for category " + feeCategory, e);
            return 0;
        }
    }


    /**
     * Gets the name associated with the specified fee category.
     * 
     * @param feeCategory The fee category ID
     * @return The name of the fee category
     */
    public static String getNameForFeeCategory(int feeCategory)
    {
        for (FeeCategory category : FeeCategory.values())
        {
            if (category.getCategory() == feeCategory)
            {
                return category.getName();
            }
        }
        return "";
    }


    /**
     * Clears the company-specific fee category cache. Should be called when fee types are
     * updated.
     * 
     * @param companyId The company ID whose cache should be cleared
     */
    public static void clearCache(long companyId)
    {
        COMPANY_FEE_MAPS.remove(companyId);
    }


    /**
     * Gets the FeeCategory enum instance for a given category ID
     */
    private static FeeCategory getFeeCategory(int feeCategoryId)
    {
        for (FeeCategory category : FeeCategory.values())
        {
            if (category.getCategory() == feeCategoryId)
            {
                return category;
            }
        }
        return null;
    }
}