

<%@page import="com.alepo.exception.AlepoCustomException"%>
<%@page import="com.alepo.delegate.handler.DelegateHandler"%>
<%@page import="com.alepo.delegate.handler.DelegateContext"%>
<%@page import="com.alepo.delegate.handler.DelegateResponse"%>
<%@page import="java.io.File"%>
<%@page import="com.alepo.product.ase.common.utils.InvoiceUtils"%>
<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>

<%
    Log logger = LogFactoryUtil.getLog("view invoice jsp");
    logger.info("................................."+request.getParameter("billIndex"));
    JSONObject json = JSONFactoryUtil.createJSONObject();
    String invoiceNumber = request.getParameter("billIndex");
    if (!invoiceNumber.equals("0"))
    {
        invoiceNumber = request.getParameter("billIndex");
    }
    String createDate = GetterUtil.getString(request.getParameter("createDate"));
    logger.info("..................................invoiceNumber" + invoiceNumber + "createDate" + createDate);
    String invoice = InvoiceUtils.getInstance().getInvoicePath(createDate, invoiceNumber);
    logger.info("calling init jsp for action" + invoice);
    File file = new File(invoice);
    if (file.exists())
    {
        json.put("downloadFilePath", file.getAbsolutePath());
        out.print(json.toString());
    }
    else
    {
    	json.put("downloadFilePath", " ");
    	 out.print(json.toString());
    }
%>
