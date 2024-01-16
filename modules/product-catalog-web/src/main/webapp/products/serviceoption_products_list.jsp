









<%@ include file="../init.jsp"%>

<%
	PortletURL assosiatePlanURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	assosiatePlanURL.setParameter("CMD", "assoicateService");
	assosiatePlanURL.setParameter("serviceOptionIndex","SERVICE_OPTION_INDEX");
	assosiatePlanURL.setParameter("ENTITY",PlanServiceOptions.class.getName());
	List<BillingPolicy> accountTypesList=BillingPolicyLocalServiceUtil.getBillingPolicies(0,BillingPolicyLocalServiceUtil.getBillingPoliciesCount());
	
	
	DynamicQuery query = TagsAndTokensLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("type").eq(0));
    List<TagsAndTokens> tagsandtokensList = (List) TagsAndTokensLocalServiceUtil.dynamicQuery(query); 
	
	String serviceOptionIndex="-1";
	if(request.getParameter("serviceOptionIndex")!=null && !request.getParameter("serviceOptionIndex").equals("")){
		serviceOptionIndex=(String)request.getParameter("serviceOptionIndex");
	}
	
	Layout layout1=LayoutLocalServiceUtil.getFriendlyURLLayout(themeDisplay.getScopeGroupId(), true, "/products");
	PortletURL openPlan = PortletURLFactoryUtil.create(request, "Products_WAR_productcatalog", layout1.getPlid(), PortletRequest.RENDER_PHASE);
	openPlan.setParameter("mvcPath", "/products/products_edit_360.jsp");
	openPlan.setParameter("CMD", "360edit");
	openPlan.setParameter("ENTITY", Plan.class.getName());
	openPlan.setParameter("planrecId", "planrecIdVal");
	openPlan.setWindowState(LiferayWindowState.NORMAL);
	
%>

<script type="text/javascript">
	
$(document).ready(function(){
	datepickerDestroyandRecreate();
});

	function getEditUrl(pKey)
	{
		var url="<%= openPlan %>";
		url=url.replace('planrecIdVal',pKey);
		window.open(url, '_blank');
		return url;	
	}
	
	
function getAccountName(accountIndex)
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
	
	 serviceName=$('#serviceNameId').html();
	 serviceOptionName=$('[name=<portlet:namespace/>serviceOptionName]').val();
	var actionUrl = "<%=assosiatePlanURL%>".replace("SERVICE_OPTION_INDEX",$("#serviceOptionIndex").val());
	
	function pushnew(formId, data)
	{
	          var serviceOptionindex=$('#serviceOptionIndex').val();
			  if(serviceOptionindex!='')
			  {
			   data['replaceValues']='serviceOptionIndex='+serviceOptionindex;
			  }
	}
	
	var onSuccessCallBack = function(data){
		showSuccessAlert('', '<liferay-ui:message key="assoicateService_GenericAction_RECORD_DELETED_SUCCESSFULLY"/>');
		backButton();
	}

	function associatePlan()
	{
		confirmDelRecords('delmultiple', actionUrl, oTablePlanNotAssosiated,'#oTablePlanNotAssosiated-list','Are you sure to associate this plan to Service name:'+serviceName+ 
				' and  Service Option Name:'+serviceOptionName+' ?','json','productIndex','check',false,onSuccessCallBack);
		//$('#oTablePlanServicesCost-list').find('.delete-button').css('display','none');
		oTablePlanNotAssosiated.draw(true);
	}
	
	function backButton(){
		$("#planservicescostHolder").show();
		$(".cancel-button").show();
		$("#planCreatePageHolder").html("");
		$("#planCreatePageHolder").hide();
		$("#planListPageHolder").hide("");
		$("#delete-button").hide();
	}
	
