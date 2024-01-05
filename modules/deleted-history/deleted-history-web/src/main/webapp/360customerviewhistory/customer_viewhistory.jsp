










<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.liferay.portal.kernel.model.Layout"%>
<%@page import="com.alepo.se.crm.subscriber.service.CustomerViewHistoryTabLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.subscriber.model.CustomerViewHistoryTab"%>
<%@ include file="../init.jsp"%>

<script type="text/javascript" src="<%=ctxPath%>/js/custom.js"></script>
<%
	HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest); 
	httpRequest = PortalUtil.getOriginalServletRequest(httpRequest);
	String recId = (String) request.getParameter("recId");
	SubscriberHistory  users = null;
	SubscriberDetailHistory userDetails = null;
	String name = "";
	
	if(recId == null)
	{
		recId = (String) request.getAttribute("recId");
	}
	
	if((recId == null) || StringUtils.isEmpty(recId))
	{
		recId = (String)session.getAttribute("sessionRecId");
	}
	
	if(null == session.getAttribute("sessionRecId"))
	{
		session.setAttribute("sessionRecId", recId);
	}
	
	DynamicQuery userHistoryQuery = SubscriberHistoryLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("userIndex").eq(Long.parseLong(recId)));
	List<SubscriberHistory> usershistoryList = (List)SubscriberHistoryLocalServiceUtil.dynamicQuery(userHistoryQuery);
	for (Object object : usershistoryList) 
	{
	     users = (SubscriberHistory) object;
	}
	DynamicQuery userDetailsHistoryQuery = SubscriberDetailHistoryLocalServiceUtil.dynamicQuery().add(
            PropertyFactoryUtil.forName("userIndex").eq(Long.parseLong(recId)));
	List<SubscriberDetailHistory> userDetailshistoryList = (List)SubscriberDetailHistoryLocalServiceUtil.dynamicQuery(userDetailsHistoryQuery);
	for (Object object : userDetailshistoryList) 
	{
	     userDetails = (SubscriberDetailHistory) object;
	}
	/* String portletId= "prepaycards_WAR_prepaycards5231";
	long plid1 = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), portletId);
	PortletURL portletURL = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
	portletURL.setParameter("p_p_state","exclusive"); */
	
	if(users != null) {
		name = users.getUserId() + " (" + userDetails.getEncryptedFirstName() + " " + userDetails.getEncryptedLastName() +")";
	}
%>

<alepo-core:div class="card">
	<form id="alepo-Groups-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
	  <h4 class="alepo-card-header generic-text-color">User :   <%= name %></h4>
		<alepo-core:div class="user-card-body">
			<alepo-core:div id="alepo-tabs">
				<ul>		
		<%	List<CustomerViewHistoryTab> tabs = CustomerViewHistoryTabLocalServiceUtil.getCustomerViewHistoryTabs(0, CustomerViewHistoryTabLocalServiceUtil.getCustomerViewHistoryTabsCount());
			for(CustomerViewHistoryTab tab :tabs)
			{
				String tabportletId= tab.getPortletId();
				long currentTime = System.currentTimeMillis();
				String tabPortletName = tab.getPortletId().split("_WAR_")[0];
				Layout layout1=LayoutLocalServiceUtil.getFriendlyURLLayout(themeDisplay.getScopeGroupId(), true, StringPool.SLASH + tabPortletName);
				long plid1 = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), portletId);
				PortletURL portletURL = PortletURLFactoryUtil.create(httpRequest, tab.getPortletId(), layout1.getPlid(), PortletRequest.RENDER_PHASE);
				portletURL.setParameter("p_p_state", "pop_up");
				String[] CMDARRAY=tab.getCmd().split("&");
				portletURL.setParameter("mvcPath",CMDARRAY[0]);
				if(CMDARRAY.length>1){
				    for(int index = 1 ; index < CMDARRAY.length;index++ ){
				        String[] paramKeyValuePair = CMDARRAY[index].split("=");
				        portletURL.setParameter(paramKeyValuePair[0] , paramKeyValuePair[1]);
				    }
				}
				portletURL.setParameter("recId", recId);
				portletURL.setParameter("displayActive", String.valueOf(false));
				portletURL.setParameter("displayDeleted", String.valueOf(true));
				portletURL.setParameter("refreshTime", String.valueOf(currentTime));
		%>
			<li><a id='tab-<%=tab.getTabIndex()%>' href="<%=portletURL%>"><liferay-ui:message key="<%=tab.getTabName() %>"/></a></li>
		<%	}	%>		
				</ul>
			</alepo-core:div>
		</alepo-core:div>
	</form>
</alepo-core:div>
<script type="text/javascript">
	jQuery(document).ready(function(){
		var name = '<%=StringEscapeUtils.escapeJavaScript(name)%>';
		$("#lfr-tools-right ul li a:last").before('<span id="lfr-tools-name">'+name+'</span>').remove();
		$('#lfr-tools-right ul li a').attr('href', 'javascript:;;');
		jQuery( "#alepo-tabs" ).tabs({
			cache: true,
			ajaxOptions: {
				error: function( xhr, status, index, anchor ) {
					$( anchor.hash ).html(
						"Couldn't load this tab. We'll try to fix this as soon as possible. " );
				}
			}
		});
	});
</script>