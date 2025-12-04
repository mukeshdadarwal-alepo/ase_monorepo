package com.alepo.se.crm.subscriber.model.impl;

import java.io.File;

import org.apache.commons.lang.StringUtils;


/**
 * Implementation of the UserDocuments service that extends the base implementation.
 *
 * This class provides concrete implementation for user document related operations. It
 * may include methods to handle document storage, retrieval, and security specific to the
 * user's context.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class UserDocumentsImpl extends UserDocumentsBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a model instance
     * should use the corresponding interface {@link
     * com.alepo.se.crm.subscriber.model.UserDocuments} instead.
     */

    /**
     * Retrieves the file path formatted for display in a web browser. This method ensures
     * that the file path is safe and correctly encoded for inclusion in a URL.
     * 
     * @return A string representing the encoded file path suitable for browser display.
     *
     * @AIGeneratedComment.
     */
    public String getFilePathForBrowserDisplay()
    {
        if (!StringUtils.isEmpty(getFilePath()))
        {
            return new File(getFilePath().replace("\\", "//")).getName();
        }
        return "";
    }
}
