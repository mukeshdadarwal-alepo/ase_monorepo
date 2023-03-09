<%@ include file="../init.jsp" %>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>

<%
	actionURL.setParameter("struts_action", "/ase/troubleticket_action");
	actionURL.setParameter("CMD","fileUpload");	
	actionURL.setParameter("ENTITY", TicketAttachments.class.getName());
	actionURL.setParameter("generatePrimaryKey", String.valueOf(true));	
	actionURL.setParameter("recId", ParamUtil.getString(request, "recId"));
	
	Map<String,String> userDocumentsConfig = ConfUtil.getConfiguration("admin","","TroubleTickets");
	String allowedFileExtensions = "";
	if(userDocumentsConfig.containsKey("allowedFileExtensions")){
		allowedFileExtensions = GetterUtil.getString(userDocumentsConfig.get("allowedFileExtensions"));
	}
%>


<script type="text/javascript">
 jQuery(document).ready(function() {
	 	makeAjaxSubmit("alepo-ticketattachments-fm",true,true);
		$.validator.addMethod("documentFile", function(value, element) {					
			var param1 = '<%=allowedFileExtensions%>'.replace(/,/g, '|');
			return this.optional(element) || value.match(new RegExp("(.(" + param1 + "))$", "i"));				
		 }, "<br />Incorrect File Type");

		jQuery.validator.addClassRules("documentFile", {
			documentFile: true
		});
		
	 });
 function attachmentUploaded(data){
	$('#alepo-ticketattachments-fm > .actions > .save-button').remove();
	$('#alepo-ticketattachments-fm > .actions > .reset-button').remove();
	oTableAttachments.fnDraw(true);
 } 
</script>
<fieldset>
	<legend><liferay-ui:message key="TICKET_ATTACHMENT"/></legend>
	<form id="alepo-ticketattachments-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST" onsuccess="attachmentUploaded">
		<table class="taglib-search-iterator">
			<tr>			
				<td>
					<label><liferay-ui:message key="TICKET_ATTACHMENT"/><font color="red">*</font></label>
				</td>
				<td>
					<input type="file" name="<portlet:namespace/>dataFile" class="documentFile required" />									
				</td>				
			</tr>
			<tr>
				<td>
					<label><liferay-ui:message key="DESCRIPTION"/><font color="red">*</font></label>
				</td>
				<td>
					<textarea  name="<portlet:namespace/>description" class="required" ></textarea>
				</td>
			</tr>
			<tr>			
				<td colspan="2">
					<label><font color="green"><liferay-ui:message key="TROUBLETICKET_ALLOWED_FILES"/>&nbsp;<%=allowedFileExtensions%></font></label> 
				</td>
			</tr>	
		</table>					
		<hr/>
		<br/>
		<div class="actions">
			<input class="save-button" type="submit" value="<liferay-ui:message key="SAVE" />" />
			<input class="reset-button" type="reset" onclick="removeLabels()" value="<liferay-ui:message key="RESET" />">	
			<input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL" />" onclick="Liferay.Popup.close(this);">
		</div>
</form>
</fieldset>