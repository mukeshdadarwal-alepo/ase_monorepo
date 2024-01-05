<%@page import="com.alepo.constants.SubscriberState"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="java.util.Map.Entry"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.alepo.product.ase.model.Subscriber"%>
<%@page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="com.liferay.portal.theme.PortletDisplay"%>
<%@page import="com.liferay.portal.util.PortalUtil"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="java.util.List"%>
<%@ include file="../init.jsp"%>
<% long timeStamp=new Date().getTime();%>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/html/360customerview/js/jquery.treeview.js?<%=timeStamp %>"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/html/360customerview/js/jquery.cookie.js?<%=timeStamp %>"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/html/360customerview/js/tree_custom.js?<%=timeStamp %>"></script>
<style type="text/css">		
@import "<%=ctxPath%>/html/360customerview/css/jquery.treeview.css?<%=timeStamp %>";
@import "<%=ctxPath%>/html/css/css_wizard/togglebutton.css?<%=timeStamp%>";
</style>
<%
	Log logger=LogFactoryUtil.getLog("customerservices.jsp");
	long subscriberIndex = ParamUtil.getLong(request, "recId", 0);
	
	logger.info("subscriberIndex"+ subscriberIndex);
	String subscriberId="";
	Subscriber subscriber = null;
	if(subscriberIndex>0)
	{
	    	subscriber =SubscriberLocalServiceUtil.getSubscriber(new Long(subscriberIndex));
	    	subscriberId = subscriber.getSubscriberId();
			logger.info("subscriberId : "+ subscriberId);
	}
	
	
	//added ajax specific code
	HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest); 
	httpRequest = PortalUtil.getOriginalServletRequest(httpRequest);
	PortletDisplay portletDislay = themeDisplay.getPortletDisplay();
	String portletId = portletDislay.getId();
	
	
	String strutsPath = "/ase/managedaddonservices_action";
	PortletURL treepaneURL=renderResponse.createRenderURL();
	treepaneURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	treepaneURL.setParameter("struts_action", strutsPath);
	treepaneURL.setParameter("subscriberIndex",String.valueOf(subscriberIndex));
	treepaneURL.setParameter("CMD", "subscriptiontreepane");
	
	PortletURL serviceListURL=renderResponse.createRenderURL();
	serviceListURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	serviceListURL.setParameter("struts_action", strutsPath);
	serviceListURL.setParameter("subscriberIndex",String.valueOf(subscriberIndex));
	serviceListURL.setParameter("CMD", "list");

	PortletURL allowanceURL=renderResponse.createRenderURL();
	allowanceURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	allowanceURL.setParameter("struts_action", strutsPath);
	allowanceURL.setParameter("subscriberIndex",String.valueOf(subscriberIndex));
	allowanceURL.setParameter("subscriberId",subscriberId);
	allowanceURL.setParameter("CMD", "subscriberallowances");
	
	PortletURL allowanceChartURL=renderResponse.createRenderURL();
	allowanceChartURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	allowanceChartURL.setParameter("struts_action", strutsPath);
	allowanceChartURL.setParameter("subscriberIndex",String.valueOf(subscriberIndex));
	allowanceChartURL.setParameter("subscriberId",subscriberId);
	allowanceChartURL.setParameter("CMD", "subscriberallowanceschart");
	
	Map<String, List<SubscriptionIdentifier>> identifierMap = SubscriptionIdentifierLocalServiceUtil.getOrderedSubscriptionTypeIdentifierMap(subscriberIndex);
