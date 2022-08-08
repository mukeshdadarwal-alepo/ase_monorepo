<%@page import="com.alepo.se.batchjob.model.ExportTemplate"%>
<%@page import="com.alepo.se.batchjob.service.ExportTemplateLocalServiceUtil"%>

<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="java.util.Date"%>
<%@ include file="../init.jsp" %>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%
final Log logger = LogFactoryUtil.getLog("querybuilder_edit.jsp");
String recId = request.getParameter("recId");
logger.info("recId======"+recId);
ExportTemplate exportTemplate = ExportTemplateLocalServiceUtil.getExportTemplate(Long.parseLong(recId));
logger.info("ExportTemplate======"+exportTemplate);

PortletURL updateURL = renderResponse.createActionURL();
updateURL.setParameter("ENTITY", ExportTemplate.class.getName());
updateURL.setParameter("CMD", "edit");
updateURL.setParameter("mvcPath", "/querybuilder/querybuilder_edit.jsp");

//ResourceURL downloadURL = renderResponse.createResourceURL();
ResourceURL downloadURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
String strutsPath="/querybuilder/querybuilder_action";
//downloadURL.setParameter("mvcPath", "/querybuilder/querybuilder_edit.jsp");
downloadURL.setParameter("dir", "Exportdata");
downloadURL.setParameter("downloadRequest", "downloadRequest");
downloadURL.setParameter("CMD", "editform");
downloadURL.setParameter("recId", request.getParameter("recId"));



PortletURL exportUrl = renderResponse.createActionURL();
exportUrl.setParameter("ENTITY", ExportTemplate.class.getName());
exportUrl.setParameter("CMD", "export");
exportUrl.setParameter("mvcPath", "/querybuilder/querybuilder_edit.jsp");

cleanResourceURL.setParameter("downloadRequest", "downloadRequest");
cleanResourceURL.setParameter("fileName", "FILE_NAME");

%>
<%!
String getDisplay(String name){
	return "";
}
String getRequiredFont(String name){
	return "";
}
String getRequiredClass(String name){
	return "";
}
String getDisabled(String name){
	return "";
}
 %>
<script type="text/javascript">
var exportUrl = "<%=exportUrl%>";
var updateURL = "<%=updateURL%>";

jQuery(document).ready(function() {

	makeAjaxSubmit('alepo-eportTemplate-updatefm', false, true);
});


function changeUrlToExport(){
	$("#alepo-eportTemplate-updatefm").attr("action","<%=exportUrl%>");

}
	function onSuccessExecute(data){
		$("#alepo-eportTemplate-updatefm").attr("action","<%=updateURL%>");
		$("#fileToDownload").attr("href",'<%=downloadURL%>&fileName='+data.additional.fileName);
		oTable.draw(true);
		
	}
	function onSuccessExecute(data){
		console.log('data on edit form',data);
		//oTable.draw(true);
		var downloadResourceURL =  '<%=cleanResourceURL%>';
		downloadResourceURL = downloadResourceURL.replace('FILE_NAME',data.additional.fileName);
		if(isSucceeded(data.statusCode)){
			$('#downloadcontainer').css('display','');
			$('#downloadLink').attr('href',downloadResourceURL);
			$('#fileToDownload').attr('href',downloadResourceURL);
		}else{
			$('#downloadcontainer').hide();
		}
	}
 		
</script>
	<%
		String userId = "";
		if(!StringUtils.isEmpty(exportTemplate.getCreatedBy())){
			long index = Long.parseLong(exportTemplate.getCreatedBy());
			userId = UserLocalServiceUtil.getUser(index).getScreenName();
		}
	%>

<fieldset>
	<legend><liferay-ui:message key="TEMPLATE"/></legend>
