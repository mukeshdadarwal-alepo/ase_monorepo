// Define package and import required classes
package com.alepo.se.crm.pc.constants;

import java.util.HashMap;
import java.util.Map;


/**
 * Provides constant values and utility methods related to fee categories. This class
 * includes mappings and retrieval methods for fee category names and default type
 * indexes.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
// Final class FeeCategoryConstants so it cannot be subclassed
public final class FeeCategoryConstants
{

    /**
     * Defines the possible fee categories within the system. Each fee category is
     * associated with a unique identifier and has a name and default type index.
     *
     * @AIGeneratedComment.
     *
     * @author jitendra.jaware
     */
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


        /**
         * Returns the category ID of this fee category instance.
         *
         * @return The category ID of the fee category.
         *
         * @AIGeneratedComment.
         */
        // Getter methods to access the properties
        public int getCategory()
        {
            return category;
        }


        /**
         * Returns the name of this fee category instance.
         *
         * @return The name of the fee category.
         *
         * @AIGeneratedComment.
         */
        public String getName()
        {
            return name;
        }


        /**
         * Retrieves the default type index for this fee category instance.
         *
         * @return The default type index of this fee category.
         *
         * @AIGeneratedComment.
         */
        public long getDefaultTypeIndex()
        {
            return defaultTypeIndex;
        }
    }

    /**
     * A map that holds the association between fee category IDs and their corresponding
     * FeeCategory objects.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the FeeCategory object based on the fee category ID.
     *
     * @param feeCategoryId The unique identifier of the fee category.
     * @return The FeeCategory object corresponding to the identifier, or null if not
     *         found.
     *
     * @AIGeneratedComment.
     */
    // Method to get the FeeCategory based on the passed categoryId
    private static FeeCategory getFeeCategory(int feeCategoryId)
    {
        return FEECATEGORYMAP.get(feeCategoryId);
    }


    /**
     * Gets the name associated with the specified fee category.
     *
     * @param feeCategory The fee category for which the name is requested.
     * @return The name of the fee category, or null if the category does not exist.
     *
     * @AIGeneratedComment.
     */
    // Returns the name of a FeeCategory for the given category id
    public static String getNameForFeeCategory(int feeCategory)
    {
        FeeCategory category = getFeeCategory(feeCategory);
        return (category != null) ? category.getName() : "";
    }


    /**
     * Retrieves the default type index for a given fee category.
     *
     * @param feeCategory The fee category for which the default type index is requested.
     * @return The default type index associated with the specified fee category.
     *
     * @AIGeneratedComment.
     */
    // Returns the defaultTypeIndex of a FeeCategory for the given category id
    public static long getDefaultTypeIndexForFeeCategory(int feeCategory)
    {
        FeeCategory category = getFeeCategory(feeCategory);
        return (category != null) ? category.getDefaultTypeIndex() : 0;
    }
}
