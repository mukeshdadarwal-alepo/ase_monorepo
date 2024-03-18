



<%@ include file="../init.jsp" %>


 <% 
 
 	Map<String, String> configMap = ConfUtil.getInstance().getKeyValues("[Misc]", "rbs.conf");
 	String opearionsList = configMap.get("HideOpearionEvents");
 	List<String> listOperationsEvent = new ArrayList<String>();
	if(opearionsList!=null){
		listOperationsEvent = Arrays.asList(opearionsList.split(","));
	}
 String userId1="";
 String recId1 = (String) request.getParameter("recId");
if(recId1==null){
	recId1 = (String) request.getAttribute("recId");
	if(recId1!=null){
	}
}
PortletURL popupURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE); 
 popupURL.setParameter("mvcPath", "/ase/accounthistory_action"); 
 popupURL.setParameter("CMD", "history"); 
 if(recId1!=null){
 popupURL.setParameter("userIndex", recId1);
 }
 popupURL.setParameter("operationsEventIndex", "operationsEventIndex_value");  
 popupURL.setWindowState(LiferayWindowState.EXCLUSIVE);


 %>
 <script>
jQuery(document).ready(function() {
	setDefaultSearchDate('searchAccountHistory', 'fromDateCheck', 'toDateCheck');
});
</script>
<fieldset style="display:none;">
	<legend><liferay-ui:message key="ACCOUNT_HISTORY_SEARCH"/></legend>
	```html
<div class="card">
    <form id="searchAccountHistory" class="searchForm">
        <input type="hidden" id="userIndex" value="eq"/>
        <input type="hidden" class="search" name="table.USERS.userIndex" searchCondition="userIndex" />
        <div class="alepo-card-body">
            <div class="row px-4 taglib-search-iterator">
                <div class="col-md-6 pb-2" align="left">
                    <div class="row">
                        <div class="row px-4 taglib-search-iterator">
                            <div class="col-md-6 pb-2">
                                <div class="row">
                                    <label><liferay-ui:message key="ACC_HISTORY_WHO" /></label><br/>
                                    <select id="OPERATORIDCheck">
                                        <option value="like">Contains</option>
                                        <option value="eq">Equals</option>
                                        <option value="ne">Not Equals</option>
                                    </select>
                                    <input type="text" class="search" name="table.OPERATIONSHISTORY.OPERATORID" searchCondition="OPERATORIDCheck" />
                                </div>
                                <div class="row">
                                    <label><liferay-ui:message key="ACC_HISTORY_USERID" /></label><br/>
                                    <select id="userId">
                                        <option value="eq">Equals</option>
                                        <option value="like">Contains</option>
                                        <option value="ne">Not Equals</option>
                                    </select>
                                    <input type="text" maxlength="255" class="search" name="table.USERS.userid" searchCondition="userId" />
                                </div>
                            </div>
                            <div class="col-md-6 pb-2" align="left">
                                <div class="row">
                                    <label><liferay-ui:message key="ACC_HISTORY_EVENT" /></label><br/>
                                    <select class="search sort" maxlength="11" name="table.OPERATIONSHISTORY.operationsEventIndex" onchange="onChangeEvent(this);" searchCondition="displayEventNameCheck">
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
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="row" valign="top" align="left">
                        <div class="row px-4 taglib-search-iterator">
                            <div class="col-md-6 pb-2">
                                <div class="row">
                                    <label ><liferay-ui:message key="ACC_HISTORY_TIMESTAMP" /></label><br/>
                                    <select id="fromDateCheck" style="display: none;">
                                        <option value="ge" selected="selected">Greater Than Equals</option>
                                    </select>
                                    <input type="text" class="dateTime search sqlDate" readonly="readonly" name="table.OPERATIONSHISTORY.eventdate" searchCondition="fromDateCheck">
                                    <label><liferay-ui:message key="TO_DATE" /></label>
                                    <select id="toDateCheck" style="display: none;">
                                        <option value="le" selected="selected">Less Than Equals</option>									
                                    </select>
                                    <input type="text" class="dateTime search sqlDate" readonly="readonly" name="table.OPERATIONSHISTORY.eventdate" searchCondition="toDateCheck">
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
            <br />
            <hr/>
            <br/>
            <div class="actions alepo-card-footer p-3 mx-2">
                <input id="search-button" class="accountsearch" TYPE="submit" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="reDrawTable(); return false;"/>
                <input id="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="resetForm('searchAccountHistory');reDrawTable();"/>
                <input id="save-button" TYPE="button" style="display:none;"	value="<liferay-ui:message key="New Event"/>" onclick="popupRenderURL();" />
                <input class="hide-search" TYPE="button" value="<liferay-ui:message key="HIDE_SEARCH"/>" onclick="toggleSearch('#searchAccountHistory','.alepo-accounthistory-list');"/>
            </div>
        </div>
    </form>
</div>
```
</fieldset>					

 <script type="text/javascript">

function reDrawTable(){
	setDefaultSearchDate('searchAccountHistory', 'fromDateCheck', 'toDateCheck');
	try{
		oTablehistoryLog.draw(true);
	}catch(err){}
	try{
		oTablehistoryDeletedLog.draw(true);
	}catch(err){}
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