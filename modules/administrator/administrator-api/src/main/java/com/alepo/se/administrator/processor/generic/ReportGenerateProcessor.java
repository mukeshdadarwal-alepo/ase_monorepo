package com.alepo.se.administrator.processor.generic;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class ReportGenerateProcessor extends RequestProcessorAbstract
{

    /** The _log. */
    private static Log _log = LogFactoryUtil.getLog(ReportGenerateProcessor.class);


    public ReportGenerateProcessor(String configurationParam, boolean checkProperty) throws AlepoCustomException
    {
        super(configurationParam, checkProperty);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, AdminErrorCodes.KEY_SUCCESS);
        try
        {
            String reportPath = ctx.getValue("outputfilePath").toString() + File.separator + ctx.getValue("outputfileName").toString();
            File sourcefile = new File("D:\\CRM\\ase\\bundles\\tomcat-9.0.43\\conf\\ase\\templates\\" + ctx.getValue("outputfileName").toString());
            File outputfile = new File(reportPath);
            FileUtils.copyFile(sourcefile, outputfile);
            if (outputfile.exists())
            {
                _log.debug("Destination file already exists, will skip the file generation!, batchContext :" + ctx.getValue("batchContext"));
                ctx.setValue("pdfFile", outputfile.getAbsolutePath());
                return response;
            }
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
