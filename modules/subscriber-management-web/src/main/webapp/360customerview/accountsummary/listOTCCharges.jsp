<jsp:directive.page isELIgnored="false" />
<jsp:directive.page	import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor" />
<%@page import="com.fasterxml.jackson.databind.ObjectMapper"%>
<%@ include file="../../init.jsp"%>
<%@page import="com.alepo.product.ase.model.ChargePolicy"%>
<%@page import="com.alepo.product.ase.service.ChargePolicyLocalServiceUtil"%>
<jsp:directive.page import="com.alepo.ase.util.datatable.SearchCriteriasHelper" />

<%
	String subscriberId=request.getParameter("subscriberId");
	renderURL.setParameter("struts_action", "/ase/openPageOn360Action");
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
	     if(oObj.aData[4] ==1){ 
	       return "Applied";   }
		else{
               return "Cancelled"; }
    	</fnrender>
</alepo-datatable:datatable> 