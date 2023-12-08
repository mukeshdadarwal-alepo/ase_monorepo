
<%@ include file="../init.jsp"%>







<%
	List<Plan> planList = PlanLocalServiceUtil.getPlans(0,PlanLocalServiceUtil.getPlansCount());
%>
 <script type="text/javascript">
      var planMap = new Object(); 
	<%  for(Plan pl :planList)	
	{%>
	 
       planMap['<%=pl.getPlanIndex()%>'] = '<%=pl.getPlanName()%>';
	 
	<%}%>
</script>

<alepo-datatable:datatable tableIdentifier="oTableAccountSwitchFees"
	datatableColumns="
	          table.a.accountsSwitchFeesIndex,
	          link,
			  table.sourcePlan.planName@SourcePlan,
			  table.destPlan.planIndex@DestPlan,
			  table.a.charge,
			  table.a.adminImmediate,
			  table.a.adminPeriodEnd,
			  table.a.userImmediate,
			  table.a.userPeriodEnd,
			  table.a.servicesSetupFee,
			  table.a.switchGlCode,
			  table.a.resetCycleCountonSwitch,
			  table.a.noRefundOnSwitch,
			  table.a.carryOverBank,
			  checkBox"
	searchColumns="
	        table.a.origAccountIndex,
			table.a.destAccountIndex"
	queryId="ACCOUNTSSWITCHFEES.LIST"
	deleteVisible="true"
	deleteCMD="deleteAccountSwitchFees"
    languageKeyPrefix="ACCOUNTSSWITCHFEES"
    entityClass="<%=AccountsSwitchFees.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
    hidddenColumnsIndex="0,1,4,5,6,7,8,10,11,13"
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
	<fnrender columnIndex="2"> 		
		var planName = row[2] == ""?'All':row[2];
		var link = row[1].replace('"></','">'+planName+'</');
		return link;
	</fnrender>
	<fnrender columnIndex="3"> 
		return row[3] == ""?'All':planMap[row[3]];
	</fnrender>
	<fnrender columnIndex="5"> 
         if (row[5] == '1'){
			return "true";
			}
			return "false";
    </fnrender>	
    <fnrender columnIndex="6"> 
         if (row[6] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
    <fnrender columnIndex="7"> 
         if (row[7] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
    <fnrender columnIndex="8"> 
         if (row[8] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
     <fnrender columnIndex="9"> 
         if (row[9] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
    <fnrender columnIndex="11"> 
         if (row[11] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
    <fnrender columnIndex="12"> 
         if (row[12] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
    <fnrender columnIndex="13"> 
         if (row[13] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
</alepo-datatable:datatable>