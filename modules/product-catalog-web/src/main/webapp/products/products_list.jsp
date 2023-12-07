<%@page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"%>
<jsp:directive.page import="com.alepo.product.ase.service.BillingPolicyLocalServiceUtil"/>
<jsp:directive.page import="com.liferay.portal.tools.sql.DBUtil"/>
<jsp:directive.page import="com.alepo.product.ase.constant.RoleBasedAccessConstants"/>
<jsp:directive.page import="javax.portlet.PortletURL"/>
<jsp:directive.page import="com.alepo.product.ase.model.Plan"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.HttpUtil"/>
<jsp:directive.page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"/>
<jsp:directive.page import="com.alepo.product.ase.service.PlanLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.BillingPolicy"/>
<jsp:directive.page import="java.util.List"/>
<jsp:directive.page import="org.apache.axis.utils.StringUtils"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.alepo.product.ase.service.TagsAndTokensLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.TagsAndTokens"/>
<jsp:directive.page import="com.alepo.ase.utils.CommonUtils"/>
<jsp:directive.include file="../init.jsp"/>

<%
	String strutsPath = "/ase/products_action";
	
	String strutsPath1 = "/ase/products_view";
	PortletURL addTagUrl = renderResponse.createRenderURL();
	addTagUrl.setParameter("struts_action",strutsPath1);
	addTagUrl.setParameter("CMD","addtag");
	addTagUrl.setWindowState(LiferayWindowState.POP_UP);
	
	String checkBox = "<input type='checkbox' name='check' onClick='" + "checkAll(this);'/>";
	
	PortletURL editURL = renderResponse.createRenderURL();
	editURL.setParameter("struts_action", strutsPath);
	editURL.setParameter("CMD", "360edit");
	editURL.setParameter("planrecId", "recId_value");	
		
	List<BillingPolicy> accountTypesList=BillingPolicyLocalServiceUtil.getBillingPolicies(0,BillingPolicyLocalServiceUtil.getBillingPoliciesCount());
	
	List<Plan> autoRegAccountsList=PlanLocalServiceUtil.getPlans(0,PlanLocalServiceUtil.getPlansCount());
	
	PortletURL actionURLAjax = renderResponse.createActionURL();
	actionURLAjax.setParameter("struts_action","/ase/products_tag");
	actionURLAjax.setParameter("CMD","ajaxcall");
	actionURLAjax.setParameter("planIndex","test");
	
	 boolean isMysql = (DBUtil.getInstance().getType() == DBUtil.TYPE_MYSQL);
	 
	PortletURL cloneURL = renderResponse.createRenderURL();
    cloneURL.setParameter("struts_action", strutsPath);
    cloneURL.setParameter("CMD", "360edit");
    cloneURL.setParameter("planrecId", "recId_value");
	cloneURL.setParameter("clone", "cloned");
	 
	 
	DynamicQuery query = DynamicQueryFactoryUtil.forClass(TagsAndTokens.class).add(PropertyFactoryUtil.forName("type").eq(0));
    List<TagsAndTokens> tagsandtokensList = (List) TagsAndTokensLocalServiceUtil.dynamicQuery(query); 
	StringBuilder avaibilityOnDays = new StringBuilder();
	avaibilityOnDays.append("=ALL");
	for(int i = 1 ; i <= 7 ; i++){
	    avaibilityOnDays.append(StringPool.COMMA);
	    avaibilityOnDays.append(i);
	    avaibilityOnDays.append(StringPool.EQUAL);
	    avaibilityOnDays.append(LanguageUtil.get(pageContext, "PRODUCT_DAY_"+i));
	}
	
	actionURL.setParameter("struts_action", strutsPath);
	actionURL.setParameter("CMD", "deletePlan");
	actionURL.setParameter("ENTITY", Plan.class.getName());
%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>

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
</script>

<script>
	function getAvailableDays(dayVal){
		if(dayVal == 254){
			return 'All';
		}
		var days = "";
		<%
			for(int i = 1; i <= 7; i++){
		%>
			if((dayVal & Math.pow(2, <%=i%>)) / Math.pow(2, <%=i%>) == 1){	
				days += ",<%=LanguageUtil.get(pageContext, "PRODUCT_DAY_"+i)%>";
			}
		<%
			}
		%>
		return days==""?"None":days.substring(1);
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableAutoRegAccounts"
	datatableColumns="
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
			  clone,
			  checkBox"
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
	deleteVisible="false"
    languageKeyPrefix="PLAN"
    entityClass="<%=Plan.class.getName() %>"
    hidddenColumnsIndex="0,6,9"
	sortedColumnIndex="0,1,3,10"
	addVisible="true" addUpdateWithPopup="false">	
		
	<searchColumnCriterias columnName="table.billingPolicies.isPrepaid">            
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.plans.autoApprove">            
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.billingPolicies.isPrepaid">
          =All,0=Cyclic,1=Non-cyclic
	 </searchColumnValues>
	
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
	
	
	<fnrender columnIndex="1"> 
        return '<a  href="javascript: ;;" onclick=getEditUrl("'+oObj.aData[0]+'") >'+(oObj.aData[1])+'</a>';
    </fnrender>	
	
	<fnrender columnIndex="2"> 
         return '<div style= "word-wrap: break-word; width: 200px">'+oObj.aData[2]+'</div>'
    </fnrender>	
	
	<fnrender columnIndex="8"> 
        return getAvailableDays(oObj.aData[8]);
    </fnrender>	
    
	<fnrender columnIndex="4"> 
         if((oObj.aData[4])=="1"){
			return "True";
			}else {
			return "False";
			}
    </fnrender>	
	
	<fnrender columnIndex="5"> 
        return removeLastZeroOfDate(oObj.aData[5]);
    </fnrender>	
	
	<fnrender columnIndex="6"> 
        return removeLastZeroOfDate(oObj.aData[6]);
    </fnrender>	

	
	<fnrender columnIndex="7"> 
         if((oObj.aData[7])==""){
			return "All";
			}else if((oObj.aData[7])=="1"){
			return "Prepaid";
			}else {
			return "Postpaid";
			}
    </fnrender>
    <fnrender columnIndex="10"> 
         if((oObj.aData[10])=="1"){
				return "Yes";
			}else{
				return "No";
			}
    </fnrender>	
    
    <fnrender columnIndex="11"> 
        return '<a href="javascript: ;;" onclick=returnCloneURL("'+oObj.aData[0]+'") >Clone</a>';
    </fnrender>
    
    <actionHTML> <alepo-core:span dependson="delete">
		<input type="button" class="delete-button" id="delete-button"
			value='Delete'
			onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableAutoRegAccounts,'#oTableAutoRegAccounts-list','','json');" />
	</alepo-core:span> </actionHTML>	
	
</alepo-datatable:datatable>
