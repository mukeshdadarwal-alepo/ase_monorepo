<jsp:directive.include file="../init.jsp" />





<%

  String customerHierarchyControlValue = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc","CustomerHierarchyControl");
  String query = null;
	if(customerHierarchyControlValue.equals("0") || customerHierarchyControlValue.equals("1")){
		query  = "customerMbr0_1.query";
	}
	else if(customerHierarchyControlValue.equals("2")){
		query  = "customerMbr2.query";
	}
   
	Long affIndex = 0L;
	boolean isExternalAffiliate = false;
	boolean isViewEnabled = GetterUtil.getBoolean(ConfUtil.getInstance().getKeyValue("ViewAllSubscriber", "ViewAllSubscriber", "Message.properties"));
	if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null){
		affIndex = (Long) session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);
	    isExternalAffiliate =AffiliatesLocalServiceUtil.getAffiliates((long) affIndex).getPartnerType() == 3 ? true:false;
	    if(isViewEnabled && !isExternalAffiliate) {
    	    affIndex = 0L;
    	}
	}
%>

<script type="text/javascript">

	function setUser( userIndex, userName, paymentresponsible)
	{
		$("[name=mbrUserIndex]").val(userIndex);
		$("[name=mbrUserName]").val(userName);
		if(paymentresponsible==0 && <%=customerHierarchyControlValue%> == "1") {
			$("#paymentResponsible").attr('checked', true);
			$("#paymentResponsible").attr('disabled', true);
			$("[name=paymentResponsible]").val('true');
		} else {
			$("#paymentResponsible").attr('checked', false);
			$("#paymentResponsible").attr('disabled', false);
			$("[name=paymentResponsible]").val('false');
		}
		$('.cancel-button-userpopu').click();	
	}
	function pushAffiliateIndex(searchFormId,aoData)
	{
	    if(<%=affIndex%>!=0) {
		  aoData.push({ "name": "appFilter", "value": 'table.userdetails.affiliateIndex:'+'<%=affIndex%>'});
	    }
		 
   }

</script>
<alepo-datatable:datatable tableIdentifier="oTableReferredByUsers"
 datatableColumns="table.users.userIndex,
  table.users.userId,
  table.userDetails.firstName,
  table.userDetails.lastName,
  completeName,
  table.userDetails.paymentresponsible"
  searchColumns=" 
  table.users.userId,
  table.userDetails.firstName,
  table.userDetails.lastName"
  
   queryId="<%=query%>"
    deleteVisible="false"
    languageKeyPrefix="users"
    entityClass="<%=Subscriber.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
    hidddenColumnsIndex="0,2,3,5"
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
<input type="button" id='cancel-button' class="float-right cancel-button-userpopup" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);">
	