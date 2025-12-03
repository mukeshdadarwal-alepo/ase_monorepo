package com.alepo.product.deletedhistory.action;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.LiferayWindowState;
import com.liferay.portal.kernel.portlet.PortletURLFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.WebKeys;

/**
 * Copyright (c) 2000-2008 Trans IT mPower Labs PVT Ltd, Inc. All rights reserved.
 * 
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this
 * software and associated documentation files (the "Software"), to deal in the Software
 * without restriction, including without limitation the rights to use, copy, modify,
 * merge, publish, distribute, sublicense, and/or sell copies of the Software, and to
 * permit persons to whom the Software is furnished to do so, subject to the following
 * conditions:
 * 
 * The above copyright notice and this permission notice shall be included in all copies
 * or substantial portions of the Software.
 * 
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED,
 * INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A
 * PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT
 * HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF
 * CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR
 * THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 * 
 * ======================================================================== File generated
 * by mPire, an innovation by mPower Labs. Generated on - Fri Feb 11 16:20:30 IST 2011
 * ========================================================================
 * 
 **/
import java.io.IOException;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import javax.portlet.PortletRequest;
import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;
import javax.portlet.WindowStateException;


/**
 * The class InvoiceAction allows to perform the action on invoice and view the invoice
 * generated.
 */
public class InvoiceAction extends MVCPortlet
{

    private static Log logger = LogFactoryUtil.getLog(InvoiceAction.class);


    /**
     * Processes the action.
     */
    public void processAction(ActionRequest req, ActionResponse res)
    {
        try
        {
            // TODO:CRM - Verify this change is working fine
            ThemeDisplay themeDisplay = (ThemeDisplay) req.getAttribute(WebKeys.THEME_DISPLAY);
            PortletURL createURL = PortletURLFactoryUtil.create(req, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(),
                    PortletRequest.RENDER_PHASE);
            createURL.setWindowState(LiferayWindowState.EXCLUSIVE);
            res.sendRedirect(createURL.toString());
        }
        catch (WindowStateException e)
        {
            logger.error(e);
        }
        catch (IOException e)
        {
            logger.error(e);
        }
    }
    /**
     * Performs action forward and renders the request.
     */
    // TODO:render method resolution
}