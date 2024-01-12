<%@page import="java.util.Date"%>

<%@page import="org.apache.commons.lang.StringEscapeUtils"%>
<%@page import="org.apache.axis.utils.StringUtils"%>

<%@page import="com.liferay.portlet.PortletURLFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.*"%>
<%@page import="com.liferay.portal.util.PortalUtil"%>

<%@page import="com.alepo.product.ase.service.CustomerViewHistoryTabLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.CustomerViewHistoryTab"%>

<%@ include file="../init.jsp"%>

<script type="text/javascript" src="<%=ctxPath%>/html/js/custom.js"></script>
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
	
	DynamicQuery userHistoryQuery = DynamicQueryFactoryUtil.forClass(SubscriberHistory.class).add(
            PropertyFactoryUtil.forName("primaryKey.userIndex").eq(Long.parseLong(recId)));
	List<SubscriberHistory> usershistoryList = (List)SubscriberHistoryLocalServiceUtil.dynamicQuery(userHistoryQuery);
	for (Object object : usershistoryList) 
	{
	     users = (SubscriberHistory) object;
	}
	DynamicQuery userDetailsHistoryQuery = DynamicQueryFactoryUtil.forClass(SubscriberDetailHistory.class).add(
            PropertyFactoryUtil.forName("primaryKey.userIndex").eq(Long.parseLong(recId)));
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
		name = users.getUserId() + " (" + userDetails.getFirstName() + " " + userDetails.getLastName() +")";
	}
%>

<div class="customtabs ">
	<div id="tabs">
		<ul>	
		<%	List<CustomerViewHistoryTab> tabs = CustomerViewHistoryTabLocalServiceUtil.getCustomerViewHistoryTabs(0, CustomerViewHistoryTabLocalServiceUtil.getCustomerViewHistoryTabsCount());
			for(CustomerViewHistoryTab tab :tabs)
			{
				String portletId= tab.getPortletId();
				long currentTime = System.currentTimeMillis();
				long plid1 = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), portletId);
				PortletURL portletURL = PortletURLFactoryUtil.create(httpRequest, portletId, plid1, PortletRequest.RENDER_PHASE);
				portletURL.setParameter("p_p_state", "exclusive");
				portletURL.setParameter("CMD", tab.getCmd());
				portletURL.setParameter("recId", recId);
				portletURL.setParameter("displayActive", String.valueOf(false));
				portletURL.setParameter("displayDeleted", String.valueOf(true));
				portletURL.setParameter("refreshTime", String.valueOf(currentTime));
		%>
			<li><a id='tab-<%=tab.getTabIndex()%>' href="<%=portletURL%>"><liferay-ui:message key="<%=tab.getTabName() %>"/></a></li>
		<%	}	%>		
		</ul>	
	</div>
</div>
<style>
select[name=alepo-usershistory-deleted-users-table_length]{
	min-width: 50px;
    width: 10px;
}
</style>
<script type="text/javascript">
	jQuery(document).ready(function(){
		$("#lfr-tools-right ul li a:last").before('<span id="lfr-tools-name"><%=StringEscapeUtils.escapeJavaScript(name)%></span>').remove();
		$('#lfr-tools-right ul li a').attr('href', 'javascript:;;');
		jQuery( "#tabs" ).tabs({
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
