<jsp:directive.page isELIgnored="false"/>
<%@ include file="../init.jsp"%>
<%@page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>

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
<alepo-core:help name="planSwitch-guide"/>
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
		var planName = oObj.aData[2] == ""?'All':oObj.aData[2];
		var link = oObj.aData[1].replace('"></','">'+planName+'</');
		return link;
	</fnrender>
	<fnrender columnIndex="3"> 
		return oObj.aData[3] == ""?'All':planMap[oObj.aData[3]];
	</fnrender>
	<fnrender columnIndex="5"> 
         if (oObj.aData[5] == '1'){
			return "true";
			}
			return "false";
    </fnrender>	
    <fnrender columnIndex="6"> 
         if (oObj.aData[6] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
    <fnrender columnIndex="7"> 
         if (oObj.aData[7] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
    <fnrender columnIndex="8"> 
         if (oObj.aData[8] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
     <fnrender columnIndex="9"> 
         if (oObj.aData[9] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
    <fnrender columnIndex="11"> 
         if (oObj.aData[11] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
    <fnrender columnIndex="12"> 
         if (oObj.aData[12] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
    <fnrender columnIndex="13"> 
         if (oObj.aData[13] == '1'){
			return "true";
			}
			return "false";
    </fnrender>
</alepo-datatable:datatable>
