












<%@page import="com.liferay.portal.kernel.service.LayoutLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.archive.service.SubscriberDetailHistoryLocalServiceUtil"%>
<%@page import="java.util.List"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQuery"%>
<%@page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil"%>
<%@page import="com.alepo.se.crm.archive.service.SubscriberHistoryLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.archive.model.SubscriberDetailHistory"%>
<%@page import="com.alepo.se.crm.archive.model.SubscriberHistory"%>
<%@ include file="../../init.jsp" %>
<%
	String recId = (String) request.getParameter("recId");
	SubscriberHistory usersHistoryObject = null;
	SubscriberDetailHistory userDetailsHistoryObject = null;
	DynamicQuery userHistoryQuery = SubscriberHistoryLocalServiceUtil.dynamicQuery().add(
	        PropertyFactoryUtil.forName("userIndex").eq(Long.parseLong(recId)));
	List<SubscriberHistory> usersHistoryObjecthistoryList = (List)SubscriberHistoryLocalServiceUtil.dynamicQuery(userHistoryQuery);
	for (Object object : usersHistoryObjecthistoryList) {
	     usersHistoryObject = (SubscriberHistory) object;
	}
	DynamicQuery userDetailsHistoryObjectHistoryQuery = SubscriberDetailHistoryLocalServiceUtil.dynamicQuery().add(
	        PropertyFactoryUtil.forName("userIndex").eq(Long.parseLong(recId)));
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
// 		long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerdetails_WAR_ase5231");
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
		    width: 100%;
		}
	</style>

<link href="<%=ctxPath%>/css/custom.css?14" rel="stylesheet" type="text/css" />	
<div class="customtabs crudform">
	<div class="container-fluid">
		<div class="row px-4" >
			<div class="col-md-6 pb-2 pr-4">
				<div class="row ">
					<%@ include file="accountsummaryhistory_includes/accountInformationHistory.jsp"%>
				</div>
				<div class="row ">
					<%@ include file="accountsummaryhistory_includes/otherDetailsHistory.jsp"%>
				</div>
			</div>
			<div class="col-md-6 pb-2 pl-4">
				<!--<div class="row">
<%-- 					<%@ include file="accountsummaryhistory_includes/banksAndBalances.jsp"%>  --%>
				</div>-->
				<div class="row">
					<%@ include file="accountsummaryhistory_includes/serviceDetailsHistory.jsp"%> 
				</div>
				<div class="row">
					<%@ include file="accountsummaryhistory_includes/serviceInformationHistory.jsp"%> 
				</div>
			</div>
		</div>
	</div>
</div>