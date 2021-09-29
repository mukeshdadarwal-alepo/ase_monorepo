<%@ include file="../init.jsp"%>
<liferay-ui:success key="ADDED_SUCCESSFULLY"
	message="ADDED_SUCCESSFULLY" />
<%
	Log logger = LogFactoryUtil.getLog(SystemConfigurations.class);
	SystemConfigurations systemConfigurations = null;
	String struts_path = "/ase/systemconfiguration_action";
	actionURL.setParameter("struts_action", struts_path);
	String mode = request.getParameter("CMD") == null ? "form" : request.getParameter("CMD");
	logger.info("mode==========" + mode);
	logger.info("request parameter : " + request.getParameterMap());
	long subSystemIndex = 0;
	String configGroup = "";
	String configKey = "";
	String configValue = "";
	String valueType = "";
	String listValue = "";
	String description = "";
	String readonly = "";
	boolean disabled = false;
	if (mode.equals("form")) {
		actionURL.setParameter("CMD", "addSystemConfiguration");
		actionURL.setParameter("generatePrimaryKey", "false");
	} else if (mode.equals("edit") || mode.equals("clone")) {
		readonly = "readonly=\"readonly\"";
		String recId = (String) request.getParameter("recId");
		//logger.info("recId=========="+recId);
		String[] pks = recId.split(",", -1);
		subSystemIndex = Long.parseLong(pks[0]);
		configGroup = pks[1];
		configKey = pks[2];

		SystemConfigurationsPK systemConfigurationsPK = new SystemConfigurationsPK(subSystemIndex, configGroup,
				configKey);
		systemConfigurations = SystemConfigurationsLocalServiceUtil
				.getSystemConfigurations(systemConfigurationsPK);
		configValue = systemConfigurations.getConfigValue();
		valueType = systemConfigurations.getValueType();
		listValue = systemConfigurations.getListValue();
		description = systemConfigurations.getDescription();
		disabled = systemConfigurations.getDisabled();
		if (mode.equals("clone")) {
			actionURL.setParameter("CMD", "addSystemConfiguration");
		} else {
			actionURL.setParameter("CMD", "updateSystemConfiguration");
		}

		actionURL.setParameter("recId", recId);
	}
	actionURL.setParameter("ENTITY", SystemConfigurations.class.getName());
	actionURL.setParameter("redirect", "/systemconfiguration/systemconfiguration_form.jsp");
	PortletURL renderEdit = renderResponse.createRenderURL();
	renderEdit.setParameter("struts_action", "/ase/systemconfiguration_action");
	renderEdit.setParameter("CMD", "view");
	renderEdit.setWindowState(LiferayWindowState.NORMAL);
%>
<script type="text/javascript">
console.log(' add form First script tag1');
</script>
<script type="text/javascript" src="/o/administrator/js/jquery/jquery.form.js"/>
<script type="text/javascript">
console.log(' add form Second script tag2' , jQuery);
	jQuery(document).ready(function() {
		console.log(' add form In console log of the alepo-systemconfiguration-form');
		//$("#alepo-systemconfiguration-form").validate();
		makeAjaxSubmit('alepo-systemconfiguration-form', false, true);
	});
	
	function onSuccessExecute(data){		
		oTableSystemConfiguration.fnDraw(false);
		<%if (mode.equals("edit")) {%>
			window.location='<%=renderEdit%>';
<%}%>
	}
	function makeAjaxSubmit(formId, doFormReset, extendSuccessAction) {
		console.log('',formId, doFormReset, extendSuccessAction)
		var actionHTML;
		jQuery('#' + formId).addClass('crudform');
		jQuery('#' + formId).ajaxForm({
			dataType: 'json',
			beforeSubmit: function(){
				return true;
			},
		    success: function(data) {
		    	console.log('success - data',data);
			},
			error: function(data)
			{
				  console.log("testing......",data);
			}
		});
	}
</script>

<script type="text/javascript">
	YUI().use('aui-form-validator', function(Y) {
		new Y.FormValidator({
			boundingBox : '#alepo-systemconfiguration-form'
		});
	});
