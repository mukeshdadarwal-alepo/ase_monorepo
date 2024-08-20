<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.alepo.se.extension.constants.RoleBasedAccessConstants"/>
<jsp:directive.page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.se.taglib.datatable.SearchCriteriasHelper" />
<jsp:directive.page import="com.alepo.se.crm.pc.model.Plan"/>
<jsp:directive.page import="com.alepo.se.crm.pc.service.PlanLocalServiceUtil"/>

<%
	Map<String, String> allowedLocationsMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","allowedplanlocations");    
%>

<script type="text/javascript">
	function setPlan(productIndex, productName)
	{	
        jQuery("#productName").val(productName);
		$('.cancel-button-userpopu').click();
        $('.productDescription').html('');
		var productName=$("#productName").val();
		getPlanContractList($("#productName").val());
		callServiceList();	
	}	
</script>

<alepo-datatable:datatable tableIdentifier="oTableProducts"
    datatableColumns="table.plans.PLANINDEX,
        table.plans.PLANNAME,
        table.plans.DESCRIPTION,
        table.billingPolicies.billingPolicyName,
        table.billingPolicies.isPrepaid,
        table.plans.AVAILABLEONDAYS,
        table.plans.active"
    searchColumns="table.plans.PLANNAME,
        table.billingPolicies.isPrepaid,
        table.ALLOWEDPLANLOCATIONS.CONFIGKEY@PRODUCT_LOCATION,
        table.TAGSANDTOKENS.TAG_TOKEN@PLAN_TAG"
    queryId="PLANS.LIST"
    deleteVisible="false"
    languageKeyPrefix="PLANS"
    processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
    entityClass="<%=Plan.class.getName()%>"
    hidddenColumnsIndex="0,3,4,5,6"
    addVisible="false"
>
    <searchColumnCriterias columnName="table.billingPolicies.isPrepaid">
    </searchColumnCriterias>
    <searchColumnValues columnName="table.billingPolicies.isPrepaid">
        =All,0=Postpaid,1=Prepaid
    </searchColumnValues>
    <searchColumnCriterias columnName="table.ALLOWEDPLANLOCATIONS.CONFIGKEY">
    </searchColumnCriterias>
    <searchColumnValues columnName="table.ALLOWEDPLANLOCATIONS.CONFIGKEY">
        <%=SearchCriteriasHelper.getCriteriaByMap(allowedLocationsMap, true) %>			
    </searchColumnValues>
   
    <fnrender columnIndex="1">        
        return "<a href='javascript:void(0);' onclick='setPlan(\""+row["PLANINDEX"]+"\",\""+row["PLANNAME"]+"\");'>"+row["PLANNAME"]+"</a>";
    </fnrender>
    <fnrender columnIndex="4">
        if(oObj.aData['isPrepaid']== "")
        {
            return "ALL";
        }
        else if(oObj.aData['isPrepaid']==1)
        {
            return "Prepaid";
        }
        else if(oObj.aData['isPrepaid']==0)
        {
            return "Postpaid";
        }
   </fnrender>
   <fnrender columnIndex="6">
    	if((oObj.aData['active'])=="1")
        {
            return "Yes";
        }
        else
        {
            return "No";
        }
    </fnrender>
</alepo-datatable:datatable>	
<input type="button" id='cancel-button' class="cancel-button-userpopu" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);">