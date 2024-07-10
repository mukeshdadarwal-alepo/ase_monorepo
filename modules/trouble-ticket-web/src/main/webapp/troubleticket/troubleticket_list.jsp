<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.subscriber.enums.SubscriberState"%>
<%@page import="com.alepo.se.administrator.service.CustomQueryLocalServiceUtil"%>

<%
	boolean fromUser360 = ParamUtil.getBoolean(request, "isFromCust360");
	boolean fromAffiliate360 = ParamUtil.getBoolean(request, "fromAffiliate360");
	boolean fromTicketSummary = ParamUtil.getBoolean(request, "fromTicketSummary");
	cleanResourceURL.setParameter("BLOCK_MODE", "true");
	if(!fromUser360) {
		if(UserLocalServiceUtil.hasRoleUser(user.getCompanyId(), "Ticket Owner", user.getUserId(), true)) {
		    cleanResourceURL.setParameter("appFilter", "table.ASSIGNEDUSER.SCREENNAME:" + user.getScreenName());
		}	
		else if(!(sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER) + "").equals("admin") && !UserLocalServiceUtil.hasRoleUser(user.getCompanyId(), "Ticket Admin", user.getUserId(), true)){
			long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
			String values="";
			if(loggedInAffiliateIndex > 0) {
		   		values = "table.TROUBLETICKETS.CREATEDBY:" + sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER) + ",table.TROUBLETICKETS.ASSIGNEDAFFILIATEINDEX:"+loggedInAffiliateIndex +":or";
			}
			else {
				values = "table.TROUBLETICKETS.ticketowner:" + sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSERINDEX)  +"," + "table.TROUBLETICKETS.CREATEDBY:" + sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER) +":or";
			}  
			cleanResourceURL.setParameter("appFilter", values);
		}
		else if((sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER)+"").equals("admin") && fromAffiliate360) {
			String values = "table.AFFILIATES.AFFILIATENAME:" +request.getParameter("affiliateName") +"," + "table.ASSGINEDAFFILIATES.AFFILIATENAME:" + request.getParameter("affiliateName")  +":or";
			cleanResourceURL.setParameter("appFilter", values);
		}
	}
	
	 Map<String, String> statusMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","TTStatus");
	 
	//to get userid and userindex from request	 
	 String userIndexFrom360 = null;
	 String customerId=null;
	 String _affiliateIndex=null;
	 SubscriberState currentState = SubscriberState.ACTIVE;
	 if(fromUser360)
	 {
		if(request.getParameter("recId")!=null){
		   userIndexFrom360=request.getParameter("recId");	
		   Subscriber subscriberObj = SubscriberLocalServiceUtil.getSubscriber(new Long(userIndexFrom360));
		   customerId=subscriberObj.getSubscriberId();
		   currentState = subscriberObj.getState();
		}
	 }
	 if(fromAffiliate360){
		 _affiliateIndex = request.getParameter("affiliateIndex");
	 }
	 
	 List<Object> troubleTicketList=new ArrayList<Object>();
	 String troubleTicketQuery = SqlQueriesUtil.getInstance().getQuery("troubleticket.list");
	 troubleTicketQuery= troubleTicketQuery.replace("SELECT_CLAUSE", "TROUBLETICKETINDEX,MASTERTICKETID");
	 troubleTicketQuery = troubleTicketQuery.replace("WHERE_CLAUSE", "MASTERTICKETID<>0");
	 troubleTicketList= CustomQueryLocalServiceUtil.queryResultSet(troubleTicketQuery, 100);
	 List<String> selectedTroubleTicketList=new ArrayList<String>();
	 for(Object ttl : troubleTicketList){
		Object[] rp = (Object[])ttl;
		if(!selectedTroubleTicketList.contains(String.valueOf(rp[0]))){
			selectedTroubleTicketList.add(String.valueOf(rp[0]));
		}
		if(!selectedTroubleTicketList.contains(String.valueOf(rp[1]))){
			selectedTroubleTicketList.add(String.valueOf(rp[1]));
		}	
	 }
	 request.setAttribute("selectedTroubleTicketList", selectedTroubleTicketList);
	 
	 String assignedDeptName = GetterUtil.getString(request.getParameter("department"), StringPool.BLANK);
	 String assignedAffName = GetterUtil.getString(request.getParameter("assignedaffiliateindex"), StringPool.BLANK);

	 PortletURL addTicketURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	 		themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	 addTicketURL.setParameter("CMD", "form");
	 addTicketURL.setParameter("mvcPath", "/troubleticket/troubleticket_form.jsp");
	 addTicketURL.setWindowState(WindowState.NORMAL);
	
	 PortletURL updateTicketURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
    		themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	 updateTicketURL.setParameter("CMD", "edit");
	 updateTicketURL.setParameter("mvcPath", "/troubleticket/troubleticket_edit_accordion.jsp");
	 updateTicketURL.setWindowState(WindowState.NORMAL);
	
	 PortletURL bulkModifyUrls = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	 		themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	 bulkModifyUrls.setParameter("CMD", "bulkmodify");
	 bulkModifyUrls.setParameter("mvcPath", "/troubleticket/bulkmodifyticket.jsp");
	 bulkModifyUrls.setWindowState(WindowState.NORMAL);

