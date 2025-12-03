<%@ include file="../init.jsp"%>



<%
	long currentUserIndex = GetterUtil.getLong(request.getParameter("currentUserIndex"));
    int affIndex = 0;
	if(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null){
		affIndex = (Integer) sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);}
%>

<script type="text/javascript">
	function setUser( userIndex, userName )
	{
		parent.document.getElementById('userIndex').value =userIndex;
		parent.document.getElementById('referredByUserId').value =userName;
		$('.cancel-button-userpopup').click();	
	}
	function pushAffiliateIndex(searchFormId,data)
	{
		var userIndex= <%=currentUserIndex%>;
		 data['appFilter']= "table.userdetails.affiliateIndex:<%=affIndex%>";
		 <% if(currentUserIndex > 0) { %>
		    if (data['appFilter']) {
		        data['appFilter'] += ",table.users.userIndex:"+userIndex+":<>";
		    } else {
		        data['appFilter'] = "table.users.userIndex:"+userIndex+":<>";
		    }
		<% } %>
    }

</script>
<div class="container-fluid">
         <alepo-datatable:datatable tableIdentifier="oTableReferredByUsers"
 datatableColumns="table.users.userIndex,
  table.users.userId,
  table.userDetails.firstName,
  table.userDetails.lastName,
  completeName"
  searchColumns="
  table.users.userId,
  table.userDetails.firstName,
  table.userDetails.lastName"
  
    queryId="CUSTOMERREFERREDBYUSER.QUERY"
    deleteVisible="false"
    languageKeyPrefix="users"
    entityClass="<%=Subscriber.class.getName()%>"
	addMvcPath=""
	updateMvcPath=""
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
    hiddenColumnsIndex="0,2,3"
	addVisible="false"
	beforecallbackfunction="pushAffiliateIndex"
	sortedColumnIndex="1"
	aaSorting="[[1,'asc']]">
	<fnrender columnIndex="1"> 
       return "<a href=\"javascript:;;\" onclick=\"setUser(\'"+ row['userIndex'] + "\',\'" + row['userId'] +"\');\">" + row['userId'] + "</a>"; 
    </fnrender>	
    <fnrender columnIndex="4">
     return  row['firstName'] + " " + row['lastName'];
    </fnrender>
</alepo-datatable:datatable>	
<button type="button" id='cancel-button' class="float-right cancel-button-userpopup" onclick="Liferay.Popup.close(this);">
    <i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/>
</button>
