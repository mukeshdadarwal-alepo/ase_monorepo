package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.SystemException;

import org.apache.commons.lang.StringUtils;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class CreateServiceProcessor extends GenericEntityProcessor
{

    public CreateServiceProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    @Override
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        if (!ctx.containsKey("serviceDisplayName") || StringUtils.isEmpty(ctx.getStringValue("serviceDisplayName")))
        {
            ctx.setValue("serviceDisplayName", ctx.getStringValue("serviceName"));
        }
        DelegateResponse response = super.processCreate(ctx, entity);
        Services service = (Services) ctx.getValue("entity");
        if (response.getStatusCode() == 0)
        {
            if (StringUtils.isNotBlank((String) ctx.getValue("serviceTag")))
            {
                try
                {
                    TagsAndTokensLocalServiceUtil.addTagsAndTokens(service.getServiceIndex(), Services.class, (String) ctx.getValue("serviceTag"));
                    logger_.debug("Tags and tokens entry add successfully for service::" + service.getServiceName() + " tags "
                            + ctx.getValue("serviceTag").toString());
                }
                catch (SystemException e)
                {
                    response.setStatusKey(operation, ProductCatalogErrorKeys.KEY_FAIED_ADD_SERVICE_TAG);
                }
            }
        }
        response.setValue("entity", service);
        return response;
    }


    @Override
    public DelegateResponse processUpdate(DelegateContext ctx, Class<?> entityClass_) throws AlepoCustomException
    {
        if (ctx.containsKey("serviceDisplayName") && StringUtils.isEmpty(ctx.getStringValue("serviceDisplayName")))
        {
            ctx.setValue("serviceDisplayName", ctx.getStringValue("serviceName"));
        }
        DelegateResponse response = super.processUpdate(ctx, entityClass_);
        Services service = (Services) ctx.getValue("entity");
        if (response.getStatusCode() == 0)
        {
            try
            {
                TagsAndTokensLocalServiceUtil.deleteTags(Services.class, service.getServiceIndex());
                logger_.debug("Tags and tokens entry deleted successfully for service::" + service.getServiceName());
                TagsAndTokensLocalServiceUtil.addTagsAndTokens(service.getServiceIndex(), Services.class, ctx.getValue("serviceTag").toString());
                logger_.debug("Tags and tokens entry updated successfully for service::" + service.getServiceName());
            }
            catch (SystemException e)
            {
                response.setStatusKey(operation, ProductCatalogErrorKeys.KEY_FAIED_UPDATE_SERVICE_TAG);
            }
        }
        response.setValue("entity", service);
        return response;
    }
}
