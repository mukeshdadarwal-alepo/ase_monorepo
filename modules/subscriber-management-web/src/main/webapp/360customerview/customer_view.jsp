<%@page import="com.liferay.portlet.PortletURLFactoryUtil"%>
<%@ page isELIgnored="false" %>

<%@ include file="../init.jsp"%>
<%@page import="com.alepo.product.ase.model.CustomerViewTab"%>
<%@page import="com.alepo.product.ase.service.CustomerViewTabLocalServiceUtil"%>
<script type="text/javascript" src="<%=ctxPath %>/html/js/ckeditor/ckeditor.js"></script>
<%
	String recId = (String) request.getParameter("recId");
	try{
		if(recId == null)
		{
			recId = (String) session.getAttribute("sessionRecId");
		}
		HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest); 
		
	long plidsubscriberDetails=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"subscriberdetails_WAR_subscribermanagement5231");
	long timeStamp=new Date().getTime();		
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
<link href="<%=ctxPath %>/html/360customerview/bower_components/bootstrap/dist/css/bootstrap.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/html/360customerview/bower_components/font-awesome/css/font-awesome.min.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/html/360customerview/bower_components/alepo/css/accountsummary.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/html/360customerview/css/custom.css?t=<%=timeStamp %>" rel="stylesheet">


<liferay-portlet:renderURL plid="<%=plidsubscriberDetails%>" 
										portletName="subscriberdetails_WAR_subscribermanagement5231" windowState="exclusive" varImpl="sendMailUrl">
				<portlet:param name="struts_action" value="/ase/processSmsEmail_action" />
				<portlet:param name="userIndex" value="${cusPojo.subscriber.subscriberIndex}" />
				<portlet:param name="userId" value="${cusPojo.subscriber.subscriberId}" />
			</liferay-portlet:renderURL>
			
<div class="customtabs">
	<div class="360-holder">
		<%@ include file="360head.jsp"%>
	</div>
	<div id="tabs">
		<ul>	
		<%
			List<CustomerViewTab> tabs = CustomerViewTabLocalServiceUtil.getCustomerViewTabs(0, CustomerViewTabLocalServiceUtil.getCustomerViewTabsCount());
			Map<String,Integer> tabsMap = new HashMap<String,Integer>();
			int tabindex = 0;
			for(CustomerViewTab tab :tabs)
			{
			    if(isShowable(tab.getTabName()) && isEDRMenuShowable(tab.getTabName()) && 
					isServiceOrderMenuShowable(tab.getTabName()))
		    	{
			        	String portletId= tab.getPortletId();					
						long currentTime = System.currentTimeMillis();
						long plid1 = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), portletId);

						PortletURL portletURL = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
						tabsMap.put(tab.getTabName(),tabindex++);
						portletURL.setParameter("p_p_state","exclusive");
						portletURL.setParameter("CMD",tab.getCmd());
						portletURL.setParameter("displayActive", String.valueOf(true));
						portletURL.setParameter("displayDeleted", String.valueOf(false));
						portletURL.setParameter("recId",recId);
						portletURL.setParameter("refreshTime",String.valueOf(currentTime));
						portletURL.setParameter("from360","true");
				%>
					<li><a id='tab-<%=tab.getTabIndex()%>' href="<%=portletURL%>"><liferay-ui:message key="<%=tab.getTabName() %>"/></a></li>
				<% 
		    	}
			} 
			session.setAttribute("tabsMap", tabsMap);
		%>		
		</ul>	
	</div>
</div>
<script>
    jQuery(document).ready(function(){
    	var name = "${cusPojo.subscriberDetail.firstName } ${cusPojo.subscriberDetail.lastName }";
    	var userId = "${cusPojo.subscriber.subscriberId }";
    	$('#lfr-tools-name').html(userId +' (' + name + ')' );
		$("#lfr-tools-right ul li a:last").before('<span id="lfr-tools-name">'+ userId + ' (' +name+ ')' +'</span>').remove();
		$('#lfr-tools-right ul li a').attr('href', 'javascript: void(0);');
		jQuery("#ttAll").click(function(){
			var arrListTabs = jQuery("#tabs li");
			jQuery.each( arrListTabs, function( i, val ) {
				  if (jQuery(val).find("a").html()=="Tickets"){
					  jQuery(val).find("a").click();
				  }
			});
				 
			
			
			
		});
		jQuery( "#tabs" ).tabs({
			cache: true,
			ajaxOptions: {
				error: function( xhr, status, index, anchor ) {
					$( anchor.hash ).html("Couldn't load this tab. We'll try to fix this as soon as possible. " );
				}
			},
			load: function(event, ui) { 
				$("#tabs").append('<script type="text/javascript" src="/wintersky-theme/javascript/ase/onload.js" />');
			}
		});
	});
	
</script>

<%	} catch(Exception e) {e.printStackTrace(); %>
		<span class="response portlet-msg-error">User Account Closed / Deleted For [User Index=<%=recId %>]</span>
<%	} %>