<jsp:directive.include file="../../init.jsp"/>
<%@page import="com.liferay.portal.util.PortalUtil"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.liferay.portlet.PortletURLFactoryUtil"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>

<%
	String recId = (String) request.getParameter("recId");
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
	SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(recId));
	HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest);
	httpRequest = PortalUtil.getOriginalServletRequest(httpRequest);

	List<CustomerViewTab> customerViewTabs = CustomerViewTabLocalServiceUtil.getCustomerViewTabs(0, CustomerViewTabLocalServiceUtil.getCustomerViewTabsCount());

	PortletURL refreshURL_360head = PortletURLFactoryUtil.create(httpRequest, "customerview_WAR_subscribermanagement5231",
	        PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), "customerview_WAR_subscribermanagement5231"), 
	        PortletRequest.RENDER_PHASE);
	refreshURL_360head.setParameter("p_p_state", "exclusive");
	refreshURL_360head.setParameter("CMD", "360head");
	refreshURL_360head.setParameter("recId", recId);
	refreshURL_360head.setParameter("refreshTime", String.valueOf(System.currentTimeMillis()));
	refreshURL_360head.setParameter("userId", subscriber.getSubscriberId());

	PortletURL customerview_refreshURL = PortletURLFactoryUtil.create(httpRequest, "customerview_WAR_subscribermanagement5231", 
	        PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), "customerview_WAR_subscribermanagement5231"), 
	        PortletRequest.RENDER_PHASE);
	customerview_refreshURL.setParameter("p_p_state", "exclusive");
	customerview_refreshURL.setParameter("CMD", "_CMD_");
	customerview_refreshURL.setParameter("recId", recId);
	customerview_refreshURL.setParameter("refreshTime", String.valueOf(System.currentTimeMillis()));
	customerview_refreshURL.setParameter("userId", subscriber.getSubscriberId());

	PortletURL accounthistory_refreshURL = PortletURLFactoryUtil.create(httpRequest, "accounthistory_WAR_administrator5231", 
	        PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), "accounthistory_WAR_administrator5231"), 
	        PortletRequest.RENDER_PHASE);
	accounthistory_refreshURL.setParameter("p_p_state", "exclusive");
	accounthistory_refreshURL.setParameter("CMD", "_CMD_");
	accounthistory_refreshURL.setParameter("recId", recId);
	accounthistory_refreshURL.setParameter("refreshTime", String.valueOf(System.currentTimeMillis()));
	accounthistory_refreshURL.setParameter("userId", subscriber.getSubscriberId());
	accounthistory_refreshURL.setParameter("isFromCust360", "true");
	accounthistory_refreshURL.setParameter("displayActive", "true");
	accounthistory_refreshURL.setParameter("displayDeleted", "false");

	PortletURL troubleticket_refreshURL = PortletURLFactoryUtil.create(httpRequest, "troubleticket_WAR_troubleticket5231", 
	        PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), "troubleticket_WAR_troubleticket5231"), 
	        PortletRequest.RENDER_PHASE);
	troubleticket_refreshURL.setParameter("p_p_state", "exclusive");
	troubleticket_refreshURL.setParameter("CMD", "_CMD_");
	troubleticket_refreshURL.setParameter("recId", recId);
	troubleticket_refreshURL.setParameter("refreshTime", String.valueOf(System.currentTimeMillis()));
	troubleticket_refreshURL.setParameter("userId", subscriber.getSubscriberId());

	PortletURL pcrfaccumulatedusage_refreshURL = PortletURLFactoryUtil.create(httpRequest, "pcrfaccumulatedusage_WAR_subscribermanagement5231", 
	        PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), "pcrfaccumulatedusage_WAR_subscribermanagement5231"), 
	        PortletRequest.RENDER_PHASE);
	pcrfaccumulatedusage_refreshURL.setParameter("p_p_state", "exclusive");
	pcrfaccumulatedusage_refreshURL.setParameter("CMD", "_CMD_");
	pcrfaccumulatedusage_refreshURL.setParameter("recId", recId);
	pcrfaccumulatedusage_refreshURL.setParameter("refreshTime", String.valueOf(System.currentTimeMillis()));
	pcrfaccumulatedusage_refreshURL.setParameter("userId", subscriber.getSubscriberId());

	PortletURL userdocuments_refreshURL = PortletURLFactoryUtil.create(httpRequest, "userdocuments_WAR_subscribermanagement5231", 
	        PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), "userdocuments_WAR_subscribermanagement5231"), 
	        PortletRequest.RENDER_PHASE);
	userdocuments_refreshURL.setParameter("p_p_state", "exclusive");
	userdocuments_refreshURL.setParameter("CMD", "_CMD_");
	userdocuments_refreshURL.setParameter("recId", recId);
	userdocuments_refreshURL.setParameter("refreshTime", String.valueOf(System.currentTimeMillis()));
	userdocuments_refreshURL.setParameter("userId", subscriber.getSubscriberId());

	PortletURL provisioninglogs_refreshURL = PortletURLFactoryUtil.create(httpRequest, "provisioninglogs_WAR_provisioning5231", 
	        PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), "provisioninglogs_WAR_provisioning5231"), 
	        PortletRequest.RENDER_PHASE);
	provisioninglogs_refreshURL.setParameter("p_p_state", "exclusive");
	provisioninglogs_refreshURL.setParameter("CMD", "_CMD_");
	provisioninglogs_refreshURL.setParameter("recId", recId);
	provisioninglogs_refreshURL.setParameter("refreshTime", String.valueOf(System.currentTimeMillis()));
	provisioninglogs_refreshURL.setParameter("userId", subscriber.getSubscriberId());
	
	PortletURL sessioncalls_refreshURL = PortletURLFactoryUtil.create(httpRequest, "sessioncalls_WAR_ratingcharging5231", 
	        PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), "sessioncalls_WAR_ratingcharging5231"), 
	        PortletRequest.RENDER_PHASE);
	sessioncalls_refreshURL.setParameter("p_p_state", "exclusive");
	sessioncalls_refreshURL.setParameter("CMD", "_CMD_");
	sessioncalls_refreshURL.setParameter("recId", recId);
	sessioncalls_refreshURL.setParameter("refreshTime", String.valueOf(System.currentTimeMillis()));
	sessioncalls_refreshURL.setParameter("userId", subscriber.getSubscriberId());
