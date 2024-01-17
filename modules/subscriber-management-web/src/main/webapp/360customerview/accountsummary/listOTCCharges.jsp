


<%@ include file="../../init.jsp"%>




<%
	String subscriberId=request.getParameter("subscriberId");
	renderURL.setParameter("mvcPath", "/360customerview/accountsummary/changepassword.jsp");
	renderURL.setParameter("recId", "replaceRecId");
	renderURL.setParameter("CMD", "cancelOTCCharges");
	String pushVariables="appFilter=1:1,";
	pushVariables+="table.users.USERID:"+subscriberId;
		List<ChargePolicy> ChargeList = ChargePolicyLocalServiceUtil.getChargePolicies(0, ChargePolicyLocalServiceUtil.getChargePoliciesCount());
			Map<String,String> ChargeListMap=new TreeMap<String,String>();
			for(ChargePolicy charge: ChargeList){	
				ChargeListMap.put(charge.getChargePolicyName(), charge.getChargePolicyName());
			}	
%>


         <alepo-datatable:datatable tableIdentifier="oTableApplyOneTimeCharge" 
		datatableColumns="
				table.users.USERID,
				table.cp.CHARGEPOLICYNAME,
				table.mb.CHARGE,
				[d]table.mb.CREATEDATE,
				table.mb.Status,
				table.mb.remark" 
		searchColumns="
				table.cp.CHARGEPOLICYNAME,
				[d]table.mb.CREATEDATE"
		queryId="VIEWONETIMECHARGE" 
		pushVariables="<%=pushVariables%>"
		entityClass="<%=ManualBilling.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
		hidddenColumnsIndex=""
		deleteVisible="false" 
		addVisible="false"
		languageKeyPrefix="MANUALBILLING"
		showUpdateLink="false" 
		addUpdateWithPopup="false"
		aaSorting="[[ 3, 'asc' ]]">  
		
	<searchColumnCriterias columnName="table.cp.CHARGEPOLICYNAME">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.cp.CHARGEPOLICYNAME">
		<%=SearchCriteriasHelper.getCriteriaByMap(ChargeListMap, true) %>
   	 </searchColumnValues>

	<fnrender columnIndex="4">
	     if(row['Status'] ==1){ 
	       return "Applied";   }
		else{
               return "Cancelled"; }
    	</fnrender>
</alepo-datatable:datatable> 