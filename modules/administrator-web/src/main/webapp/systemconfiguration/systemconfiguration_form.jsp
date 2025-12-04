<%@ include file="../init.jsp" %>

<%
	SystemConfigurations systemConfigurations=null;
	String mode = request.getParameter("CMD");
	long subSystemIndex=0;
	String configGroup="";
	String configKey="";
	String configValue="";
	String valueType="";
	String listValue="";
	String description="";
	String readonly="";
	String tags="";
	boolean disabled=false;
	List<SubSystems> subSystemsList = SubSystemsLocalServiceUtil.getSubSystemses(0,SubSystemsLocalServiceUtil.getSubSystemsesCount());StringBuilder sb = new StringBuilder();
	for (SubSystems subSystem : subSystemsList) {
		sb.append(subSystem.getSubSystemId()).append(",");
	}
	// Remove the trailing comma if there is at least one subSystemId
	if (sb.length() > 0) {
		sb.deleteCharAt(sb.length() - 1);
	}
	String availableGlobalTags= sb.toString();
	String availableSelectedTags="";
	if (mode.equals("form"))
    {
		actionURL.setParameter("CMD","addSystemConfiguration");
		actionURL.setParameter("generatePrimaryKey","false");
	}else if (mode.equals("edit") || mode.equals("clone"))
    {
	    readonly="readonly=\"readonly\"";
	    String recId = (String) request.getParameter("recId");
	    String[] pks=  recId.split(",",-1);
	    subSystemIndex=Long.parseLong(pks[0]);
	    configGroup=pks[1];
	    configKey = pks[2];

	    SystemConfigurationsPK systemConfigurationsPK=new SystemConfigurationsPK(subSystemIndex, configGroup, configKey);
	    systemConfigurations=SystemConfigurationsLocalServiceUtil.getSystemConfigurations(systemConfigurationsPK);
	    configValue=systemConfigurations.getConfigValue();
	     valueType=systemConfigurations.getValueType();
		 listValue=systemConfigurations.getListValue();
		 description=systemConfigurations.getDescription();
		 disabled=systemConfigurations.getDisabled();
		 tags=systemConfigurations.getTags();
		 if (mode.equals("clone")){
		 	actionURL.setParameter("CMD","addSystemConfiguration");
		 	actionURL.setParameter("clone","clone");
		 }else{
		 	actionURL.setParameter("CMD","updateSystemConfiguration");
		 }
	    
	    actionURL.setParameter("recId", recId);
    }
	actionURL.setParameter("ENTITY",SystemConfigurations.class.getName());
	
	PortletURL renderEdit = renderResponse.createRenderURL();
 	renderEdit.setParameter("mvcPath", "/systemconfiguration/view.jsp");
 	renderEdit.setParameter("CMD", "view");
 	renderEdit.setWindowState(LiferayWindowState.NORMAL);
	Date currentTime=AjaxHelper.getCurrentDateTime();
%>
<script type="text/javascript" src="<%=ctxPath%>/js/tagsinput/tagsinput.js?t=<%=currentTime%>"></script>
<link rel="stylesheet" type="text/css"  href="<%=ctxPath%>/js/tagsinput/tagsinput.css?t=<%=currentTime%>"/>

<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-systemconfiguration-form', false, true);
		
	});
	function onSuccessExecute(data){
		if(data.statusCode == 0){
			parent.oTableSystemConfiguration.draw(true);
			parent.showSuccessAlert('', data.statusText);
			closePopup('systemConfigPopup');
		}
		else{
			showErrorAlert('', data.statusText);
		}
	}
</script>

