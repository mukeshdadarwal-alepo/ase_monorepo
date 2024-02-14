<%@ include file="../init.jsp" %>
<%@page import="com.alepo.product.ase.model.SystemConfigurations"%>
<%@page import="com.liferay.portal.kernel.util.StringPool"%>
<%@page import="com.alepo.product.ase.service.persistence.SystemConfigurationsPK"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.alepo.product.ase.service.persistence.SystemConfigurationsPK"%>
<%@page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.alepo.utils.AjaxHelper"%>
<%

	String struts_path = "/ase/subscribertags_action";
	String configKey=ParamUtil.getString(request, "configKey");
	String tagaction=ParamUtil.getString(request, "tagaction");
	actionURL.setParameter("struts_action", struts_path);
	actionURL.setParameter("CMD","deleteSubscriberTag");
	actionURL.setParameter("ENTITY",SystemConfigurations.class.getName());
	actionURL.setParameter("tagaction",tagaction);
%>
<link href="<%=ctxPath %>/html/clusterstatus/bootstrap.css?t=<%=new Date() %>" rel="stylesheet">
<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('delete-subscribertags-form', false, true);
	});
	function onSuccessExecute(data){		
		oTableSubscriberTags.fnDraw(false);
	}
</script>
<form id="delete-subscribertags-form" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
 <fieldset>
		<div class="alert alert-danger fade in alert-dismissable">
			Are you sure you want to delete this tag? <%if(tagaction.equalsIgnoreCase("disassociate")){%> This will also dissociate the tag from the customers.<%}%>	
		</div>
		<table class="taglib-search-iterator">
			<tr align="left" >
				<td style="margin: 10px"><label>	<liferay-ui:message key="subscribertags_configValue"/><font color="red">*</font></label>							
				</td>
				<td style="margin: 10px">
					<input type="hidden" name="<portlet:namespace/>subSystemIndex" value="1"/>
					<input type="hidden" name="<portlet:namespace/>configGroup" value="SubscriberTags"/>
					<input type="hidden" name="<portlet:namespace/>valueType" value="text"/>
					<input type="hidden" name="<portlet:namespace/>disabled" value="true"/>
					<input type="hidden" name="<portlet:namespace/>configKey" id="configKey" value="<%=configKey %>"/>
					<label style="text-align: left;"><%=configKey %></label>
				</td>
			</tr>
			<tr align="left" >
				<td>
					<label>	<liferay-ui:message key="COMMENTS"/><font color="red">*</font></label>
				</td>
				<td>
					<textarea name="<portlet:namespace/>operationComment" class="required" ></textarea>
				</td>
			</tr>
		</table>
		<br/>
		<hr/>
		<br/>
		<div class="actions">
			<input type="submit" class="save-button" value="<liferay-ui:message key="DELETE_BUTTON"/>" >
			<input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL" />" onclick="Liferay.Popup.close(this);"/>
		</div>
	 </fieldset>		
</form>