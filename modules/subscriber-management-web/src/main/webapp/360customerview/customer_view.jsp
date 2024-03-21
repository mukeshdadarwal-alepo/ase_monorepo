<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil" %>
<%@page import="com.liferay.portal.kernel.model.Layout"%>

<%
	Log logger=LogFactoryUtil.getLog("customer_view.jsp");
	String recId = (String) request.getParameter("recId");
	try{
		if(recId == null)
		{
			recId = (String) session.getAttribute("sessionRecId");
		}
		Subscriber subscriber= SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
		String name =subscriber.getSubscriberId();
		
		PortletURL backURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
		backURL.setParameter("mvcPath", "/subscriberdetails/view.jsp");
		long plidsubscriberDetails=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"subscriberdetails_WAR_subscribermanagement");
%>

<%!
	public boolean isEDRMenuShowable(String tabName)
	{
    	boolean flag=false;
	    try{
	    	if("VIEW_EDR".equalsIgnoreCase(tabName)){
	    	    tabName="PCRFEnabled";
	    	}else if("VIEW_CDR".equalsIgnoreCase(tabName)){
	    	    tabName="AAAEnabled";
	    	}else if("VIEW_OCS_EDR".equalsIgnoreCase(tabName)){
	    	    tabName="OCSEnabled";
	    	}
	    	return !("0".equalsIgnoreCase(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "EDRMENU", tabName)));
	    }catch(Exception e){
	        
	    }
	    return flag;
	}

	public boolean isServiceOrderMenuShowable(String tabName)
	{
    	boolean flag=false;
	    try{
			if("SERVICE_ORDER".equalsIgnoreCase(tabName)){
	    	    tabName="IsServiceOrderShowable";
	    	}
	    	return !("false".equalsIgnoreCase(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "ExternalSystems", tabName)));
	    }catch(Exception e){
	        
	    }
	    return flag;
	}

%>
<liferay-portlet:renderURL plid="<%=plidsubscriberDetails%>"
				portletName="subscriberdetails_WAR_subscribermanagement" windowState="pop_up" varImpl="sendMailUrl">
				<portlet:param name="mvcPath" value="/subscriberdetails/sendEmailToSubscribers.jsp" />
				<portlet:param name="userIndex" value="${cusPojo.subscriber.subscriberIndex}" />
				<portlet:param name="userId" value="${cusPojo.subscriber.subscriberId}" />
			</liferay-portlet:renderURL>
 <div class="360-holder">
        	<%@ include file="360head.jsp"%>
 </div>
<alepo-core:div class="card customtabs">
		<alepo-core:div class="user-card-body">
			<alepo-core:div id="alepo-tabs">
				<ul>	
					<%
					List<CustomerViewTab> tabs = CustomerViewTabLocalServiceUtil.getCustomerViewTabs(0, CustomerViewTabLocalServiceUtil.getCustomerViewTabsCount());
					Map<String,Integer> tabsMap = new HashMap<String,Integer>();
					int tabindex=0;
					for(CustomerViewTab tab :tabs){
					    if(isShowable(tab.getTabName()) && isEDRMenuShowable(tab.getTabName()) && 
								isServiceOrderMenuShowable(tab.getTabName()))
					    	{
						    	try{
								long currentTime = System.currentTimeMillis();
							    long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, tab.getPortletId());
								PortletURL portletURL = PortletURLFactoryUtil.create(request, tab.getPortletId(), plidVal, PortletRequest.RENDER_PHASE);
								tabsMap.put(tab.getTabName(),tabindex++);
								String[] CMDARRAY=tab.getCmd().split("&");
								portletURL.setParameter("mvcPath",CMDARRAY[0]);
								if(CMDARRAY.length>1){
								    for(int index = 1 ; index < CMDARRAY.length;index++ ){
								        String[] paramKeyValuePair = CMDARRAY[index].split("=");
								        portletURL.setParameter(paramKeyValuePair[0] , paramKeyValuePair[1]);
								    }
								}
								portletURL.setParameter("displayActive", String.valueOf(true));
								portletURL.setParameter("displayDeleted", String.valueOf(false));
								portletURL.setParameter("recId",recId);
								portletURL.setParameter("userIndex",recId);
								portletURL.setParameter("refreshTime",String.valueOf(currentTime));
								portletURL.setParameter("isFromCust360","true");
								portletURL.setParameter("userId",name);
								portletURL.setWindowState(LiferayWindowState.POP_UP);
							%>
							<li id='tabId-<%=tab.getTabIndex()%>'>
								<a id='tab-<%=tab.getTabIndex()%>' href="<%=portletURL%>"><liferay-ui:message key="<%=tab.getTabName() %>"/></a></li>
							<% 
						    	}catch(Exception e){
						    	    logger.error("Exception while loading tabs : " + e.getMessage());
						    	}
						}
					} 
					session.setAttribute("tabsMap", tabsMap);
					%>		
					
				</ul>
			</alepo-core:div>
		</alepo-core:div>
</alepo-core:div>

<script type="text/javascript">
	function navigateToListPage()
	{
		location.href='<%=backURL.toString()%>'
	}
	
	window.onpopstate = function(event) {
		navigateToListPage();
	};
		
    jQuery(document).ready(function(){
    	var name = '<%=StringEscapeUtils.escapeJavaScript(name)%>';
		$("#lfr-tools-right ul li a:last").before('<span id="lfr-tools-name">'+name+'</span>').remove();
		$('#lfr-tools-right ul li a').attr('href', 'javascript: void(0);');
		//initializing Jquery UI Tabs
		var loadedTabs = {};
		jQuery( "#alepo-tabs" ).tabs({
			beforeLoad: function(event, ui) {
				checkUserLoggedStatus(); //checking login status before proceeding
				var tabId = ui.tab.attr("id");
				// Check if the tab content is already loaded
		        if (loadedTabs[tabId]) {
		        	return true; // Changed to true to make Datepicker work inside Tabs Page reloads everytime
		        }
		        else {
		        	var panelId = ui.tab.attr("aria-controls");
		        	$('#'+panelId).html('<span class="processing">&nbsp;</span>');
		        }
			},
			load: function(event, ui) {
				var tabId = ui.tab.attr("id");
				// Mark the tab content as loaded
		        loadedTabs[tabId] = true;
		        $('input.datepicker').datepicker('destroy').datepicker();
                $('#ui-datepicker-div').remove();
                $('.datepicker').datepicker(event,ui);
                $('.lexicon-icon-shortcut').addClass('float-right mt-1');
			}
		});
		var tabs = $("#alepo-tabs").tabs(); 
		var tabUserIndex = <%=recId%>;
		tabs.on("tabsactivate", function(event, ui) {
			  var selectedTabIndex = ui.newTab.index();
			  sessionStorage.setItem("selectedTabIndex", selectedTabIndex);
			  sessionStorage.setItem("tabUserIndex", tabUserIndex);
			});
			var storedTabIndex = sessionStorage.getItem("selectedTabIndex");
			var storedUserIndex = sessionStorage.getItem("tabUserIndex");
			if (storedTabIndex !== null && storedUserIndex == tabUserIndex) {
			  tabs.tabs("option", "active", parseInt(storedTabIndex));
		}
			$('.portlet-topper').css('height', '0px');
	});
</script>

<%}catch(Exception e){ %>

<span class="response portlet-msg-error">Error Fetching User [User Index=<%=recId %>]</span>

<%} %>