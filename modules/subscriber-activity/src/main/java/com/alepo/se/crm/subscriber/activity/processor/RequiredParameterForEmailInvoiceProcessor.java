package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.billing.invoice.InvoicePathUtil;
import com.alepo.se.crm.billing.invoice.InvoiceTemplateInf;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.File;


/**
 * The RequiredParameterForEmailInvoiceProcessor class is responsible for processing email
 * invoice requests with necessary parameters.
 *
 * It extends the RequestProcessorAbstract class to inherit common request processing
 * capabilities, and it is tailored to handle specific requirements for email invoicing
 * within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class RequiredParameterForEmailInvoiceProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(RequiredParameterForEmailInvoiceProcessor.class);


    /**
     * Constructor for RequiredParameterForEmailInvoiceProcessor. Initializes the
     * processor with necessary settings. It may throw an exception if there is an issue
     * during initialization.
     *
     * @throws AlepoCustomException if there is a custom exception defined by Alepo that
     *             occurs during initialization.
     *
     * @AIGeneratedComment.
     */
    public RequiredParameterForEmailInvoiceProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the given request within the specified delegate context. This method
     * serves as the core logic to handle requests and is expected to be overridden by
     * subclasses to provide specific implementation details.
     *
     * @param ctx The context of the delegate within which the request is being processed.
     * @return A DelegateResponse object containing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        long billIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("billIndex")));
        logger.debug("Billindex is :" + billIndex);
        try
        {
            Bills billObj = BillsLocalServiceUtil.getBills(billIndex);
            logger.debug("design-file : " + ctx.getValue("design-file"));
            if (!ctx.containsKey("design-file"))
            {
                ctx.setValue("design-file", getDesignFile(billObj));
            }
            String invoicePath = InvoicePathUtil.getInvoicePath(billObj.getCreateDate(), billObj.getBillIndex() + "", "invoices");
            File invoiceFilePath = new File(invoicePath);
            logger.debug("outputfileName : " + ctx.getValue("outputfileName"));
            if (!ctx.containsKey("outputfilePath"))
            {
                ctx.setValue("outputfileName", invoiceFilePath.getName());
            }
            logger.debug("outputfilePath : " + ctx.getValue("outputfilePath"));
            if (!ctx.containsKey("outputfilePath"))
            {
                ctx.setValue("outputfilePath", invoiceFilePath.getParent() + File.separator);
            }
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoCustomException aex)
        {
            response.setStatus(aex);
        }
        catch (PortalException | SystemException th)
        {
            logger.error("In catch : Error while geberating file." + th);
            logger.debug(th);
            response.setStatusKey(operation, BasicErrorCodes.KEY_PRINTMESSAGE, th.getMessage());
        }
        return response;
    }


    /**
     * Retrieves the design file associated with the given Bills object. This method
     * attempts to locate the design file that corresponds to the provided Bills instance.
     * It may throw various exceptions if the file cannot be found or if there is an issue
     * accessing it.
     *
     * @param bills The Bills object for which the design file is to be retrieved.
     * @return The file path of the design file as a String.
     * @throws PortalException if there is a portal-related issue while retrieving the
     *             file.
     * @throws SystemException if there is a system-level issue that prevents file
     *             retrieval.
     * @throws AlepoCustomException if there is a custom exception defined by Alepo that
     *             occurs during file retrieval.
     *
     * @AIGeneratedComment.
     */
    private String getDesignFile(Bills bills) throws PortalException, SystemException, AlepoCustomException
    {
        String designFile = "invoice.rptdesign";
        try
        {
            InvoiceTemplateInf invoiceTemplateObj = (InvoiceTemplateInf) Class.forName("com.alepo.se.crm.subscriber.invoice.InvoiceTemplate")
                    .newInstance();
            designFile = invoiceTemplateObj.getDesignFile(bills);
        }
        catch (InstantiationException e)
        {
            throw new AlepoCustomException("invoiceGeneration", "FAILED", e.getMessage());
        }
        catch (IllegalAccessException e)
        {
            throw new AlepoCustomException("invoiceGeneration", "FAILED", e.getMessage());
        }
        catch (ClassNotFoundException e)
        {
            throw new AlepoCustomException("invoiceGeneration", "FAILED", e.getMessage());
        }
        return designFile;
    }
}
