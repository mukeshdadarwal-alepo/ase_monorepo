/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.subscriber.tags;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.SystemConfigurations;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.service.persistence.SystemConfigurationsPK;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import org.apache.commons.lang.StringUtils;


/**
 * The class DeleteGlobalSubscriberTagsProcessor is used to delete global subscriber tags
 * and update the subscriber tag information.
 */
@Component(service = RequestProcessorAbstract.class)
public class DeleteGlobalSubscriberTagsProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new updated subscriber processor.
     *
     * @throws Exception the exception
     */
    public DeleteGlobalSubscriberTagsProcessor() throws Exception
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(DelegateContext context)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        try
        {
            String configKey = context.getStringValue("configKey").equalsIgnoreCase(StringPool.BLANK)
                    ? context.getStringValue("primaryKey")
                    : context.getStringValue("configKey");
            configKey = context.getStringValue("configKey").equalsIgnoreCase(StringPool.BLANK) ? context.getStringValue("tag") : configKey;
            if (StringUtils.isEmpty(configKey))
            {
                throw new AlepoCustomException(configKey, SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, "[tag/configKey/primaryKey]");
            }
            if (!context.getStringValue("tag").equalsIgnoreCase(StringPool.BLANK) && context.getStringValue("tag").split(",").length > 1)
            {
                logger_.error("Multi tags not supported");
                throw new AlepoCustomException(configKey, SubscriberActivityErrorKeys.KEY_INVALID_PARAMETER_VALUE,
                        "Only single tag allowed, comma seperated tags not supported", "tag");
            }
            try
            {
                SystemConfigurationsPK key = new SystemConfigurationsPK(1, "SubscriberTags", configKey);
                SystemConfigurations systemConfigurations = SystemConfigurationsLocalServiceUtil.getSystemConfigurations(key);
                SystemConfigurationsLocalServiceUtil.deleteSystemConfigurations(systemConfigurations);
            }
            catch (SystemException | PortalException e)
            {
                logger_.error(e.getMessage(), e);
            }
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
        }
        return response;
    }
}
