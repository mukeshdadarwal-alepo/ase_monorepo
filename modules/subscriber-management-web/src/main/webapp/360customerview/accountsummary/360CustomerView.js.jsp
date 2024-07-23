<jsp:directive.include file="../../init.jsp"/>

<%
	String recId = (String) request.getParameter("recId");
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
	SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(recId));
	HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest);
	httpRequest = PortalUtil.getOriginalServletRequest(httpRequest);

	List<CustomerViewTab> customerViewTabs = CustomerViewTabLocalServiceUtil.getCustomerViewTabs(0, CustomerViewTabLocalServiceUtil.getCustomerViewTabsCount());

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
            $currentTabPanel.html('<span class="processing"><i class="fa-solid fa-spinner fa-spin"></i></span>');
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
    $(document).ready(function() {

        const $tabsNav = $("#alepo-tabs .ui-tabs-nav");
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
    });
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
		modalPopup('<liferay-ui:message key="SEND_SMS" />', url,'450','490');
	}
</script>