<%@ include file="../init.jsp" %>
<%@page import="com.alepo.se.notification.utils.PropertiesUtil"%>
<%	
	String strutsActionPath = "/notify/consumerinfo_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("ENTITY", Event.class.getName());
	
	
	String[] queues = GetterUtil.getString(PropertiesUtil.getInstance().getString("notification.eventype.queues.disabled"),"").split(",");
	List<String> disabledQueuesList = java.util.Arrays.asList(queues);
	
	Map<String, Integer> consumerMap = NotificationMain.getInstance().getConsumersCount();
%>
<script>
	jQuery(document).ready(function() {
		oTableImportTemplates = jQuery('#versioninfo-table').dataTable({
	        "bAutoWidth": false,
	        "aaSorting": [[ 0, "asc" ]],
	        "sDom": 'lCTrRtip', 
	        "sPaginationType": "numbers"
	    });
		jQuery(".dataTables_paginate.paging_numbers").addClass("btn-group btn-group-toggle");
		jQuery(".paginate_button").removeClass("paginate_button");
        jQuery(".current").addClass("btn btn-sm btn-primary");
	});
	function reinitializeConsumer(consumerId){
		$('.response').remove();
		submitAjaxAction('<%=actionURL%>&CMD=initializeConsumer&queueId='+consumerId,'event-fm',true);
	}
	function reinitlizeAll(){	
		$('.response').remove();	
		submitAjaxAction('<%=actionURL%>&CMD=reinitializeAll','event-fm',true);
	}
	function onSuccessExecute(data){
		
		$.blockUI({ message: '<h3><img src="/o/alepo-theme/images/ase/wait30trans.gif" /> Reloading, Please wait...</h3>' });
		setTimeout(function(){location.reload()},1000);
	}
</script>

<div class="card">
<form id="event-fm" name="<portlet:namespace/>fm" action="" method="POST" class="crudform">
  <h4 class="alepo-card-header generic-text-color"><liferay-ui:message key="ACMQ_CONSUMER_INFO"/></h4>
	<div class="alepo-card-body">
		<div class="row px-2">
			<div class="col-md-12 pb-2" >
				<div class="row">
					<div class="col-md-3" >
						<a href="javascript:;;"><label><liferay-ui:message key="ACMQ_URL"/></label></a>
					</div>
					<div class="col-md-9" >
						<%=PropertiesUtil.getInstance().getString("activemq.url") %>
					</div>
				</div>
			</div>
			<div class="col-md-12 pb-2" >
				<div class="row">
					<div class="col-md-3" >
						<a href="javascript:;;"><label><liferay-ui:message key="ACMQ_SUBJECT"/></label></a>
					</div>
					<div class="col-md-9" >
						<%=PropertiesUtil.getInstance().getString("activemq.queue.name") %>
					</div>
				</div>
			</div>
			<div class="col-md-12 pb-2" >
				<div class="row">
					<div class="col-md-3" >
						<a href="javascript:;;"><label><liferay-ui:message key="ACMQ_DISABLED_QUEUES"/></label></a>
					</div>
					<div class="col-md-9" >
						<%=GetterUtil.getString(PropertiesUtil.getInstance().getString("notification.eventype.queues.disabled"),"-") %>
					</div>
				</div>
			</div>
			<br>
		</div>
		<div class="row px-2">
			<div class="actions col-md-12" style="text-align:right;">
			    <button type="button" class="btn btn-primary" onclick="reinitlizeAll();">
			        <i class="fa-solid fa-rotate"></i> 
			        <liferay-ui:message key="ACMQ_REINITIALIZE_ALL"/>
			    </button>
			</div>
			<br />
	<div class="col-md-12 alptablewrapper">		
	<table	id="versioninfo-table"	class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th><liferay-ui:message key="ACMQ_QUEUE_ID"/></th>
				<th><liferay-ui:message key="ACMQ_CONSUMER_COUNT"/></th>
				<th width="100"><liferay-ui:message key="ACMQ_ACTION"/></th>
			</tr>
		</thead>
		<tbody>	
			<%
				List<EventType> types = EventTypeLocalServiceUtil.getEventTypes(0, EventTypeLocalServiceUtil
                        .getEventTypesCount());
                for (EventType type : types)
                {
             %>			
			<tr>               
                <td><%=type.getTypename() %></td>
				<td>
					<% if(disabledQueuesList.contains(type.getTypename())){ %>
						Disabled by configurations
					<% }else{ 
						if(!consumerMap.containsKey(type.getTypename())){
						%>
							Not Connected
						<% }else if(consumerMap.get(type.getTypename())==0){ %>
							Not Connected
						<% }else{ %>
							<%=consumerMap.get(type.getTypename()) %> consumer connected
						<% } %>
					<% } %>
				</td>
				<td>
				<% if(disabledQueuesList.contains(type.getTypename())){ %>
					-
				<% }else{ %>
					<a href="#" onclick="reinitializeConsumer('<%=type.getTypename() %>');return false;"><liferay-ui:message key="ACMQ_REINITIALIZE"/></a></td>
				<% } %>
			</tr>			
			 <% } %>
		</tbody>
	</table>
	</div>
		</div>
	</div>
</form>
</div>
	