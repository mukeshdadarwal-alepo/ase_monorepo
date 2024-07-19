<jsp:directive.include file="../init.jsp"/>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.liferay.portal.kernel.language.LanguageUtil"%>
<%@page import="com.alepo.se.administrator.utils.CommonUtils"%>


<%
	PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addURL.setParameter("mvcPath", "/products/products_form.jsp");
	addURL.setParameter("CMD", "form");
	PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	editURL.setParameter("mvcPath", "/products/products_edit_360.jsp");
	editURL.setParameter("CMD", "360edit");
	editURL.setParameter("planrecId", "recId_value");	
		
	List<BillingPolicy> accountTypesList=BillingPolicyLocalServiceUtil.getBillingPolicies(0,BillingPolicyLocalServiceUtil.getBillingPoliciesCount());
	
	PortletURL cloneURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    cloneURL.setParameter("mvcPath", "/products/products_edit_360.jsp");
    cloneURL.setParameter("CMD", "360edit");
    cloneURL.setParameter("planrecId", "recId_value");
	cloneURL.setParameter("clone", "cloned");
	 
	 
	DynamicQuery query = TagsAndTokensLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("type").eq(0));
    List<TagsAndTokens> tagsandtokensList = (List) TagsAndTokensLocalServiceUtil.dynamicQuery(query); 
	StringBuilder avaibilityOnDays = new StringBuilder();
	avaibilityOnDays.append("=ALL");
	for(int i = 1 ; i <= 7 ; i++){
	    avaibilityOnDays.append(StringPool.COMMA);
	    avaibilityOnDays.append(i);
	    avaibilityOnDays.append(StringPool.EQUAL);
	    avaibilityOnDays.append(LanguageUtil.get(CommonUtils.getUserLocale(), "PRODUCT_DAY_"+i));
	}
	
	actionURL.setParameter("CMD", "deletePlan");
	actionURL.setParameter("ENTITY", Plan.class.getName());
%>


<script type="text/javascript">

function returnCloneURL(pKey)
{
	var url="<%= cloneURL %>";
	url=url.replace('recId_value',pKey);
	window.location=url;
	return url;
	
}

function getEditUrl(pKey)
	{
	   
		var url="<%= editURL %>";
		if(pKey==0){
			url=url.replace('360edit','360');	
		}
		url=url.replace('recId_value',pKey);
		window.location=url;
		return url;
	}
	
function getBillingPolicyName(accountIndex)
	{
		if(accountIndex == 0)
			return 'All';
		else
		{	
			<%  for(BillingPolicy accountTypes : accountTypesList) { %>
			if('<%=accountTypes.getBillingPolicyIndex() %>' == accountIndex)
			{
				return '<%= accountTypes.getBillingPolicyName() %>';
			}	
			<% }%>
		}
		
	}

function showTime(time){
		var sb = time;
		var strLength = time.length;
		var timeFormatted = '';
		if(strLength == 1){
				timeFormatted = "00:0"+time;
			}else if(strLength == 2){
				timeFormatted = "00:"+time;
			}else if(strLength == 3){
				
				var min = sb.substring(strLength-2);
				var hrs = sb.substring(0,strLength-2);
				timeFormatted = "0"+hrs+":"+min;
			}else {
				var min = sb.substring(strLength-2);
				var hrs = sb.substring(0,strLength-2);
				timeFormatted = hrs+":"+min;
			}
		return timeFormatted;
	}
	

	
	

function toOnlyDateFormat(date){
	try
	{
		if (date == 0 || date == ""){
			return "--";
		}
		var d1=new Date(date);
		var dateConverted=displayDateFormat.format(d1);
		return '<span style="white-space: nowrap;">' + dateConverted + '<span>';
	}
	catch(err){
		return "--";
	}
}

	function removeLastZeroOfDate(date){
	try
	{
		if (date == 0 || date == ""){
			return "--";
		}
		return toOnlyDateFormat(date); 
	}
	catch(err){
		return "--";
	}

}
	
function setDaysValues(){
	var availabilityVal = 0;
	var selectedVal = $("[name=RESTRICT_AVAIBILITY_TO]").val();	
	if(selectedVal !=""){
		var selectedDays = selectedVal.split(",");	
		for(var i = 0; i < selectedDays.length; i++){
			availabilityVal += Math.pow(2, selectedDays[i]);	
		}		
	}		
	return availabilityVal;
}
var globalSearchFunction = getSearchCriteria;
function planSearchCriteria(formId){	
	var search = globalSearchFunction(formId);
	var selectedDaysVal = setDaysValues();
	if(selectedDaysVal  > 0 ){
		var availableCol = "table.(AVAILABLEONDAYS & "+selectedDaysVal+")";
		search['SEARCH_COLUMNS'] = search['SEARCH_COLUMNS']==""?availableCol:""+search['SEARCH_COLUMNS']+","+availableCol;
		search['SEARCH_VALUES'] = search['SEARCH_VALUES']==""?"0":search['SEARCH_VALUES']+",0";
		search['SEARCH_CONDITIONS'] = search['SEARCH_CONDITIONS']==""?"ne":search['SEARCH_CONDITIONS']+",ne";
	}
	return search;
}
getSearchCriteria = planSearchCriteria;	
	function getAvailableDays(dayVal){
		if(dayVal == 254){
			return 'All';
		}
		var days = "";
		<%
			for(int i = 1; i <= 7; i++){
		%>
			if((dayVal & Math.pow(2, <%=i%>)) / Math.pow(2, <%=i%>) == 1){	
				days += ",<%=LanguageUtil.get(CommonUtils.getUserLocale(), "PRODUCT_DAY_"+i)%>";
			}
		<%
			}
		%>
		return days==""?"None":days.substring(1);
	}
	 jQuery(document).ready(function() {
			$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
		}); 