%>
<table class="taglib-search-iterator" style="width:100%">
	<tr id="customerservices">
		<%if(identifierMap.size()>0){ %>	
		<td width="15%" style="border-right:2px solid #eeee;vertical-align: top;" >
			<div id="scroll-pane">
			<div id="sidetreecontrol"></div>
				<ul class="filetree" id="tree">
					<li><span class="cmshome"><a href="javascript: void(0);" style="margin-left:14px;" onclick="return loadAllServices();return loadLeftTreePane();">Subscriptions</a></span>
					<ul>
					<%
						for(Entry<String, List<SubscriptionIdentifier>> entry:identifierMap.entrySet()){%>
				               <li>
				               <%if(StringUtils.isNotEmpty(entry.getKey())){ %>
				               	<span class="nodetype"><a href="javascript: void(0);" onclick="return loadContentsBySubscriptionType('<%=entry.getKey()%>')"><%=entry.getKey() %></a></span>
				               	<%}%>
				               	<ul>
				               		<%
				              			List<SubscriptionIdentifier> subscriptionList =(List<SubscriptionIdentifier>)entry.getValue();
				              			for(SubscriptionIdentifier subscriptionIdentifier:subscriptionList){
				              			if(StringUtils.isNotEmpty(subscriptionIdentifier.getIdentifierValue())){
					              			%>
					               			<li><span class="node"><a href="javascript: void(0);"  onclick="return loadContentsByIndex('<%=subscriptionIdentifier.getSubscriptionIdentifierIndex() %>','<%=entry.getKey() %>')"><%=subscriptionIdentifier.getIdentifierKey()+"-"+subscriptionIdentifier.getIdentifierValue() %></a></span>	    
					               			<%}
				              			}
				               		%>
				               	</ul>
				               </li>
				          	<%}
				          %>
						</ul>
					</li>	
				</ul>
				</div>
		</td>
		<%} %>
		
		<td width="85%" style="vertical-align: top;" >
			<table class="taglib-search-iterator" style="width:100%">
				<tr>
					<td colspan="2" ><div id="subscriberdservice"></div></td>
				</tr>
				<tr>
					<td colspan="2"><hr></td>
				</tr>
			</table>	
			<div id="accordion">
			<h5 class="portlet-msg-accordian"  style="height: 27px;"><a href="javascript: void(0);"><liferay-ui:message key="AVAILABLE_SERVICES"/>	</a></h5>
			<div class="ui-accordion ui-accordion-content ui-widget-content" ><jsp:include page="/html/addonservices/addonservices_list.jsp"></jsp:include></div>
			<h5 class="portlet-msg-accordian" style="height: 27px;"><a href="javascript: void(0);"><liferay-ui:message key="EXPIRED_SERVICES"/>	</a></h5>
			<div class="ui-accordion ui-accordion-content ui-widget-content" ><jsp:include page="/html/360customerview/accountsummary/accountsummary_includes/expiredServicesList.jsp"></jsp:include></div>
			<h5 class="portlet-msg-accordian" style="height: 27px;"><a href="javascript: void(0);"><liferay-ui:message key="SUBSCRIBER_CANCELED_SERVICES"/></a></h5>
			<div class="ui-accordion ui-accordion-content ui-widget-content" ><jsp:include page="/html/360customerview/accountsummary/accountsummary_includes/cancelServiceListPopup.jsp"></jsp:include></div>
		</td>
	</tr>
</table>
<div style="display:none" id="loadingDiv">
	<div style="padding-top:150px;text-align:center;color:#666"><img src="<%=ctxPath %>/html/images/loading.gif" /> <br /><br /><br />Loading Contents, Please Wait....</div>
