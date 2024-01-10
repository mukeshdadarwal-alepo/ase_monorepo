<jsp:directive.include file="../init.jsp" />
<%
 	actionURL.setParameter("CMD", "deleteAirtimereversalpolicy");
	actionURL.setParameter("ENTITY",AirTimeReversalPolicy.class.getName());
	renderURL.setParameter("mvcPath", "/airtimeReversalPolicy/airtimeReversalPolicy_edit.jsp");
	renderURL.setParameter("ENTITY",AirTimeReversalPolicy.class.getName());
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
		sAjaxSource="<%=cleanResourceURL.toString() %>"
		deleteVisible="false"
		hidddenColumnsIndex="0,1,4,5,6,7" 
		addMvcPath="/airtimeReversalPolicy/airtimeReversalPolicy_form.jsp"
		addVisible="true"	
		languageKeyPrefix="AIRTIMEREVERSALPOLICY"
		showUpdateLink="true" 
		addUpdateWithPopup="false"
		aaSorting="[[ 2, 'asc' ]]">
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
		<input id="deleteButton" type="Button" class="delete-button"
			value="<liferay-ui:message key="AIRTIMEREVERSALPOLICY_DELETE"/>"
			onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableAirTimeReversalPolicy,'oTableAirTimeReversalPolicy-list','','json');"  style="display: none;"/>
		</actionHTML>  
</alepo-datatable:datatable> 