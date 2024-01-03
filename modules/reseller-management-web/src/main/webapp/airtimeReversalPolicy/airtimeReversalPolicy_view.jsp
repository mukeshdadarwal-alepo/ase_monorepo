

<jsp:directive.include file="../init.jsp" />


<%
	actionURL.setParameter("mvcPath", "/ase/airtimereversalpolicy_action");
 	actionURL.setParameter("CMD", "deleteAirtimereversalpolicy");
	actionURL.setParameter("ENTITY",AirTimeReversalPolicy.class.getName());
	renderURL.setParameter("mvcPath", "/ase/airtimereversalpolicy_action");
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

</script>

<alepo-datatable:datatable tableIdentifier="oTableAirTimeReversalPolicy" 
		datatableColumns="
        table.airtimereversalpolicy.airtimeReversalPolicyIndex,
				table.airtimereversalpolicy.policyName,
				table.airtimereversalpolicy.description,
				table.airtimereversalpolicy.reversalTimeLimit,
        table.airtimereversalpolicy.reversalTimeUnit,
        table.airtimereversalpolicy.limitPerDay,
        table.airtimereversalpolicy.limitPerMonth,
				checkbox" 
		searchColumns="
				table.airtimereversalpolicy.policyName"
		queryId="AirTimeReversalPolicy.list" 
		pushVariables="<%=pushVariables.toString()%>"
		entityClass="<%=AirTimeReversalPolicy.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
    hidddenColumnsIndex="0,3,4,5,6" 
		deleteVisible="false" 
		addVisible="true"	
		languageKeyPrefix="AIRTIMEREVERSALPOLICY"
		showUpdateLink="true" 
		addUpdateWithPopup="false"
		aaSorting="[[ 1, 'asc' ]]" 		>
    
    
    		<actionHTML>
		
		<input id="deleteButton" type="Button" class="delete-button"
			value="<liferay-ui:message key="AIRTIMEREVERSALPOLICY_DELETE"/>"
			onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableAirTimeReversalPolicy,'oTableAirTimeReversalPolicy-list','','json');"  style="display: none;"/>
		
		</actionHTML>  
	
   <fnrender columnIndex="4"> 
		if(row[4]==0){
		  	return "Hour";		
		}else{
			return 'Minute';
		}
		</fnrender>
		
		<fnrender columnIndex="1"> 
		     var url = returnRenderURL(row[0]);
			return '<a href="'+ url +'">' + row[1] +'<a>';
 		</fnrender>
</alepo-datatable:datatable> 