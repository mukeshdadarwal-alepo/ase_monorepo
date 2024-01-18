
<jsp:directive.page
	import="com.liferay.portal.kernel.portlet.LiferayWindowState" />
<jsp:directive.page
	import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor" />
<%@ include file="../init.jsp"%>



<%
    String strutsPath = "/ase/billtesttarget_view";
			
			renderURL.setParameter("mvcPath", strutsPath);
			renderURL.setParameter("recId", "replaceRecId");
			boolean success = GetterUtil.getBoolean((String) session.getAttribute("success"), false);
			session.removeAttribute("success");
			request.setAttribute("success", success);
%>

<script type="text/javascript">
function createURL(){
	var renderURL='<%=renderURL%>
	';
		renderURL = renderURL.replace('replaceRecId', billTestTargetIndex);
		modalPopup('Add Customer to a list', renderURL);

	}
</script>
<c:if test="${success eq 'true'}">
	<span class="response portlet-msg-success"
		<label><alepo-core:message key="SUCCESSMSG" /></span>
</c:if>

<alepo-datatable:datatable tableIdentifier="oTableBillTestTarget" 
		datatableColumns="
				checkbox,
				table.billTestTarget.billTestTargetIndex,
				table.billTestTarget.billTestTargetName,
				table.billTestTarget.billTestTargetDescription,
				[d]table.billTestTarget.createdDate,
				table.billTestTarget.createdBy,
				[d]table.billTestTarget.updatedDate,
				table.billTestTarget.updatedBy,
				" 
		searchColumns="
				table.billTestTarget.billTestTargetName"
		queryId="billtesttarget.list" 
		entityClass="<%=BillTestTarget.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath="" 
		deleteCMD="deleteBillTestTargets" 
		languageKeyPrefix="BILLTESTTARGETS" 
		deleteVisible="true" 
		addVisible="true" 
		showUpdateLink="true" 
		addUpdateWithPopup="false"
		hidddenColumnsIndex="1">  
</alepo-datatable:datatable> 