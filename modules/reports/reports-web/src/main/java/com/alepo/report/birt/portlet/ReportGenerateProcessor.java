package com.alepo.report.birt.portlet;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.AdminConstants;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.File;

import org.apache.commons.lang.StringUtils;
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
            String operationName = ctx.getOperationCode();
            if (operationName != null)
            {
                if ((operationName.equalsIgnoreCase("downloadPayment"))
                        || (ctx.containsKey("design-file") && ctx.getStringValue("design-file").equalsIgnoreCase("fetchFromSubscriberBillingPolicy")
                                && ctx.containsKey("billSubscriberIndex")))
                {
                    String outputfilePath = AdminConstants.ASE_FOLDER + File.separator + CompanyThreadLocal.getCompanyId() + File.separator
                            + "templates" + File.separator;
                    if (operationName.equalsIgnoreCase("downloadPayment"))
                    {
                        getPaymentDesignFile(outputfilePath, ctx);
                    }
                    else
                    {
                        getDesignFile(outputfilePath, GetterUtil.getLong(ctx.getValue("billSubscriberIndex")), ctx);
                    }
                }
            }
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


    private void getDesignFile(String outputfilePath, long billIndex, DelegateContext ctx) throws PortalException, SystemException
    {
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(billIndex);
        String designFile = "invoice.rptdesign";
        if (StringUtils.isNotEmpty(subscriber.fetchBillingPolicy().getInvoiceTemplate())
                && subscriber.fetchBillingPolicy().getInvoiceTemplate().endsWith(".rptdesign"))
        {
            designFile = subscriber.fetchBillingPolicy().getInvoiceTemplate();
        }
        String templateFileName = outputfilePath + File.separator + designFile;
        ctx.setValue("design-file", templateFileName);
    }


    private void getPaymentDesignFile(String outputfilePath, DelegateContext ctx)
    {
        String paymentnumber = String.valueOf(ctx.getValue("paymentnumber"));
        String designFile = "paymentreceipt.rptdesign";
        String templateFileName = outputfilePath + File.separator + designFile;
        String outputfileName = "paymentReceipt" + paymentnumber + "." + CommonUtils.getRPTFileExtension();
        String filePath = outputfilePath + File.separator + "payment_receipt" + File.separator;
        ctx.setValue("design-file", templateFileName);
        ctx.setValue("outputfilePath", filePath);
        ctx.setValue("outputfileName", outputfileName);
    }
}
