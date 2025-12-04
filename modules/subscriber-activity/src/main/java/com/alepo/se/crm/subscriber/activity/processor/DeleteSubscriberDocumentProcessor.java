package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchUserDocumentsException;
import com.alepo.se.crm.subscriber.model.UserDocuments;
import com.alepo.se.crm.subscriber.service.UserDocumentsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * Handles the processing of deletion requests for subscriber documents.
 *
 * This class extends RequestProcessorAbstract to inherit the framework for request
 * processing. It is specifically tailored to manage the deletion of documents associated
 * with subscribers.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class DeleteSubscriberDocumentProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(DeleteSubscriberDocumentProcessor.class);


    /**
     * Constructor for DeleteSubscriberDocumentProcessor. Initializes the processor,
     * potentially throwing an exception if initialization fails.
     *
     * @throws Exception if there is an error during the processor's initialization.
     *
     * @AIGeneratedComment.
     */
    public DeleteSubscriberDocumentProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request to delete a subscriber's document. It acts as an
     * entry point for the request handling logic, invoking specific deletion method.
     *
     * @param ctx The context of the request to be processed.
     * @return A DelegateResponse containing the result of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return deleteSubscriberDocument(ctx);
    }


    /**
     * Handles the deletion of a subscriber's document.
     *
     * @param ctx The context containing necessary data for document deletion.
     * @return A DelegateResponse indicating the outcome of the deletion process.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse deleteSubscriberDocument(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        try
        {
            UserDocuments deletedUserDocument;
            if (ctx.containsKey("documentIndex"))
            {
                deletedUserDocument = UserDocumentsLocalServiceUtil.getUserDocuments(Long.valueOf(ctx.getStringValue("documentIndex")));
            }
            else
            {
                deletedUserDocument = UserDocumentsLocalServiceUtil.getUserDocuments(Long.valueOf(ctx.getStringValue("primaryKey")));
            }

            ctx.setValue("DOCUMENT", deletedUserDocument.getDocument());
            ctx.setValue("DOCUMENTTYPE", deletedUserDocument.getDocumentType());
            ctx.setValue("VERIFIEDBY", deletedUserDocument.getVerifiedBy());
            ctx.setValue("VERIFICATIONSTATUS", deletedUserDocument.getVerificationStatus());
            ctx.setValue("LASTMODIFIEDDATE", deletedUserDocument.getLastModifiedDate());
            ctx.setValue("DESCRIPTION", deletedUserDocument.getDescription());
            ctx.setValue("FILENAME", deletedUserDocument.getFilename());
            logger.info("Deleting this User Document object" + deletedUserDocument);
            UserDocumentsLocalServiceUtil.deleteUserDocuments(deletedUserDocument.getDocumentIndex());
        }
        catch (NoSuchUserDocumentsException e)
        {
            logger.error("User document not found with the provided index: " + e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_RECORD_NOT_FOUND);
        }
        catch (PortalException | SystemException e)
        {
            logger.error("Failed to delete the user document: " + e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_DELETE_USER_DOCUMENT);
        }
        return response;
    }
}
