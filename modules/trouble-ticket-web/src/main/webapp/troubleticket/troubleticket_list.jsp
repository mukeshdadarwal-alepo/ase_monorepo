<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.subscriber.enums.SubscriberState"%>
<%@page import="com.alepo.se.administrator.service.CustomQueryLocalServiceUtil"%>

<%
	boolean fromCust360 = GetterUtil.getBoolean(GetterUtil.getString(request.getParameter("isFromCust360")),false);
	boolean fromAffiliate360 = GetterUtil.getBoolean(GetterUtil.getString(request.getParameter("fromAffiliate360")),false);
	boolean fromTicketSummary = GetterUtil.getBoolean(GetterUtil.getString(request.getParameter("fromTicketSummary")),false);
	cleanResourceURL.setParameter("BLOCK_MODE", "true");
	if(!fromCust360) {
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
	 String _userIndex=null;
	 String _userId = null;
	 String customerId=null;
	 SubscriberState currentState = SubscriberState.ACTIVE;
	 if(fromCust360)
	 {
		_userIndex =request.getParameter("userIndex");
		if(request.getParameter("recId")!=null){
		   _userId=request.getParameter("recId");	
		   Subscriber subscriberObj = SubscriberLocalServiceUtil.getSubscriber(new Long(_userId));
		   customerId=subscriberObj.getSubscriberId();
		   currentState = subscriberObj.getState();
		}
	 }
	 
	 
	 String _affiliateIndex=null;
	 String _affiliateName = null;
	 
	 if(fromAffiliate360){
		 _affiliateIndex = request.getParameter("affiliateIndex");
		 _affiliateName = request.getParameter("affiliateName");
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

	String assignedDeptName = GetterUtil.getString(request.getParameter("department"), StringPool.BLANK);
	String assignedAffName = GetterUtil.getString(request.getParameter("assignedaffiliateindex"), StringPool.BLANK);
%>

<script type="text/javascript">
     var ttStatus = new Map();
	 <%for(Map.Entry<String,String> entry:statusMap.entrySet()){%>
	   	 ttStatus.set('<%=entry.getKey()%>', '<%=entry.getValue()%>');
	 <%}%>
	var  userid;
	function returnRenderURL(dataValue)
	{
		var url = "<%=updateTicketURL%>";
		url = url+"&recId="+dataValue;
		<%if(fromCust360){%>
		 	var from360="<%=fromCust360%>";		 	
			url = url+"&from360="+from360;
		<%}%>
		  <%if(fromAffiliate360){%>
	 		var fromAffiliate360="<%=fromAffiliate360%>";		 	
			url = url+"&fromAffiliate360="+fromAffiliate360;
		<%}%>
	return '<a href="'+url+'"><i class="fa-solid fa-pen pr-1"></i>'+dataValue+'</a>';
	
	}

	jQuery(document).ready(function() {
		var fromCustomer360=<%=fromCust360%>;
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
		<%if(fromCust360){%>
			bulkModifyUrls=bulkModifyUrls+"&from360="+"<%=fromCust360%>"+"&userID="+"<%=_userId%>"+"&recId="+"<%=_userIndex%>";
		<%}%>
		// adding affiliate360 details 
		<%if(fromAffiliate360){%>	 	
		   bulkModifyUrls=bulkModifyUrls+"&fromAffiliate360="+"<%=fromAffiliate360%>"+"&affiliateIndex="+"<%=_affiliateIndex%>"+"&affiliateName="+"<%=_affiliateName%>";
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
		<%if(fromCust360){%>
			url=url+"&from360="+"<%=fromCust360%>"+"&userID="+"<%=_userId%>"+"&recId="+"<%=_userIndex%>";
		<%}%>
		// adding affiliate360 details 
		<%if(fromAffiliate360){%>
		   url=url+"&fromAffiliate360="+"<%=fromAffiliate360%>"+"&affiliateIndex="+"<%=_affiliateIndex%>"+"&affiliateName="+"<%=_affiliateName%>";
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
	hidddenColumnsIndex="9,10,12,13,14,15,16,17,20" 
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
		<input <%=getDisplay("addTicket")%> class="add-button" type="Button" value="<liferay-ui:message key="ADD_TICKET"/>" onClick="addTicket();" />
	<%}%>
		<input <%=getDisplay("bulkModify")%> type="button" class="oTroubleTicket_delete-button btn btn-primary" id="bulkmodify-button" value="<liferay-ui:message key="BULK_MODIFY" />"  onclick="return bulkModify();" style="display:none">
	</actionHTML>
	
</alepo-datatable:datatable>