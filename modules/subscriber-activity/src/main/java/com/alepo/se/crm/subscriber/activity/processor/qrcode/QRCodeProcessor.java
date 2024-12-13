package com.alepo.se.crm.subscriber.activity.processor.qrcode;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.QrCode;
import com.alepo.se.crm.subscriber.model.QrCodeHistory;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.QrCodeHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.QrCodeLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;
import java.util.Iterator;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Handles the processing of QR code-related requests such as creation, update, deletion,
 * and retrieval. This class extends RequestProcessorAbstract to implement the specific
 * logic for QR code operations.
 *
 * @AIGeneratedComment.
 *
 * @author lovish.kalra
 */
@Component(service = RequestProcessorAbstract.class)
public class QRCodeProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(QRCodeProcessor.class);
    private long subscriberIndex;


    /**
     * Constructs a new QRCodeProcessor with the specified configuration parameter.
     *
     * @param configurationParam The configuration parameter used for initializing the
     *            processor.
     * @throws AlepoCustomException if there is an error during the initialization
     *             process.
     *
     * @AIGeneratedComment.
     */
    public QRCodeProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    /**
     * Processes the incoming request for QR code operations based on the delegate
     * context. This method acts as an entry point for QR code creation, update, deletion,
     * and retrieval.
     *
     * @param ctx The delegate context containing all necessary data for processing the
     *            request.
     * @return The delegate response with the result of processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        String configParameters = getConfigurationParamName();
        delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        String operationCode = ctx.getOperationCode();
        subscriberIndex = Long.valueOf(ctx.getStringValue("subscriberIndex"));
        switch (configParameters)
        {
            case PipelineOperationsConstants.ESIMADDQRCODE :
                addQRCode(ctx, delegateResponse);
                break;
            case PipelineOperationsConstants.ESIMUPDATEQRCODE :
                updateQRCode(ctx, delegateResponse);
                break;
            case PipelineOperationsConstants.ESIMGETQRCODEDETAILS :
                getQrCodeDetails(ctx, delegateResponse);
                break;
            case PipelineOperationsConstants.ESIMDELETEQRCODE :
                deleteQrCode(ctx, delegateResponse);
                break;
            default :
                logger.error("Operation " + operationCode + " not supported by " + this.getClass().getName());
                delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.INVALID_ACTION);
        }
        return delegateResponse;
    }


    /**
     * Adds a new QR code based on the delegate context and updates the delegate response.
     *
     * @param ctx The delegate context containing the data needed to create a new QR code.
     * @param delegateResponse The response object to be updated with the new QR code
     *            details.
     * @return The updated delegate response after adding the new QR code.
     *
     * @AIGeneratedComment.
     */
    private void addQRCode(DelegateContext ctx, DelegateResponse delegateResponse)
    {
        try
        {
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
            logger_.info("Subscriber exits with the subscriber index " + subscriber.getSubscriberIndex());
        }
        catch (PortalException | SystemException e)
        {
            logger_.info("No subscriber exists with the subscriber index : " + subscriberIndex);
            delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
            return;
        }
        try
        {
            boolean isAddQrCode = true;
            QrCode existingQrCode = getExistingQrCode(ctx);
            if (existingQrCode != null)
            {
                isAddQrCode = checkIfEsimSwicthRequest(ctx, existingQrCode);
            }
            if (isAddQrCode)
            {
                Map<String, Object> paramMap = ctx.getKeyparamMap();
                QrCode qrCode = QrCodeLocalServiceUtil.createQrCode(CounterLocalServiceUtil.increment(QrCode.class.getName()));
                qrCode.setGenerateDate(new Date());
                // set 1 for active,0 for inactive
                qrCode.setStatus(1);
                // qrCode.setExpiryDate(new Date());
                qrCode.setQrcodeString(QRCodeHelper.getFinalStringForQRCode(paramMap));
                qrCode.setSubscriberIndex(subscriberIndex);
                qrCode.setEntity(GetterUtil.getString(ServicesTransactions.class.getName()));
                qrCode.setEntityIndex(ctx.containsKey("serviceTransactionIndex") ? Long.valueOf(ctx.getStringValue("serviceTransactionIndex")) : 0l);
                logger.info("qrcode to be added : " + qrCode);
                QrCodeLocalServiceUtil.addQrCode(qrCode);
            }
            else
            {
                delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_QR_CODE_ALREADY_CREATED);
            }
        }
        catch (SystemException e)
        {
            logger.error("Error Occured : " + e.getMessage());
        }
    }


    /**
     * Updates the QR code information based on the context and response provided.
     *
     * @param ctx The delegate context containing relevant data for processing.
     * @param delegateResponse The response object where the updated QR code data will be
     *            stored.
     *
     * @AIGeneratedComment.
     */
    private void updateQRCode(DelegateContext ctx, DelegateResponse delegateResponse)
    {
        try
        {
            Map<String, Object> paramMap = ctx.getKeyparamMap();
            QrCode qrCode = getExistingQrCode(ctx);
            if (qrCode != null)
            {
                addQrCodeHistory(qrCode);
                qrCode.setGenerateDate(new Date());
                if (ctx.containsKey("qrCodeStatus") && Integer.valueOf(ctx.getStringValue("qrCodeStatus")) != qrCode.getStatus())
                {
                    qrCode.setStatus(Integer.valueOf(ctx.getStringValue("qrCodeStatus")));
                }
                // qrCode.setExpiryDate(new Date());
                qrCode.setQrcodeString(QRCodeHelper.getFinalStringForQRCode(paramMap));
                logger.info("QR Code to be updated : " + qrCode);
                QrCodeLocalServiceUtil.updateQrCode(qrCode);
            }
            else
            {
                delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_QR_CODE_NOT_CREATED);
            }
        }
        catch (SystemException e)
        {
            logger.info("Error Occured : " + e.getMessage());
        }
    }


    /**
     * Deletes the QR code specified in the delegate context and updates the delegate
     * response.
     *
     * @param ctx The delegate context containing the QR code identifier to be deleted.
     * @param delegateResponse The response object to be updated after the QR code is
     *            deleted.
     *
     * @AIGeneratedComment.
     */
    private void deleteQrCode(DelegateContext ctx, DelegateResponse delegateResponse)
    {
        try
        {
            QrCode qrCode = getExistingQrCode(ctx);
            if (null != qrCode)
            {
                addQrCodeHistory(qrCode);
                QrCodeLocalServiceUtil.deleteQrCode(qrCode);
                logger.debug("Deleted qr code : " + qrCode);
                ctx.setValue("QrCodeString", QRCodeHelper.createQRCode(qrCode.getQrcodeString()));
            }
            else
            {
                delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_QR_CODE_NOT_CREATED);
            }
        }
        catch (SystemException | JSONException e)
        {
            logger.info("Error Occured : " + e.getMessage());
        }
    }


    /**
     * Retrieves the details of a QR code based on the delegate context and updates the
     * delegate response.
     *
     * @param ctx The delegate context containing the QR code identifier.
     * @param delegateResponse The response object to be updated with the QR code details.
     * @return The updated delegate response with the QR code details.
     *
     * @AIGeneratedComment.
     */
    private void getQrCodeDetails(DelegateContext ctx, DelegateResponse delegateResponse)
    {
        try
        {
            QrCode qrCode = getExistingQrCode(ctx);
            if (qrCode != null)
            {
                JSONObject jsonObj = JSONFactoryUtil.createJSONObject(qrCode.getQrcodeString());
                Iterator<String> keysIterator = jsonObj.keys();
                while (keysIterator.hasNext())
                {
                    String key = keysIterator.next();
                    delegateResponse.setValue(key, StringUtils.defaultString(jsonObj.getString(key)));
                }
                delegateResponse.setValue("QrCodeString", QRCodeHelper.createQRCode(qrCode.getQrcodeString()));
            }
            else
            {
                delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
            }
        }
        catch (SystemException | JSONException e)
        {
            logger.info("Error Occured : " + e.getMessage());
        }
    }


    /**
     * Adds the provided QR code to the history log.
     *
     * @param qrCode The QR code object to be added to history.
     *
     * @AIGeneratedComment.
     */
    private void addQrCodeHistory(QrCode qrCode)
    {
        try
        {
            QrCodeHistory qrCodeHistory = QrCodeHistoryLocalServiceUtil
                    .createQrCodeHistory(CounterLocalServiceUtil.increment(QrCodeHistory.class.getName()));
            qrCodeHistory.setHistoryDate(new Date());
            qrCodeHistory.setQrCodeIndex(qrCode.getQrCodeIndex());
            qrCodeHistory.setGenerateDate(qrCode.getGenerateDate());
            qrCodeHistory.setExpiryDate(qrCode.getExpiryDate());
            qrCodeHistory.setSentTime(qrCode.getSentTime());
            // set 1 for active, 0 for inactive
            qrCodeHistory.setStatus(qrCode.getStatus());
            qrCodeHistory.setQrcodeString(qrCode.getQrcodeString());
            qrCodeHistory.setSubscriberIndex(qrCode.getSubscriberIndex());
            qrCodeHistory.setEntity(qrCode.getEntity());
            qrCodeHistory.setEntityIndex(qrCode.getEntityIndex());
            QrCodeHistoryLocalServiceUtil.addQrCodeHistory(qrCodeHistory);
            logger.debug("Qr code history added with qr code history index : " + qrCodeHistory.getQrCodeHistoryIndex());
        }
        catch (SystemException e)
        {
            logger.info("It seems that there is an issue with adding update qr code history");
        }
    }


    /**
     * Retrieves an existing QR code associated with the given subscriber index.
     * 
     * @param ctx
     *
     * @param subscriberIndex The index of the subscriber whose QR code is to be
     *            retrieved.
     * @return The retrieved QR code if it exists.
     * @throws SystemException if there is an error accessing the system's data.
     *
     * @AIGeneratedComment.
     */
    private QrCode getExistingQrCode(DelegateContext ctx)
    {
        if (ctx.containsKey("serviceTransactionIndex"))
        {
            long serviceTransactionIndex = Long.valueOf(ctx.getStringValue("serviceTransactionIndex"));
            return QrCodeLocalServiceUtil.getQrCodeBySubscriberAndEntity(subscriberIndex, ServicesTransactions.class.getName(),
                    serviceTransactionIndex);
        }
        else
        {
            return QrCodeLocalServiceUtil.getQrCodeBySubscriberIndex(subscriberIndex);
        }
    }


    private boolean checkIfEsimSwicthRequest(DelegateContext ctx, QrCode qrCode)
    {
        boolean isEsimSwitchRequest = GetterUtil.getBoolean(ctx.getValue("isEsimSwitchRequest"), false);
        if (isEsimSwitchRequest)
        {
            addQrCodeHistory(qrCode);
            QrCodeLocalServiceUtil.deleteQrCode(qrCode);
            return true;
        }
        return false;
    }
}
