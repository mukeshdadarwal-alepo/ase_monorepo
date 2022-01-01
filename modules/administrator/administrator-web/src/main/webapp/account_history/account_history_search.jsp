<%@ include file="../init.jsp" %>
//TODO : Resolve common dependancy
 <% 
    boolean isFromCust360 = false;
 
    if (request.getParameter("isFromCust360")!= null){
	       isFromCust360 = true;
	}
	
 	Map<String, String> configMap = ConfUtil.getInstance().getKeyValues("[Misc]", "rbs.conf");
 	String opearionsList = configMap.get("HideOpearionEvents");
 	List<String> listOperationsEvent = new ArrayList<String>();
	if(opearionsList!=null){
		listOperationsEvent = Arrays.asList(opearionsList.split(","));
	}
	String userId = ParamUtil.getString(request,"userId");
	String recId1 = (String) request.getParameter("recId");
	String displayDeleted = (String) request.getParameter("displayDeleted");
if(recId1==null)
{
	recId1 = (String) request.getAttribute("recId");
	if(recId1!=null){
	}
}
if((userId==null || StringUtils.isEmpty(userId)) && recId1 != null)
{
	//if(displayDeleted.equals("false"))
		/* userId = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId1)).getSubscriberId(); */
}

PortletURL popupURL = renderResponse.createRenderURL(); 
 popupURL.setParameter("struts_action", "/ase/accounthistory_action"); 
 popupURL.setParameter("CMD", "history"); 
 if(recId1!=null){
 popupURL.setParameter("userIndex", recId1);
 }
 popupURL.setParameter("operationsEventIndex", "operationsEventIndex_value");  
 popupURL.setWindowState(LiferayWindowState.EXCLUSIVE);


 %>
 <script>
jQuery(document).ready(function() {	
	if(<%=request.getParameter("recId")%> != null)
	{
		<%if(userId != null && StringUtils.isNotEmpty(userId)){%>
		
			$("[name=table.USERS.userid]").val('<%=userId%>');
		<%}%>		
		
		$("[name=table.USERS.userid]").attr('readonly', true);	
	}
	else
	{
		$("[name=table.USERS.userid]").attr('readonly', false);
	}
	
	var userId=$("[name=table.USERS.userid]").val();
	if(userId){
		if(userId.endsWith("#")){
			userId = userId.substring(0, userId.length-1);
			$("[name=table.USERS.userid]").val(userId);
		}
	}
	
});
</script>

