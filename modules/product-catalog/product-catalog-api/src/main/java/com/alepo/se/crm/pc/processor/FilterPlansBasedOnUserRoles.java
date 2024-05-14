package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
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


@Component(service = RequestProcessorAbstract.class)
public class FilterPlansBasedOnUserRoles extends RequestProcessorAbstract
{

    private static final Log logger_ = LogFactoryUtil.getLog(FilterPlansBasedOnUserRoles.class.getName());


    public FilterPlansBasedOnUserRoles() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return getUsageChargeList(ctx);
    }


    private DelegateResponse getUsageChargeList(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String planTag = ctx.containsKey("planTag") ? String.valueOf(ctx.getValue("planTag")) : StringPool.BLANK;
        try
        {
            if (ctx.containsKey("rowMap"))
            {
                List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
                Map<String, String>[] maps = (Map<String, String>[]) ctx.getValue("rowMap");
                User user = ctx.getUser();
                List<Role> userRoles = user.getRoles();
                List<String> planList = new ArrayList<>();
                logger_.debug("Product List size before adding filter : " + maps.length);
                for (int i = 0; i < maps.length; i++)
                {
                    Map<String, String> parameterMap = new HashMap<String, String>();
                    Map<String, String> tempMap = maps[i];
                    String planRoles = tempMap.get("planRoles");
                    String planName = tempMap.get("planName");
                    long productIndex = Long.parseLong(tempMap.get("planIndex"));
                    String planTags = TagsAndTokensLocalServiceUtil.getTag(productIndex, Plan.class);
                    if (isProductAllowedBasedOnUserRole(planRoles, planName, userRoles) && isProductAllowedBasedOnTags(planTags, planTag)
                            && !planList.contains(tempMap.get("planIndex")))
                    {
                        parameterMap.put("planIndex", tempMap.get("planIndex"));
                        parameterMap.put("planName", tempMap.get("planName"));
                        parameterMap.put("description", tempMap.get("description"));
                        parameterMap.put("affiliateIndex", tempMap.get("affiliateIndex"));
                        if (!planTags.isEmpty())
                        {
                            parameterMap.put("tags", planTags);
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