%>


<script type="text/javascript" language="javascript" src="<%=ctxPath%>/html/js/custom.js">		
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
	});
    
	//Method to refresh the current tab on 360 and 360 head
	function reloadAccountSummary()
	{
		var refreshURL = '';	
	  	let tabId = document.getElementsByClassName("current")[0].firstElementChild.getAttribute("id").substring(4);
	         
	  	switch(portletIdMap.get(tabId)) 
	  	{
	  		case 'customerview_WAR_subscribermanagement5231':
	  			refreshURL = '<%=customerview_refreshURL%>';
	  			break;
	  		case 'accounthistory_WAR_administrator5231':
		  		refreshURL = '<%=accounthistory_refreshURL%>';
		  		break;
		  	case 'troubleticket_WAR_troubleticket5231':
	  			refreshURL = '<%=troubleticket_refreshURL%>';
	  			break;	  
	  		case 'pcrfaccumulatedusage_WAR_subscribermanagement5231':
		  		refreshURL = '<%=pcrfaccumulatedusage_refreshURL%>';
		  		break;	  
	  		case 'userdocuments_WAR_subscribermanagement5231':
		  	  	refreshURL = '<%=userdocuments_refreshURL%>';
		  	  	break;	  	    
	  		case 'provisioninglogs_WAR_provisioning5231':
		  	   	refreshURL = '<%=provisioninglogs_refreshURL%>';
		  	   	break;	   	  	    
	  		case 'sessioncalls_WAR_ratingcharging5231':
		  	   	refreshURL = '<%=sessioncalls_refreshURL%>';
		  	   	break;
	  		default:
		  		refreshURL = '<%=customerview_refreshURL%>';
	  	}
	  	
	  	refreshURL = refreshURL.replace('_CMD_', cmdMap.get(tabId));
	  	console.log("URL to be refreshed " + refreshURL);
	  
	  	var currentTime = '<%=request.getSession().getCreationTime()%>';
	  	$('#actions-alepo-acountSummary-fm').html('<span class="processing">&nbsp;</span>');
	  	    
	  	jQuery.get(refreshURL,function(data)
	  	{
	  		$($('#tab-'+tabId).attr('href')).html(data + '<script type="text/javascript" src="/wintersky-theme/javascript/ase/onload.js?t=' + currentTime + '">');
			
	  		var userId = $('#block1 .userId').text();
	  		jQuery.get('<%=refreshURL_360head%>',function(headData)
	  		{
	  			$(".360head").html($(headData).find(".360head").html());
	  			$('#lfr-tools-name').html(userId + ' (' + $(".360head .boldName").text() + ') ');
	  			$('#lfr-tools-name').append(" "+$(".stateOfUser").text());
	  		});
	  	});  			
	}

	
	function openTab(index){
		$('#tabs').tabs('select', index);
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
					$.blockUI({ message: '<h3><img src="/wintersky-theme/javascript/ase/html/images/wait30trans.gif" /> Processing...</h3>' });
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
		
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		$("#collapse_block1").click(function(){
			$("#table1").toggle("slow");
			var $image = $("#collapse_block1");
			if ($image.attr("src") == "/ase-5.2.3.1/html/images/arrow_up.png")
   				$image.attr("src", "/ase-5.2.3.1/html/images/arrow_down.png");
			else
   				$image.attr("src", "/ase-5.2.3.1/html/images/arrow_up.png");
		});	
		
		$("#collapse_block2").click(function(){
			$("#table2").toggle("slow");	
			var $image = $("#collapse_block2");
			if ($image.attr("src") == "/ase-5.2.3.1/html/images/arrow_up.png")
   					$image.attr("src", "/ase-5.2.3.1/html/images/arrow_down.png");
			else
   					$image.attr("src", "/ase-5.2.3.1/html/images/arrow_up.png");	
		});	
	});

	function reloadCompletePage(userId, userIndex){
		//alert("reloading page");
		<%
		long plidVal11 = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement5231");
		%>
		var url = Liferay.PortletURL.createRenderURL();
		url.setPlid('<%=plidVal11%>');
		url.setPortletId('customerview_WAR_subscribermanagement5231');
		url.setPortletMode("view");
		url.setParameter("struts_action", "/ase/customerview_action");
		url.setParameter("CMD", "view");
		url.setParameter("refreshTime", new Date().getTime());
		url.setParameter("recId", "${cusPojo.subscriber.subscriberIndex}");		
		url.setParameter("userIndex","${cusPojo.subscriber.subscriberIndex}");
		window.location=url + "&" + "userId" + "=" + "${cusPojo.subscriber.subscriberId}";
		
	}
	
	
	function sendEmail() {	
		<%
		String emailName = "subscriberdetails_WAR_subscribermanagement5231";
		long emailPlidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"subscriberdetails_WAR_subscribermanagement5231");
		PortletURL emailUrl = new PortletURLImpl(request, emailName, emailPlidVal, PortletRequest.RENDER_PHASE);
		emailUrl.setParameter("struts_action", "/ase/processSmsEmail_action"); 
		emailUrl.setParameter("CMD", "sendemail");
		emailUrl.setWindowState(LiferayWindowState.POP_UP);
		%>
		var url = '<%= emailUrl %>' + '&_' + '<%=emailName%>' + '_userIndex=' + '<%=recId%>' + '&' + 'isFromCustomerList=true';
		modalPopup('<liferay-ui:message key="SEND_EMAIL"/>', url); 
	}
	
	function sendSms() {
		<%
		String smsName = "subscriberdetails_WAR_subscribermanagement5231";
		long smsPlidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"subscriberdetails_WAR_subscribermanagement5231");
		PortletURL smsUrl = new PortletURLImpl(request, smsName, smsPlidVal, PortletRequest.RENDER_PHASE);
		smsUrl.setParameter("struts_action", "/ase/processSmsEmail_action"); 
		smsUrl.setParameter("CMD", "sendpassword");
		smsUrl.setWindowState(LiferayWindowState.POP_UP);
		%>
		var url = '<%=smsUrl %>' + '&_' + '<%=smsName%>' + '_userIndex=' + '<%=recId%>' + '&' + 'isFromCustomerList=true';
		modalPopup('<liferay-ui:message key="SEND_SMS" />', url);
	}
</script>