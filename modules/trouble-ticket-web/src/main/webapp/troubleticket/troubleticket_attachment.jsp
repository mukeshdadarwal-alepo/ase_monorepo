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
 
 
 function onSuccessExecute(){
	 parent.oTableAttachments.draw(true);
 }

 document.addEventListener('DOMContentLoaded', function() {
	  document.getElementById('fileInput').addEventListener('change', function(event) {
	    const file = event.target.files[0];
	    const fileNameDisplay = document.getElementById('fileName');
	    if (file) {
	      fileNameDisplay.textContent = file.name;
	    } else {
	      fileNameDisplay.textContent = 'No file chosen';
	    }
	  });
	});
</script>

<div class="container-fluid">
   <form id="alepo-ticketattachments-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST" onsuccess="attachmentUploaded">
      <div class="row px-4">
         <div class="col-md-6 pb-2" >
           <div class="row">
			  <label class="mr-2 pt-1" for="fileInput"><liferay-ui:message key="TICKET_ATTACHMENT"/><font color="red">*</font></label>       
			  <input style="display:none;" type="file" id="fileInput" name="<portlet:namespace/>dataFile" class="dataInputFile required" accept="text/plain">
			  <button type="button" class="btn btn-primary chooseButton required" onclick="document.getElementById('fileInput').click();" name="<portlet:namespace/>dataFile">
			    <i class="fa-solid fa-file btn-icon"></i><liferay-ui:message key="CHOOSE_FILE" />
			  </button>
			  <span class="file-name pt-1" id="fileName"><liferay-ui:message key="NO_FILE_CHOSEN" /></span>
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
               <label><liferay-ui:message key="TROUBLETICKET_ALLOWED_FILES"/>&nbsp;<%=allowedFileExtensions%></label> 
            </div>
         </div>
      </div>
      <div class="actions alepo-card-footer p-3 mx-2"> 
       <button class="save-button"  type="submit"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="SAVE" />
       </button>
       <button class="reset-button" type="reset"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key='RESET'/>
       </button>
       <button type="button" class="cancel-button" id="cancel-button" onclick="Liferay.Popup.close(this);">
          <i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/>
       </button>
      </div>
   </form>
</div>