
<%@page import="com.alepo.product.ase.model.Event"%>
<%@page import="com.alepo.notification.util.PropertiesUtil"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.notification.processors.impl.NotificationMain"%>
<%@ include file="../init.jsp" %>
<alepo-core:help name="consumerInformation-guide"/>
<%	
	String strutsActionPath = "/notify/consumerinfo_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("ENTITY", Event.class.getName());
	actionURL.setParameter("struts_action", strutsActionPath);
	
	
	String[] queues = GetterUtil.getString(PropertiesUtil.getInstance().getString("notification.eventype.queues.disabled"),"").split(",");
	List<String> disabledQueuesList = java.util.Arrays.asList(queues);
	
	Map<String, Integer> consumerMap = NotificationMain.getInstance().getConsumersCount();
%>
<script>
	jQuery(document).ready(function() {
		oTableImportTemplates = jQuery('#versioninfo-table').dataTable({
			"bAutoWidth": false,
			"aaSorting": [[ 0, "asc" ]],
			"iDisplayLength": 1000,
			"sDom": 'rRti'
		});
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
		
		$.blockUI({ message: '<h3><img src="/wintersky-theme/javascript/ase/html/images/wait30trans.gif" /> Reloading, Please wait...</h3>' });
		setTimeout(function(){location.reload()},1000);
	}
</script>
<form id="event-fm" name="<portlet:namespace/>fm" action="" method="POST" class="crudform">
<fieldset>
	<legend><liferay-ui:message key="ACMQ_CONSUMER_INFO"/></legend>	
	<Table class="taglib-search-iterator" width="100%">
		<tr>
			<td>
				<Table class="taglib-search-iterator" width="100%">
					<tr>
						<td width="5%"><a href="javascript:;;"><label><liferay-ui:message key="ACMQ_URL"/></label></a></td>
						<td><%=PropertiesUtil.getInstance().getString("activemq.url") %></td>
					</tr>
					<tr>
						<td width="5%"><a href="javascript:;;"><label><liferay-ui:message key="ACMQ_SUBJECT"/></label></a></td>
						<td><%=PropertiesUtil.getInstance().getString("activemq.queue.name") %></td>
					</tr>
					<tr>
						<td width="5%"><a href="javascript:;;"><label><liferay-ui:message key="ACMQ_DISABLED_QUEUES"/></label></a></td>
						<td><%=GetterUtil.getString(PropertiesUtil.getInstance().getString("notification.eventype.queues.disabled"),"-") %></td>
					</tr>							
				</table>
			</td>			
		</tr>
	</Table>
	<br />
	<hr/>
		<br />
	<div class="actions" style="text-align:right;">
		<input type="button" class="reset-button" onclick="reinitlizeAll();" value="<liferay-ui:message key="ACMQ_REINITIALIZE_ALL"/>" />
	</div>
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
</fieldset>
</form>