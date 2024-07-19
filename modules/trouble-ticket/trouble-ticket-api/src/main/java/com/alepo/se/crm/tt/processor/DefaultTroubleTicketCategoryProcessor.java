package com.alepo.se.crm.tt.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.tt.model.TroubleTicketCategory;
import com.alepo.se.crm.tt.model.TroubleTicketSubcategory;
import com.alepo.se.crm.tt.service.TroubleTicketCategoryLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketSubcategoryLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

import org.json.JSONException;
import org.json.JSONObject;
import org.osgi.service.component.annotations.Component;


/**
 * The DefaultTroubleTicketCategoryProcessor class extends RequestProcessorAbstract to
 * provide specific implementations for trouble ticket category processing. This class is
 * responsible for managing the categorization of trouble tickets, including fetching and
 * mapping categories based on predefined rules or configurations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class DefaultTroubleTicketCategoryProcessor extends RequestProcessorAbstract
{

    private static Log logger_ = LogFactoryUtil.getLog(DefaultTroubleTicketCategoryProcessor.class);
    /**
     * Holds the default value mappings for ticket categories. The TreeMap is initialized
     * with case-insensitive ordering to ensure that category lookups are not affected by
     * case differences.
     *
     * @AIGeneratedComment.
     */
    Map<String, String> defaultValueMappings = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);


    /**
     * Constructor for DefaultTroubleTicketCategoryProcessor. Initializes the processor
     * with the given configuration parameter, potentially loading additional settings or
     * resources needed.
     *
     * @param configurationParam The configuration parameter used for processor setup.
     * @throws AlepoCustomException if there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public DefaultTroubleTicketCategoryProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        createValueMapping();
    }


    /**
     * Initializes the value mapping for ticket categories. This method sets up the
     * default mappings used to translate ticket categories from one format to another.
     *
     * @throws AlepoCustomException if there is an error initializing the value mappings.
     *
     * @AIGeneratedComment.
     */
    private void createValueMapping() throws AlepoCustomException
    {
        try
        {
            JSONObject object = new JSONObject(getConfigurationParamName());
            Iterator<String> keysItr = object.keys();
            while (keysItr.hasNext())
            {
                String key = keysItr.next();
                String value = String.valueOf(object.get(key));
                defaultValueMappings.put(key, value);
            }
        }
        catch (JSONException e)
        {
            throw new AlepoCustomException(BasicErrorCodes.KEY_PRINTMESSAGE, e.getMessage(), e);
        }
    }


    /**
     * Processes the incoming request and generates a response. This method serves as the
     * primary entry point for handling ticket requests and applies business logic to
     * produce the appropriate outcome.
     *
     * @param ctx The delegate context containing the request data.
     * @return A DelegateResponse object representing the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            for (Map.Entry<String, String> entry : defaultValueMappings.entrySet())
            {
                if (!ctx.containsKey(entry.getKey()))
                {
                    ctx.setValue(entry.getKey(), entry.getValue());
                }
            }
            fetchWhatsAppTicketCategory(ctx);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoCustomException ae)
        {
            response.setStatus(ae);
        }
        return response;
    }


    /**
     * Fetches the WhatsApp ticket category from the delegate context. This method
     * attempts to retrieve category data specific to WhatsApp tickets and populates the
     * context with this information.
     *
     * @param ctx The delegate context containing the ticket information.
     * @throws AlepoCustomException if there is an error fetching the category data.
     *
     * @AIGeneratedComment.
     */
    private void fetchWhatsAppTicketCategory(DelegateContext ctx) throws AlepoCustomException
    {
        try
        {
            long TTCategoryIndex = 0;
            long TTSubcategoryIndex = 0;
            if (ctx.containsKey("TTCategoryIndex"))
            {
                TTCategoryIndex = GetterUtil.getLong(ctx.getValue("TTCategoryIndex").toString(), 0);
                TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategory(TTCategoryIndex);
            }
            else
            {
                TroubleTicketCategory troubleTicketCategory = TroubleTicketCategoryLocalServiceUtil
                        .getTroubleTicketCategory(ctx.getValue("TTCategoryName").toString());
                if (troubleTicketCategory != null)
                {
                    TTCategoryIndex = troubleTicketCategory.getTtCategoryIndex();
                    ctx.setValue("TTCategoryIndex", TTCategoryIndex);
                }
                else
                    throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_FAILED_TO_CONVERT_COLMUN);
            }
            if (ctx.containsKey("TTSubcategoryIndex"))
            {
                TTSubcategoryIndex = GetterUtil.getLong(ctx.getValue("TTSubcategoryIndex").toString(), 0);
                TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategory(TTSubcategoryIndex);
            }
            else
            {
                TroubleTicketSubcategory troubleTicketSubcategory = TroubleTicketSubcategoryLocalServiceUtil
                        .getTroubleTicketSubcategory(ctx.getValue("TTSubcategoryName").toString());
                if (troubleTicketSubcategory != null)
                {
                    TTSubcategoryIndex = troubleTicketSubcategory.getTtSubcategoryIndex();
                    ctx.setValue("TTSubcategoryIndex", TTSubcategoryIndex);
                }
                else
                    throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_FAILED_TO_CONVERT_COLMUN);
            }
        }
        catch (PortalException | SystemException e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_FAILED_TO_CONVERT_COLMUN);
        }
    }
}