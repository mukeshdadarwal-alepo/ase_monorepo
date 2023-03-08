<%@page import="com.alepo.se.workflow.handler.DelegateHandler"%>
<%@page import="com.alepo.se.workflow.handler.DelegateContext"%>
<%@page import="com.alepo.se.workflow.handler.DelegateResponse"%>
<%@page import="java.io.File"%>
<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>
<%@page import="com.alepo.product.ase.model.SubscriberDetail"%>
<%@page	import="com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.billing.model.Payments"%>
<%@page	import="com.alepo.se.crm.billing.service.PaymentsLocalServiceUtil"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<% 
		Log logger = LogFactoryUtil.getLog("view payment jsp");
		logger.info("................................."+request.getParameter("paymentIndex"));
		String paymentIndex=request.getParameter("paymentIndex");
		JSONObject json = JSONFactoryUtil.createJSONObject();
		String outputfilePath = ConfUtil.getInstance().getKeyValue("Misc", "GlobalFileBasePath",
        "Message.properties");
		logger.info("outputfilePath................................."+outputfilePath);
        String templateFile=outputfilePath+File.separator+"paymentreceipt.rptdesign";
        String outputfileName = "paymentReceipt"+paymentIndex+".pdf";
        outputfilePath = outputfilePath +File.separator+"payment_receipt"+File.separator;
        String downloadFilePath = outputfilePath + outputfileName;
        File file=new File(downloadFilePath);
        if(file.exists()){
            json.put("downloadFilePath", file.getAbsolutePath());
            out.print(json.toString());
        }else{
            try
            {
                Payments payment = PaymentsLocalServiceUtil.getPayments(Long.parseLong(paymentIndex));
				SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(payment.getUserIndex());
                DelegateResponse delegateResponse = new DelegateResponse();
                DelegateContext context = new DelegateContext();
                context.setValue("paymentnumber", Integer.parseInt(paymentIndex));
                context.setValue("design-file",templateFile);
                logger.info("templateFile "+templateFile);
                context.setValue("outputfilePath", outputfilePath);
                context.setValue("outputfileName", outputfileName);
                context.setValue("language",subscriberDetail.getLanguage());
                if(!file.exists()){
                    delegateResponse = DelegateHandler.getInstance().process(context, "generateReport");
                    if (delegateResponse.getStatusCode() != 0)
                    {
                        downloadFilePath=null;
                    }
                }
                json.put("downloadFilePath", file.getAbsolutePath());
                out.print(json.toString());
            }
            catch (Exception e)
            {
                json.put("downloadFilePath", "");
                out.print(json.toString());
            }
        }
		
			if(request.getParameter("sendEmail") != null)
				{
				   Payments payment = PaymentsLocalServiceUtil.getPayments(Long.parseLong(paymentIndex));
				   SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(payment.getUserIndex());  
				    if(!StringUtils.isEmpty(subscriberDetail.getEmail()))
                     {
					   DelegateResponse delegateResponse = new DelegateResponse();
					   DelegateContext context = new DelegateContext();
					   context.setValue("downloadFilePath",file.getAbsolutePath());
					   context.setValue("userIndex",payment.getUserIndex());
					   context.setValue("email",subscriberDetail.getEmail());
					   delegateResponse = DelegateHandler.getInstance().process(context, "sendReceipt");
						json.put("code", "1000");
					   if (delegateResponse.getStatusCode() != 0)
						{
						   json.put("code", "999");
						}
						out.print(json.toString());
						 logger.info(json.toString());
					}
					else
					{
						 json.put("code", "9999");
						 out.print(json.toString());
					}
			 }
		
        
%>
			