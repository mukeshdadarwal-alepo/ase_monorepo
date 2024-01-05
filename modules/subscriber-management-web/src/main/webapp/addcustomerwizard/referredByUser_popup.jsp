<jsp:directive.include file="../init.jsp" />



<%
    int affIndex = 0;
	if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null){
		affIndex = (Integer) session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);}
%>

<script type="text/javascript">
	function setUser( userIndex, userName )
	{
		
		jQuery("#userIndex").val(userIndex);
		jQuery("#referredByUserId").val(userName);
		$('.cancel-button-userpopu').click();	
	}
	function pushAffiliateIndex(searchFormId,aoData)
	{
       
		  aoData.push({ "name": "appFilter", "value": 'table.userdetails.affiliateIndex:'+'<%=affIndex%>'});
		 
   }

</script>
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
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
    hidddenColumnsIndex="0,2,3"
	addVisible="false"
	beforecallbackfunction="pushAffiliateIndex"
>
	<fnrender columnIndex="1"> 
       return "<a href=\"javascript:;;\" onclick=\"setUser(\'"+ row[0] + "\',\'" + row[1] +"\');\">" + row[1] + "</a>"; 
    </fnrender>	
    <fnrender columnIndex="4">
     return  row[2] + " " + row[3];
    </fnrender>
</alepo-datatable:datatable>	
<input type="button" id='cancel-button' class="cancel-button-userpopu" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);">
	