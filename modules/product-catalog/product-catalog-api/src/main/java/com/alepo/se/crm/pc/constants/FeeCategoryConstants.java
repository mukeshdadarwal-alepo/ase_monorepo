/*
 * Alepo Copyright
 */
// Define package and import required classes
package com.alepo.se.crm.pc.constants;

import java.util.HashMap;
import java.util.Map;


// Final class FeeCategoryConstants so it cannot be subclassed
public final class FeeCategoryConstants
{

    // Enumeration for Fee Categories with associated properties
    public enum FeeCategory {
        SERVICE_PERIOD_FEE(1, "periodFees", 10), SERVICE_SETUP_FEE(2, "setUpFees", 11), DEPOSIT_FEE(3, "depositFees", 18), REACTIVATION_FEE(4,
                "reactivationFees", 19);

        private final int category;
        private final String name;
        private final long defaultTypeIndex;


        // Enum constructor to initialize the properties
        FeeCategory(int category, String name, long defaultTypeIndex)
        {
            this.category = category;
            this.name = name;
            this.defaultTypeIndex = defaultTypeIndex;
        }


        // Getter methods to access the properties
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
            return defaultTypeIndex;
        }
    }

    // Map to hold the relation between categoryId and FeeCategory
    private static final Map<Integer, FeeCategory> FEECATEGORYMAP = new HashMap<>();
    // Populating map with FeeCategory enumeration's
    static
    {
        for (FeeCategory category : FeeCategory.values())
        {
            FEECATEGORYMAP.put(category.getCategory(), category);
        }
    }


    // Method to get the FeeCategory based on the passed categoryId
    private static FeeCategory getFeeCategory(int feeCategoryId)
    {
        return FEECATEGORYMAP.get(feeCategoryId);
    }


    // Returns the name of a FeeCategory for the given category id
    public static String getNameForFeeCategory(int feeCategory)
    {
        FeeCategory category = getFeeCategory(feeCategory);
        return (category != null) ? category.getName() : "";
    }


    // Returns the defaultTypeIndex of a FeeCategory for the given category id
    public static long getDefaultTypeIndexForFeeCategory(int feeCategory)
    {
        FeeCategory category = getFeeCategory(feeCategory);
        return (category != null) ? category.getDefaultTypeIndex() : 0;
    }
}
