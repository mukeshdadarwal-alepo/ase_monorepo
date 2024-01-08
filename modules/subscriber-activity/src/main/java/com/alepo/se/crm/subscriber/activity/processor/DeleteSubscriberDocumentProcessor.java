package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.UserDocuments;
import com.alepo.product.ase.service.UserDocumentsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

public class DeleteSubscriberDocumentProcessor extends RequestProcessor {

	private static Log logger = LogFactoryUtil.getLog(DeleteSubscriberDocumentProcessor.class);

	public DeleteSubscriberDocumentProcessor() throws Exception {

		super(null, false);
	}

	@Override
	protected DelegateResponse processRequest(DelegateContext ctx) {

		return deleteSubscriberDocument(ctx);
	}

	private DelegateResponse deleteSubscriberDocument(DelegateContext ctx) {

		DelegateResponse response = DelegateResponse.createResponse();
		response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);

		try {

			UserDocuments deletedUserDocument;
			if (ctx.containsKey("documentIndex")) {
				deletedUserDocument = UserDocumentsLocalServiceUtil
						.getUserDocuments(Long.valueOf(ctx.getStringValue("documentIndex")));
			} else {
				deletedUserDocument = UserDocumentsLocalServiceUtil
						.getUserDocuments(Long.valueOf(ctx.getStringValue("primaryKey")));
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

		} catch (PortalException | SystemException e) {

			logger.error("Failed to delete the user document");
			response.setStatusKey(ctx.getOperationCode(),
					SubscriberActivityErrorKeys.KEY_FAILED_TO_DELETE_USER_DOCUMENT);

		}

		return response;

	}

}
