<%
	String pdfPath = request.getParameter("downloadFile");
%>
<object data="<%=request.getContextPath() + "" + "/servlet/InvoiceDownloadServlet?"+pdfPath%>"
		width="800" height="400" type="application/pdf"><a
			href="<%=request.getContextPath() + "" + "/servlet/DownloadServlet?"+pdfPath%>">Download Invoice</a></object>