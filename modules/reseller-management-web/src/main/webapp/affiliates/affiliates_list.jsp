<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.reseller.constants.AffiliateState"%>
<%@page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"%>
<jsp:directive.page import="java.util.Map.Entry"/>
<%
	Log logger = LogFactoryUtil.getLog("affiliate_list.jsp");
	long currentTime = System.currentTimeMillis();
	String strutsPath = "/ase/affiliates_view";
	PortletURL addURL = renderResponse.createRenderURL();
	addURL.setParameter("struts_action", strutsPath);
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
			
	Affiliates ispAffiliate = AffiliatesLocalServiceUtil.getAffiliates(PropsUtil.get("ServiceProviderName"));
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
		<%for(Entry<String,String> entry:partnerSubTypes.entrySet()){%>	   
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
			pushVariables += "appFilter=table.affiliates.affiliateIndex:com.alepo.product.ase.processor.AffiliateHierarchyCollaborator@extractChilds@"+loggedInAffiliateIndex+":customFilter$in";%>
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
	  $("[name=table.s.configkey]").change(function(){
		    var ele = "[name=table.affiliates.partnerSubType]";
			$(ele).html("");
			$(ele).append(new Option("All", ""));
			var partnerType = $("[name=table.s.configkey]").val(); 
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
@import "<%=ctxPath%>/html/css_wizard/smart_wizard.css?<%=currentTime%>";
@import "<%=ctxPath%>/html/css_wizard/wizard_custom.css?<%=currentTime%>";
</style>
<alepo-datatable:datatable tableIdentifier="oTableAffiliates"
	datatableColumns="
		table.affiliates.affiliateName,
		table.affiliates.affiliateIndex,
		affiliates_affiliateName@AFFILIATE_NAME,
		table.s.configvalue@AFFILIATE_TYPE,
		table.affiliates.address,
		table.affiliates.city,
		table.affiliates.phone,
		table.affiliates.affiliateCommission,
		table.affiliates.accountStatus,
		table.affiliates.partnerSubType@AFFILIATE_SUB_TYPE,
		table.affiliates.userIndex,
		checkbox"
	searchColumns="
		table.affiliates.affiliateName@AFFILIATE_NAME,
		table.s.configkey@AFFILIATE_TYPE,
		table.affiliates.partnerSubType@AFFILIATE_SUB_TYPE,
		table.affiliates.phone,
		table.affiliates.accountStatus"
	queryId="AFFILIATES.LIST" 
	pushVariables="<%=pushVariables%>"
	languageKeyPrefix="AFFILIATES"
	entityClass="<%=Affiliates.class.getName()%>" 
	hidddenColumnsIndex="0,1,6,10" addVisible="false" deleteCMD="deleteAffiliates" >
	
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
	<actionHTML> 
		<alepo-core:button id="add-button" class="add-button"  languageKey="ADD_NEW_AFFILIATE"   onclick="addAffiliates()" dependson="add"/>
	</actionHTML>
	<fnrender columnIndex="2"> 
		return '<a href="<%=addURL.toString()%>&recId='+oObj.aData[1]+'&affiliateName='+oObj.aData[0]+'&userIndex='+oObj.aData[10]+'">'+oObj.aData[0]+'</a>';
	</fnrender>
	<fnrender columnIndex="8"> 
		var state = toCamelCase(affiliateStatesMap.get(oObj.aData[8]));
		return '<span class='+ state +' >'+ state +'</span>';
	</fnrender>	
</alepo-datatable:datatable>