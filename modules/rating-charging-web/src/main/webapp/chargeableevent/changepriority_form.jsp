<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.rc.utils.ChargeableEventComparator"%>
<%
	PortletURL actionURL1 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	actionURL1.setParameter("CMD", "changepriority");	
	actionURL1.setParameter("ENTITY", ChargeableEvent.class.getName());
	
	List<ChargeableEvent> listChargeableEvent = new ArrayList<ChargeableEvent>();
	DynamicQuery eventQuery = ChargeableEventLocalServiceUtil.dynamicQuery().addOrder(OrderFactoryUtil.asc("eventName"));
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
  	#sortable li { margin: 0 3px 3px 3px; padding: 0.4em;  font-size: 1em; height: 40px; width: 420px; }
  	#sortable li span { position: absolute; margin-left: -1.3em; }

	li.mytdclass {
  		color: var(--alepo-color1000);
  		background-color: var(--alepo-color1000);
	}
	li.mytdclass:hover {
        background-color: var(--alepo-nav200) !important;
    }
   .moon li.mytdclass {
  		color:var(--alepo-color1000);
	}
   .moon li.mytdclass:hover {
    background-color: var(--alepo-dark900) !important;
   }


</style>
<script type="text/javascript">
 	$(document).ready(function()
 	{
		makeAjaxSubmit('changePriority', true, true); 
	});
	
	function onSuccessExecute(data)
	{
		parent.oTableChargeableEvent.draw(true);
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
<div class="container-fluid">
<form id="changePriority" name="<portlet:namespace/>changePriority" action="<%= actionURL1 %>" method="POST">
		<alepo-core:div class="row">	
		<div class="col-md-6">
			<alepo-core:div class="taglib-search-iterator" style="text-align: center; width: 100%;" >
						<ul id="sortable">
							<%
							for(int i = 0; i < listChargeableEvent.size(); i++) { 
								ChargeableEvent chargeableEvent = listChargeableEvent.get(i); 
							%>
							<div class="icondiv"><li id="<%=chargeableEvent.getPriority()%>" class="ui-state-default mytdclass" >
										<span class="ui-icon-arrowthick-2-n-s"></span>
										<input class="priority" type="hidden" name="<%=chargeableEvent.getEventName()%>" id="<%=chargeableEvent.getEventName()%>" value="<%=i%>"><%=chargeableEvent.getEventName()%>
									</li></div>
							<% } %>
						</ul>
					
				
			</alepo-core:div>

		</div>
		</alepo-core:div>
		<div class="actions alepo-card-footer p-3 mx-2">
			<button type="button" id="save-button" onclick="update()"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key='UPDATE'/>
			</button>
			<button type="button" id="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key='CANCEL'/>
			</button>
		</div>
									
</form>
</div>
