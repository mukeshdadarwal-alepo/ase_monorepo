<%@ include file="../init.jsp"%>
<%
	
	//added ajax specific code
	String strutsActionPath = "/ase/nodetypes_action";
	actionURL.setParameter("mvcPath", "/nodetypes/addnodetype.jsp");
	//actionURL.setParameter("CMD", "process");
	actionURL.setParameter("ENTITY", ConfNodeType.class.getName());	
		
	ConfNodeType record = null;
	if(request.getParameter("recId")!=null){
		long recId = GetterUtil.getLong(request.getParameter("recId"));
		record = ConfNodeTypeLocalServiceUtil.getConfNodeType(recId);
		actionURL.setParameter("CMD", "editnode");	
	
	
%>	
<script type="text/javascript">
	// Ajax function for duplicacy check
	
	jQuery(document).ready(function() {		
		makeAjaxSubmit('node-fm',false,true);		
	});	
	 function onSuccessExecute(data){
		 oTableNodeTypes.draw(true);
	 }
	
</script> 
	
<div class="container-fluid">
<form id="node-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">		
	<div class="row px-4 taglib-search-iterator">
		<div class="col-sm-6 pb-2" >
			<div class="row">
				<label><liferay-ui:message key="NODETYPES_CLUSTERNAME" /><font color="red">*</font></label>
			</div>
			<div class="row">
				<input type="text" name="<portlet:namespace/>typeName" value ="<%=record.getTypeName() %>" size="40" class="required">
			</div>
		</div>
		<div class="col-sm-6 pb-2" >
			<div class="row">
				<liferay-ui:message key="INSTALLATION_PATH" /></label> <font color="red">*</font><label>
			</div>
			<div class="row">
				<input type="text" name="<portlet:namespace/>installationPath" size="40"  value ="<%=record.getInstallationPath() %>" class="required">
			</div>
		</div>
		<div class="col-sm-6 pb-2" >
			<div class="row">
				<label><liferay-ui:message key="NODETYPES_PARAMS" /></label>
			</div>
			<div class="row">
				<textarea name="<portlet:namespace/>params"><%=record.getParams() %></textarea>
			</div>
		</div>
		<div class="col-sm-6 pb-2" >
			<div class="row">
				<label><liferay-ui:message key="NODETYPES_DESC" /></label>
			</div>
			<div class="row">
				<textarea name="<portlet:namespace/>description"><%=record.getDescription() %></textarea>
			</div>
		</div>
	</div>
	<div class="actions alepo-card-footer pt-3 mr-0 pr-0">
		<button id="save-button" type="submit"><i class="fa-solid fa-floppy-disk btn-icon"></i> <alepo-core:message key="SAVE" />
		</button>
		<button id="reset-button" type="reset"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><alepo-core:message key="RESET" />
		</button>
		<button id="cancel-button" type="button" onclick="javascript:  Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><alepo-core:message key="CANCEL" />
		</button>
	<input type="hidden" id="recid" name="<portlet:namespace/>recId" value="<%=record.getRecId() %>" />
	</div>
</form>
</div>
<% } %>