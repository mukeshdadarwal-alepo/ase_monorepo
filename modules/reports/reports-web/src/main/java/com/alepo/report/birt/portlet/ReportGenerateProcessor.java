package com.alepo.report.birt.portlet;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.File;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class ReportGenerateProcessor extends RequestProcessorAbstract
{

    /** The _log. */
    private static Log _log = LogFactoryUtil.getLog(ReportGenerateProcessor.class);


    public ReportGenerateProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, AdminErrorCodes.KEY_SUCCESS);
        try
        {
            ReportUtil rptAction = ReportUtil.getInstance();
            if (ctx.containsKey("outputfilePath") && ctx.containsKey("outputfileName"))
            {
                String reportPath = ctx.getValue("outputfilePath").toString() + File.separator + ctx.getValue("outputfileName").toString();
                File outputfile = new File(reportPath);
                if (outputfile.exists())
                {
                    _log.debug("Destination file already exists, will skip the file generation!, batchContext :" + ctx.getValue("batchContext"));
                    ctx.setValue("pdfFile", outputfile.getAbsolutePath());
                    return response;
                }
            }
            rptAction.generateReport(ctx);
        }
        catch (AlepoCustomException aex)
        {
            response.setStatus(aex);
        }
        catch (Throwable th)
        {
            _log.error("In catch : Error while validating password." + th);
            _log.trace(th);
            response.setStatusKey(operation, BasicErrorCodes.KEY_PRINTMESSAGE, th.getMessage());
        }
        return response;
    }
}
