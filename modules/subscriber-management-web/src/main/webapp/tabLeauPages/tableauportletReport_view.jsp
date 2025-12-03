<%@page import="org.apache.commons.lang.StringUtils"%>
<%@ include file="../init_tableau.jsp"%>


<%
	final Log logger = LogFactoryUtil.getLog("tableauReportURL.jsp");
	int visitCount = 0; 
	String metaDescription ="";
	if(StringUtils.isEmpty(request.getParameter("tablueMetaDesc"))){
	    metaDescription = layout.getTypeSettingsProperties().getProperty("meta-description_en_US");
	}else{
	    metaDescription = ConfUtil.getInstance().getKeyValue("TableauSettings", request.getParameter("tablueMetaDesc"), "")  ;
	}

	if(StringUtils.isNotBlank(layout.getTypeSettingsProperties().getProperty("meta-keywords_en_US")))
	{
	    String contextParameters = layout.getTypeSettingsProperties().getProperty("meta-keywords_en_US");
	    
		
	    String[] parameters = contextParameters.split(",");
	    String urlParameters = "";
	    for(String param : parameters)
	    {
	        String paramValue = String.valueOf(session.getAttribute(param));
	        urlParameters += "&" + param + "=" + paramValue; 

			if(!param.equalsIgnoreCase("loggedInUserId") && !param.equalsIgnoreCase("loggedInUser"))
			{
			session.removeAttribute(param);

			session.removeAttribute(param);

		if(!param.equalsIgnoreCase("loggedInUserId"))
	        session.removeAttribute(param);

			}
	    }
	    metaDescription += urlParameters;
	   
		Enumeration<String> parameterNames = request.getParameterNames();
		while (parameterNames.hasMoreElements()) {

			String paramName = parameterNames.nextElement();
			logger.info(paramName);
			
			String[] paramValues = request.getParameterValues(paramName);
			for (int i = 0; i < paramValues.length; i++) {
				String paramValue = paramValues[i];
				
			}
		}
	}
	
	String remoteAddr = PortalUtil.getOriginalServletRequest(request).getRemoteAddr();
    
	if("0:0:0:0:0:0:0:1".equals(remoteAddr))
	{
	    remoteAddr = PropsUtil.get("alepo.tableau.serverIP");
	}
	try{
		LogedInTableauClientIp logedInTableauClient = LogedInTableauClientIpLocalServiceUtil.getLogedInTableauClientIp(remoteAddr);
		if(logedInTableauClient != null)
		{
			visitCount = logedInTableauClient.getAccessCount();
		}
	}catch(Exception ex){
	    
	}
	
	actionURL.setParameter("struts_action", "/ase/tableauportlet_action");
 	actionURL.setParameter("CMD", "updateClientVisitCount");
 	actionURL.setParameter("ENTITY", LogedInTableauClientIp.class.getName());
 	actionURL.setParameter("clientIp", remoteAddr);
	actionURL.setParameter("accessCount", "accessCount_value");
%>

<script type="text/javascript">
	jQuery(document).ready(function() 
	{
		var pageLoadCounter = parseInt('<%=visitCount%>');
		var tableauUrl = '<%=tableauUrl%>';
		var metaReportURL = '<%=metaDescription%>';
		if((metaReportURL !== '') && (metaReportURL != null) && (metaReportURL != 'null')) 
		{
			$("#iframeDiv").show();
			$("#reportResponse").hide();
			//$("#tabLeauReport").attr('src', metaReportURL);
			if(pageLoadCounter == 0) 
			{
				var flag = createTrustedURL('tabLeauReport', metaReportURL);
				pageLoadCounter ++;
				if(flag) 
				{
					updateClientVisitCount(pageLoadCounter);
				}
				else
				{
					$("#iframeDiv").hide();
					$("#reportResponse").show();
					var msg = "TabLeau authentication failed. Please configure credentials.";
					setResponseMsg(msg, "error");
				}
			} 
			else 
			{
				pageLoadCounter ++;
				updateClientVisitCount(pageLoadCounter);
				metaReportURL = tableauUrl + "/" + metaReportURL;
				
				changeTrustedToNormalURL('tabLeauReport', metaReportURL);
			}
		} 
		else 
		{
			$("#iframeDiv").hide();
			$("#reportResponse").show();
			var msg = "TabLeau report URL not configured. Please configure URL.";
			setResponseMsg(msg, "warning");
		}
	});
	
	function updateClientVisitCount(pageLoadCounter)
	{
		var ajaxURL = '<%=actionURL%>';
		ajaxURL = ajaxURL.replace("accessCount_value", pageLoadCounter);
		$.ajax({
			type : "POST",
			url : ajaxURL,
			dataType : "json",
			data : {},
			success : function(json)
			{
				if(json.statusCode == "0")
				{
					console.log("Success Ajax call to update client visit.");
				}
				else
				{
					console.log("Failed Ajax call to update client visit.");
				}
			}
		});
	}
</script>

<div id="iframeDiv">
	<iframe id="tabLeauReport" src="" width="100%" height="1000px" frameborder="0" allowtransparency="true" name="DisplayFrame" scrolling="yes"></iframe>
</div>

<div class="defaultDiv"  id="reportResponse" style="margin-top:50px;">
	<table width="70%" align="center">
		<tr>
			<td width="70%" valign="top">
				<div id="responseMessage"></div>
			</td>
		</tr>
	</table>
</div>