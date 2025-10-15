<%@ include file="../init.jsp"%>
<%@page import="java.util.Map.Entry" %>

<%
	Log logger = LogFactoryUtil.getLog("affiliate_list.jsp");
	long currentTime = System.currentTimeMillis();

	PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
		themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addURL.setParameter("mvcPath", "/affiliates/affiliates_form.jsp");
	addURL.setParameter("CMD", "form");

	Map<String, String> partnerTypes = ConfUtil.getInstance().getKeyValues("[PartnerType]", "Message.properties");
	Map<String, String> partnerSubTypes = ConfUtil.getInstance().getKeyValues("[PartnerSubType]", "Message.properties");
	Map<String, String> affiliateStateMap = new HashMap<String, String>();

	RoleBasedAccessUtility rbaUtility = RoleBasedAccessUtility.getInstance();
	String pushVariables="";
	long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();

	if (loggedInAffiliateIndex > 0) {
		logger.info(loggedInAffiliateIndex);
	}

	// Multi-tenant: Construct ISP affiliate name from webId instead of portal-ext.properties
	// Note: 'company' variable is already available from <liferay-theme:defineObjects />
	String ispName;
	String webId = company.getWebId();
	if (webId != null) {
		StringBuilder builder = new StringBuilder();
		int dotIndex = webId.indexOf('.');
		if (dotIndex > 0) {
			builder.append(webId, 0, dotIndex);
		} else {
			builder.append(webId);
		}
		builder.append("ISP");
		ispName = builder.toString();
	} else {
		ispName = "rootISP";
	}
	Affiliates ispAffiliate = AffiliatesLocalServiceUtil.getAffiliates(ispName);
	AffiliateState[] values = AffiliateState.values();
	for (AffiliateState affiliateStatus : values)
    {
	    affiliateStateMap.put(affiliateStatus.getIntValue().toString(),affiliateStatus.toString()); 
	}
		
%>
<script type="text/javascript">
	var affiliateStatesMap = new Map();
    var partnerSubTypes = new Array();
	var loggedInAffiliateIndex = '<%=loggedInAffiliateIndex%>';
		<%for(Map.Entry<String,String> entry:partnerSubTypes.entrySet()){%>	   
	   partnerSubTypes['<%=entry.getKey()%>'] = '<%=entry.getValue()%>';
	<%}%>

function addAffiliates()
{
	var URL = "<%=addURL%>";
	window.location = URL; 
}

function toCamelCase(str){
	return str.replace(/_/g, " ").toLowerCase().replace(/(?:(^.)|(\s+.))/g, function(match) {
    return match.charAt(match.length-1).toUpperCase();
	});
}

jQuery(document).ready(function() {
	<%
		if (loggedInAffiliateIndex > 0) {
			pushVariables += "appFilter=table.affiliates.affiliateIndex:com.alepo.se.crm.reseller.processor.AffiliateHierarchyCollaborator@extractChilds@"+loggedInAffiliateIndex+":customFilter$in";%>
		<%}
		//Redirecting to affiliate create page if isp affiliate is missing
		if(ispAffiliate==null){
		%>
			addAffiliates();		
		<%}
	%>
	<%
	 for (AffiliateState affiliateState : values)
     {
		%>
	        affiliateStatesMap.set('<%=affiliateState.getIntValue().toString()%>','<%=affiliateState.toString()%>'); 
	    <%}
	%>
	  $("[name='table.s.configkey']").change(function(){
		    var ele = "[name='table.affiliates.partnerSubType']";
			$(ele).html("");
			$(ele).append(new Option("All", ""));
			var partnerType = $("[name='table.s.configkey']").val(); 
			if(partnerType)
			{
				var subtypes = partnerSubTypes[partnerType].split(",");		
				for (var i = 0; i < subtypes.length; i++) 	
				{   		         				 
						$(ele).append(new Option(subtypes[i], subtypes[i]));				 
				}
			 }
	}); 		
});

function onSuccessExecute(data){	    
	setTimeout(function() {
				displayAffiliateHierarchy();
			}, 3000);
}

</script>
<style type="text/css">		
@import "<%=ctxPath%>/css_wizard/wizard_custom.css?<%=currentTime%>";
</style>
<alepo-datatable:datatable tableIdentifier="oTableAffiliates"
	datatableColumns="
		checkbox,
		table.affiliates.affiliateIndex,
		table.affiliates.affiliateName,
		table.s.configvalue@AFFILIATE_TYPE,
		table.affiliates.address,
		table.affiliates.city,
		table.affiliates.phone,
		table.affiliates.affiliateCommission,
		table.affiliates.accountStatus,
		table.affiliates.partnerSubType,
		table.affiliates.userIndex"
	searchColumns="
		table.affiliates.affiliateName,
		table.s.configkey@AFFILIATE_TYPE,
		table.affiliates.partnerSubType,
		table.affiliates.phone,
		table.affiliates.accountStatus"
	queryId="AFFILIATES.LIST" 
	pushVariables="<%=pushVariables%>"
	languageKeyPrefix="AFFILIATES"
	entityClass="<%=Affiliates.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>" 
	deleteKeyColumnIndex="2"
	aaSorting="[[ 1, 'asc' ]]"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	hiddenColumnsIndex="1,6,10" addVisible="false" deleteCMD="deleteAffiliates" >
	
	<searchColumnCriterias columnName="table.s.configkey">            
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.affiliates.accountStatus">            
	</searchColumnCriterias>
	<searchColumnValues columnName="table.s.configkey">
         <%= SearchCriteriasHelper.getCriteriaByMap(partnerTypes, true)%>
	 </searchColumnValues>
	<searchColumnValues columnName="table.affiliates.accountStatus">
         <%= SearchCriteriasHelper.getCriteriaByMap(affiliateStateMap, true)%>
	 </searchColumnValues>
	 	<searchColumnCriterias columnName="table.affiliates.partnerSubType">            
	</searchColumnCriterias>
	<searchColumnValues columnName="table.affiliates.partnerSubType">   
       =All	
	 </searchColumnValues>
	
	<fnrender columnIndex="2"> 
		return '<a href="<%=addURL.toString()%>&recId='+row['affiliateIndex']+'&affiliateName='+row['affiliateName']+'&userIndex='+row['userIndex']+'">'+row['affiliateName']+'</a>';
	</fnrender>
	<fnrender columnIndex="8"> 
		var state = toCamelCase(affiliateStatesMap.get(row['accountStatus']));
		return '<span class='+ state +' >'+ state +'</span>';
	</fnrender>

	<actionHTML> 
		<alepo-core:button id="add-button" class="add-button d-flex align-items-center" iconClass="fa-solid fa-plus btn-icon mr-1" languageKey="ADD_NEW_AFFILIATE" onclick="addAffiliates()" dependson="add"></alepo-core:button>
	</actionHTML>

</alepo-datatable:datatable>