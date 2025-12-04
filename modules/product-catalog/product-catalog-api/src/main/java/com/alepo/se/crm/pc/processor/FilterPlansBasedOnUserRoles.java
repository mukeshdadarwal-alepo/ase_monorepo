package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * This class is responsible for filtering plans based on user roles. It extends the
 * RequestProcessorAbstract class and provides functionality to process requests that
 * involve determining which plans a user is allowed to access according to their roles.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class FilterPlansBasedOnUserRoles extends RequestProcessorAbstract
{

    private static final Log logger_ = LogFactoryUtil.getLog(FilterPlansBasedOnUserRoles.class.getName());

    /**
     * Constructor for FilterPlansBasedOnUserRoles. Initializes the object and throws an
     * AlepoCustomException if an error occurs during initialization.
     *
     * @throws AlepoCustomException If an initialization error occurs.
     *
     * @AIGeneratedComment.
     */
    public FilterPlansBasedOnUserRoles() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and filters plans based on user roles. This method
     * is the core of the class functionality, where it uses the context to determine
     * which plans are accessible to the user.
     *
     * @param ctx The DelegateContext containing information about the request and user
     *            roles.
     * @return A DelegateResponse with the filtered plans based on user roles.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return getUsageChargeList(ctx);
    }


    /**
     * Retrieves a list of usage charges based on the provided context. This method
     * queries the system for usage charges applicable to the current context and
     * encapsulates the result within a DelegateResponse.
     *
     * @param ctx The DelegateContext containing information relevant to the request.
     * @return A DelegateResponse containing the usage charge list.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse getUsageChargeList(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String planTag = ctx.containsKey("planTag") ? String.valueOf(ctx.getValue("planTag")) : StringPool.BLANK;
        try
        {
            if (ctx.containsKey("rowMap"))
            {
                /**
                 * Initializes a new ArrayList to store maps of string key-value pairs.
                 * Each map in the list mapObj represents a set of attributes or
                 * parameters associated with an object.
                 *
                 * @AIGeneratedComment.
                 */
                List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
                Map<String, String>[] maps = (Map<String, String>[]) ctx.getValue("rowMap");
                User user = ctx.getUser();
                /**
                 * Initializes a new ArrayList to store plan identifiers. The planList is
                 * used to collect and manage a list of plan IDs that will be processed or
                 * filtered.
                 *
                 * @AIGeneratedComment.
                 */
                List<String> planList = new ArrayList<>();
                List<Role> userRoles = user.getRoles();
                logger_.debug("Product List size before adding filter : " + maps.length);
                for (int i = 0; i < maps.length; i++)
                {
                    /**
                     * Initializes a new HashMap to store parameters as key-value pairs.
                     * The parameterMap is used to hold various parameters that may be
                     * required throughout the processing.
                     *
                     * @AIGeneratedComment.
                     */
                    Map<String, String> parameterMap = new HashMap<String, String>();
                    Map<String, String> tempMap = maps[i];
                    String planRoles = tempMap.get("planRoles");
                    String planName = tempMap.get("planName");
                    long productIndex = Long.parseLong(tempMap.get("planIndex"));
                    String planTags = TagsAndTokensLocalServiceUtil.getTag(productIndex, Plan.class);
                    // Determine if the plan is location-specific based on the plan's
                    // locationIndex from locationplanmappings table
                    // If planLocationIndex is "0" or null, it's not location-specific
                    // (All locations)
                    // Otherwise, it's location-specific (e.g., "3" for Pune, "4" for
                    // Mumbai)
                    String planLocationIndex = tempMap.get("planLocationIndex");
                    String isLocationSpecific = "false";
                    if (planLocationIndex != null && !planLocationIndex.equals("0") && !planLocationIndex.trim().isEmpty())
                    {
                        isLocationSpecific = "true";
                    }
                    if (isProductAllowedBasedOnUserRole(planRoles, planName, userRoles) && isProductAllowedBasedOnTags(planTags, planTag)
                            && !planList.contains(tempMap.get("planIndex")))
                    {
                        parameterMap.put("planIndex", tempMap.get("planIndex"));
                        parameterMap.put("planName", tempMap.get("planName"));
                        parameterMap.put("description", tempMap.get("description"));
                        parameterMap.put("affiliateIndex", tempMap.get("affiliateIndex"));
                        parameterMap.put("customInfo1", tempMap.get("customInfo1"));
                        parameterMap.put("customInfo2", tempMap.get("customInfo2"));
                        parameterMap.put("customInfo3", tempMap.get("customInfo3"));
                        parameterMap.put("customInfo4", tempMap.get("customInfo4"));
                        parameterMap.put("flatDiscount", tempMap.get("fixedDiscount"));
                        parameterMap.put("percentDiscount", tempMap.get("percentDiscount"));
                        parameterMap.put("discountPolicyName", tempMap.get("discountPolicyName"));
                        parameterMap.put("discountPolicyDescription", tempMap.get("discountPolicyDescription"));
                        // Add the computed isLocationSpecific value
                        parameterMap.put("isLocationSpecific", isLocationSpecific);
                        if (!planTags.isEmpty())
                        {
                            parameterMap.put("tags", planTags);
                        }
                        if (tempMap.containsKey("autoApprove"))
                        {
                            parameterMap.put("autoApprove", "0".equals(tempMap.get("autoApprove")) ? "false" : "true");
                        }
                        mapObj.add(parameterMap);
                        planList.add(tempMap.get("planIndex"));
                    }
                }
                logger_.debug("Final product list count : " + mapObj.size());
                response.setValue("rowMap", mapObj.toArray(new Map[mapObj.size()]));
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
            }
        }
        catch (Exception e)
        {
            logger_.error("Error occurred .." + e);
        }
        return response;
    }


    /**
     * Checks if a product is allowed for a user based on the user's roles. This method
     * compares the roles assigned to the user with the allowed roles for the product.
     *
     * @param allowedRoles A comma-separated string of roles that are permitted to access
     *            the product.
     * @param productName The name of the product to check access for.
     * @param userRolesList A list of roles assigned to the user.
     * @return True if the user has at least one role that is allowed to access the
     *         product, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean isProductAllowedBasedOnUserRole(String allowedRoles, String productName, List<Role> userRolesList)
    {
        if (StringUtils.isEmpty(allowedRoles))
        {
            logger_.debug("All roles are allowed for product: " + productName);
            return true;
        }
        String[] allowedRolesArray = StringUtils.split(allowedRoles.toLowerCase(), ",");
        for (Role userRole : userRolesList)
        {
            List<String> allowedRoleList = Arrays.asList(allowedRolesArray);
            if (userRole.getName().equalsIgnoreCase("Administrator"))
            {
                logger_.debug("user is Administrator and is allowed to access All Plans");
                return true;
            }
            if (allowedRoleList.contains(userRole.getName().toLowerCase()))
            {
                return true;
            }
        }
        logger_.info("Product: " + productName + " NOT allowed as in DOES NOT matches user roles: " + userRolesList);
        return false;
    }


    /**
     * Determines if a product is allowed based on the tags associated with it. This
     * method checks if the specified planTag is present within the planTags string.
     *
     * @param planTags A comma-separated string of tags associated with a plan.
     * @param planTag The tag to check for within the planTags.
     * @return True if the planTag is found within the planTags, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean isProductAllowedBasedOnTags(String planTags, String planTag)
    {
        if (StringUtils.isEmpty(planTag))
        {
            return true;
        }
        else if (StringUtils.isEmpty(planTags))
        {
            return false;
        }
        StringTokenizer tags = new StringTokenizer(planTags, ",");
        while (tags.hasMoreTokens())
        {
            if (tags.nextToken().equalsIgnoreCase(planTag))
            {
                return true;
            }
        }
        return false;
    }
}
