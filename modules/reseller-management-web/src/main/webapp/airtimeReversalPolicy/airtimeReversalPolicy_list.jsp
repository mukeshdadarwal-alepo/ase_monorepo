

<jsp:directive.include file="../init.jsp" />


<%
 	actionURL.setParameter("CMD", "deleteAirtimereversalpolicy");
	actionURL.setParameter("ENTITY",AirTimeReversalPolicy.class.getName());
	renderURL.setParameter("mvcPath", "/ase/airtimereversalpolicy_action");//TODO : Check and add for mvcpath
	renderURL.setParameter("recId", "replaceRecId");
	renderURL.setParameter("CMD", "edit");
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
		addMvcPath="/airtimeReversalPolicy/airtimeReversalPolicy_form.jsp" 
		deleteVisible="false" 
		addVisible="true"	
		languageKeyPrefix="AIRTIMEREVERSALPOLICY"
		linkColumnIndex="2"
		deleteKeyColumnIndex="1"
		showUpdateLink="true" 
		addUpdateWithPopup="false"
		aaSorting="[[ 2, 'asc' ]]">
    	<actionHTML>
			<input id="deleteButton" type="Button" class="delete-button"
				value="<liferay-ui:message key="AIRTIMEREVERSALPOLICY_DELETE"/>"
				onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableAirTimeReversalPolicy,'oTableAirTimeReversalPolicy-list','','json');"  style="display: none;"/>
		</actionHTML>  
	
   		<fnrender columnIndex="5"> 
			if(row['reversalTimeUnit']==0){
			  	return "Hour";		
			}else{
				return 'Minute';
			}
		</fnrender>
		<fnrender columnIndex="1"> 
		     var url = returnRenderURL(row['airtimeReversalPolicyIndex']);
			return '<a href="'+ url +'">' + row['policyName'] +'<a>';
 		</fnrender>
</alepo-datatable:datatable> 