</div>
<script type="text/javascript">
	function loadContentsBySubscriptionType(subscriptionType){
		$('.response').remove();
		jQuery("#subscriberdservice").html(jQuery("#loadingDiv").html());	
		$.ajax({
		   url: '<%=serviceListURL%>&subscriptionType='+encodeURIComponent(subscriptionType),
		   success: function(data){
			   $('#subscriberdservice').html(data);
		   },
		   error: function(data){
			   $('#subscriberdservice').html('<span class="response portlet-msg-error"> Something went wrong please contact Administrator ! </span>'); 
		   },
		   timeout: 3000
		});
		return false;
	}
	
	function loadContentsByIndex(identifierIndex,subscriptionType){
		$('.response').remove();
		jQuery("#subscriberdservice").html(jQuery("#loadingDiv").html());
		$.ajax({
		   url: '<%=serviceListURL%>&identifierIndex='+encodeURIComponent(identifierIndex)+'&subscriptionType='+encodeURIComponent(subscriptionType),
		   success: function(data){
			   $('#subscriberdservice').html(data);
		   },
		   error: function(data){
			   $('#subscriberdservice').html('<span class="response portlet-msg-error"> Something went wrong please contact Administrator ! </span>'); 
		   },
		   timeout: 3000
		});
		return false;
	}
	
	function loadAllServices(){
		$('.response').remove();
		jQuery("#subscriberdservice").html(jQuery("#loadingDiv").html());
		$.ajax({
			   url: '<%=serviceListURL%>',
			   success: function(data){
				   $('#subscriberdservice').html(data);
				   $('#search-list-panel').find("legend").remove();
			   },
			   error: function(data){
				   $('#subscriberdservice').html('<span class="response portlet-msg-error"> Something went wrong please contact Administrator ! </span>'); 
			   },
			   timeout: 3000
			});
		return false;
	}
	
	function loadLeftTreePane(){
		//$('.response').remove();
		jQuery("#scroll-pane").html(jQuery("#loadingDiv").html());
		$.ajax({
			   url: '<%=treepaneURL%>',
			   success: function(data){
				   $('#scroll-pane').html(data);
				   $('#search-list-panel').find("legend").remove();
			   },
			   error: function(data){
				   $('#scroll-pane').html('<span class="response portlet-msg-error"> Something went wrong please contact Administrator ! </span>'); 
			   },
			   timeout: 3000
			});
		return false;
	}
	
	function renderAllowances(){
		var allowanceURL='';
		if ($('.cb-value').is(':checked')){
			console.log('showing table');
			allowanceURL='<%=allowanceURL%>';
		}else{
			console.log('showing chart');
			allowanceURL='<%=allowanceChartURL%>'
		}
		console.log('Loading charts :',allowanceURL)
		//
		$('.response').remove();
		jQuery("#subscriberallowances").html(jQuery("#loadingDiv").html());
		$.ajax({
			   url: allowanceURL,
			   success: function(data){
				   $('#subscriberallowances').html(data);
				   $('#search-list-panel').find("legend").remove();
			   },
			   error: function(data){
				   $('#subscriberallowances').html('<span class="response portlet-msg-error"> Something went wrong please contact Administrator ! </span>'); 
			   },
			   timeout: 3000
			});
		return false;
	}
	
	$(function() {
		
		$("#tree").treeview({			
			animated: "fast",
			control:"#sidetreecontrol",
			prerendered: true,
			collapsed: false,
			//unique: true,
			persist: "cookie"
		});
		jQuery("#tree a").click(function(){
			jQuery("#tree a").removeClass("treeselected");
			jQuery(this).addClass("treeselected");
		});
		//
		
		loadAllServices();
		renderAllowances();
		//loadLeftTreePane();
		
		$('.cb-value').click(function() {
			if ($('.cb-value').is(':checked')) {
				$('.toggle-btn').addClass('active');
				$('.toggle-text').html('Show Chart View');
				renderAllowances();
			} else {
				$('.toggle-btn').removeClass('active');
				$('.toggle-text').html('Show Tabular View');
				renderAllowances();
			}
		});
		$('.toggle-text').html('Show Tabular View');
		$('#search-list-panel').find("legend").remove();
	});

	jQuery(document).ready(function() {
		
		jQuery("#accordion").accordion( {
		header : 'h5',
		autoHeight : false
		});
		$(".selector").accordion( {
		icons : {
			'header' : 'ui-icon-plus',
			'headerSelected' : 'ui-icon-minus'
		}
		});
		$('.portlet-msg-accordian .head').click(function() {
		$(this).next().toggle('slow');
		return false;
		}).next().hide();
		$('.cancel-button').hide();
	})
	
</script>
