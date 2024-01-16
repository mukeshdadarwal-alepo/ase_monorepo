package com.alepo.se.extension.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


@Component(service = RequestProcessorAbstract.class)
public class SystemUserProcessor extends RequestProcessorAbstract
{

    private static Log _logger = LogFactoryUtil.getLog(SystemUserProcessor.class);


    /**
     * Instantiates a new SystemUserProcessor.
     * 
     * @throws Exception the exception
     */
    public SystemUserProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Instantiates a new default value processor.
     *
     * @param configurationParam the configuration param
     * @throws AlepoCustomException the alepo custom exception
     */
    public SystemUserProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        _logger.info("DelegateResponse :");
        return response;
    }
}