<div class="container-fluid">
<form id="alepo-systemconfiguration-form" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<div class="row pl-4 taglib-search-iterator">
		<div class="col-sm-6 pb-2">
			<div class="row">
				<label>	<liferay-ui:message key="SUBSYSTEM_ID"/><font color="red">*</font></label>
			</div>
			<div class="row">
				<%

					if (mode.equals("form") || mode.equals("clone")){
							
				%>
				<select name="<portlet:namespace/>subSystemIndex" class="required" >
					<option value="">------  Select  ------</option>
						<%
                		for(SubSystems subSystems:subSystemsList){%>
                		<option value="<%=subSystems.getSubSystemIndex() %>" <%=(subSystems.getSubSystemIndex()==subSystemIndex)? "selected" : "" %>><%=subSystems.getSubSystemId() %></option>
						<%}%>
				</select>
					<%}else{ %>
				<select name="<portlet:namespace/>subSystemIndextemp" disabled="disabled">
					<option value="">------  Select  ------</option>
                		<%
                		for(SubSystems subSystems:subSystemsList){%>
                		<option value="<%=subSystems.getSubSystemIndex() %>" <%=(subSystems.getSubSystemIndex()==subSystemIndex)? "selected" : "" %>><%=subSystems.getSubSystemId() %></option>
						<%}%>
				</select>
				<input type="hidden" name="<portlet:namespace/>subSystemIndex" value="<%=subSystemIndex %>"/>
				<%}%>
			</div>
		</div>
		<div class="col-sm-6 pb-2">
			<div class="row">
				<label>	<liferay-ui:message key="CONGURATION_GROUP"/><font color="red">*</font></label>
			</div>
			<div class="row">
				<input type="text" name="<portlet:namespace/>configGroup" value="<%=configGroup %>" <%=readonly%> class="required" maxchars="75"/>
			</div>
		</div>
		<div class="col-sm-6 pb-2">
			<div class="row">
				<label>	<liferay-ui:message key="CONGURATION_KEY"/><font color="red">*</font></label>
			</div>
			<div class="row">
				<input type="text" name="<portlet:namespace/>configKey" value="<%=configKey %>" <%=readonly%> class="required" maxchars="75"/>
			</div>
			<div class="row">
				<label>	<liferay-ui:message key="CONGURATION_VALUE_TYPE"/></label>
			</div>
			<div class="row">
				<select name="<portlet:namespace/>valueType">
					<option value="text" <%=("text".equalsIgnoreCase(valueType))?"selected" :"" %>>Text</option>
					<option value="list" <%=("list".equalsIgnoreCase(valueType))?"selected" :"" %>>Select Option</option>
					<option value="textarea" <%=("textarea".equalsIgnoreCase(valueType))?"selected" :"" %>>Large Text</option>
				</select>
			</div>
		</div>
		<div class="col-sm-6 pb-2">
			<div class="row">
				<label>	<liferay-ui:message key="CONGURATION_VALUE"/><font color="red">*</font></label>
			</div>
			<div class="row">
				<textarea class="mh-90pixel" name="<portlet:namespace/>configValue"><%=configValue %></textarea>
			</div>
		</div>
		<div class="col-sm-6 pb-2">
			<div class="row">
				<label>	<liferay-ui:message key="CONGURATION_DISABLED"/></label>
			</div>
			<div class="row">
				<select name="<portlet:namespace/>disabled" value="<%=description %>"  >
					<option value="true" <%=(disabled)? "selected" : "" %>>True</option>
					<option value="false" <%=(!disabled)? "selected" : "" %>>False</option>
				</select>
				<input type="hidden"  name="<portlet:namespace/>primaryCheckColumns" value="subSystemIndex,configGroup,configKey" />
			</div>
		</div>
		<div class="col-sm-6 pb-2">
			<div class="row">
				<label>	<liferay-ui:message key="CONGURATION_LIST_VALUE"/></label>
			</div>
			<div class="row">
				<input type="text" name="<portlet:namespace/>listValue" value="<%=listValue %>" maxchars="1024"/>
			</div>
		</div>
		<div class="col-sm-12 pb-2">
			<div class="row" dependson="tags">
				<label><liferay-ui:message key="CONGURATION_TAGS"/></label>
			</div>
			<div class="row" dependson="tags">
				<div class="scrollContainer">
					<div class="tagContainer w-100">
						<div id="myTags" class="simple-tags autocomplete"><%=tags%></div>
					</div>
				</div>
				<input type="hidden" id="tags" name="<portlet:namespace/>tags" value=""/>
			</div>
		</div>
		<div class="col-sm-12 pb-2">
			<div class="row">
				<label>	<liferay-ui:message key="CONGURATION_DESCRIPTION"/></label>
			</div>
			<div class="row" >
				<textarea class="w-96" name="<portlet:namespace/>description"><%=description %> </textarea>
			</div>
		</div>
	</div>
	<div class="actions alepo-card-footer mr-0 pr-0">
		<%
		if (mode.equals("form"))
    	{
		%>
		<button type="submit" class="save-button"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="SAVE_BUTTON"/>
		</button>
		<button type="reset" class="reset-button" onclick="resetForm('alepo-systemconfiguration-form');"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET"/>
		</button> 
		<button type="button" class="cancel-button" onclick="closePopup();"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL" />
		</button>
		<%}else if (mode.equals("edit"))
		{ %>
		<button type="submit" class="save-button"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="UPDATE"/>
		</button>
		<button type="reset" class="reset-button" onclick="resetForm('alepo-systemconfiguration-form');"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET"/>
		</button> 
		<button type="button" class="cancel-button" onclick="closePopup();"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL" />
		</button>
		<%}else if (mode.equals("clone")){%>
			<button type="submit" class="save-button"><i class="fa-solid fa-clone btn-icon"></i><liferay-ui:message key="CLONE"/>
			</button>
			<button type="reset" class="reset-button" onclick="resetForm('alepo-systemconfiguration-form');"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET"/>
			</button> 
			<button type="button" class="cancel-button" onclick="closePopup();"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL" />
			</button>
		<div class="d-flex flex-row mr-auto ml-4">
            <font>Note: Please select different Sub System Id to Clone.</font>
        </div>
		<%}%>
	</div>
</form>
</div>
<script type="text/javascript">
	var availableGlobalTagsArray = [];
	var alreadySelectedTagsArray = [];
	<%
     for(String availableTag: availableGlobalTags.split(",")){
         if(!availableTag.equalsIgnoreCase("")){
             %>
	availableGlobalTagsArray.push('<%=availableTag.trim()%>');
	<%
}
}

for(String selectedTag: availableSelectedTags.split(",")){
if(!selectedTag.equalsIgnoreCase("")){
   %>
	alreadySelectedTagsArray.push('<%=selectedTag.trim()%>');
	<%
}
}
%>
	new Tags('#myTags', alreadySelectedTagsArray, availableGlobalTagsArray,'tags');
</script>