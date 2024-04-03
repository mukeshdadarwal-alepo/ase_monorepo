<%@page import="com.alepo.product.ase.common.utils.LiferayExtensionHelper"%>
<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.liferay.portal.service.UserLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.UserGroupLocalServiceUtil"%>
<%@page import="com.liferay.portal.model.UserGroup"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="org.apache.axis.utils.StringUtils"%>
<%@page import="com.alepo.constants.SubscriberState"%>
<%@page import="com.liferay.portal.model.User"%>
<%@page import="java.util.Map.Entry"%>
<jsp:directive.page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.ase.util.datatable.SearchCriteriasHelper" />
<jsp:directive.page import="com.alepo.product.ase.service.CustomQueryLocalServiceUtil" />
<jsp:directive.page import="com.alepo.utils.SqlQueriesUtil" />
<style type="text/css">
	input[type="text"] {
		width: 141px;
	}	
	
	input[name="table.DEPARTMENT.NAME"]{
		width: 78px;
	}

	select {
	 width: 60px;
	}
	
#departmentToshow{
	text-align:center;
	font-weight: bold; 
	color: red; 
	width: 90px;
	}
</style>
<%
    ResourceURL resourceURL = renderResponse.createResourceURL();
	String _from360 = null;
	String _fromAffiliate360 = null;
	if(request.getParameter("from360")!=null && Boolean.parseBoolean(request.getParameter("from360"))){
		_from360 = request.getParameter("from360");	
	}
	 if(request.getParameter("fromAffiliate360")!=null && Boolean.parseBoolean(request.getParameter("fromAffiliate360"))){
		 _fromAffiliate360 =request.getParameter("fromAffiliate360");
	 }
	resourceURL.setParameter("BLOCK_MODE", "true");
	if(_from360==null) {
		if(UserLocalServiceUtil.hasRoleUser(user.getCompanyId(), "Ticket Owner", user.getUserId(), true)) {
	    	resourceURL.setParameter("appFilter", "table.ASSIGNEDUSER.SCREENNAME:" + user.getScreenName());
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
			resourceURL.setParameter("appFilter", values);
		}
		else if((sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER)+"").equals("admin") && request.getParameter("fromAffiliate360")!=null && Boolean.parseBoolean(request.getParameter("fromAffiliate360"))) {
			String values = "table.AFFILIATES.AFFILIATENAME:" +request.getParameter("affiliateName") +"," + "table.ASSGINEDAFFILIATES.AFFILIATENAME:" + request.getParameter("affiliateName")  +":or";
			resourceURL.setParameter("appFilter", values);
		}
	}
	
	long plidValADD = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"troubleticket_WAR_troubleticket");
	String pNameADD = "troubleticket_WAR_troubleticket";
	
	PortletURL bulkmodifyURL = new PortletURLImpl(request, pNameADD, plidValADD, PortletRequest.RENDER_PHASE);
	bulkmodifyURL.setWindowState(WindowState.NORMAL);
	bulkmodifyURL.setParameter("struts_action", "/ase/troubleticket_action");
	bulkmodifyURL.setParameter("CMD", "bulkmodify");
	
	
	 Map<String, String> priorityMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","TTpriority");
	 Map<String, String> severityMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","TTSeverity");
	 Map<String, String> statusMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","TTStatus");
	 Map<String, String> ticketTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","TTType");
	 
	 
	//to get userid and userindex from request	 
	 String _userIndex=null;
	 String _userId = null;
	 String customerId=null;
	 SubscriberState currentState = SubscriberState.ACTIVE;
	 if(request.getParameter("from360")!=null && Boolean.parseBoolean(request.getParameter("from360")))
	 {
		 _from360 = request.getParameter("from360");
			_userIndex =(request.getParameter("from360")!=null && Boolean.parseBoolean(request.getParameter("from360")))?request.getParameter("userIndex"):"";
			if(request.getParameter("recId")!=null && (request.getParameter("from360")!=null && Boolean.parseBoolean(request.getParameter("from360")))){
			   _userId=request.getParameter("recId");	
			   Subscriber subscriberObj = SubscriberLocalServiceUtil.getSubscriber(new Long(_userId));
			   customerId=subscriberObj.getSubscriberId();
				currentState = subscriberObj.getState();
			}
	 }
	 
	 
	 String _affiliateIndex=null;
	 String _affiliateName = null;
	 
	 if(request.getParameter("fromAffiliate360")!=null && Boolean.parseBoolean(request.getParameter("fromAffiliate360"))){
		 _fromAffiliate360 = request.getParameter("fromAffiliate360");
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
%>

<script type="text/javascript">
     var ttStatus =  new Object();
	 <%for(Entry<String,String> entry:statusMap.entrySet()){%>
	   	 ttStatus['<%=entry.getKey()%>']='<%=entry.getValue()%>';	 
	 <%}%>
	var  userid;
	function returnRenderURL(dataValue)
	{
		var url = Liferay.PortletURL.createRenderURL();
		url.setWindowState('exclusive');
		url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticket_WAR_troubleticket")%>');
		url.setPortletId('troubleticket_WAR_troubleticket');
		url.setParameter("CMD","edit");
		url.setPortletMode("view");
		url.setParameter("recId",dataValue);
		<%if(_from360 !=null){%>
		 	var from360="<%=_from360%>";		 	
			url.setParameter("from360",from360);
		<%}%>
		  <%if(_fromAffiliate360 !=null){%>
	 		var fromAffiliate360="<%=_fromAffiliate360%>";		 	
			url.setParameter("fromAffiliate360",fromAffiliate360);
		<%}%>
	return '<a name="TicketNum" href="javascript:displayPage(\'' + url + '\',\'ticket-content-panel\');">' + dataValue + '</a>';
	}

	function addTicket()
	{
		var url = Liferay.PortletURL.createRenderURL();
		url.setWindowState('exclusive');
		url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticket_WAR_troubleticket")%>');
		url.setPortletId('troubleticket_WAR_troubleticket');
		url.setParameter("CMD","form");	
		// adding details from customer 360
		<%if(_from360 !=null){%>
		 	var from360="<%=_from360%>";		 	
			url.setParameter("from360",from360);
			var userId="<%=_userId%>";
			url.setParameter("userID",userId);
			var userIndex="<%=_userIndex%>";		 	
			url.setParameter("recId",userIndex);
		<%}%>
		// adding affiliate360 details 
		<%if(_fromAffiliate360 !=null){%>	 	
		   url.setParameter("fromAffiliate360","<%=_fromAffiliate360%>");
		   url.setParameter("affiliateIndex","<%=_affiliateIndex%>");
		   url.setParameter("affiliateName","<%=_affiliateName%>");
	    <%}%>
		displayPage(url,'ticket-content-panel','showPageData','search-list-panel');
	}
	
	jQuery(document).ready(function() {
    var  fromCustomer360="<%=_from360%>"
    var  fromAffiliate360="<%=_fromAffiliate360%>"
    console.log(fromCustomer360,fromAffiliate360)
	$("select[name=table.STATUS.CONFIGKEY]").append('<option value="99">Overdue</option>');
		if(fromCustomer360==="true")
		{
			$("[name=table.RAISEDFOR]").val("<%=customerId%>");
			$("[name=table.CUSTOMERS.USERID]").val("<%=customerId%>");
		}
		$("#status").css("display","none");
		$("select[name=table.STATUS.CONFIGKEY]").css({"max-width":"256px","width":"150px"});
		
		$("label[for=advanceSearch]").css('display', 'none');
		hideAdvanceSearch();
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
	   var statusText = $("select[name=table.STATUS.CONFIGKEY]").find('option:selected').text();
		   if(statusText == "Overdue")
		   {	$("input[searchcondition=TICKETDUEDATEToCheck]").val(date); 
				$("#status").val("ne");	   
	       }
	       
		});
	function setAffiliateSearchFor(affiliateIndex,affiliateName) {
		$("input[name=table.ASSGINEDAFFILIATES.AFFILIATENAME]").val(affiliateName);
	}
	function setSystemUser(userid,screenName){
		$("input[name=table.ASSIGNEDUSER.SCREENNAME]").val(screenName);
	}
	function setCustomerFilter(userindex,userid){
		$("input[name=table.RAISEDFOR]").val(userid);
		$("input[name=table.CUSTOMERS.USERID]").val(userid);
	}
	function setAffiliateFilter(affiliateIndex,userid){
		$("input[name=table.RAISEDFOR]").val(userid);
		$("input[name=table.AFFILIATES.AFFILIATENAME]").val(userid);
	}
	
	function checkDeleteAll() 
	{
		var items = document.getElementsByName("deleteItem");
		checkedCount=0;
		for (i=0; i< items.length; i++)
		{
	        if(items[i].checked)
	        {
	            checkedCount += 1;
	        }
		}
       	if(checkedCount >= 1){
			$('#delete-button').css("display","");
			$('.delete-button').css("display","");
			$("#bulkmodify-button-button").css('display', '');
       	}else{
			$('#delete-button').css("display","none");
       		$('.delete-button').css("display","none");
			$("#bulkmodify-button-button").css('display', 'none');
       	}

		return false;
	}
	
	function checkAllRev() 
	{
		var items = document.getElementsByName("deleteItem");
		size = items.length;
		if(size == getCheckedCount()) {
			document.getElementsByName("check")[0].checked = true;

		} else {
			document.getElementsByName("check")[0].checked = false;
		}
		checkDeleteAll();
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
		console.log('items ',items);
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
		
		var bulkModifyUrls = Liferay.PortletURL.createRenderURL();
		bulkModifyUrls.setWindowState('exclusive');
		bulkModifyUrls.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticket_WAR_troubleticket")%>');
		bulkModifyUrls.setPortletId('troubleticket_WAR_troubleticket');
		bulkModifyUrls.setParameter("CMD","bulkmodify");	
		bulkModifyUrls.setParameter("ticketIndex",ticketIndex);
		
		<%if(_from360 !=null){%>
		 	var from360="<%=_from360%>";		 	
			bulkModifyUrls.setParameter("from360",from360);
			var userId="<%=_userId%>";
			bulkModifyUrls.setParameter("userID",userId);
			var userIndex="<%=_userIndex%>";		 	
			bulkModifyUrls.setParameter("recId",userIndex);
		<%}%>
		// adding affiliate360 details 
		<%if(_fromAffiliate360 !=null){%>	 	
		   bulkModifyUrls.setParameter("fromAffiliate360","<%=_fromAffiliate360%>");
		   bulkModifyUrls.setParameter("affiliateIndex","<%=_affiliateIndex%>");
		   bulkModifyUrls.setParameter("affiliateName","<%=_affiliateName%>");
	    <%}%>
		
		displayPage(bulkModifyUrls,'ticket-content-panel','showPageData','search-list-panel');
	}
	function findMasterOrChild(valueofId){
		<%
		for(int i=0;i<selectedTroubleTicketList.size();i++){
			%>
			if(<%=selectedTroubleTicketList.get(i)%>==valueofId){
				return "<img src='/wintersky-theme/images/ase/hierarchy_icon.png'>";
			}
			<%
		}
		%>
		return "";
	}
	
	function updateDisplay (display)
	{
		var showSearchLinkRowIndex = document.getElementById("showAdvancedSearchOptionsLink").rowIndex;
		var table = document.getElementsByClassName('taglib-search-iterator')[1];
		
		for(var i = showSearchLinkRowIndex+2; i<table.rows.length; i++)
		{
		   	table.rows[i].style.display = display;
		}
	}
	 
	function showAdvanceSearch()
	{
		updateDisplay("");
	}
	  
	function hideAdvanceSearch()
	{
		updateDisplay("none");
	}

</script>

<alepo-datatable:datatable tableIdentifier="oTroubleTicket"
	datatableColumns="
		table.TROUBLETICKETS.TROUBLETICKETINDEX@orig,
		,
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
		table.Overdue,
		checkbox"
	searchColumns="table.TROUBLETICKETS.TROUBLETICKETINDEX,
		table.STATUS.CONFIGKEY=status,   
		table.PRIORITY.CONFIGKEY,
		table.SEVERITY.CONFIGVALUE,
   		[d]table.TROUBLETICKETS.CREATEDATE,
		[d]table.TROUBLETICKETS.LASTMODIFY,
		[d]table.TROUBLETICKETS.TICKETDUEDATE,
		
		advanceSearch,

		table.RAISEDFOR,
		table.CATEGORY.TTCATEGORYNAME=category,
		table.SUBCATEGORY.TTSUBCATEGORYNAME,
		table.TROUBLETICKETS.CREATEDBY,
		table.DEPARTMENT.NAME=department,
   		table.ASSIGNEDUSER.SCREENNAME=assigneduser,
   		table.ASSGINEDAFFILIATES.AFFILIATENAME=assignedaffiliateindex,
		table.TROUBLETICKETS.TROUBLETICKETTYPE,
		[hidden]table.TROUBLETICKETS.TICKETOWNER=ticketowner,
		[hidden]table.TROUBLETICKETS.USERINDEX,
		table.TROUBLETICKETS.hierarchyType"
	languageKeyPrefix="TROUBLETICKET"
	aaSorting="[[ 9, 'desc' ]]"
	entityClass="<%=TroubleTickets.class.getName() %>"
	queryId="TROUBLETICKETS_LIST"
	addVisible="false"
	sAjaxSource="<%=resourceURL.toString() %>"
	hidddenColumnsIndex="0,9,10,12,13,14,15,16,17,20" 
	pushVariables="ADD_NO_SELECT=ADD_NO_SELECT" 
	dataColumnToAddDefaultDateSerach="table.TROUBLETICKETS.LASTMODIFY"
	addUpdateWithPopup="false">
 
 
   <searchFieldHTML columnName="advanceSearch">
   		<tr id="showAdvancedSearchOptionsLink" >
   			<td colspan="3">
   				<a href="#" onclick="jQuery('#showAdvancedSearchOptionsLink').css('display', 'none');jQuery('#hideAdvancedSearchOptionsLink').css('display', '');showAdvanceSearch();return false;"><liferay-ui:message key="SHOW_ADVANCED_SEARCH" /></a>
			</td>
		</tr>
   		<tr id="hideAdvancedSearchOptionsLink" style="display: none;">
			<td colspan="3">      
				<hr>
				<a class="seperator" href="#" onclick="jQuery('#showAdvancedSearchOptionsLink').css('display', '');jQuery('#hideAdvancedSearchOptionsLink').css('display', 'none');hideAdvanceSearch();return false;"><liferay-ui:message key="HIDE_ADVANCED_SEARCH" /></a>
			</td>
		</tr>
	</searchFieldHTML>
 
 <searchFieldHTML columnName="table.TROUBLETICKETS.hierarchyType">
					<select id="hierarchyType">
					 <option value="eq">Is</option>
      <option value="ne">Not Equals</option>
					 </select>
     	<select class="search" style="width: 149px;" name="table.TROUBLETICKETS.hierarchyType" searchCondition="hierarchyType" >
      		   <option value="">All</option>
					   <option value="0">Individual Tickets</option>
            <option value="1">Master Tickets</option>
            <option value="2">Child Tickets</option>
						</select>
		</searchFieldHTML>
      
  <searchColumnCriterias columnName="table.PRIORITY.CONFIGKEY">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.PRIORITY.CONFIGKEY">
			  <%=SearchCriteriasHelper.getCriteriaByMap(priorityMap, true) %>			
	</searchColumnValues>
    <searchFieldHTML columnName="table.ASSIGNEDUSER.SCREENNAME">
		<input class="search "  name="table.ASSIGNEDUSER.SCREENNAME" searchcondition="assigneduser"  type="text"  readOnly="true" />						
		<input id="affiliate-assign-search" class="search-button demo" type="button" value="&nbsp;"
				 onclick="modalPopup('Select AssignTo','<portlet:renderURL	windowState="<%= LiferayWindowState.EXCLUSIVE.toString() %>">
				 <portlet:param name="struts_action" value="/ase/troubleticket_action" />
				 <portlet:param name="CMD" value="systemusers" />
				 <portlet:param name="openfrom" value= "serachFilter" />
				</portlet:renderURL>');">
	</searchFieldHTML>
	
    <searchFieldHTML columnName="table.ASSGINEDAFFILIATES.AFFILIATENAME">
        <input class="search "  name="table.ASSGINEDAFFILIATES.AFFILIATENAME" type="text"  readOnly="true" searchcondition="assignedaffiliateindex">						
			<input id="affiliate-assign-search" class="search-button demo" type="button" value="&nbsp;"
				 onclick="modalPopup('Select Affiliate','<portlet:renderURL	windowState="<%= LiferayWindowState.EXCLUSIVE.toString() %>">
				 <portlet:param name="struts_action" value="/ase/troubleticket_action" />
				 <portlet:param name="CMD" value="affiliates" />
				 <portlet:param name="openfrom" value= "serachFilter" />
				</portlet:renderURL>');">	
    </searchFieldHTML>
    
		 <searchFieldHTML columnName="table.TROUBLETICKETS.TICKETDUEDATE">
					<select id="TICKETDUEDATEToCheck"  style="display:none;">
					 <option value="le">less than</option>
					 </select>
					 <input type="text" class="toDate search sqlDate dateTime hasDatepicker datetimepicker" readonly="readonly" name="table.TROUBLETICKETS.TICKETDUEDATE" searchcondition="TICKETDUEDATEToCheck" size="20" id="dp1523859154894" style="display:none;">
		</searchFieldHTML>
		
		<searchFieldHTML columnName="table.TROUBLETICKETS.TICKETOWNER">
			<input type="text"	class="search " name="table.TROUBLETICKETS.TICKETOWNER" searchcondition="ticketowner" >
		</searchFieldHTML>
		
	<searchFieldHTML columnName="table.RAISEDFOR">
		<input name="table.RAISEDFOR"  type="text"  readOnly="true" />
		<input type="text"	class="search " name="table.CUSTOMERS.USERID" searchcondition="userId" style="display:none">
		<input type="text"	class="search " name="table.AFFILIATES.AFFILIATENAME" searchcondition="affiliateName" style="display:none">						
		<input id="affiliate-assign-search" class="search-button demo" type="button" value="&nbsp;"
				 onclick="modalPopup('Select Raised For','<portlet:renderURL	windowState="<%= LiferayWindowState.EXCLUSIVE.toString() %>">
				 <portlet:param name="struts_action" value="/ase/troubleticket_action" />
				 <portlet:param name="CMD" value="raisedfor" />
				 <portlet:param name="openfrom" value= "serachFilter" />
				</portlet:renderURL>');">
	</searchFieldHTML>
    		
	<searchColumnCriterias columnName="table.TROUBLETICKETS.TROUBLETICKETINDEX">
	</searchColumnCriterias>
	

	<searchColumnValues columnName="table.STATUS.CONFIGKEY">
			  <%=SearchCriteriasHelper.getCriteriaByMap(statusMap, true) %>			
	</searchColumnValues>
	
	<searchColumnCriterias columnName="table.SEVERITY.CONFIGVALUE">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.SEVERITY.CONFIGVALUE">
			  <%=SearchCriteriasHelper.getCriteriaByMap(severityMap, true) %>			
	</searchColumnValues>
	<searchColumnCriterias columnName="table.TROUBLETICKETS.TROUBLETICKETTYPE">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.TROUBLETICKETS.TROUBLETICKETTYPE">
			  <%=SearchCriteriasHelper.getCriteriaByMap(ticketTypeMap, true) %>			
	</searchColumnValues>
	<%if(currentState != SubscriberState.FINALIZED){%>
	<fnrender columnIndex="2"> 
		return returnRenderURL(oObj.aData[0]);
	</fnrender>
	<%} %>
	<fnrender columnIndex="22"> 
		if(oObj.aData[22] == 5) 
		{
			return "Yes";
		}else{
			return "No";
		}			
	</fnrender>
	<fnrender columnIndex="6"> 		
		return ttStatus[oObj.aData[6]];
	</fnrender>
	<fnrender columnIndex="9"> 
		if(oObj.aData[9]=="") {
			return "Unassigned";
		}else{
			return oObj.aData[9];
		}
	</fnrender>
	<fnrender columnIndex="1"> 		
	return findMasterOrChild(oObj.aData[0]);
	</fnrender>
	<actionHTML> 
	<%if(currentState != SubscriberState.FINALIZED){ %>
		<span <%=getDisplay("addTicket")%>>
			<input class="add-button" type="Button" value="<liferay-ui:message key="ADD_TICKET"/>" onClick="addTicket();" />
		</span>	
	<%}%>
	
   <span <%=getDisplay("bulkModify")%>>
			<input type="button" class="lockbutton" id="bulkmodify-button-button" value="<liferay-ui:message key="BULK_MODIFY" />"  onclick="return bulkModify();" style="display:none">
		</span>
  
	</actionHTML>
</alepo-datatable:datatable>
