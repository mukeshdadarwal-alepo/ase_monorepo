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


/**
 * The CreateServiceProcessor class is responsible for processing entity creation
 * requests. It extends GenericEntityProcessor, inheriting its capabilities to handle
 * generic processing tasks, and adds specific logic for creating entities within the
 * system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class CreateServiceProcessor extends GenericEntityProcessor
{

    /**
     * Constructor for CreateServiceProcessor that initializes the processor with the
     * given configuration parameter. The configuration parameter is typically used to set
     * up the processor according to system settings.
     *
     * @param configurationParam A string parameter used for processor configuration.
     * @throws AlepoCustomException if there is a problem with the configuration parameter
     *             or the initialization process.
     *
     * @AIGeneratedComment.
     */
    public CreateServiceProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Handles the creation of a new entity within the system. It takes the delegate
     * context and the entity class to perform the necessary initialization and
     * persistence operations.
     *
     * @param ctx The delegate context which provides necessary information for the
     *            creation process.
     * @param entity The class of the entity to be created.
     * @return A DelegateResponse that encapsulates the outcome of the create operation.
     * @throws AlepoCustomException if the creation process encounters any issues.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Processes the update operation on an entity. Given the context and the class of the
     * entity, it applies the necessary business logic to update the entity in the system.
     *
     * @param ctx The context in which the update operation is being performed.
     * @param entityClass_ The class of the entity that is to be updated.
     * @return A DelegateResponse containing the result of the update operation.
     * @throws AlepoCustomException if an error occurs during the update process.
     *
     * @AIGeneratedComment.
     */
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
