<%@page import="java.util.Date"%>
<%@page import="com.liferay.portal.kernel.util.StringUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.service.UserLocalServiceUtil"%>
<%@ include file="../../init.jsp"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portlet.PortletURLFactoryUtil"%>
<%@page import="com.liferay.portal.util.PortalUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.*"%>
<%@page import="com.alepo.delegate.handler.*"%>
<%
	String recId = (String) request.getParameter("recId");
	SubscriberHistory usersHistoryObject = null;
	SubscriberDetailHistory userDetailsHistoryObject = null;
	DynamicQuery userHistoryQuery = DynamicQueryFactoryUtil.forClass(SubscriberHistory.class).add(
	        PropertyFactoryUtil.forName("primaryKey.userIndex").eq(Long.parseLong(recId)));
	List<SubscriberHistory> usersHistoryObjecthistoryList = (List)SubscriberHistoryLocalServiceUtil.dynamicQuery(userHistoryQuery);
	for (Object object : usersHistoryObjecthistoryList) {
	     usersHistoryObject = (SubscriberHistory) object;
	}
	DynamicQuery userDetailsHistoryObjectHistoryQuery = DynamicQueryFactoryUtil.forClass(SubscriberDetailHistory.class).add(
	        PropertyFactoryUtil.forName("primaryKey.userIndex").eq(Long.parseLong(recId)));
	List<SubscriberDetailHistory> userDetailsHistoryObjecthistoryList = (List)SubscriberDetailHistoryLocalServiceUtil.dynamicQuery(userDetailsHistoryObjectHistoryQuery);
	for (Object object : userDetailsHistoryObjecthistoryList) {
	     userDetailsHistoryObject = (SubscriberDetailHistory) object;
	}
	request.setAttribute(SubscriberHistory.class.getName(), usersHistoryObject);
	request.setAttribute(SubscriberDetailHistory.class.getName(), userDetailsHistoryObject);
%>

 <%
 	//to check if user is online or offline
 	
 	//code to get SMS quota
	
%>
	 

	<% 
		long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerdetails_WAR_ase5231");
		String section = "Server";
		String key = "File1";
	%>
	
	
	<script type="text/javascript">	
	function openTab(index){
		//alert(index);
		$('#tabs').tabs('select', index);
	}

	jQuery(document).ready(function(){
	
	$('.cancel-button').click(function(){
		//alert("alert1");
		Liferay.Popup.close(this);
		})	
	
	$('#alepo-acountSummary-fm').ajaxForm({
		beforeSubmit: function(){
			$('.response').remove();
			if($('#alepo-acountSummary-fm').valid()){
				$.blockUI({ message: '<h3><img src="<%=ctxPath%>/html/images/wait30trans.gif" /> Processing...</h3>' }); 
				return true;
			}
			return false;
		}, 
	    success:    function(data) { 
			$('.customtabs').before(data);
			$.unblockUI(); 
		}
	})	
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
	
	</script>
	
	<style type="text/css">
		.showable-line{
			width:100%; 
			height:2px; 
			display:block;
			background:grey
		}
		
		.content-tab h2 {
		    background: none repeat scroll 0 0 #637380;
		    color: #FFFFFF;
		    font-size: 11px;
		    font-weight: bold;
		    margin: 0;
		    padding: 5px 10px;
		}
		
		.content-tab {
		    border: 1px solid #B3C6C4;
		    width: 100%;
}
	</style>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/html/js/custom.js">		
</script>
<link href="<%=ctxPath%>/html/css/custom.css?14" rel="stylesheet" type="text/css" />	
<div class="customtabs crudform">
	<table class="taglib-search-iterator" width="100%">
		<tr>
			<td width="50%" valign="top">
				<table width="100%">
					<tr>
						<td>
							
							<%@ include file="accountsummaryhistory_includes/accountInformationHistory.jsp"%>
						</td>								
					</tr>
					<!--<tr>
			<td colspan="2">	
				<%@ include file="accountsummaryhistory_includes/otherDetailsHistory.jsp"%>
			</td>
		</tr>
				--></table>
			</td>
			<td width="50%" valign="top">
				<table width="100%">
					<tr>
						<td>
							<%@ include file="accountsummaryhistory_includes/banksAndBalances.jsp"%>
						</td>								
					</tr>
					<tr>
						<td>
							<%@ include file="accountsummaryhistory_includes/serviceDetailsHistory.jsp"%>
						</td>								
					</tr>
				</table>
			</td>
		</tr>
		
	</table>
	</div>
