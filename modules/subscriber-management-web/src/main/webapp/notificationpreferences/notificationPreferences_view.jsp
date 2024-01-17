
<%@ taglib uri="http://www.alepo.com/core" prefix="alepo-core"%>
<%@ include file="../init.jsp"%>
<%
	long timeStamp=new Date().getTime();
	String subscriberIndex=ParamUtil.getString(request, "userIndex");
	PortletURL tab1Url = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	tab1Url.setParameter("CMD","NotificationPreferencesEdit");
	tab1Url.setParameter("mvcPath", "/360customerview/accountsummary/changepassword.jsp");
	tab1Url.setParameter("subscriberIndex",subscriberIndex);
	tab1Url.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL mauticTabUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	mauticTabUrl.setParameter("CMD","CampaignPreferencesEdit");
	mauticTabUrl.setParameter("mvcPath", "/360customerview/accountsummary/changepassword.jsp");
	mauticTabUrl.setParameter("subscriberIndex",subscriberIndex);
	mauticTabUrl.setWindowState(LiferayWindowState.POP_UP);	
		
%>
<script type="text/javascript" src="/subscriber-management-5.2.3.1/notificationpreferences/custom.js?t=<%=timeStamp %>">
</script>
<script type="text/javascript">
	 jQuery(document).ready(function(){
         
		loadTabs('eventTypetabs');
	});		
</script>

<div class="customtabs">
	<div id="eventTypetabs">
		<ul>	
              <%
			  String[] eventTypesSupported = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin","NotificationPreferences","eventTypesSupported").split(",");
			  
			  for(String eventType:eventTypesSupported){
				  String url = tab1Url+"&eventType="+eventType;
			  %>		
              <li><a id='<%=eventType%>'  href="<%=url%>"><%=eventType%></a>			  
			  </li>			        			
              <%}%>			  
			  <li><a id='<liferay-ui:message key="CAMPAIGN_PREFERENCES" />'  href="<%=mauticTabUrl%>"><liferay-ui:message key="CAMPAIGN_PREFERENCES" /></a>			  
			  </li>			        			
		</ul>	
	</div>
</div>