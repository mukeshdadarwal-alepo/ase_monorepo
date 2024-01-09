

<jsp:directive.include file="../init.jsp" />


<%
 	actionURL.setParameter("CMD", "deleteAirtimereversalpolicy");
	actionURL.setParameter("ENTITY",AirTimeReversalPolicy.class.getName());
	renderURL.setParameter("ENTITY",AirTimeReversalPolicy.class.getName());
	renderURL.setParameter("mvcPath", "/airtimeReversalPolicy/airtimeReversalPolicy_edit.jsp");
	renderURL.setParameter("recId", "replaceRecId");
	renderURL.setParameter("CMD", "edit");
	StringBuilder pushVariables = new StringBuilder("appFilter=");
	pushVariables.append(",table.airtimereversalpolicy.AFFILIATEINDEX:0");
%>

<script type="text/javascript">
	
	function returnRenderURL(recId){
		var renderURL='<%=renderURL%>';
		renderURL = renderURL.replace('replaceRecId', recId);
		return renderURL;
	}
	function getAffiliateIndex(formId, data){
		data['appFilter']="<%=pushVariables.toString()%>";
	}

</script>

<alepo-datatable:datatable tableIdentifier="oTableAirTimeReversalPolicy" 
		datatableColumns="
		checkbox,
        table.airtimereversalpolicy.airtimeReversalPolicyIndex,
		table.airtimereversalpolicy.policyName,
		table.airtimereversalpolicy.description,
		table.airtimereversalpolicy.reversalTimeLimit,
        table.airtimereversalpolicy.reversalTimeUnit,
        table.airtimereversalpolicy.limitPerDay,
        table.airtimereversalpolicy.limitPerMonth"
		searchColumns="
		table.airtimereversalpolicy.policyName"
		queryId="AirTimeReversalPolicy.list" 
		entityClass="<%=AirTimeReversalPolicy.class.getName()%>"
		processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
		sAjaxSource="<%=cleanResourceURL.toString() %>"
		addMvcPath="/airtimeReversalPolicy/airtimeReversalPolicy_form.jsp"
    	hidddenColumnsIndex="1,4,5,6,7" 
		deleteVisible="false" 
		addVisible="true"	
		languageKeyPrefix="AIRTIMEREVERSALPOLICY"
		deleteKeyColumnIndex="1"
		showUpdateLink="true" 
		addUpdateWithPopup="false"
		aaSorting="[[ 2, 'asc' ]]"
		beforecallbackfunction="getAffiliateIndex" >
   		<fnrender columnIndex="5"> 
			if(row['reversalTimeUnit']==0){
			  	return "Hour";		
			}else{
				return 'Minute';
			}
		</fnrender>
		<fnrender columnIndex="2"> 
		     var url = returnRenderURL(row['airtimeReversalPolicyIndex']);
			 return '<a href="'+ url +'">' + row['policyName'] +'<a>';
 		</fnrender>
 		<actionHTML>
		<input type="Button" id="oTableAirTimeReversalPolicy_delete-button" class="delete-button float-right"
			value="<liferay-ui:message key="AIRTIMEREVERSALPOLICY_DELETE"/>"
			onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableAirTimeReversalPolicy,'oTableAirTimeReversalPolicy-list','','json');"  style="display: none;"/>
		</actionHTML>  
</alepo-datatable:datatable> 