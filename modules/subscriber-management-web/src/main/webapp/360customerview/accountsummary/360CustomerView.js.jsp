<jsp:directive.include file="../../init.jsp"/>

<%
	String recId = (String) request.getParameter("recId");
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
	SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(recId));
	HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest);
	httpRequest = PortalUtil.getOriginalServletRequest(httpRequest);

	List<CustomerViewTab> customerViewTabs = CustomerViewTabLocalServiceUtil.getCustomerViewTabs(0, CustomerViewTabLocalServiceUtil.getCustomerViewTabsCount());

	PortletURL refreshURL_360head = PortletURLFactoryUtil.create(httpRequest, "customerview_WAR_subscribermanagement",
	        PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), "customerview_WAR_subscribermanagement"), 
	        PortletRequest.RENDER_PHASE);
	refreshURL_360head.setParameter("p_p_state", "exclusive");
	refreshURL_360head.setParameter("CMD", "360head");
	refreshURL_360head.setParameter("recId", recId);
	refreshURL_360head.setParameter("refreshTime", String.valueOf(System.currentTimeMillis()));
	refreshURL_360head.setParameter("userId", subscriber.getSubscriberId());

	PortletURL customerview_refreshURL = PortletURLFactoryUtil.create(httpRequest, "customerview_WAR_subscribermanagement", 
	        PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), "customerview_WAR_subscribermanagement"), 
	        PortletRequest.RENDER_PHASE);
	customerview_refreshURL.setParameter("p_p_state", "exclusive");
	customerview_refreshURL.setParameter("CMD", "_CMD_");
	customerview_refreshURL.setParameter("recId", recId);
	customerview_refreshURL.setParameter("refreshTime", String.valueOf(System.currentTimeMillis()));
	customerview_refreshURL.setParameter("userId", subscriber.getSubscriberId());

	PortletURL accounthistory_refreshURL = PortletURLFactoryUtil.create(httpRequest, "accounthistory_WAR_administrator", 
	        PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), "accounthistory_WAR_administrator"), 
	        PortletRequest.RENDER_PHASE);
	accounthistory_refreshURL.setParameter("p_p_state", "exclusive");
	accounthistory_refreshURL.setParameter("CMD", "_CMD_");
	accounthistory_refreshURL.setParameter("recId", recId);
	accounthistory_refreshURL.setParameter("refreshTime", String.valueOf(System.currentTimeMillis()));
	accounthistory_refreshURL.setParameter("userId", subscriber.getSubscriberId());
	accounthistory_refreshURL.setParameter("isFromCust360", "true");
	accounthistory_refreshURL.setParameter("displayActive", "true");
	accounthistory_refreshURL.setParameter("displayDeleted", "false");

	PortletURL troubleticket_refreshURL = PortletURLFactoryUtil.create(httpRequest, "troubleticket_WAR_troubleticket", 
	        PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), "troubleticket_WAR_troubleticket"), 
	        PortletRequest.RENDER_PHASE);
	troubleticket_refreshURL.setParameter("p_p_state", "exclusive");
	troubleticket_refreshURL.setParameter("CMD", "_CMD_");
	troubleticket_refreshURL.setParameter("recId", recId);
	troubleticket_refreshURL.setParameter("refreshTime", String.valueOf(System.currentTimeMillis()));
	troubleticket_refreshURL.setParameter("userId", subscriber.getSubscriberId());

	PortletURL pcrfaccumulatedusage_refreshURL = PortletURLFactoryUtil.create(httpRequest, "pcrfaccumulatedusage_WAR_subscribermanagement", 
	        PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), "pcrfaccumulatedusage_WAR_subscribermanagement"), 
	        PortletRequest.RENDER_PHASE);
	pcrfaccumulatedusage_refreshURL.setParameter("p_p_state", "exclusive");
	pcrfaccumulatedusage_refreshURL.setParameter("CMD", "_CMD_");
	pcrfaccumulatedusage_refreshURL.setParameter("recId", recId);
	pcrfaccumulatedusage_refreshURL.setParameter("refreshTime", String.valueOf(System.currentTimeMillis()));
	pcrfaccumulatedusage_refreshURL.setParameter("userId", subscriber.getSubscriberId());

	PortletURL userdocuments_refreshURL = PortletURLFactoryUtil.create(httpRequest, "userdocuments_WAR_subscribermanagement", 
	        PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), "userdocuments_WAR_subscribermanagement"), 
	        PortletRequest.RENDER_PHASE);
	userdocuments_refreshURL.setParameter("p_p_state", "exclusive");
	userdocuments_refreshURL.setParameter("CMD", "_CMD_");
	userdocuments_refreshURL.setParameter("recId", recId);
	userdocuments_refreshURL.setParameter("refreshTime", String.valueOf(System.currentTimeMillis()));
	userdocuments_refreshURL.setParameter("userId", subscriber.getSubscriberId());

	PortletURL provisioninglogs_refreshURL = PortletURLFactoryUtil.create(httpRequest, "provisioninglogs_WAR_provisioning", 
	        PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), "provisioninglogs_WAR_provisioning"), 
	        PortletRequest.RENDER_PHASE);
	provisioninglogs_refreshURL.setParameter("p_p_state", "exclusive");
	provisioninglogs_refreshURL.setParameter("CMD", "_CMD_");
	provisioninglogs_refreshURL.setParameter("recId", recId);
	provisioninglogs_refreshURL.setParameter("refreshTime", String.valueOf(System.currentTimeMillis()));
	provisioninglogs_refreshURL.setParameter("userId", subscriber.getSubscriberId());
	
	PortletURL sessioncalls_refreshURL = PortletURLFactoryUtil.create(httpRequest, "sessioncalls_WAR_ratingcharging", 
	        PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), "sessioncalls_WAR_ratingcharging"), 
	        PortletRequest.RENDER_PHASE);
	sessioncalls_refreshURL.setParameter("p_p_state", "exclusive");
	sessioncalls_refreshURL.setParameter("CMD", "_CMD_");
	sessioncalls_refreshURL.setParameter("recId", recId);
	sessioncalls_refreshURL.setParameter("refreshTime", String.valueOf(System.currentTimeMillis()));
	sessioncalls_refreshURL.setParameter("userId", subscriber.getSubscriberId());
