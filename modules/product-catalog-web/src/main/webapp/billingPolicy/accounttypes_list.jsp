


<jsp:directive.include file="../init.jsp"/>

<% 
	PortletURL cloneURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	cloneURL.setParameter("mvcPath","/billingPolicy/accounttypes_form.jsp");
	cloneURL.setParameter("CMD","clone");
	cloneURL.setParameter("recId","recId_value");
	cloneURL.setParameter("ENTITY",BillingPolicy.class.getName());
%>

<script type="text/javascript">
	function onfailureExecute(data)
	{
		oTableBillingPolicy.draw(true);
	} 
	
	function cloneRecord(billingIndex)
	{
		var url="<%= cloneURL %>";
		url=url.replace('recId_value',billingIndex);
		window.location=url;
		return url;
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
		checkbox,
		table.billingPolicies.billingPolicyIndex,
		table.billingPolicies.billingPolicyName,
		table.billingPolicies.description,
		table.billingPolicies.cycleDuration,
		table.billingPolicies.isActive,
		[d]table.billingPolicies.cycleDate,
		table.billingPolicies.isBillInAdvance,
		table.billingPolicies.isPrepaid,
		Action"
	searchColumns="
		table.billingPolicies.billingPolicyName,
		table.billingPolicies.isBillInAdvance,
		table.billingPolicies.isPrepaid,
		table.billingPolicies.isActive"	
	queryId="billingPolicy.list" 
	deleteCMD="deleteBillingPolicy"	
	languageKeyPrefix="BILLINGPOLICY"
	entityClass="<%=BillingPolicy.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath="/billingPolicy/accounttypes_form.jsp"
	updateMvcPath="/billingPolicy/accounttypes_form.jsp" 		
	hiddenColumnsIndex="1,5" 
	deleteKeyColumnIndex="1"
	linkColumnIndex="2"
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
	
	
	
	<fnrender columnIndex="4"> 
			return findBillingCycle(row['cycleDuration']);
	</fnrender>
	<fnrender columnIndex="7"> 
		if(row['isBillInAdvance']==1){
		  	return "true";		
		}else{
			return 'false';
		}
	</fnrender>
	<fnrender columnIndex="8"> 
		if(row['isPrepaid']==1){
		  	return "NonCyclic";		
		}else{
			return 'Cyclic';
		}
	</fnrender>
	<fnrender columnIndex="5"> 
		if(row['isActive']==1){
		  	return "Active";		
		}else{
			return 'Inactive';
		}
	</fnrender>
	<fnrender columnIndex="6">
		if(row['cycleDuration'] == 'Daily') {
			 return 'Daily';
		} else if(row['cycleDuration'] == 'Weekly On') {
			return findDayOfWeek(row['cycleDate']);
		} else if(row['cycleDuration'] == 'Monthly On' || row['cycleDuration'] == 'Semi-Annually On' || row['cycleDuration'] == 'Annually On' || row['cycleDuration'] == 'Quarterly On') {
			return findCycleDate(row['cycleDate']);
		} else {
			return 'None';
		}
	</fnrender>
	<fnrender columnIndex="9">
	  return '<a href="javascript:;" onclick=\'cloneRecord("' + row['billingPolicyIndex'] + '")\'><i class="fa-regular fa-clone gray-icon"></i></a>';
	</fnrender>
</alepo-datatable:datatable>