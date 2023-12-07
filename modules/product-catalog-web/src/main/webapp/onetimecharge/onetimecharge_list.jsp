<jsp:directive.page isELIgnored="false" />
<jsp:directive.page	import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor" />
<jsp:directive.include file="../init.jsp" />


<%
	actionURL.setParameter("struts_action", "/ase/onetimecharge_action");
	renderURL.setParameter("struts_action", "/ase/onetimecharge_action");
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

<alepo-datatable:datatable tableIdentifier="oTableOneTimeCharge" 
		datatableColumns="
				table.chargepolicy.CHARGEPOLICYINDEX,
				table.chargepolicy.CHARGEPOLICYNAME,
				table.chargepolicy.CHARGEPOLICYDESCRIPTION,
				table.chargepolicy.CHARGE,
				table.taxtypes.name,
				checkbox" 
		searchColumns="
				table.chargepolicy.CHARGEPOLICYNAME,
				table.taxtypes.name"
		queryId="onetimecharge.list" 
		entityClass="<%=ChargePolicy.class.getName()%>" 
		deleteVisible="true" 
		addVisible="true"
		languageKeyPrefix="CHARGEPOLICY"
		showUpdateLink="true" 
		addUpdateWithPopup="false"
		deleteCMD="deleteChargePolicy"
		aaSorting="[[ 1, 'asc' ]]" 		>  
		
		<fnrender columnIndex="1"> 
		     var url = returnRenderURL(oObj.aData[0]);
			return '<a href="'+ url +'">' + oObj.aData[1] +'<a>';
 		</fnrender>
</alepo-datatable:datatable> 