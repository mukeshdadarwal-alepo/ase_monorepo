<%@ include file="../init.jsp" %>
<%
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
		 }, "Incorrect File Type");
		jQuery.validator.addClassRules("documentFile", {
			documentFile: true
		});
	 });
 function attachmentUploaded(data){
	$('#alepo-ticketattachments-fm > .actions > .save-button').remove();
	$('#alepo-ticketattachments-fm > .actions > .reset-button').remove();
	oTableAttachments.draw(true);
 } 
</script>

<div class="container-fluid">
   <form id="alepo-ticketattachments-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST" onsuccess="attachmentUploaded">
      <div class="row px-4">
         <div class="col-md-6 pb-2" >
            <div class="row">
               <label class="mr-2"><liferay-ui:message key="TICKET_ATTACHMENT"/><font color="red">*</font></label>
               <input type="file" name="<portlet:namespace/>dataFile" class="documentFile required" />
            </div>
         </div>
         <div class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="DESCRIPTION"/><font color="red">*</font></label>
            </div>
            <div class="row">
               <textarea  name="<portlet:namespace/>description" class="required" ></textarea>
            </div>
         </div>
         <div class="col-md-12 pb-2" >
            <div class="row">
               <label><font color="green"><liferay-ui:message key="TROUBLETICKET_ALLOWED_FILES"/>&nbsp;<%=allowedFileExtensions%></font></label> 
            </div>
         </div>
      </div>
      <div class="actions alepo-card-footer p-3 mx-2"> 
         <input class="save-button" type="submit" value="<liferay-ui:message key="SAVE" />" />
		 <input class="reset-button" type="reset" onclick="removeLabels()" value="<liferay-ui:message key="RESET" />">	
		 <input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL" />" onclick="Liferay.Popup.close(this);">
      </div>
   </form>
</div>