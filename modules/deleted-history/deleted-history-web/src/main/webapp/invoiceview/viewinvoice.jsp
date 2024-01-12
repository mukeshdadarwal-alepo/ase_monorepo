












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