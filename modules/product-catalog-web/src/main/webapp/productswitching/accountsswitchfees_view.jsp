
<%@ include file="../init.jsp"%>







<%
	List<Plan> planList = PlanLocalServiceUtil.getPlans(0,PlanLocalServiceUtil.getPlansCount());	

	PortletURL currentPlanUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
        	themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	currentPlanUrl.setParameter("ENTITY", AccountsSwitchFees.class.getName());
	currentPlanUrl.setParameter("mvcPath", "/productswitching/accountsswitchfees_form.jsp");
	currentPlanUrl.setParameter("CMD", "edit");
%>


<script type="text/javascript">

function getCurrentPlanUrl(currentPlanName,recId)
{
	var url = '<%=currentPlanUrl%>'; 
	url = url + "&recId=" + recId;
	return '<a href="' + url + '"><i class="fa-solid fa-pen pr-1"></i>' + currentPlanName + '</a>';
}


var planMap = new Object(); 
	<%  for(Plan pl :planList)	
	{%>
	 
       planMap['<%=pl.getPlanIndex()%>'] = '<%=pl.getPlanName()%>';
	 
	<%}%>
</script>

<alepo-datatable:datatable tableIdentifier="oTableAccountSwitchFees"
	datatableColumns="
			  checkBox,
	          table.a.accountsSwitchFeesIndex,
	          link,
			  table.sourcePlan.planName@SourcePlan,
			  table.destPlan.planName@DestPlan,
			  table.a.charge,
			  table.a.adminImmediate,
			  table.a.adminPeriodEnd,
			  table.a.userImmediate,
			  table.a.userPeriodEnd,
			  table.a.servicesSetupFee,
			  table.a.switchGlCode,
			  table.a.resetCycleCountonSwitch,
			  table.a.noRefundOnSwitch,
			  table.a.carryOverBank"
	searchColumns="
	        table.a.origAccountIndex,
			table.a.destAccountIndex"
	queryId="ACCOUNTSSWITCHFEES.LIST"
	deleteVisible="true"
	deleteCMD="deleteAccountSwitchFees"
    languageKeyPrefix="ACCOUNTSSWITCHFEES"
    entityClass="<%=AccountsSwitchFees.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath="/productswitching/accountsswitchfees_form.jsp"
	updateMvcPath="/productswitching/accountsswitchfees_form.jsp"
	deleteKeyColumnIndex="1"
	linkColumnIndex="2"
	usePostMethod="true"
    hidddenColumnsIndex="1,2,5,6,7,8,9,11,12,14"
	addVisible="true"
	showUpdateLink="true"
	addUpdateWithPopup="false">
	
	<searchColumnCriterias columnName="table.a.origAccountIndex">
	</searchColumnCriterias>
	 <searchColumnCriterias columnName="table.a.destAccountIndex">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.a.origAccountIndex">
		=Default,0=All,<%=SearchCriteriasHelper.getCriteriaByList(planList, "planIndex", "planName",false)%>
	</searchColumnValues>
	<searchColumnValues columnName="table.a.destAccountIndex">
		=Default,0=All,<%=SearchCriteriasHelper.getCriteriaByList(planList, "planIndex", "planName",false)%>
	</searchColumnValues>
	
	<searchColumnValues columnName="table.a.adminImmediate">
          =All,1=True,0=False
	 </searchColumnValues>
	 <searchColumnValues columnName="table.a.adminPeriodEnd">
          =All,1=True,0=False
	 </searchColumnValues>
	 
	 <searchColumnValues columnName="table.a.userImmediate">
          =All,1=True,0=False
	 </searchColumnValues>
	 
	 <searchColumnValues columnName="table.a.userPeriodEnd">
          =All,1=True,0=False
	 </searchColumnValues>
	 <searchColumnValues columnName="table.a.servicesSetupFee">
          =All,1=True,0=False
	 </searchColumnValues>
	 <searchColumnValues columnName="table.a.resetCycleCountonSwitch">
          =All,1=True,0=False
	 </searchColumnValues>
	 <searchColumnValues columnName="table.a.noRefundOnSwitch">
          =All,1=True,0=False
	 </searchColumnValues>
	 <searchColumnValues columnName="table.a.accountResetRemainBank">
          =All,1=True,0=False
	 </searchColumnValues>
	  <searchColumnValues columnName="table.a.carryOverBank">
          =All,1=True,0=False
	 </searchColumnValues>
	
	<fnrender columnIndex="3">
		var currentPlanName = (row['planName@SourcePlan'] == ""?'All':row['planName@SourcePlan']);
		return getCurrentPlanUrl(currentPlanName,row['accountsSwitchFeesIndex']); 
	</fnrender>
	<fnrender columnIndex="4"> 
		return row['planName@DestPlan'] == ""?'All':row['planName@DestPlan'];
	</fnrender>
	<fnrender columnIndex="6"> 
         if (row['adminImmediate'] == '1'){
			return "true";
			}
			return "false";
    </fnrender>	
    <fnrender columnIndex="7"> 
         if (row['adminPeriodEnd'] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
    <fnrender columnIndex="8"> 
         if (row['userImmediate'] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
    <fnrender columnIndex="9"> 
         if (row['userPeriodEnd'] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
     <fnrender columnIndex="10"> 
         if (row['servicesSetupFee'] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
    <fnrender columnIndex="12"> 
         if (row['resetCycleCountonSwitch'] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
    <fnrender columnIndex="13"> 
         if (row['noRefundOnSwitch'] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
    <fnrender columnIndex="14"> 
         if (row['carryOverBank'] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
</alepo-datatable:datatable>