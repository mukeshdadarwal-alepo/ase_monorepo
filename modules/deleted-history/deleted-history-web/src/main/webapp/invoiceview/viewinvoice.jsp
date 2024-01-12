
<%@page import="java.util.Map"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="java.io.File"%>
<%@page import="java.io.FileInputStream"%>
<%@page import="com.alepo.product.ase.delegate.constants.DelegateErrorCode"%>
<%@page import="com.alepo.product.ase.common.utils.StatusUtil"%>
<%@page import="java.util.Locale"%>
<%@page import="com.alepo.product.ase.common.utils.InvoiceUtils"%>




<%

	String invoiceNumber = request.getParameter("invoiceNumber");
	String createDate = request.getParameter("createDate");
	System.out.println("invoiceNumber============"+invoiceNumber);
	System.out.println("createDate============"+createDate);
	
	String invoice = InvoiceUtils.getInstance().getInvoice(createDate,invoiceNumber);
	System.out.println("invoice============"+invoice);

	String htmlContent = invoice;
					    %>
		<%out.println(htmlContent); %>