</script>

<alepo-datatable:datatable tableIdentifier="oTableAutoRegAccounts"
	datatableColumns="
			  checkBox,
	          table.plans.planIndex,
			  table.plans.planName,
			  table.plans.description,
			  table.billingPolicies.billingPolicyName,
			  table.plans.autoApprove,
			  [d]table.plans.startDate,
			  [d]table.plans.endDate,
			  table.billingPolicies.isPrepaid,
			  table.plans.AVAILABLEONDAYS,
			  table.group_concat(TAGSANDTOKENS.TAG_TOKEN)@tokensValue,
			  table.plans.active,
			  Clone"
	searchColumns="
	        table.plans.planName,
			table.billingPolicies.billingPolicyIndex,
			table.plans.autoApprove,
			table.billingPolicies.isPrepaid,
			table.TAGSANDTOKENS.TAG_TOKEN,
			[d]table.plans.startDate,
			RESTRICT_AVAIBILITY_TO
			"
	queryId="PLANS.LIST"
	deleteVisible="true"
	deleteCMD="deletePlan"	
    languageKeyPrefix="PLAN"
    deleteKeyColumnIndex="1"
    linkColumnIndex="2"
    entityClass="<%=Plan.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	updateMvcPath="/products/products_form.jsp"
    hiddenColumnsIndex="1,7,10"
	sortedColumnIndex="1,2,4,11"
	addVisible="false" addUpdateWithPopup="false">	
		
	<searchColumnCriterias columnName="table.billingPolicies.isPrepaid">            
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.plans.autoApprove">            
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.billingPolicies.isPrepaid">
          =All,0=Cyclic,1=Non-cyclic
	 </searchColumnValues>
	
	<searchColumnValues columnName="RESTRICT_AVAIBILITY_TO">
         [multiselect]<%=avaibilityOnDays.toString() %>
	</searchColumnValues>
	
	<searchColumnValues columnName="table.plans.autoApprove">
          =All,0=False,1=True
	 </searchColumnValues>
	
	
	<searchColumnValues columnName="table.billingPolicies.billingPolicyIndex">
         [multiselect]<%= SearchCriteriasHelper.getCriteriaByList(accountTypesList, "billingPolicyIndex", "billingPolicyName")%>
	 </searchColumnValues>

	<searchColumnValues columnName="table.TAGSANDTOKENS.TAG_TOKEN">         
         [multiselect]<%= SearchCriteriasHelper.getCriteriaByList(tagsandtokensList, "tagToken", "tagToken")%>
	 </searchColumnValues>
	
	
	<fnrender columnIndex="2"> 
        return '<a  href="javascript: ;;" onclick=getEditUrl("'+row['planIndex']+'") >'+(row['planName'])+'</a>';
    </fnrender>	
	
	<fnrender columnIndex="3"> 
         return '<div style= "word-wrap: break-word; width: 200px">'+row['description']+'</div>'
    </fnrender>	
	
	<fnrender columnIndex="9"> 
        return getAvailableDays(row['AVAILABLEONDAYS']);
    </fnrender>	
    
	<fnrender columnIndex="5"> 
         if((row['autoApprove'])=="1"){
			return "True";
			}else {
			return "False";
			}
    </fnrender>	
	
	<fnrender columnIndex="6"> 
        return removeLastZeroOfDate(row['startDate']);
    </fnrender>	
	
	<fnrender columnIndex="7"> 
        return removeLastZeroOfDate(row['endDate']);
    </fnrender>	

	
	<fnrender columnIndex="8"> 
         if((row['isPrepaid'])==""){
			return "All";
			}else if((row['isPrepaid'])=="1"){
			return "Prepaid";
			}else {
			return "Postpaid";
			}
    </fnrender>
    <fnrender columnIndex="11"> 
         if((row['active'])=="1"){
				return "Yes";
			}else{
				return "No";
			}
    </fnrender>	
    
    <fnrender columnIndex="12"> 
    	return '<a href="javascript:;" onclick=\'returnCloneURL("' + row['planIndex'] + '")\'><i class="fa-regular fa-clone gray-icon"></i></a>';
    </fnrender>	
    <actionHTML>
    	<button type="button" id="add-button" class="float-right" onclick="location.href='<%=addURL.toString()%>'">
            <i class="fa fa-plus btn-icon"></i> <liferay-ui:message key="PLAN_ADD"/>
        </button>
    </actionHTML>
	
</alepo-datatable:datatable>