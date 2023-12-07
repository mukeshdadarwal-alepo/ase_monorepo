<jsp:directive.page import="com.alepo.product.ase.model.BillingPolicy"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"/>
<jsp:directive.include file="../init.jsp"/>
<alepo-core:help name="billing-guide"/>
<script type="text/javascript">
	function onfailureExecute(data)
	{
		oTableBillingPolicy.fnDraw(true);
	} 
	
	function cloneRecord(billingIndex){
		
		var url = Liferay.PortletURL.createRenderURL();
		url.setWindowState("exclusive");
		url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "BillingPolicy_WAR_productcatalog5231")%>');
		url.setPortletId('BillingPolicy_WAR_productcatalog5231');
		url.setParameter("CMD","clone");
		url.setPortletMode("view");
		url.setParameter("struts_action","/ase/accounttypes9_1_view");
		url.setParameter("ENTITY",'<%=BillingPolicy.class.getName()%>');
		url.setParameter("recId",billingIndex);
		displayPage(url,'view-content-panel','showPageData','search-list-panel');return false;
		
	}
	
	function findCycleDate(cycleDate)
	{
		if (cycleDate == -1) {
			return 'None';
		} else if (cycleDate == 0) {
			return 'Anniversary';
		} else if (cycleDate == 1 || cycleDate == 21 || cycleDate == 31) {
			return cycleDate + 'st';
		} else if (cycleDate == 2 || cycleDate == 22) {
			return cycleDate + 'nd';
		} else if (cycleDate == 3 || cycleDate == 23) {
			return cycleDate + 'rd';
		} else if (cycleDate > 3 && cycleDate < 31) {
			return cycleDate + 'th';
		}
	}
	
	function findDayOfWeek(dayOfWeek)
	{
		const daysOfWeek = {'-1': 'None','0':'Anniversary','1': 'Sunday','2': 'Monday','3': 'Tuesday','4': 'Wednesday','5': 'Thursday','6': 'Friday','7': 'Saturday'};
		if (dayOfWeek in daysOfWeek) {
			return daysOfWeek[dayOfWeek];
		} 
	}
	
	function findBillingCycle(billingCycle)
	{
		const billingCycles = {'1': 'Daily','2': 'Weekly On','3': 'Monthly On','4': 'Semi-Annually On','5': 'Annually On','6': 'Quarterly On'};
		if (billingCycle in billingCycles) {
			  return billingCycles[billingCycle];
		} else {
			  return 'No Cycle';
		}	
	}
	
</script>
<alepo-datatable:datatable tableIdentifier="oTableBillingPolicy"	
	datatableColumns="
		table.billingPolicies.billingPolicyIndex,
		table.billingPolicies.billingPolicyName,
		table.billingPolicies.description,
		table.billingPolicies.cycleDuration,
		table.billingPolicies.isActive,
		table.billingPolicies.cycleDate,
		table.billingPolicies.isBillInAdvance,
		table.billingPolicies.isPrepaid,
		clone,
		checkbox"
	searchColumns="
		table.billingPolicies.billingPolicyName,table.billingPolicies.isBillInAdvance,table.billingPolicies.isPrepaid,table.billingPolicies.isActive"	
	queryId="billingPolicy.list" 
	deleteCMD="deleteBillingPolicy"	
	languageKeyPrefix="BILLINGPOLICY"
	entityClass="<%=BillingPolicy.class.getName()%>" 		
	hidddenColumnsIndex="0" 
	addVisible="true" 
	deleteVisible="true" showUpdateLink="true" addUpdateWithPopup="false"> 
	
	<searchColumnCriterias columnName="table.billingPolicies.isBillInAdvance">
           
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.billingPolicies.isBillInAdvance">
          =All,0=False,1=True
	 </searchColumnValues>
	 
	 <searchColumnCriterias columnName="table.billingPolicies.isActive">
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.billingPolicies.isActive">
          =All,0=Inactive,1=Active
	 </searchColumnValues>
	
	<searchColumnCriterias columnName="table.billingPolicies.isPrepaid">
	</searchColumnCriterias>
	 
	 <searchColumnValues columnName="table.billingPolicies.isPrepaid">
          =All,1=NonCyclic,0=Cyclic
	 </searchColumnValues>
	
	
	
	<fnrender columnIndex="3"> 
		return findBillingCycle(oObj.aData[3]);
	</fnrender>
	<fnrender columnIndex="6"> 
		if(oObj.aData[6]==1){
		  	return "true";		
		}else{
			return 'false';
		}
	</fnrender>
	<fnrender columnIndex="7"> 
		if(oObj.aData[7]==1){
		  	return "NonCyclic";		
		}else{
			return 'Cyclic';
		}
	</fnrender>
	<fnrender columnIndex="4"> 
		if(oObj.aData[4]==1){
		  	return "Active";		
		}else{
			return 'Inactive';
		}
	</fnrender>
	<fnrender columnIndex="5">
		if(oObj.aData[3] == 'Daily') {
			 return 'Daily';
		} else if(oObj.aData[3] == 'Weekly On') {
			return findDayOfWeek(oObj.aData[5]);
		} else if(oObj.aData[3] == 'Monthly On' || oObj.aData[3] == 'Semi-Annually On' || oObj.aData[3] == 'Annually On' || oObj.aData[3] == 'Quarterly On') {
			return findCycleDate(oObj.aData[5]);
		} else {
			return 'None';
		}
	</fnrender>
	<fnrender columnIndex="8">
	  return '<a  href="javascript: ;;" onclick=cloneRecord("'+oObj.aData[0]+'") >Clone</a>';
	</fnrender>
</alepo-datatable:datatable>