%>

<script type="text/javascript">
     var ttStatus = new Map();
	 <%for(Map.Entry<String,String> entry:statusMap.entrySet()){%>
	   	 ttStatus.set('<%=entry.getKey()%>', '<%=entry.getValue()%>');
	 <%}%>

	function returnRenderURL(dataValue)
	{
		var url = "<%=updateTicketURL%>";
		url = url+"&recId="+dataValue;
		<%if(fromUser360){%>
			url = url+"&fromUser360="+"<%=fromUser360%>"+"&userIndexFrom360="+"<%=userIndexFrom360%>";
		<%}%>
		  <%if(fromAffiliate360){%>
			url = url+"&fromAffiliate360="+"<%=fromAffiliate360%>"+"&affiliateIndex="+"<%=_affiliateIndex%>";
		<%}%>
	return '<a href="'+url+'">'+dataValue+'</a>';
	
	}

	jQuery(document).ready(function() {
		var fromCustomer360=<%=fromUser360%>;
		var fromTicketSummary=<%=fromTicketSummary%>;
		$("select[name='table.STATUS.CONFIGKEY']").append('<option value="99">Overdue</option>');
		if(fromCustomer360)
		{
			$("[name='table.RAISEDFOR']").val("<%=customerId%>");
			$("[name='table.CUSTOMERS.USERID']").val("<%=customerId%>");
		}
		if(fromTicketSummary)
		{
			$("[name='table.DEPARTMENT.NAME']").val("<%=assignedDeptName%>");
			$("[name='table.ASSGINEDAFFILIATES.AFFILIATENAME']").val("<%=assignedAffName%>");
		}
		$("label[for=advanceSearch]").css('display', 'none');
	});
	jQuery(document).change(function() {
		$("input[searchcondition=TICKETDUEDATEToCheck]").val("");
		$("input[searchcondition=ticketowner]").val("");
		var months=["Jan","Feb","Mar","Apr","May","Jun","Jul",
		"Aug","Sep","Oct","Nov","Dec"];
       var datetime  =  new Date();
	   var time = datetime.getHours() + ":" + datetime.getMinutes() + ":" + datetime.getSeconds();
	   var date=datetime.getDate()+"-"+months[datetime.getMonth()]+"-"+datetime.getFullYear()+" "+time;
	   $("#status").val("eq");
	   var statusText = $("select[name='table.STATUS.CONFIGKEY']").find('option:selected').text();
		   if(statusText == "Overdue")
		   {	$("input[searchcondition=TICKETDUEDATEToCheck]").val(date); 
				$("#status").val("ne");	   
	       }
		});
	
	function setAffiliateSearchFor(affiliateIndex,affiliateName) {
		$("input[name='table.ASSGINEDAFFILIATES.AFFILIATENAME']").val(affiliateName);
	}
	function setSystemUser(userid,screenName){
		$("input[name='table.ASSIGNEDUSER.SCREENNAME']").val(screenName);
	}
	function setCustomerFilter(userindex,userid){
		$("input[name='table.RAISEDFOR']").val(userid);
		$("input[name='table.CUSTOMERS.USERID']").val(userid);
	}
	function setAffiliateFilter(affiliateIndex,userid){
		$("input[name='table.RAISEDFOR']").val(userid);
		$("input[name='table.AFFILIATES.AFFILIATENAME']").val(userid);
	}

	function bulkModify()
	{
		if(getCheckedCount()==0){
			alert("Please select atleast one ticket to update tickets in bulk.");
			return false;
		}
		bulkModifyCall();
		return false;		
	}
	
	function bulkModifyCall(){  
		var items = document.getElementsByName("deleteItem");
		var ticketIndex;
		for (i=0; i< items.length; i++){
	        if(items[i].checked){
				if(i == 0) {
					ticketIndex = items[i].value;
				} else {
					ticketIndex = ticketIndex + "," + items[i].value;
				}
	        }
		}
		var bulkModifyUrls = "<%=bulkModifyUrls%>"+"&ticketIndex="+ticketIndex;
		<%if(fromUser360){%>
			bulkModifyUrls=bulkModifyUrls+"&fromUser360="+"<%=fromUser360%>"+"&userIndexFrom360="+"<%=userIndexFrom360%>";
		<%}%>
		// adding affiliate360 details 
		<%if(fromAffiliate360){%>	 	
		   bulkModifyUrls=bulkModifyUrls+"&fromAffiliate360="+"<%=fromAffiliate360%>"+"&affiliateIndex="+"<%=_affiliateIndex%>";
	    <%}%>
		
		location.href = bulkModifyUrls;
	}
	function findMasterOrChild(valueofId){
		<%
		for(int i=0;i<selectedTroubleTicketList.size();i++){
			%>
			if(<%=selectedTroubleTicketList.get(i)%>==valueofId){
				return "<img src='/o/alepo-theme/images/ase/hierarchy_icon.png'>";
			}
			<%
		}
		%>
		return "";
	}

	function addTicket()
	{
		var url = "<%=addTicketURL%>";
		// adding details from customer 360
		<%if(fromUser360){%>
			url=url+"&fromUser360="+"<%=fromUser360%>"+"&userIndexFrom360="+"<%=userIndexFrom360%>";
		<%}%>
		// adding affiliate360 details 
		<%if(fromAffiliate360){%>
		   url=url+"&fromAffiliate360="+"<%=fromAffiliate360%>"+"&affiliateIndex="+"<%=_affiliateIndex%>";
	    <%}%>
		location.href=url;
	}
	