<form id="alepo-eportTemplate-updatefm" class="crudform" name="<portlet:namespace/>updatefm" action="<%=updateURL%>" method="POST">
	<input type="hidden" name="<portlet:namespace/>templateIndex" value="<%=exportTemplate.getTemplateIndex() %>" />
	

	<div id="downloadcontainer" class="alert alert-dismissible alert-success" role="alert"><div class="alert-autofit-row autofit-row"><div class="autofit-col"><div class="autofit-section"><span class="alert-indicator"><svg class="lexicon-icon lexicon-icon-check-circle-full" role="presentation"><use xlink:href="/o/admin-theme/images/clay/icons.svg#check-circle-full"></use></svg></span></div></div><div class="autofit-col autofit-col-expand"><div class="autofit-section">
				<div><strong class="lead">Success:</strong><a id="downloadLink" target="_blank"> Download</a></div>
	     </div></div></div><button aria-label="Close" class="close" data-dismiss="liferay-alert" type="button" onClick="clearAlert()"><span class="c-inner" tabindex="-1" id="qfkd____"><svg aria-hidden="true" class="lexicon-icon lexicon-icon-times" focusable="false"><use href="/o/wintersky-theme/images/clay/icons.svg#times"></use></svg></span><span class="sr-only">Close</span></button></div>
	<table class="taglib-search-iterator" width="90%">
		
		<tr<%=getDisplay("templateName")%>>		
				<td ><label> <liferay-ui:message key="TEMPLATE_NAME" /><font color="red">*</font></label></td>
				<td ><input type="text"  name="<portlet:namespace/>templateName" maxlength="16"  class=" required <%=getRequiredClass("templateName")%>" value="<%=exportTemplate.getTemplateName() %>" <%=getDisabled("templateName")%>/></td>
				<%logger.info("Name in textbox======"+exportTemplate.getTemplateName()); %>
		</tr>
		<tr <%=getDisplay("templateDescription")%>>
				<td ><label><liferay-ui:message key="DESCRIPTION"/><font color="red">*</font></label></td>
				<td><textarea name="<portlet:namespace/>templateDescription"  id="templateDescription" class=" required" <%=getDisabled("templateDescription")%> ><%=exportTemplate.getTemplateDescription()%></textarea>
				</td>
		</tr>
		
		<tr <%=getDisplay("createdBy")%>>
				<td ><label><liferay-ui:message key="QUERY_BUILDER_CREATEDBY"/></label></td>
				<td> <input type="text" value="<%=userId%>" readonly="readonly">
				</td>
		</tr>
		<tr>
			<td colspan="2">
				<input type="hidden" value="<%=PortalUtil.getUser(request).getUserId()%>" name="<portlet:namespace/>lastUpdatedBy"/>
			</td>
		</tr>
		<tr <%=getDisplay("lastUpdatedOn")%>>
				<td ><label><liferay-ui:message key="QUERY_BUILDER_LAST_UPDATED_ON"/></label></td>
				<td> <input type="text" value="<%=AjaxHelper.formatDate(exportTemplate.getLastUpdatedOn())%>" readonly="readonly">
				<%String currDate = AjaxHelper.formatDate(new Date());%>
				<input type="hidden" name="<portlet:namespace/>lastUpdatedOn" readonly="readonly" value="<%=currDate%>" />
				</td>
		</tr>
		<tr <%=getDisplay("selectedFields")%>>
				<td ><label><liferay-ui:message key="SELECTED_FIELDS"/><%=getRequiredFont("selectedFields")%></label></td>
				<td><textarea name="<portlet:namespace/>selectedFields" style="width: 75%;height:75px;" id="selectedFields" class="<%=getRequiredClass("selectedFields")%>" <%=getDisabled("selectedFields")%> ><%=exportTemplate.getSelectedFields()%></textarea>
			</tr>
		<tr<%=getDisplay("tplTables")%> >
			<td ><label><liferay-ui:message key="TPL_TABLES" /></label></td>
			<td><textarea name="<portlet:namespace/>tplTables"  id="tplTables" class="<%=getRequiredClass("tplTables")%>" <%=getDisabled("tplTables")%> ><%=exportTemplate.getTplTables()%></textarea>
	   </tr>
	   <tr<%=getDisplay("whereClause")%> >
				<TD><label><liferay-ui:message key="WHERE_CLAUSE"/></label></td>
				<td><textarea name="<portlet:namespace/>whereClause"  id="whereClause" class="<%=getRequiredClass("whereClause")%>" <%=getDisabled("whereClause")%> ><%=exportTemplate.getWhereClause()%></textarea>
	  </tr> 
		</table>
		<br/>
		<hr/>
		<br/>
	    <div class="actions">
	    	<input class="save-button" id="export-button" onclick="changeUrlToExport()" type="submit" value="<liferay-ui:message key="EXPORT" />" />
			<input id="update-button" type="submit" value="<liferay-ui:message key="UPDATE" />"/>
			<input id="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="Liferay.Popup.close(this);">
		</div>

</form>

</fieldset>