<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil" %>
<%@page import="com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException"%>
<%@page import="com.liferay.portal.kernel.model.Layout"%>
<%@page import="com.liferay.portal.kernel.util.Base64" %>
<%@page import="java.nio.charset.StandardCharsets" %>

<%
	try{
	    Log logger=LogFactoryUtil.getLog("customer_view.jsp");
		String recId = new String(Base64.decode(request.getParameter("recId")), StandardCharsets.UTF_8);
		boolean isViewHierarchyShown = false;
		if(recId == null)
		{
			recId = (String) session.getAttribute("sessionRecId");
		}
		Subscriber subscriber= SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
		String name =subscriber.getSubscriberId();
		
		PortletURL backURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
		backURL.setParameter("mvcPath", "/subscriberdetails/view.jsp");
		long plidsubscriberDetails=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"subscriberdetails_WAR_subscribermanagement");

        SubscriberDetail parentDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(new Long(recId));
        String rootId = parentDetails.getParentMbrSubscriberId();
        long rootIndex = parentDetails.getMbrUserIndex();
        if (parentDetails.getMbrUserIndex() > 0) {
            SubscriberHierarchy subHierarchy = SubscriberHierarchyLocalServiceUtil.findBySubscriberIndex(new Long(recId));
            if (subHierarchy != null) {
                rootIndex = subHierarchy.getRootUserIndex();
                try {
                    Subscriber root = SubscriberLocalServiceUtil.getSubscriber(rootIndex);
                    rootId = root.getSubscriberId();
                    isViewHierarchyShown = true;
                } catch (NoSuchSubscriberException e) {}
            }
        }
        if (parentDetails.getIsMbr()) {
            isViewHierarchyShown = true;
        }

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

	public boolean isDocumentsUploadShowable(String tabName)
	{
		// Check if this is the Documents Upload tab
		if(!"CUSTOMER_DETAILS_UPLOAD_DOCUMENT".equalsIgnoreCase(tabName)){
			return true; // Allow all other tabs
		}

		// For Documents Upload tab, check system configuration
		try{
			String enableDocumentsUpload = SystemConfigurationsLocalServiceUtil
				.getSystemConfigurationValue("admin", "PrivacySettings", "EnableDocumentsUpload");

			if(enableDocumentsUpload == null || enableDocumentsUpload.trim().isEmpty()){

				return false; // Hidden by default for privacy
			}

			boolean isEnabled = "true".equalsIgnoreCase(enableDocumentsUpload.trim()) || "1".equals(enableDocumentsUpload.trim());
			return isEnabled;
		}catch(Exception e){
			// On any error, default to hidden for privacy
			Log logger = LogFactoryUtil.getLog("customer_view.jsp");
			logger.error("Error checking Documents Upload configuration: " + e.getMessage(), e);
			return false;
		}
	}

%>
<liferay-portlet:renderURL plid="<%=plidsubscriberDetails%>"
				portletName="subscriberdetails_WAR_subscribermanagement" windowState="pop_up" varImpl="sendMailUrl">
				<portlet:param name="mvcPath" value="/subscriberdetails/sendEmailToSubscribers.jsp" />
				<portlet:param name="userIndex" value="${cusPojo.subscriber.subscriberIndex}" />
				<portlet:param name="userId" value="${cusPojo.subscriber.subscriberId}" />
			</liferay-portlet:renderURL>
 <div class="subscriber-wrapper">
 <div class="360-holder">
        	<%@ include file="360head.jsp"%>
 </div>