</script>

<alepo-datatable:datatable tableIdentifier="oTroubleTicket"
	datatableColumns="
		checkbox,
		noLabel,
		table.TROUBLETICKETS.TROUBLETICKETINDEX,
		table.TROUBLETICKETS.TROUBLETICKETTYPE,
		table.RAISEDFOR,
		table.Severty,
		table.Status,
		table.CATEGORY.TTCATEGORYNAME,
		table.SUBCATEGORY.TTSUBCATEGORYNAME,
		table.ASSIGNEDUSER.SCREENNAME,
		[d]table.TROUBLETICKETS.CREATEDATE,
		[d]table.TROUBLETICKETS.LASTMODIFY,
		[d]table.TROUBLETICKETS.TICKETDUEDATE,
		table.TROUBLETICKETS.PROBLEMDESCRIPTION,
		table.TROUBLETICKETS.RESOULTIONDESCRIPTION, 
		table.TROUBLETICKETS.SYNOPSIS,
		table.TROUBLETICKETS.INTERNALCOMMENTS,
		table.TROUBLETICKETS.EXTERNALCOMMENTS,
		table.TROUBLETICKETS.MASTERTICKETID,
		table.ASSINGEDDEPARTMENT,
		table.TROUBLETICKETS.CREATEDBY,
		table.Priority,
		table.Overdue"
	languageKeyPrefix="TROUBLETICKET"
	aaSorting="[[ 10, 'desc' ]]"
	entityClass="<%=TroubleTickets.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	queryId="TROUBLETICKETS_LIST"
	addVisible="false"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	hiddenColumnsIndex="9,10,12,13,14,15,16,17,20" 
	pushVariables="ADD_NO_SELECT=ADD_NO_SELECT"
	dataColumnToAddDefaultDateSearch="table.TROUBLETICKETS.LASTMODIFY"
	usePostMethod="true"
	deleteKeyColumnIndex="2">

	<%if(currentState != SubscriberState.FINALIZED){%>
	<fnrender columnIndex="2"> 
		return returnRenderURL(row['TROUBLETICKETINDEX']);
	</fnrender>
	<%} %>
	<fnrender columnIndex="22"> 
		if(row['Overdue'] == 5) 
		{
			return "Yes";
		}else{
			return "No";
		}			
	</fnrender>
	<fnrender columnIndex="6">
	 	return ttStatus.get(row['Status']);
	</fnrender>
	<fnrender columnIndex="9"> 
		if(row['SCREENNAME']=="") {
			return "Unassigned";
		}else{
			return row['SCREENNAME'];
		}
	</fnrender>
	<fnrender columnIndex="1"> 		
		return findMasterOrChild(row['TROUBLETICKETINDEX']);
	</fnrender>
	<actionHTML> 
	<%if(currentState != SubscriberState.FINALIZED){ %>
		<button <%=getDisplay("addTicket")%> class="add-button float-right" style="align-items:center;" type="Button" onClick="addTicket();"><i class="fa-solid fa-plus btn-icon"></i><liferay-ui:message key="ADD_TICKET"/>
		</button>
	<%}%>
		<button <%=getDisplay("bulkModify")%> type="button" class="oTroubleTicket_delete-button btn btn-primary float-right" id="bulkmodify-button" onclick="return bulkModify();" style="display:none"><i class="fa-solid fa-file-pen"></i> <liferay-ui:message key="BULK_MODIFY" />
		</button>
	</actionHTML>
	
</alepo-datatable:datatable>