%>


<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/custom.js">		
</script>

<script type="text/javascript">

	var cmdMap = new Map();
	var portletIdMap = new Map();
  
	<% for(CustomerViewTab tab : customerViewTabs)
	{ %>
	    cmdMap.set('<%=String.valueOf(tab.getTabIndex())%>', '<%=tab.getCmd()%>');
	    portletIdMap.set('<%=String.valueOf(tab.getTabIndex())%>', '<%=tab.getPortletId()%>');
	<% } %>
	
	jQuery(document).ready(function()
	{
		var currentTime = '<%=request.getSession().getCreationTime()%>';
		$('#lfr-tools-name').append(" "+$(".stateOfUser").text());
		$('#reload-account-summary').click(function(){
            checkUserLoggedStatus(); //checking login status before proceeding
            refresh360();
        });
	});
    
    function refresh360() {
        var tabs = $("#alepo-tabs").tabs();
        var currentTabIndex = tabs.tabs("option", "active");
        var $currentTabAnchor = tabs.find(".ui-tabs-nav li:eq(" + currentTabIndex + ") a");
        var currentTabURL = $currentTabAnchor.attr("href"); // Assuming the href contains the URL or selector
        if (!currentTabURL.startsWith("#")) {
            var $currentTabPanel = $(tabs.find(".ui-tabs-panel").get(currentTabIndex));
            $currentTabPanel.html('<span class="processing">&nbsp;</span>');
            $.ajax({
                url: currentTabURL,
                success: function(data) {
                    $currentTabPanel.html(data);
                },
                error: function() {
                    console.error("Failed to load the content for the tab.");
                    $currentTabPanel.html('<span class="error">Error loading content.</span>');
                }
            });
        } else {
            console.log("The selected tab's content does not require reloading.");
        }
    }

	function openTab(index){
		$( "#alepo-tabs" ).tabs();
		$( "#alepo-tabs" ).tabs( "option", "active", index );
	}

	jQuery(document).ready(function(){
	
		$('.cancel-button').click(function(){
			Liferay.Popup.close(this);
		});	
	
		$('#alepo-acountSummary-fm').ajaxForm({
			dataType: 'json',
			beforeSubmit: function(){
				$('.response').remove();
				if($('#alepo-acountSummary-fm').valid()){
					$.blockUI({ message: '<h3><img src="/wintersky-theme/javascript/ase/images/wait30trans.gif" /> Processing...</h3>' });
					return true;
				}
				return false;
			}, 
		    success:    function(data) { 
				if(data.statusCode == 0)
	    		{
		    		$('.customtabs').parent('<filedset>').before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
				}
				else
				{
					$('.customtabs').parent('<filedset>').before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
				}
				$.unblockUI();
			}
		});
	});

	function reloadCompletePage(userId, userIndex){
		//alert("reloading page");
		<%
		long plidVal11 = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement");
		%>
		var url = Liferay.PortletURL.createRenderURL();
		url.setPlid('<%=plidVal11%>');
		url.setPortletId('customerview_WAR_subscribermanagement');
		url.setPortletMode("view");
		url.setParameter("mvcPath", "/360customerview/view.jsp");
		url.setParameter("CMD", "view");
		url.setParameter("refreshTime", new Date().getTime());
		url.setParameter("recId", "${cusPojo.subscriber.subscriberIndex}");		
		url.setParameter("userIndex","${cusPojo.subscriber.subscriberIndex}");
		window.location=url + "&" + "userId" + "=" + "${cusPojo.subscriber.subscriberId}";
		
	}
	
	
	function sendEmail() {	
		<%
		String emailName = "subscriberdetails_WAR_subscribermanagement";
		long emailPlidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"subscriberdetails_WAR_subscribermanagement");
		PortletURL emailUrl = PortletURLFactoryUtil.create(request, emailName, emailPlidVal, PortletRequest.RENDER_PHASE);
		emailUrl.setParameter("mvcPath", "/subscriberdetails/sendEmailToSubscribers.jsp");
		emailUrl.setParameter("CMD", "sendemail");
		emailUrl.setWindowState(LiferayWindowState.POP_UP);
		%>
		var url = '<%= emailUrl %>' + '&_' + '<%=emailName%>' + '_userIndex=' + '<%=recId%>' + '&' + 'isFromCustomerList=true';
		modalPopup('<liferay-ui:message key="SEND_EMAIL"/>', url ,'800','800');
	}
	
	function sendSms() {
		<%
		String smsName = "subscriberdetails_WAR_subscribermanagement";
		long smsPlidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"subscriberdetails_WAR_subscribermanagement");
		PortletURL smsUrl = PortletURLFactoryUtil.create(request, smsName, smsPlidVal, PortletRequest.RENDER_PHASE);
		smsUrl.setParameter("mvcPath", "/subscriberdetails/sendSmsToSubscribers.jsp"); 
		smsUrl.setParameter("CMD", "sendpassword");
		smsUrl.setWindowState(LiferayWindowState.POP_UP);
		%>
		var url = '<%=smsUrl %>' + '&_' + '<%=smsName%>' + '_userIndex=' + '<%=recId%>' + '&' + 'isFromCustomerList=true';
		modalPopup('<liferay-ui:message key="SEND_SMS" />', url,'450','465');
	}
</script>