</script>
<form id="alepo-systemconfiguration-form" name="<portlet:namespace/>fm"
	action="<%=actionURL%>" method="POST">

	<fieldset>
		<table class="taglib-search-iterator" width="90%">
			<tr valign="top">
				<td>
					<table class="taglib-search-iterator">
						<tr align="left">
							<td><label> <liferay-ui:message key="SUBSYSTEM_ID" /><font
									color="red">*</font></label></td>
							<td>
								<%
									if (mode.equals("form") || mode.equals("clone") || mode.equals("edit")) {
								%> <select name="<portlet:namespace/>subSystemIndex"
								class="form-control field-required">
									<option value="">------ Select ------</option>

									<option value="1" <%=subSystemIndex == 1 ? "selected" : ""%>>Admin</option>
									<option value="2" <%=subSystemIndex == 2 ? "selected" : ""%>>WSRC</option>
									<option value="3" <%=subSystemIndex == 3 ? "selected" : ""%>>Dunning</option>
									<option value="4" <%=subSystemIndex == 4 ? "selected" : ""%>>Billing</option>

							</select> <%
 	} else {
 %> <select name="<portlet:namespace/>subSystemIndextemp"
								disabled="disabled">
									<option value="">------ Select ------</option>
									<option value=""></option>
							</select> <input type="hidden" name="<portlet:namespace/>subSystemIndex"
								value="" /> <%
 	}
 %>
							</td>
						</tr>
						<tr align="left">
							<td><label> <liferay-ui:message
										key="CONGURATION_GROUP" /><font color="red">*</font></label></td>
							<td><input type="text"
								name="<portlet:namespace/>configGroup" value="<%=configGroup%>"
								<%=readonly%> class="form-control field-required" maxchars="75" />
							</td>
						</tr>
						<tr align="left">
							<td><label> <liferay-ui:message
										key="CONGURATION_KEY" /><font color="red">*</font></label></td>
							<td><input type="text" name="<portlet:namespace/>configKey"
								value="<%=configKey%>" <%=readonly%>
								class="form-control field-required" maxchars="75" /></td>
						</tr>
						<tr align="left">
							<td><label> <liferay-ui:message
										key="CONGURATION_VALUE" /><font color="red">*</font></label></td>
							<td><textarea class="form-control field-required required"
									name="<portlet:namespace/>configValue"><%=configValue%></textarea>
							</td>
						</tr>
						<tr align="left">
							<td><label> <liferay-ui:message
										key="CONGURATION_VALUE_TYPE" /></label></td>
							<td><select name="<portlet:namespace/>valueType">
									<option value="text"
										<%=("text".equalsIgnoreCase(valueType)) ? "selected" : ""%>>Text</option>
									<option value="list"
										<%=("list".equalsIgnoreCase(valueType)) ? "selected" : ""%>>Select
										Option</option>
									<option value="textarea"
										<%=("textarea".equalsIgnoreCase(valueType)) ? "selected" : ""%>>Large
										Text</option>
							</select></td>
						</tr>
						<tr align="left">
							<td><label> <liferay-ui:message
										key="CONGURATION_LIST_VALUE" /></label></td>
							<td><input type="text" name="<portlet:namespace/>listValue"
								value="<%=listValue%>" maxchars="1024" /></td>
						</tr>
						<tr align="left">
							<td><label> <liferay-ui:message
										key="CONGURATION_DESCRIPTION" /></label></td>
							<td><textarea name="<portlet:namespace/>description"><%=description%></textarea>
							</td>
						</tr>
						<tr align="left">
							<td><label> <liferay-ui:message
										key="CONGURATION_DISABLED" /></label></td>
							<td><select name="<portlet:namespace/>disabled"
								value="<%=description%>">
									<option value="true" <%=(disabled) ? "selected" : ""%>>True</option>
									<option value="false" <%=(!disabled) ? "selected" : ""%>>False</option>
							</select> <input type="hidden"
								name="<portlet:namespace/>primaryCheckColumns"
								value="subSystemIndex,configGroup,configKey" /></td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
		<div class="actions">
			<%
				if (mode.equals("form")) {
			%>
			<input type="submit" class="save-button"
				value="<liferay-ui:message key="SAVE_BUTTON"/>"> <input
				type="reset" class="reset-button"
				value="<liferay-ui:message key="RESET"/>"
				onclick="resetForm('alepo-systemconfiguration-form');"> <input
				type="button" class="cancel-button"
				value="<liferay-ui:message key="CANCEL" />"
				onclick="Liferay.Popup.close(this);" />
			<%
				} else if (mode.equals("edit")) {
			%>
			<input type="submit" class="save-button"
				value="<liferay-ui:message key="UPDATE"/>"> <input
				type="reset" class="reset-button"
				value="<liferay-ui:message key="RESET"/>"
				onclick="resetForm('alepo-systemconfiguration-form');"> <input
				type="button" class="cancel-button"
				value="<liferay-ui:message key="CANCEL" />"
				onclick="Liferay.Popup.close(this);" />
			<%
				} else if (mode.equals("clone")) {
			%>
			<input type="submit" class="save-button"
				value="<liferay-ui:message key="CLONE"/>"> <input
				type="reset" class="reset-button"
				value="<liferay-ui:message key="RESET"/>"
				onclick="resetForm('alepo-systemconfiguration-form');"> <input
				type="button" class="cancel-button"
				value="<liferay-ui:message key="CANCEL" />"
				onclick="Liferay.Popup.close(this);" /> <br />
			<br />
			<font color="black">Note: Please select different Sub System
				Id to Clone.</font>
			<%
				}
			%>
		</div>
	</fieldset>

</form>