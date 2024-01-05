<%@ include file="../init.jsp"%>
<jsp:directive.page isELIgnored="false"/>

<%
		String recId1 = (String) request.getParameter("recId");
		Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId1));
        Long subscriberIndex=subscriber.getSubscriberIndex();
        String subscriberId=subscriber.getSubscriberId();		
		Map<String, String> omsMap = ConfUtil.getInstance().getKeyValues("[ExternalSystems]", "admin.conf");
        String omsURL = omsMap.get("OMSServerEndPoint")+"?j_username="+omsMap.get("OMSUsername")+"&j_password="+omsMap.get("OMSPassword")+"&d-8073012-fn_SUBSCRIBERINDEX="+subscriberIndex+"&d-8073012-fn_SUBSCRIBERID="+subscriberId;
%>
<br/>
<br/>
<br/>
<br/>
<br/>
<table width="100%">
	<td width="100%"><iframe id="iframe" height="500px" style="border-style:none;width:100%;height="500px" src="<%=omsURL%>" ></iframe></td>
</table>

