<%@page import="com.alepo.se.batchjob.model.ExportTemplate"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp" %>
<%@ page import="com.liferay.taglib.search.*"%>
<%
	String strutsPath = "/querybuilder/querybuilder_action";
	//PortletURL editURL = renderResponse.createRenderURL();
	PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	editURL.setParameter("mvcPath", "/querybuilder/querybuilder_edit.jsp");
	editURL.setParameter("CMD", "editform");
	editURL.setParameter("recId", "recIdValue");
	editURL.setParameter("ENTITY",ExportTemplate.class.getName());
	editURL.setWindowState(LiferayWindowState.POP_UP);
	
	//actionURL.setParameter("struts_action", strutsPath);
	actionURL.setParameter("CMD", "delete");
	actionURL.setParameter("ENTITY",ExportTemplate.class.getName());
	String checkBox1 = "<input type='checkbox' name='check' onClick='" + "checkAll(this);'/>";
	 
	//PortletURL addURL = renderResponse.createRenderURL();
	PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addURL.setParameter("mvcPath", "/querybuilder/querybuilder_form.jsp");
	addURL.setParameter("CMD", "form");
	addURL.setParameter("recId", "recIdValue");
	
	//ResourceURL resourceURL = renderResponse.createResourceURL();
	ResourceURL resourceURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	resourceURL.setParameter("queryId", "exportTemplate.list");
	resourceURL.setParameter("BLOCK_MODE", "true");
	
%>

<%@page import="javax.portlet.ResourceURL"%><script>
  function createURL(templateIndex)
	{
		var url='<%=editURL%>';
		url = url.replace("recIdValue",templateIndex);
		//alert(url);
		z=modalPopup('Update ExportTemplate',url,650,530);
	    return z;
	}

 function addForm(){
 	window.location = "<%=addURL%>";
 
 }
 function onSuccessExecute(data){
		oTable.draw(true);
	}
 
</script>
<alepo-datatable:datatable 
	tableIdentifier="oTable"
	datatableColumns="
		checkBox,
		table.exporttemplate.templateIndex,
		table.exporttemplate.templateName,
		table.exporttemplate.templateDescription,
		table.user_.screenName,
		[d]table.exporttemplate.lastUpdatedOn"	
	searchColumns="
		table.exporttemplate.templateName"
	languageKeyPrefix="QUERY_BUILDER"
	addUpdateWithPopup="false"
	aaSorting="[[ 4, 'desc' ],[ 5, 'asc' ]]"
	addVisible="true"
	hidddenColumnsIndex="1"
	entityClass="<%=ExportTemplate.class.getName() %>"
	deleteKeyColumnIndex="1"
	processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
	addMvcPath="/querybuilder/querybuilder_form.jsp"
	queryId="exportTemplate.list"
	showUpdateLink = "false">			
	<fnrender columnIndex="2">
		return '<a href="javascript: ;;" onclick="createURL(' + row['templateIndex'] + ');">' + row['templateName'] + '</a>';	
	</fnrender>
</alepo-datatable:datatable>