<alepo-core:div class="card customtabs">
		<alepo-core:div class="user-card-body">
			<alepo-core:div id="alepo-tabs" class="px-0">
				<ul class="">
					<%
					// Get current company ID from theme display
					long currentCompanyId = themeDisplay.getCompanyId();
					// Use the new multi-tenant aware method
					List<CustomerViewTab> tabs = CustomerViewTabLocalServiceUtil.getCustomerViewTabsForCompany(currentCompanyId);
					Map<String,Integer> tabsMap = new HashMap<String,Integer>();
					int tabindex=0;
					for(CustomerViewTab tab :tabs){
					   		int activeFlag = tab.getActive() ? 1 : 0;
					    	if(activeFlag == 1 && isShowable(tab.getTabName()) && isEDRMenuShowable(tab.getTabName()) &&
								isServiceOrderMenuShowable(tab.getTabName()) && isDocumentsUploadShowable(tab.getTabName()))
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
</div>
<script type="text/javascript">
    function initScrollableTabs(tabsSelector) {
        const $tabsNav = $(`${tabsSelector} .ui-tabs-nav`);
        let isMouseDown = false;
        let startX;
        let scrollLeft;

        $tabsNav.on('wheel', function(event) {
            if (event.originalEvent.deltaY !== 0) {
                event.preventDefault();
                $(this).scrollLeft($(this).scrollLeft() + event.originalEvent.deltaY);
            }
        });

        $tabsNav.on('mousedown', function(e) {
            isMouseDown = true;
            startX = e.pageX - $tabsNav.offset().left;
            scrollLeft = $tabsNav.scrollLeft();
        });

        $(document).on('mouseup', function() {
            isMouseDown = false;
        });

        $(document).on('mousemove', function(e) {
            if (!isMouseDown) return;
            e.preventDefault();
            const x = e.pageX - $tabsNav.offset().left;
            const walk = (x - startX) * 2;
            $tabsNav.scrollLeft(scrollLeft - walk);
        });
    }
     initScrollableTabs("#alepo-tabs");
jQuery(document).ready(function()
	{
	<%if (!isViewHierarchyShown) {%>
        $('#tab-15').hide();
    <%}%>
     initScrollableTabs("#alepo-tabs");
    });
	function navigateToListPage()
	{
		location.href='<%=backURL.toString()%>'
	}
	
	window.onpopstate = function(event) {
		navigateToListPage();
	};
	
	AUI().use('liferay-loader', function(A) {
	    Liferay.Loader.require('frontend-js-tabs-support-web@2.0.0', function(TabsSupport) {
	        console.log('TabsSupport module loaded successfully');
	        var name = '<%=StringEscapeUtils.escapeJavaScript(name)%>';
			$("#lfr-tools-right ul li a:last").before('<span id="lfr-tools-name">'+name+'</span>').remove();
			$('#lfr-tools-right ul li a').attr('href', 'javascript: void(0);');
			//initializing Jquery UI Tabs
			var loadedTabs = {};
			var tabs = jQuery( "#alepo-tabs" ).tabs({
				beforeLoad: function(event, ui) {
					checkUserLoggedStatus(); //checking login status before proceeding
					var tabId = ui.tab.attr("id");
					// Check if the tab content is already loaded
			        if (loadedTabs[tabId]) {
			        	return true; // Changed to true to make Datepicker work inside Tabs Page reloads everytime
			        }
			        else {
			        	var panelId = ui.tab.attr("aria-controls");
			        	$('#'+panelId).html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
			        }
				},
				load: function(event, ui) {
				     initScrollableTabs("#alepo-tabs");
					var tabId = ui.tab.attr("id");
					// Mark the tab content as loaded
			        loadedTabs[tabId] = true;
			        $('input.datepicker').datepicker('destroy').datepicker();
	                $('#ui-datepicker-div').remove();
	                $('.datepicker').datepicker(event,ui);
	                $('.lexicon-icon-shortcut').hide();               
				}
			});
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
	        
	        if (TabsSupport && TabsSupport.default) {
	            var tabsSupport = new TabsSupport.default();
	            tabsSupport.init('#alepo-tabs');
	        }
	    }, function(error) {
	        console.error('Failed to load the TabsSupport module:', error);
	        Liferay.fire('initFailure', {
	            error: error,
	            module: 'frontend-js-tabs-support-web@2.0.0'
	        });
	    });
	});
	
	
</script>

<%}catch(Exception e){ %>

<span class="response portlet-msg-error">Error Fetching User</span>

<%} %>