<%@ include file="../init.jsp"%>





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
	if(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null){
		affIndex = (Long) sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);
	    isExternalAffiliate =AffiliatesLocalServiceUtil.getAffiliates((long) affIndex).getPartnerType() == 3 ? true:false;
	    if(isViewEnabled && !isExternalAffiliate) {
    	    affIndex = 0L;
    	}
	}
%>

<script type="text/javascript">

	function setUser( userIndex, userName, paymentresponsible)
	{
	    parent.document.getElementById('mbrUserIndex').value =userIndex;
        parent.document.getElementById('mbrUserName').value =userName;
		if(paymentresponsible==0 && <%=customerHierarchyControlValue%> == "1") {
			 parent.$("#paymentResponsible").prop('checked', true);
			 parent.$("#paymentResponsible").prop('disabled', true);
			 parent.$("[name=paymentResponsible]").val('true');
		} else if(paymentresponsible==1 && <%=customerHierarchyControlValue%> == "1") {
             parent.$("#paymentResponsible").prop('disabled', false);
		} else {
			 parent.$("#paymentResponsible").prop('checked', false);
			 parent.$("#paymentResponsible").prop('disabled', false);
			 parent.$("[name=paymentResponsible]").val('false');
		}
		$('.cancel-button-userpopup').click();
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
    hiddenColumnsIndex="0,2,3,5"
	addVisible="false"
	beforecallbackfunction="pushAffiliateIndex"
	sortedColumnIndex="1"
	aaSorting="[[1,'asc']]">
	<fnrender columnIndex="1"> 
       return "<a href=\"javascript:;;\" onclick=\"setUser(\'"+ row['userIndex'] + "\',\'" + row['userId'] +"\',\'" + row['paymentresponsible'] +"\');\">" + row['userId'] + "</a>";
    </fnrender>	
    <fnrender columnIndex="4">
     return  row['firstName'] + " " + row['lastName'];
    </fnrender>
</alepo-datatable:datatable>	
 <button type="button" id='cancel-button' class="float-right cancel-button-userpopup" onclick="Liferay.Popup.close(this);">
	<i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/>
  </button>
	