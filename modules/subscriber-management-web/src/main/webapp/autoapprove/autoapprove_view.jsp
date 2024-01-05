<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@include file="../init.jsp" %>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>

<%
	String strutsPath = "/ase/user_autoapprove_action";
	actionURL.setParameter("struts_action", strutsPath);
	actionURL.setParameter("CMD", "CMDVAL");
	actionURL.setParameter("ENTITY", Subscriber.class.getName());
	actionURL.setParameter("overridePrimaryKeyWith", "subscriberIndex");
	
	
	String checkBox = "<input type='checkbox' name='check' onClick='" + "checkAll(this);'/>";
	int countColumn = 0;
	
	PortletURL renderURL3 = renderResponse.createRenderURL();		
	renderURL3.setParameter("struts_action", "/ase/customerview_action");			
	renderURL3.setParameter("CMD","view");
	String pName = "customerview_WAR_subscribermanagement5231";
    long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true ,"customerview_WAR_subscribermanagement5231");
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
		console.log("in if" + loggedInAffiliateName);
		$("#affiliate-assign-search").hide();
		$("#affiliateNames").empty();
		$("#affiliateNames").append("<option selected value="+loggedInAffiliateIndex+"> " +loggedInAffiliateName + "</option>");
		$("input[name=table.affiliates.affiliateIndex]").val(loggedInAffiliateIndex);
	}
	
});
function renderURL(userId, userIndex){
		<%
		PortletURL pUsersURL = new PortletURLImpl(request, pName, plidVal, PortletRequest.RENDER_PHASE);
		pUsersURL.setWindowState(WindowState.NORMAL);
		pUsersURL.setParameter("struts_action", "/ase/customerview_action");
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
	
	function OpenCustomerDetails(id){
		<%
			PortletURL customerDetailsUrl = renderResponse.createRenderURL(); 
			customerDetailsUrl.setParameter("struts_action", "/ase/customerdetails_action"); 
		 	customerDetailsUrl.setParameter("CMD", "viewpage"); 
			customerDetailsUrl.setWindowState(LiferayWindowState.NORMAL);
		%>
		var url = '<%= customerDetailsUrl %>' + '&' + '<%=plns%>' + 'recId=' + id;
		return url;
		//submitForm(document.hrefFm, url);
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
		$("input[name=table.affiliates.affiliateIndex]").val(affiliateNames);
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
		$("input[name=table.userDetails.affiliateIndex]").val("");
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
				$("input[name=table.userDetails.affiliateIndex]").val("");
			}
			else if(text === "None")
			{
				$("#affiliateNames").empty();
				let $row = '<option value="">All</option>';
				$row += '<option value="" selected>None</option>';
				$("#affiliateNames").append($row);
				$("input[name=table.userDetails.affiliateIndex]").val("0");
			}
		}
		else 
			$("input[name=table.userDetails.affiliateIndex]").val("");
		
	}
</script>
<alepo-core:help name="activateAccounts-guide"/>
<alepo-datatable:datatable tableIdentifier="oTableAutoApprove"
    datatableColumns="
	          table.users.userIndex,
			  table.users.userId,
		      table.userdetails.firstName,
			  table.userdetails.lastName,
			  [d]table.userdetails.createDate,
	          table.plans.planName,
			  table.billingPolicies.billingPolicyName,
			  table.affiliates.affiliateName,
			  table.users.accountStatus,
			  checkbox"
     searchColumns="
	        table.users.userId=userId,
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
    hidddenColumnsIndex="0,3"
	addVisible="false" >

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
		<input type="hidden" id="userIndex" value="eq"/>
		<input type="hidden" class="search" name="table.userDetails.affiliateIndex" searchCondition="affiliateIndex" />
		<select id="transferFromCheck"  style="display:none;">
					 <option value="in">In</option>
				</select>
		<select class="search" multiple="multiple" name="table.affiliates.affiliateIndex" searchcondition="transferFromCheck" style="max-width:256px;width:150px;" id="affiliateNames" onchange="changeAffiliate(this);">
		 <option value="" >All</option>
		 <option value="" >None</option>
		</select>			
			<input id="affiliate-assign-search" class="search-button demo" type="button" value="<liferay-ui:message key="SELECT_AFFILIATE_APPROVE"/>"
				 onclick="modalPopup('Select Affiliate','<portlet:renderURL	windowState="<%= LiferayWindowState.EXCLUSIVE.toString() %>">
				 <portlet:param name="struts_action" value="/ase/user_autoapprove_action" />
				 <portlet:param name="CMD" value="affiliates" />
				 <portlet:param name="openfrom" value= "serachFilter" />
				</portlet:renderURL>');">	
    </searchFieldHTML>	

	<searchColumnCriterias columnName="table.users.userIndex">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>	
		
	<fnrender columnIndex="1"> 
        return renderURL(oObj.aData[1], oObj.aData[0]);
    </fnrender>
	
	<fnrender columnIndex="2"> 
        return (oObj.aData[2]  + " " +  oObj.aData[3]);
    </fnrender>
    
    <fnrender columnIndex="8"> 
        return oObj.aData[8]==7?"Payment Pending":"Un-Approved";
    </fnrender>
    
		<dataTableAdditionalJs>
			"oColVis": {
		       "aiExclude" : [3]
			},
	</dataTableAdditionalJs>
	<actionHTML>
	<alepo-core:span dependson="approveSubscriberLink">
	<input type="Button" id="approve-button" class="delete-button"  value="<liferay-ui:message key="USERS_APPROVE"/>"
		onClick="javascript:confirmDelRecords('delmultiple',getActionURL(1),oTableAutoApprove,'#oTableAutoApprove-table','Are you sure you want to approve selected subscribers?','json');"  />
	</alepo-core:span>
    <alepo-core:span dependson="deleteSubscriber">
    <input class="delete-button" type="Button" value="<liferay-ui:message key="DELETE"/>" 
    		   onClick="javascript:confirmDelRecords('delmultiple',getActionURL(2),oTableAutoApprove,'#oTableAutoApprove-table','','json');"  />
	</actionHTML>
	</alepo-core:span>
	
</alepo-datatable:datatable>
<style>
	#approve-button{
		background:#BF0000 url("/wintersky-theme/images/ase/Good mark.png") no-repeat scroll 5px 50% !important
	}
</style>