</script>
	<alepo-datatable:datatable tableIdentifier="oTablePlanNotAssosiated"
			datatableColumns="
			  checkbox,
			  table.Plans.planIndex,
			  table.Plans.planName,
		      table.Plans.description,
			  table.Plans.billingPolicyIndex,
			  table.plans.autoApprove,
			  table.BillingPolicies.isPrepaid,
			  [d]table.plans.startDate,
			  [d]table.plans.endDate"			  
			
			searchColumns="
	        table.Plans.planName,
			table.BillingPolicies.billingPolicyIndex,
			table.Plans.autoApprove,
			table.BillingPolicies.isPrepaid,
			[d]table.plans.startDate,"
    
			queryId="productsNotAssosiatedWithServiceOptions.list"
			deleteVisible="false"
			languageKeyPrefix="productsNotAssosiated"
			deleteKeyColumnIndex="1"
    		linkColumnIndex="2"
			entityClass="<%=Plan.class.getName() %>"
			processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
			beforecallbackfunction="pushnew"
			hidddenColumnsIndex="1,3,4"
			addVisible="false"
			sortedColumnIndex="2"
			aaSorting="[[2,'asc']]"
			sAjaxSource="<%=cleanResourceURL.toString() %>">
			<actionHTML>
				<input id="oTablePlanNotAssosiated_delete-button" class="delete-button float-right" type="Button"
						value="<liferay-ui:message key="ASSOSIATE_WITH_SERVICEOPTION"/>"
						onClick="associatePlan();" style="display: none;" />
			</actionHTML>
			<searchColumnCriterias columnName="table.Plans.planIndex">
				eq=Is,ge=Greater Than Equals,le=Less Than Equals
			</searchColumnCriterias>
	
			<searchColumnCriterias columnName="table.BillingPolicies.billingPolicyIndex">
				
			</searchColumnCriterias>
			
			<searchColumnValues columnName="table.BillingPolicies.billingPolicyIndex">
				  =All,<% 
				int count=0;
				for (Object obj : accountTypesList) 
				{
				    BillingPolicy accountTypesObj = (BillingPolicy) obj;
					String key=Long.toString(accountTypesObj.getBillingPolicyIndex());
					String value=accountTypesObj.getBillingPolicyName();
				 count++;
				%>
				<%=key%>=<%=value%>
				<%if(count!=accountTypesList.size()) {%>,<%}%>
				<%          
				 }
				%> 

			</searchColumnValues>
	
			
			<searchColumnCriterias columnName="table.BillingPolicies.isPrepaid">
				
			</searchColumnCriterias>
	
			<searchColumnValues columnName="table.BillingPolicies.isPrepaid">
				=All,0=Cyclic,1=Non-cyclic
			</searchColumnValues>
		
			<searchColumnCriterias columnName="table.Plans.autoApprove">
				
			</searchColumnCriterias>
	
			<searchColumnValues columnName="table.Plans.autoApprove">
				=All,0=False,1=True
			</searchColumnValues>
	
	
		
		
			<fnrender columnIndex="2"> 
				return '<a href="javascript:;;" onclick=getEditUrl("'+row['planIndex']+'") >'+row['planName']+'</a>';
			</fnrender>	
	
			<fnrender columnIndex="4"> 
				return getAccountName(row['billingPolicyIndex']);
			</fnrender>	

			
			<fnrender columnIndex="0"> 
				return "<input type='checkbox' name='productIndex'" +  " value='"+ row['planIndex'] + "'" + " onClick=\"checkAllRev('productIndex', 'check','oTablePlanNotAssosiated_delete-button','oTablePlanNotAssosiated-table');\" />";
			</fnrender>	
			
			
			<fnrender columnIndex="5"> 
			 if((row[5])=="1"){
				return "Prepaid";
				}else {
				return "Postpaid";
				}
			</fnrender>
			
			<fnrender columnIndex="4"> 
			 if((row[4])=="1"){
				return "True";
				}else {
				return "False";
				}
			</fnrender>			
		</alepo-datatable:datatable>		
<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
<input id="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" class="backButton" onclick="backButton();"/>
</alepo-core:div>
<style>
.crudform label{
	color: #272833 !important; 
    font-size: 0.875rem !important;
    margin-bottom: 0.25rem !important;
    max-width: 100% !important;
    word-wrap: break-word !important;
	display: inline-block !important;
}
</style>