/*
 * Alepo Copyright
 */
package com.alepo.product.ase.extensions.action;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;

import org.apache.commons.lang.StringEscapeUtils;

import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.extension.utils.SystemUserImportHelper;
import com.alepo.se.extension.utils.UserImportUtil;
import com.alepo.se.utils.io.FileUtils;
import com.alepo.se.utils.pojo.LogWriterVO;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.upload.UploadPortletRequest;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.WebKeys;


// TODO: Auto-generated Javadoc
/**
 * The class UsersImportAction is used to perform a user import data operation.
 */
public class UsersImportAction extends GenericPortlet
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(UsersImportAction.class);


    /**
     * Processes the specific action request.
     *
     * @param req the req
     * @param url the url
     * @param entity the entity
     * @return the action response class
     * @throws Exception the exception
     */
    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.action.GenericAction#processSpecific(javax.portlet.ActionRequest,
     * javax.portlet.PortletURL, java.lang.Class)
     */
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        UploadPortletRequest uploadPortletRequest = PortalUtil.getUploadPortletRequest(req);
        File file = uploadPortletRequest.getFile("dataFile");
        SystemUserImportHelper helper = new SystemUserImportHelper();
        return helper.importSystemUser(file.getAbsolutePath());
    }
}
