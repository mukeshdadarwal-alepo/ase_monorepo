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
	
	PortletURL affListURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	affListURL.setParameter("mvcPath", "/subscriberdetails/affiliates_popup.jsp");
	affListURL.setParameter("CMD", "affiliateList");	
	affListURL.setWindowState(LiferayWindowState.POP_UP);
	affListURL.setParameter("affiliateELE", "#checkAffiliateIndexValue");
	affListURL.setParameter("affiliateELEdisplay", "#checkAffiliateIndexName");
	
%>

<% if(request.getParameter("fromHome") != null && !request.getParameter("fromHome").equals("")) { %>
	<input id="cancel-button" type="button" value="Cancel" onClick="Liferay.Popup.close(this)">
<%} %>

<script type="text/javascript">
$(document).ready(function() {
	var isExternalAffiliate="<%=isExternalAffiliate%>";
	var loggedInAffiliateName ="<%=loggedInAffiliateName%>";
	var loggedInAffiliateIndex ="<%=loggedInAffiliateIndex%>";
	if(isExternalAffiliate == "true")
	{
		$("#affiliate-assign-search").hide();
		$("#affiliateNames").empty();
		$("#affiliateNames").append("<option selected value="+loggedInAffiliateIndex+"> " +loggedInAffiliateName + "</option>");
		$("input[name='table.affiliates.affiliateIndex']").val(loggedInAffiliateIndex);
	}
	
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
function setAffiliateSearchFor(affiliateNames) {
		$("input[name='table.affiliates.affiliateIndex']").val(affiliateNames);
		$("#affiliateNames").empty();
		let $row = '<option value="">All</option>';
		$row += '<option value="">None</option>';
		var res = affiliateNames.split(",");
		let i;
		for (i = 0; i < res.length; i++) 
		{
			var affiliateDetails = res[i].split("=");
			$row += ' <option selected value="\'' + affiliateDetails[0] + '\'">' + affiliateDetails[1] + '</option>';
		}
		$("input[name='table.userDetails.affiliateIndex']").val("");
		$("#affiliateNames").append($row);
	}
	function changeAffiliate(current) {
		var text = current.options[current.selectedIndex].text;
		if(current.value === "")
		{
			if(text === "All")
			{
				$("#affiliateNames").empty();
				let $row = '<option value="" selected>All</option>';
				$row += '<option value="">None</option>';
				$("#affiliateNames").append($row);
				$("input[name='table.userDetails.affiliateIndex']").val("");
			}
			else if(text === "None")
			{
				$("#affiliateNames").empty();
				let $row = '<option value="">All</option>';
				$row += '<option value="" selected>None</option>';
				$("#affiliateNames").append($row);
				$("input[name='table.userDetails.affiliateIndex']").val("0");
			}
		}
		else 
			$("input[name='table.userDetails.affiliateIndex']").val("");
	}
	
</script>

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
	
	<searchFieldHTML columnName="table.affiliates.affiliateIndex@affiliates_affiliateName">
		<div class="row">
			<!-- <div class="col-8">
				<input type="hidden" id="userIndex" value="eq"/>
				<input type="hidden" class="search" name="table.userDetails.affiliateIndex" searchCondition="affiliateIndex" />
				<select id="transferFromCheck"  style="display:none;"><option value="in">In</option></select>
				<select class="search" multiple="multiple" name="table.affiliates.affiliateIndex" searchcondition="transferFromCheck" id="affiliateNames" onchange="changeAffiliate(this);">
		 			<option value="" >All</option>
		 			<option value="" >None</option>
				</select>
			</div>-->
			<div class="col-12 pl-2">
                <div class="search-input-container w-100">
                   <input id="checkAffiliateIndexValue" type="text" class="search" name="table.userDetails.affiliateIndex" searchCondition="checkAffiliateIndex" style="display: none;"/>
                   <input id="checkAffiliateIndexName" class="search bdr-pill" type="text"/>
                   <button  id="affiliate-assign-search" type="button" name="search" class="search-icon-button"
                      onclick="modalPopup('<liferay-ui:message key="SELECT_AFFILIATE" />','<%=affListURL%>',800,600,'affiliatesPopup');"><i class="fa-solid fa-magnifying-glass  gray-icon"></i></button>
               </div>
			</div>
		</div>	
    </searchFieldHTML>	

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
