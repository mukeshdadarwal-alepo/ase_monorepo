<%@page import="com.alepo.product.ase.model.SystemConfigurations"%>
<%@page import="com.liferay.portal.kernel.util.StringPool"%>
<%@page import="com.alepo.product.ase.service.persistence.SystemConfigurationsPK"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.alepo.product.ase.service.persistence.SystemConfigurationsPK"%>
<%@page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp" %>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.alepo.utils.AjaxHelper"%>
<%
	String struts_path = "/ase/systemconfiguration_action";
	actionURL.setParameter("struts_action", struts_path);
	actionURL.setParameter("CMD","addSystemConfiguration");
	actionURL.setParameter("generatePrimaryKey","false");
	actionURL.setParameter("ENTITY",SystemConfigurations.class.getName());
%>

<script type="text/javascript" src="/wintersky-theme/javascript/ase/onload.js?t=' + <%=request.getSession().getCreationTime()%> + '"></script>
<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('add-subscribertagsform', false, true);
		
		jQuery.validator.addMethod("configKey", function(value, element,regex) {			
			return this.optional(element) || (value.indexOf(',')<0); 
		}, "<br>Comma Not Allowed In A Tag");		
		jQuery.validator.addClassRules("configKey", {
			configKey: true
		});
		
		
		$('#configKey').change(function(){
			$('#configValue').val(this.value);
		});
	});
	function onSuccessExecute(data){		
		oTableSubscriberTags.fnDraw(false);
	}
</script>
<form id="add-subscribertagsform" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
 <fieldset>
		<table class="taglib-search-iterator">
			<tr align="left" >
				<td><label>	<liferay-ui:message key="subscribertags_configValue"/><font color="red">*</font></label>							
				</td>
				<td >
					<input type="hidden" name="<portlet:namespace/>subSystemIndex" value="1"/>
					<input type="hidden" name="<portlet:namespace/>configGroup" value="SubscriberTags"/>
					<input type="hidden" name="<portlet:namespace/>valueType" value="text"/>
					<input type="hidden" name="<portlet:namespace/>disabled" value="false"/>
					<input type="hidden" name="<portlet:namespace/>configValue" id="configValue" value=""/>
					<input type="text" name="<portlet:namespace/>configKey" id="configKey" value="" class="configKey required" maxchars="75"/>
				</td>
			</tr>
			<tr align="left" >
				<td>
					<label>	<liferay-ui:message key="CONGURATION_DESCRIPTION"/></label>
				</td>
				<td>
					<textarea name="<portlet:namespace/>description"></textarea>
				</td>
			</tr>
		</table>
		<br/>
		<hr/>
		<br/>
		<div class="actions">
			<input type="submit" class="save-button" value="<liferay-ui:message key="SAVE_BUTTON"/>" >
			<input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL" />" onclick="Liferay.Popup.close(this);"/>
		</div>
	 </fieldset>		
</form>
