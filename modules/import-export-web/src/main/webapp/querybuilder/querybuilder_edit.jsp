<%@page import="com.alepo.se.batchjob.model.ExportTemplate"%>
<%@page import="com.alepo.se.batchjob.service.ExportTemplateLocalServiceUtil"%>

<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="java.util.Date"%>
<%@page import="com.alepo.aaa.ems.services.service.*"%>
<%@ include file="../init.jsp" %>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.util.PortalUtil"%>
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

	checkQueryTypeAndToggleFieldset();
	$("input[name='<portlet:namespace/>queryType']").change(function(){
		checkQueryTypeAndToggleFieldset();
	});
});

function changeUrlToExport(){
	$("#alepo-eportTemplate-updatefm").attr("action","<%=exportUrl%>");

}

	function changeUrlToUpdate(){
		$("#alepo-eportTemplate-updatefm").attr("action", updateURL.toString());
	}

	function onSuccessExecute(data){
		$("#alepo-eportTemplate-updatefm").attr("action","<%=updateURL%>");
		$("#fileToDownload").attr("href",'<%=downloadURL%>&fileName='+data.additional.fileName);
		oTable.draw(true);
		
	}
	function onSuccessExecute(data){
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

	function checkQueryTypeAndToggleFieldset() {
		var queryType = $("input[name='<portlet:namespace/>queryType']:checked").val();
		if(queryType == "0") {
			$("#handleBuildQuery").show();
			$("#handleCustomQuery").hide().find('input, textarea, select').prop('disabled', true);
			$("#handleBuildQuery").find('input, textarea, select').prop('disabled', false);
		} else {
			$("#handleCustomQuery").show();
			$("#handleBuildQuery").hide().find('input, textarea, select').prop('disabled', true);
			$("#handleCustomQuery").find('input, textarea, select').prop('disabled', false);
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

<div class="container-fluid">
<form id="alepo-eportTemplate-updatefm" class="crudform" name="<portlet:namespace/>updatefm" action="<%=updateURL%>" method="POST">
	<input type="hidden" name="<portlet:namespace/>templateIndex" value="<%=exportTemplate.getTemplateIndex() %>" />
	<div id="downloadcontainer" class="alert alert-dismissible alert-success" role="alert"><div class="alert-autofit-row autofit-row"><div class="autofit-col"><div class="autofit-section"><span class="alert-indicator"><svg class="lexicon-icon lexicon-icon-check-circle-full" role="presentation"><use xlink:href="/o/admin-theme/images/clay/icons.svg#check-circle-full"></use></svg></span></div></div><div class="autofit-col autofit-col-expand"><div class="autofit-section">
	<div><strong class="lead">Success:</strong><a id="downloadLink" target="_blank"> Download</a></div>
	</div></div></div><button aria-label="Close" class="close" data-dismiss="liferay-alert" type="button" onClick="clearAlert()"><span class="c-inner" tabindex="-1" id="qfkd____"><svg aria-hidden="true" class="lexicon-icon lexicon-icon-times" focusable="false"><use href="/o/wintersky-theme/images/clay/icons.svg#times"></use></svg></span><span class="sr-only">Close</span></button></div>
	<div class="row px-4 taglib-search-iterator">
		<div class="col-sm-6 pb-2" <%=getDisplay("templateName")%>>
			<div class="row">
				<label> <liferay-ui:message key="TEMPLATE_NAME" /><font color="red">*</font></label>
			</div>
			<div class="row">
				<input type="text"  name="<portlet:namespace/>templateName" maxlength="16"  class=" required <%=getRequiredClass("templateName")%>" value="<%=exportTemplate.getTemplateName() %>" <%=getDisabled("templateName")%>/></td>
				<%logger.info("Name in textbox======"+exportTemplate.getTemplateName()); %>
			</div>
		</div>
		<div class="col-sm-6 pb-2" <%=getDisplay("templateDescription")%>>
			<div class="row">
				<label><liferay-ui:message key="DESCRIPTION"/><font color="red">*</font></label>
			</div>
			<div class="row">
				<textarea name="<portlet:namespace/>templateDescription"  id="templateDescription" class=" required" <%=getDisabled("templateDescription")%> ><%=exportTemplate.getTemplateDescription()%></textarea>
			</div>
		</div>
		<div class="col-sm-6 pb-2" <%=getDisplay("createdBy")%>>
			<div class="row">
				<label><liferay-ui:message key="QUERY_BUILDER_CREATEDBY"/></label>
			</div>
			<div class="row">
				<input type="text" value="<%=userId%>" readonly="readonly">
				<input type="hidden" value="<%=PortalUtil.getUser(request).getUserId()%>" name="<portlet:namespace/>lastUpdatedBy"/>
			</div>
		</div>
		<div class="col-sm-6 pb-2" <%=getDisplay("lastUpdatedOn")%>>
			<div class="row">
				<label><liferay-ui:message key="QUERY_BUILDER_LAST_UPDATED_ON"/></label>
			</div>
			<div class="row">
				<input type="text" value="<%=AjaxHelper.formatDate(exportTemplate.getLastUpdatedOn())%>" readonly="readonly">
				<%String currDate = AjaxHelper.formatDate(new Date());%>
				<input type="hidden" name="<portlet:namespace/>lastUpdatedOn" readonly="readonly" value="<%=currDate%>" />
			</div>
		</div>
		<div class="col-md-6 pb-2" style="display:none" <%=getDisplay("outputFormat")%>>
			<div class="row">
				<label><liferay-ui:message key="OUTPUT_FORMAT"/></label>
				<%
				int outputFormatValue = exportTemplate.getOutputFormat();
				%>
				<input type="radio" name="<portlet:namespace/>outputFormat" value="0" <%=outputFormatValue == 0?"checked":"" %> /> .csv&nbsp;
				<input type="radio" name="<portlet:namespace/>outputFormat" value="1" <%=outputFormatValue == 1?"checked":"" %> /> .txt	
			</div>
		</div>
		<div class="col-md-6 pb-2" style="display:none"<%=getDisplay("queryType")%>>
			<div class="row">
				<label><liferay-ui:message key="QUERY_TYPE"/></label>
				<%
					int queryTypeValue = exportTemplate.getQueryType();
				%>
				<input type="radio" name="<portlet:namespace/>queryType" value="0" <%=queryTypeValue == 0?"checked":"" %>   /> Build Query&nbsp;
				<input type="radio" name="<portlet:namespace/>queryType" value="1" <%=queryTypeValue == 1?"checked":"" %>  /> Custom Query	
			</div>
		</div>
		<fieldset style="width: 96%" id="handleBuildQuery">
			<legend><liferay-ui:message key="BUILD_QUERY"/></legend>
			<div class="row" style="margin-left: 5px;">
				<div class="col-sm-6 pb-2" <%=getDisplay("selectedFields")%>>
					<div class="row">
						<label><liferay-ui:message key="SELECTED_FIELDS"/><%=getRequiredFont("selectedFields")%></label>
					</div>
					<div class="row">
						<textarea name="<portlet:namespace/>selectedFields" style="width: 92%;height:100px;" id="selectedFields" class="<%=getRequiredClass("selectedFields")%>" <%=getDisabled("selectedFields")%> ><%=exportTemplate.getSelectedFields()%></textarea>
					</div>
				</div>
				<div class="col-sm-6 pb-2" <%=getDisplay("tplTables")%>>
					<div class="row">
						<label><liferay-ui:message key="TPL_TABLES" /></label>
					</div>
					<div class="row">
						<textarea name="<portlet:namespace/>tplTables"  id="tplTables" style="height:100px;" class="<%=getRequiredClass("tplTables")%>" <%=getDisabled("tplTables")%> ><%=exportTemplate.getTplTables()%></textarea>
					</div>
				</div>
			</div>
			<div class="col-sm-12 pb-2" style="margin-left: 5px;" <%=getDisplay("whereClause")%> >
				<div class="row">
					<label><liferay-ui:message key="WHERE_CLAUSE"/></label>
				</div>
				<div class="row">
					<textarea class="txtarea_fullpage" name="<portlet:namespace/>whereClause" id="whereClause" class="<%=getRequiredClass("whereClause")%>" <%=getDisabled("whereClause")%> ><%=queryTypeValue == 0 ? exportTemplate.getWhereClause() : ""%></textarea>
				</div>
			</div>	
		</fieldset>
		<fieldset style="width: 96%" id="handleCustomQuery">
			<legend><liferay-ui:message key="CUSTOM_QUERY"/></legend>
			<div class="col-md-6 pb-2" <%=getDisplay("queryId")%>>
				<div class="row">
					<label><liferay-ui:message key="SELECT_QUERY"/></label>
				</div>
				<div class="row">
					<Select name="<portlet:namespace/>queryId"
						class="<%=getRequiredClass("queryId")%>"
						<%=getDisabled("queryId")%>>
						<%
							DynamicQuery query = SqlQueryLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("exportEnabled").eq(true));
							List<SqlQuery> sqlQueryList = SqlQueryLocalServiceUtil.dynamicQuery(query);
					
							for (Object obj : sqlQueryList)
							{
								SqlQuery sqlQueryObj = (SqlQuery) obj;
						%>
						<option value="<%=sqlQueryObj.getQueryid()%>" <%= (sqlQueryObj.getQueryid().equalsIgnoreCase(exportTemplate.getQueryId()))?"selected":""%> ><%=sqlQueryObj.getQueryid()%></option>					
						<%
							}
						%>
					</Select>
				</div>
			</div>
			<div class="col-sm-12 pb-2" <%=getDisplay("whereClause")%> >
				<div class="row">
					<label><liferay-ui:message key="WHERE_CLAUSE"/><font style="color:red">*</font></label>
				</div>
				<div class="row">
					<textarea class="txtarea_fullpage required" name="<portlet:namespace/>whereClause" id="whereClauseCustomQuery" class="<%=getRequiredClass("whereClause")%>" <%=getDisabled("whereClause")%> ><%=queryTypeValue == 1 ? exportTemplate.getWhereClause() : ""%></textarea>
				</div>
			</div>	
		</fieldset>
	</div>
	<div class="actions alepo-card-footer pt-3 mr-0 pr-4">
		<button type="submit" id="export-button" onclick="changeUrlToExport()" class="btn btn-primary"><i class="fa-solid fa-file-export btn-icon"></i><liferay-ui:message key="EXPORT"/></button>
		<button type="submit" id="update-button" onclick="changeUrlToUpdate();"><i class="fa-solid fa-pen btn-icon"></i> <liferay-ui:message key="UPDATE"/></button>
		<button type="button" id="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/></button>
	</div>
</form>
</div>