package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.UserDocumentsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;


@Component(service = RequestProcessorAbstract.class)
public class UploadSubscriberDocumentProcessor extends RequestProcessorAbstract
{

    public UploadSubscriberDocumentProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * The class UploadSubscriberDocumentProcessor is used to upload and validate the user
     * document based on certain criterias such as doc size, extension etc.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        try
        {
            response = validateDoucmnentUpload(ctx);
            if (response.getStatusCode() != 0)
            {
                return response;
            }
            // if request from self-care created by should be end customer index
            if (ctx.getSource().equalsIgnoreCase("Selfcare Portal"))
            {
                ctx.setValue("createdBy", subscriber.getSubscriberIndex());
                // ctx.setValue("LastUpdatedBy", users.getUserIndex());
            }
            else
            {
                User user = ctx.getUser();
                ctx.setValue("createdBy", user.getUserId());
                // ctx.setValue("LastUpdatedBy", users.getUserIndex());
            }
            UserDocumentsLocalServiceUtil.uploadDocument(ctx.getKeyparamMap());
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
            ctx.setValue("newObject", subscriber);
        }
        catch (SystemException e)
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_UPLOAD_DOCUMENT, e.getMessage());
        }
        return response;
    }


    /**
     * Validates the user's uploaded document.
     * 
     * @param subscriber
     * @param ctx
     * @return
     * @throws SystemException
     */
    private DelegateResponse validateDoucmnentUpload(DelegateContext ctx) throws SystemException
    {
        DelegateResponse response = getNewResponseObject();
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        try
        {
            Map<String, String> userDocumentsConfig = ConfUtil.getConfiguration("admin", "", "UserDocuments");
            List<String> allowedFileExtensions = new ArrayList<String>();
            String fileName = (String) ctx.getValue("Filename");
            String filePath = (String) ctx.getValue("filePath");
            String extension = fileName.substring(fileName.lastIndexOf('.') + 1);
            if (userDocumentsConfig.containsKey("allowedFileExtensions"))
            {
                allowedFileExtensions = Arrays.asList(GetterUtil.getString(userDocumentsConfig.get("allowedFileExtensions")).split(","));
            }
            File file = new File(filePath);
            long allowedFileContentLength = GetterUtil.getLong(userDocumentsConfig.get("allowedFileContentLength"), 0);
            long contentLength = file.length();
            if (allowedFileContentLength != -1 && allowedFileContentLength < contentLength)
            {
                file.delete();
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FILE_SIZE_BIGGER_THAN_ALLOWED, extension);
                return response;
            }
            if (ctx.getValue("document", "").equals(PHOTO_KEY))
            {
                boolean alreadyPresent = UserDocumentsLocalServiceUtil.isPhotoPresent(subscriber.getSubscriberIndex());
                if (alreadyPresent)
                {
                    UserDocumentsLocalServiceUtil.deletePhotoOfSubscriber(subscriber.getSubscriberIndex());
                }
                List<String> allowedImageExtensions = Arrays
                        .asList(GetterUtil.getString(userDocumentsConfig.get("allowedImageExtensions")).split(","));
                if (!allowedImageExtensions.contains(extension))
                {
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_INVALID_FILE_TYPE, extension);
                    return response;
                }
            }
            if (!allowedFileExtensions.contains(extension))
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_INVALID_FILE_TYPE, extension);
                return response;
            }
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_UPLOAD_DOCUMENT, e.getMessage());
        }
        return response;
    }

    private static String PHOTO_KEY = "Subscriber photograph";
    private static String ALLOWED_IMAGE_EXTENSIONS = "png,jpg,jpeg";
}