<fieldset style="display:none;">
	<legend><liferay-ui:message key="ACCOUNT_HISTORY_SEARCH"/></legend>
	<form id="searchAccountHistory" class="searchForm">
	
	<input type="hidden" id="userIndex" value="eq"/>
	<input type="hidden" class="search" name="table.operationshistory.userIndex" searchCondition="userIndex" value='<%=StringUtils.isNotEmpty(recId1)?recId1:""%>'/>
	<table  class="taglib-search-iterator" WIDTH="100%" >
		<tr align="left">
			<td>
				<table  class="taglib-search-iterator" WIDTH="100%" >
					<tr>
						<td>
							<label><liferay-ui:message key="ACC_HISTORY_SOURCE" /></label><br/>
							<select id="SOURCECheck" >
								<option value="like">Contains</option>
								<option value="eq">Equals</option>
								<option value="ne">Not Equals</option>
							</select>
							<input type="text" maxlength="255" class="search" name="table.OPERATIONSHISTORY.SOURCE" searchCondition="SOURCECheck" />
						</td>
						<td>
							<label><liferay-ui:message key="ACC_HISTORY_WHO" /></label><br/>
							<select id="OPERATORIDCheck" >
								<option value="like">Contains</option>
								<option value="eq">Equals</option>
								<option value="ne">Not Equals</option>
							</select>
							<input type="text" class="search" name="table.OPERATIONSHISTORY.OPERATORID" searchCondition="OPERATORIDCheck" />
						</td>
						
					</tr>
					<tr align="left">
						<td>
							<label><liferay-ui:message key="ACC_HISTORY_EVENT" /></label><br/>
							<select class="search sort searchAccountHistory-element" maxlength="11" name="table.OPERATIONSHISTORY.operationsEventIndex" onchange="onChangeEvent(this);" searchCondition="displayEventNameCheck" style="width: 230px;">
							<option value="">---- All ----</option>
							<% 
							List<OperationsEvent> operationEventList = OperationsEventLocalServiceUtil.getOperationsEvents(0,OperationsEventLocalServiceUtil.getOperationsEventsCount());
							Map<String, Long> operationEventMap = new TreeMap<String, Long>();
							for(OperationsEvent operationEvent:operationEventList){
								if(!(recId1==null && operationEvent.getIsCommentable())){
									if(!(listOperationsEvent.contains(operationEvent.getCommandName()))){
										operationEventMap.put(operationEvent.getDisplayEventName()+" ["+operationEvent.getCommandName()+"]",operationEvent.getOperationsEventIndex());
									}
								}
							}
							for(String eventName:operationEventMap.keySet()){
							  %>
							 
								<option value="<%=operationEventMap.get(eventName) %>"><%=eventName %></option>
								
								<%} %>
							</select>
						</td>
						<%if(!isFromCust360){%>
						<td>
							<label><liferay-ui:message key="ACC_HISTORY_USERID" /></label><br/>
							<select id="userId" >
								<option value="eq">Equals</option>
								<option value="like">Contains</option>
								<option value="ne">Not Equals</option>
							</select>
							<input type="text" maxlength="255" class="search" name="table.USERS.userid" searchCondition="userId" />
						</td>
						<%}%>
					</tr>
				</table>
			</td>
			<td valign="top">
				<table  class="taglib-search-iterator" WIDTH="100%" >
					<tr>
						<td>
							<label ><liferay-ui:message key="ACC_HISTORY_TIMESTAMP" /></label>
							<br/>
							<select id="fromDateCheck" style="display: none;">
								<option value="ge" selected="selected">Greater Than Equals</option>
							</select>
							<input type="text" class="dateTime search sqlDate" readonly="readonly" name="table.OPERATIONSHISTORY.eventdate" searchCondition="fromDateCheck">
							<label><liferay-ui:message key="TO_DATE" /></label>
							<select id="toDateCheck" style="display: none;">
								<option value="le" selected="selected">Less Than Equals</option>									
							</select>
							<input type="text" class="dateTime search sqlDate" readonly="readonly" name="table.OPERATIONSHISTORY.eventdate" searchCondition="toDateCheck">
						</td>
					</tr>
				</table>
			</td>		
		</tr>
	</table>
	<br />
	<hr/>
	<br/>
	<input id="search-button" class="accountsearch" TYPE="submit" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="reDrawTable(); return false;"/>
	<input id="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="resetForm('searchAccountHistory');reDrawTable();"/>
	<input id="save-button" TYPE="button" style="display:none;"	value="<liferay-ui:message key="New Event"/>" onclick="popupRenderURL();" />
	<input class="hide-search" TYPE="button" value="<liferay-ui:message key="HIDE_SEARCH"/>" onclick="toggleSearch('#searchAccountHistory','.alepo-accounthistory-list');"/>
</form>
</fieldset>					

 <script type="text/javascript">

function reDrawTable(){		
    
	try{		
		oTablehistoryLog.fnDraw(true);
	}catch(err){}
	try{
		oTablehistoryDeletedLog.fnDraw(true);
	}catch(err){}
}


function excludeReset()
{	
	<%if(StringUtils.isNotEmpty(userId)){%>
	    <%if(isFromCust360){%>
			$("[name=table.operationshistory.userIndex]").val('<%=recId1%>');
		<%} else{%>
			$("[name=table.USERS.userid]").val('<%=userId%>');
		<%}%>
		oTablehistoryLog.fnDraw(true);
	<%}%>
}
function popupRenderURL()
	{
		var renderURL = '<%=popupURL.toString()%>';
		renderURL=renderURL.replace('operationsEventIndex_value',$('[name=table.OPERATIONSHISTORY.operationsEventIndex ]').val());
		modalPopup('Details', renderURL  );
	}
	function onChangeEvent(obj){
	var eventMap = new Object();
	<%	
		DynamicQuery query = OperationsEventLocalServiceUtil.dynamicQuery();
		List<Object> events = OperationsEventLocalServiceUtil.dynamicQuery(query); 
		for (Object event : events){
	%>
			eventMap['<%=((OperationsEvent)event).getOperationsEventIndex()%>'] = '<%=((OperationsEvent)event).getIsCommentable()%>';
	<%	
		}
	
	%>
	var isCommentable=eventMap[obj.value];
	if(isCommentable=='true'){
	$("#save-button").css('display', '');
	}else{
	$("#save-button").css('display', 'none');
	}
	}
</script>

