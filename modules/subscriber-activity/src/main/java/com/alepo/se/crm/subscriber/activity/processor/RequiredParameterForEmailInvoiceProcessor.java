/**
 * 
 */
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
 * This processor collect all the required parameter to generate the subscriber invoice
 * based on billindex parameter.
 * 
 * @author kailas.chougule
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class RequiredParameterForEmailInvoiceProcessor extends RequestProcessorAbstract
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(RequiredParameterForEmailInvoiceProcessor.class);


    public RequiredParameterForEmailInvoiceProcessor() throws AlepoCustomException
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
     * This method is get the rpt design file path from Bills object.
     * 
     * @param bills
     * @return
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoCustomException
     */
    private String getDesignFile(Bills bills) throws PortalException, SystemException, AlepoCustomException
    {
        String designFile = "";
        try
        {
            InvoiceTemplateInf invoiceTemplateObj = (InvoiceTemplateInf) Class.forName("com.alepo.product.invoice.InvoiceTemplate").newInstance();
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
