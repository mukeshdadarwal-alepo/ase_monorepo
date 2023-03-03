<%@ include file="../init.jsp"%>

<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.OrderFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQuery"%>

<%@page import="com.alepo.product.ase.service.ChargeableEventLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.utils.ChargeableEventComparator"%>
<%@page import="com.alepo.product.ase.model.ChargeableEvent"%>


<%
	String strutsActionPath = "/ase/chargeableevent_action";
	
	PortletURL actionURL1 = renderResponse.createActionURL();
	actionURL1.setParameter("struts_action", strutsActionPath);
	actionURL1.setParameter("CMD", "changepriority");	
	actionURL1.setParameter("ENTITY", "com.alepo.product.ase.model.ChargeableEvent");
	
	List<ChargeableEvent> listChargeableEvent = new ArrayList<ChargeableEvent>();
	DynamicQuery eventQuery = DynamicQueryFactoryUtil.forClass(ChargeableEvent.class).addOrder(OrderFactoryUtil.asc("eventName"));
	List results = ChargeableEventLocalServiceUtil.dynamicQuery(eventQuery, 0, ChargeableEventLocalServiceUtil.getChargeableEventsCount());
	
	for(Object obj:results)
	{
		if(obj instanceof ChargeableEvent)
		{
			listChargeableEvent.add((ChargeableEvent)obj);
		}
	}
	Collections.sort(listChargeableEvent, ChargeableEventComparator.getPriorityComparator());
%>	
  
<style type="text/css">
	#sortable { list-style-type: none; margin: 0; padding: 0; width: 60%; }
  	#sortable li { margin: 0 3px 3px 3px; padding: 0.4em; padding-left: 1.5em; font-size: 1.0em; height: 18px; }
  	#sortable li span { position: absolute; margin-left: -1.3em; }

	li.mytdclass {
  		color: black;
  			background-color: white;
	}
	li.mytdclass:hover {
  		color: #5858FA;
  		background-color: #c0c0c0;
}

div {
    cursor:all-scroll;
}

</style>
<script type="text/javascript">
 	$(document).ready(function()
 	{
		makeAjaxSubmit('changePriority', true, true); 
	});
	
	function onSuccessExecute(data)
	{
		oTableChargeableEvent.fnDraw(true);
	}

	$(function() 
  	{
    	$( "#sortable" ).sortable();
    	$( "#sortable" ).disableSelection();
  	});

	
	function update()
	{
		var i = 0;
		$(".priority").each(function()
		{
  			i = i + 1;
  			$(this).val(i);
		});
		$("#changePriority").submit();
	}
</script>

<form id="changePriority" name="<portlet:namespace/>changePriority" action="<%= actionURL1 %>" method="POST">
	<fieldset>
		<div style="overflow: scroll;height: 10cm;width: 7.5cm;">
			<table class="taglib-search-iterator" align="center" width="100%" >
				<tr>
					<td>&nbsp;&nbsp;&nbsp;&nbsp;</td>
					<td style="align : center;">
						<ol id="sortable">
						<%	for(int i = 0; i < listChargeableEvent.size(); i++) 
							{ 
								ChargeableEvent chargeableEvent = listChargeableEvent.get(i); 
						%>
		  						<div class="icondiv"><li id="<%=chargeableEvent.getPriority() %>" class="ui-state-default mytdclass" style="width: 5cm;">
		  							<span class="ui-icon-arrowthick-2-n-s"></span>
		  							<input class="priority" type="hidden" name="<%=chargeableEvent.getEventName()%>" id="<%=chargeableEvent.getEventName()%>" value="<%=i%>"><%=chargeableEvent.getEventName()%>
		  						</li></div>
		  				<%	} %>
						</ol>			
					</td>
				</tr>
			</table>
		</div>
		<table style="width:100%">
			<tr>
				<td align="center">
					<input id="save-button" type="button" value="Update" onclick="update()">
					<input id="cancel-button" type="button" value="Cancel" onclick="Liferay.Popup.close(this);">
				</td>
			</tr>
		</table>
	</fieldset>				
</form>