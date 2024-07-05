package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.pc.model.DiscountPolicies;
import com.alepo.se.crm.pc.service.DiscountPoliciesLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;

import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.osgi.service.component.annotations.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.LinkedCaseInsensitiveMap;


/**
 * The GetPromotionalDetailsProcessor class processes requests to retrieve promotional
 * details.
 *
 * It extends RequestProcessorAbstract, inheriting the ability to process various types of
 * requests related to promotions. The class is responsible for orchestrating the flow of
 * data and handling business logic associated with promotional details retrieval.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GetPromotionalDetailsProcessor extends RequestProcessorAbstract
{

    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /**
     * Constructor for GetPromotionalDetailsProcessor. Initializes the processor and
     * throws an AlepoCustomException if initialization fails.
     *
     * @throws AlepoCustomException if there is an error during the initialization
     *             process.
     *
     * @AIGeneratedComment.
     */
    public GetPromotionalDetailsProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request encapsulated by the DelegateContext. This method is
     * a core part of the request handling logic, responsible for processing the context
     * and generating an appropriate response.
     *
     * @param ctx The delegate context representing the incoming request.
     * @return The DelegateResponse resulting from processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return processResponse(ctx);
    }


    /**
     * Processes the delegate context and constructs a response object. This method is
     * responsible for handling the logic to create a DelegateResponse based on the data
     * present in the DelegateContext.
     *
     * @param ctx The delegate context containing the data to be processed.
     * @return The constructed DelegateResponse object.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse processResponse(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        /**
         * Creates a new HashMap to store the response data with string keys and object
         * values. This map is used to accumulate data that will be part of the final
         * response.
         *
         * @AIGeneratedComment.
         */
        Set<Integer> configKeySet = new HashSet<>();
        Map<String, Object> responseMap = new HashMap<String, Object>();
        try
        {
            if (ctx.getValue("discountType") == null && ctx.getValue("discountTypeName") == null)
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "discountType or discountTypeName");
                return response;
            }
            Map<String, String> configuration = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "Discounts");
            configKeySet.addAll(getConfigKeyBasedOnPromotionType(ctx, configuration));
            String discountType = (String) ctx.getValue("discountType");
            if (StringUtils.isNotBlank(discountType))
            {
                String[] type = discountType.split(",");
                for (String typeInString : type)
                    if (NumberUtils.isNumber(typeInString))
                    {
                        configKeySet.add(Integer.valueOf(typeInString));
                    }
            }
            if (CollectionUtils.isEmpty(configKeySet))
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
                return response;
            }
            DynamicQuery query = DiscountPoliciesLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("active").eq(Boolean.TRUE))
                    .add(PropertyFactoryUtil.forName("type").in(configKeySet));
            List<DiscountPolicies> result = (List) DiscountPoliciesLocalServiceUtil.dynamicQuery(query);
            if (CollectionUtils.isEmpty(result))
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
                return response;
            }
            /**
             * Initializes an array of maps to hold the rows of data with a size
             * corresponding to the result set. Each map in the array represents a single
             * row with string keys and values.
             *
             * @AIGeneratedComment.
             */
            int i = 0;
            Map<String, String>[] rowMap = new Map[result.size()];
            for (DiscountPolicies discountPolicies : result)
            {
                // TODO: To case insensitive
                Map tempMap = new LinkedCaseInsensitiveMap<>(result.size()); // CollectionFactory.createLinkedCaseInsensitiveMapIfPossible(result.size());
                tempMap.put("discountPolicyIndex", discountPolicies.getDiscountPolicyIndex());
                tempMap.put("discountPolicyName", discountPolicies.getDiscountPolicyName());
                tempMap.put("discountPolicyType", configuration.get(String.valueOf(discountPolicies.getType())));
                tempMap.put("discountPolicyDescription", discountPolicies.getDescription());
                rowMap[i++] = tempMap;
            }
            responseMap.put("rowMap", rowMap);
            response.putKeyparamMap(responseMap);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            logger_.debug("error in fetching promotional details::" + e.getMessage());
        }
        return response;
    }


    /**
     * Retrieves a set of configuration keys based on the promotion type defined in the
     * context. This method uses the given configuration map to determine which keys are
     * relevant for the current promotion type and returns them as a set.
     *
     * @param ctx The delegate context containing the promotion type information.
     * @param configuration The map of configuration settings to filter the relevant keys.
     * @return A set of integers representing the configuration keys relevant to the
     *         promotion type.
     * @throws SystemException if there is an error processing the promotion type or
     *             configuration.
     *
     * @AIGeneratedComment.
     */
    private Set<Integer> getConfigKeyBasedOnPromotionType(DelegateContext ctx, Map<String, String> configuration) throws SystemException
    {
        Set<Integer> configKey = new HashSet<>();
        String discountPolicy = (String) ctx.getValue("discountTypeName");
        if (StringUtils.isBlank(discountPolicy))
        {
            return configKey;
        }
        List<String> discountPolicyNamesList = Arrays.asList(discountPolicy.split(","));
        for (Entry<String, String> map : configuration.entrySet())
        {
            discountPolicyNamesList.stream().forEach(dPolicy -> {
                if (dPolicy.trim().equalsIgnoreCase(map.getValue()))
                {
                    configKey.add(Integer.parseInt(map.getKey()));
                }
            });
        }
        return configKey;
    }
}
