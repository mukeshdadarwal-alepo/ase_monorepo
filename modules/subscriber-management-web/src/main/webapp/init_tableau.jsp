<%@ include file="init.jsp"%>
<%@ include file="js/portlet_tableau_js.jsp" %>
<%@ include file="css/portlet_tableau_css.jsp" %>

<%
	String tableauAuthenticationCode = "-1";
	String clientIp = PortalUtil.getOriginalServletRequest(request).getRemoteAddr();
	
	HttpSession sessionForTableau = request.getSession();
	
	if("0:0:0:0:0:0:0:1".equals(clientIp))
	{
	    clientIp = PropsUtil.get("alepo.tableau.serverIP");
	}
	try{
	LogedInTableauClientIp logedInTableauClientIp = LogedInTableauClientIpLocalServiceUtil.getLogedInTableauClientIp(clientIp);
		if(logedInTableauClientIp != null)
		{
		    tableauAuthenticationCode = logedInTableauClientIp.getTableauTicket();
		}
	}
	catch(Exception ex){}
	
	String tableauUrl = "";

	if(sessionForTableau.getAttribute("tabLeauURL") != null)
	{
	    tableauUrl = (String) sessionForTableau.getAttribute("tabLeauURL");
	}else{
    	Map<String, String> configMap = ConfUtil.getInstance().getKeyValues("[TableauSettings]", "admin.conf");
	    if (StringUtils.isEmpty(GetterUtil.getString(configMap.get("serverPort")))){
	        tableauUrl = GetterUtil.getString(configMap.get("internetProtocol"), "http") + "://" + GetterUtil.getString(configMap.get("serverIP"));
	    }else{
	    	tableauUrl = GetterUtil.getString(configMap.get("internetProtocol"), "http") + "://" + GetterUtil.getString(configMap.get("serverIP")) + ":"
	            + GetterUtil.getString(configMap.get("serverPort"));
	    }
	}
	
	String tabLeauTrustedURL = tableauUrl + "/trusted/" + tableauAuthenticationCode + "/views";
%>

<script type="text/javascript">
	function createTrustedURL(iframeId, iframeURL)
	{
		var authenticationURL = '<%=tabLeauTrustedURL%>';
		var checkStatus = iframeURL.search("trusted/-1/");
		var checkAuthenticationURLStatus = authenticationURL.search("trusted/-1/");
		if(checkStatus == -1 && checkAuthenticationURLStatus == -1) {
			iframeURL = iframeURL.replace("views", authenticationURL);
			if (iframeURL.startsWith('/')) {
				  iframeURL = iframeURL.substring(1);
				}
			$("#"+iframeId).attr('src', iframeURL);
			return true;
		} 
		else 
		{
			return false;
		}
	}
</script>