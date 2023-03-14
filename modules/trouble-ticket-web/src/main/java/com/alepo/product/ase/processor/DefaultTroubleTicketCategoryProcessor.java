/**
 * 
 */
package com.alepo.product.ase.processor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;
import org.apache.commons.lang.StringUtils;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.AdminErrorCodes;
import com.alepo.se.workflow.processor.base.BasicErrorCodes;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketCategoryLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketSubcategoryLocalServiceUtil;
import org.json.JSONException;
import org.json.JSONObject;
import com.alepo.se.crm.tt.model.TroubleTicketSubcategory;
import com.alepo.se.crm.tt.model.TroubleTicketCategory;
/**
 * @author alepo
 * The class DefaultTroubleTicketCategoryProcessor add the default value for createTroubleTicket operation with category and subcategory.
 *
 */
public class DefaultTroubleTicketCategoryProcessor extends RequestProcessorAbstract
{
    private static Log logger_ = LogFactoryUtil.getLog(DefaultTroubleTicketCategoryProcessor.class);
    /** The default value mappings. */
    Map<String, String> defaultValueMappings = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
    /**
     * @throws AlepoCustomException
     */
    public DefaultTroubleTicketCategoryProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        createValueMapping();
    }
    /**
     * Creates the value mapping.
     *
     * @throws AlepoCustomException the alepo custom exception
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
    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(com.alepo.se.workflow.handler.DelegateContext)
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
    /*
     * (non-Javadoc)
     * fetching default ticket and sub category and validate it
     */
    private void fetchWhatsAppTicketCategory(DelegateContext ctx) throws AlepoCustomException
    {
        try
        {
            long TTCategoryIndex = 0;
            long TTSubcategoryIndex = 0;
            if(ctx.containsKey("TTCategoryIndex"))
            {
                TTCategoryIndex = GetterUtil.getLong(ctx.getValue("TTCategoryIndex").toString(), 0);
                TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategory(TTCategoryIndex);
            }
            else
            {
                TroubleTicketCategory  troubleTicketCategory = TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategory(ctx.getValue("TTCategoryName").toString());
                if(troubleTicketCategory != null)
                {
                    TTCategoryIndex = troubleTicketCategory.getTtCategoryIndex();
                    ctx.setValue("TTCategoryIndex", TTCategoryIndex);
                }
                else
                    throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_FAILED_TO_CONVERT_COLMUN);
            }
            if(ctx.containsKey("TTSubcategoryIndex"))
            {
                TTSubcategoryIndex = GetterUtil.getLong(ctx.getValue("TTSubcategoryIndex").toString(), 0);
                TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategory(TTSubcategoryIndex);
            }
            else
            {
                TroubleTicketSubcategory  troubleTicketSubcategory = TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategory(ctx.getValue("TTSubcategoryName").toString());
                if(troubleTicketSubcategory != null)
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