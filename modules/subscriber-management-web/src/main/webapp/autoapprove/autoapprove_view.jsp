<%@include file="../init.jsp" %>

<%
	actionURL.setParameter("CMD", "CMDVAL");
	actionURL.setParameter("ENTITY", Subscriber.class.getName());
	actionURL.setParameter("overridePrimaryKeyWith", "subscriberIndex");
	
    String pName = "customerview_WAR_subscribermanagement"; 
    long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pName);
    
	long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
	int loggedInAffiliateType = 1;
	String loggedInAffiliateName = "";
	boolean isExternalAffiliate = false;
	if(loggedInAffiliateIndex > 0)
	{
		Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(loggedInAffiliateIndex);
		loggedInAffiliateType = affiliate.getPartnerType();
		loggedInAffiliateName = affiliate.getAffiliateName();
		if(loggedInAffiliateType != 1) 
		{
			isExternalAffiliate = true;
		}
	}
	String queryStr = SqlQueriesUtil.getInstance().getQuery("AFFILIATES_POPUP.LIST");
    List<Object> affiliatesList = (List) CustomQueryLocalServiceUtil.queryResultSet(queryStr, 9999);
%>

<% if(request.getParameter("fromHome") != null && !request.getParameter("fromHome").equals("")) { %>
	<input id="cancel-button" type="button" value="Cancel" onClick="Liferay.Popup.close(this)">
<%} %>
<link href="<%=ctxPath%>/css/custom.css" rel="stylesheet" type="text/css" />
<script type="text/javascript">
$(document).ready(function() {
	$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
});
function renderURL(userId, userIndex){
		<%
		PortletURL pUsersURL = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.RENDER_PHASE);
		pUsersURL.setWindowState(WindowState.NORMAL);
		pUsersURL.setParameter("mvcPath", "/360customerview/customer_view.jsp");
		pUsersURL.setParameter("CMD", "view");
		String currentTime=String.valueOf(System.currentTimeMillis());
		%>
		var url = '<%=pUsersURL%>' + 
					'&userIndex=' +  userIndex + 
					'&_' + '<%=pName%>' + 
					'_recId=' + userIndex + 
					'&userId=' + userId + 
					'&refreshTime=<%=currentTime%>';
		return '<a href="' + url + '">' + userId + '</a>'
	}
	
	function getActionURL(actionType){
		var url = '<%=actionURL%>';
		if(actionType == 2){
			url = url.replace('CMDVAL','deleteSubscriber');
		}else{
			url = url.replace('CMDVAL','approveSubscriber');
		}		
		return url;
	}
	
</script>
<style>
    #oTableAutoApprove-table th:first-child {
        background-image: none !important;
        padding-left: 8px !important;
    }
    
    /* Hide the literal [ns] text if it's still showing */
    #oTableAutoApprove-table th:first-child::before {
        display: none;
    }
</style>

<alepo-datatable:datatable tableIdentifier="oTableAutoApprove"
    datatableColumns="
              checkbox,
	          table.users.userIndex,
			  table.users.userId,
		      table.userdetails.firstName,
			  table.userdetails.lastName,
			  [d]table.userdetails.createDate,
	          table.plans.planName,
			  table.billingPolicies.billingPolicyName,
			  table.affiliates.affiliateName,
			  table.users.accountStatus"
     searchColumns="
	        table.users.userId,
	        table.userdetails.firstName,
	        table.plans.planName,
	        table.billingPolicies.billingPolicyName,
	        table.users.accountStatus,
			table.billingPolicies.isPrepaid,
			table.affiliates.affiliateIndex@affiliates_affiliateName,
			[d]table.userdetails.createDate"
    queryId="UNAPPROVEDUSERS.LIST"
	deleteVisible="false"
    languageKeyPrefix="ApproveAccounts"
    entityClass="<%=Subscriber.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
    hiddenColumnsIndex="1,4"
	addVisible="false"
	deleteKeyColumnIndex="1">

	<searchColumnCriterias columnName="table.affiliates.affiliateIndex">
			in=IN
	</searchColumnCriterias>
	
	<searchColumnCriterias columnName="table.billingPolicies.isPrepaid">
	</searchColumnCriterias>
	
	 <searchColumnValues columnName="table.billingPolicies.isPrepaid">
          =All,1=PrePaid,0=PostPaid
	 </searchColumnValues>
	 
	 <searchColumnCriterias columnName="table.users.accountStatus">
	</searchColumnCriterias>
	
	 <searchColumnValues columnName="table.users.accountStatus">
          =All,7=Payment Pending,10=Un-Approved
	 </searchColumnValues>
	
	<searchColumnCriterias columnName="table.affiliates.affiliateIndex">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.affiliates.affiliateIndex">
		<%if(!isExternalAffiliate){%>
		[multiselect]=All,<% for (Object obj : affiliatesList) 
		{%><%=((Object[])obj)[0]%>=<%=((Object[])obj)[1]%>,<%}}
		else{%><%=loggedInAffiliateIndex%>=<%=loggedInAffiliateName%><%}%>
	</searchColumnValues>
	
	<fnrender columnIndex="2"> 
        return renderURL(row['userId'], row['userIndex']);
    </fnrender>
	
	<fnrender columnIndex="3"> 
        return (row['firstName']  + " " +  row['lastName']);
    </fnrender>
    
    <fnrender columnIndex="9"> 
        return row['accountStatus']==7?"Payment Pending":"Un-Approved";
    </fnrender>
    
	<actionHTML>
	<alepo-core:span dependson="approveSubscriberLink">
		<button type="button" id="approve-button" class="delete-button oTableAutoApprove_delete-button float-right" style="display:none;" onclick="javascript:confirmDelRecords('delmultiple',getActionURL(1),oTableAutoApprove,'#oTableAutoApprove-table','Are you sure you want to approve selected subscribers?','json');"><i class="fa-solid fa-circle-check btn-icon"></i><liferay-ui:message key="USERS_APPROVE"/>
		</button>
	</alepo-core:span>
    <alepo-core:span dependson="deleteSubscriber">
	<button class="delete-button oTableAutoApprove_delete-button float-right" type="button" style="display:none;" onClick="javascript:confirmDelRecords('delmultiple',getActionURL(2),oTableAutoApprove,'#oTableAutoApprove-table','','json');"><i class="fa-regular fa-trash-can btn-icon"></i><liferay-ui:message key="DELETE"/>
	</button>
	</alepo-core:span>
	</actionHTML>
	
</alepo-datatable:datatable>
