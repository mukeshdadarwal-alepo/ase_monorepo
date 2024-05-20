

<jsp:directive.include file="../init.jsp" />


<%
	actionURL.setParameter("mvcPath", "/onetimecharge/onetimecharge_form.jsp");
	renderURL.setParameter("mvcPath", "/onetimecharge/onetimecharge_edit.jsp");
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
			checkbox,
			table.chargepolicy.CHARGEPOLICYINDEX,
			table.chargepolicy.CHARGEPOLICYNAME,
			table.chargepolicy.CHARGEPOLICYDESCRIPTION,
			table.chargepolicy.CHARGE,
			table.taxtypes.name"
	searchColumns="
			table.chargepolicy.CHARGEPOLICYNAME,
			table.taxtypes.name"
	queryId="onetimecharge.list" 
	entityClass="<%=ChargePolicy.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	addMvcPath="/onetimecharge/onetimecharge_form.jsp"
	deleteVisible="true"
	deleteKeyColumnIndex="1" 
	addVisible="true"
	languageKeyPrefix="CHARGEPOLICY"
	showUpdateLink="false" 
	usePostMethod="true" 
	addUpdateWithPopup="false"
	deleteCMD="deleteChargePolicy"
	aaSorting="[[ 2, 'asc' ]]">  
	<fnrender columnIndex="2"> 
		     var url = returnRenderURL(row['CHARGEPOLICYINDEX']);
			return '<a href="'+ url +'"><i class="fa-solid fa-pen pr-1"></i>' + row['CHARGEPOLICYNAME'] +'<a>';
 	</fnrender>
</alepo-datatable:datatable> 