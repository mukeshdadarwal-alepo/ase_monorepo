



<%@ include file="../init.jsp"%>

<%
	UserDocuments document = UserDocumentsLocalServiceUtil.getUserDocuments(GetterUtil.getLong(request.getParameter("documentIndex")));
	request.setAttribute("document",document);
	
	actionURL.setParameter("CMD","updateSubscriberDocument");	
	actionURL.setParameter("ENTITY", UserDocuments.class.getName());
	actionURL.setParameter("documentIndex", String.valueOf(request.getParameter("documentIndex")));	
	
	

	Map<String,String> userDocumentsConfig = ConfUtil.getConfiguration("admin","","UserDocuments");
	
	Map<String,String> userDocumentsDocNames = ConfUtil.getConfiguration("admin","","UserDocuments_Names");	
	Map<String,String> userDocumentsDocTypes = ConfUtil.getConfiguration("admin","","UserDocuments_Types");	
	Map<String,String> userDocumentsVerificationStatus = ConfUtil.getConfiguration("admin","","UserDocuments_VerificationStatus");	
	boolean isFromCustomerList = GetterUtil.getBoolean(request.getParameter("isFromCustomerList"));	
	
	String allowedFileExtensions = "";
	if(userDocumentsConfig.containsKey("allowedFileExtensions")){
		allowedFileExtensions = GetterUtil.getString(userDocumentsConfig.get("allowedFileExtensions"));
	}
	
%>

<script type="text/javascript">
 jQuery(document).ready(function() {
 		var verificationStatus1=$('#verificationStatus1').val();
 		verificationStatus(verificationStatus1);
	 	makeAjaxSubmit("alepo-userdocuments-editfm",false,true);
		$.validator.addMethod("documentFile", function(value, element) {					
			var param1 = '<%=allowedFileExtensions%>'.replace(/,/g, '|');
			return this.optional(element) || value.match(new RegExp("(.(" + param1 + "))$", "i"));				
	 }, "<br />Incorect file type");
	jQuery.validator.addClassRules("documentFile", {
		documentFile: true
	});
	
	populateDocumentEdit($("[name=<portlet:namespace/>documentType]",$("#alepo-userdocuments-editfm")));
	$("#user_document").val('<%=document.getDocument()%>');
 }); 
 
 function onSuccessExecute(data){		
	 	parent.oTableUserDocuments.draw(true);
		$('.save-button').hide();
	}
  
 function resetEditForm(){
	$("#alepo-userdocuments-editfm").resetForm();
	populateDocumentEdit($("[name=<portlet:namespace/>documentType]",$("#alepo-userdocuments-editfm")));
	$("#user_document option").val('<%=document.getDocument()%>');
 }
 function populateDocumentEdit(field){
	var val = $(field).val();
	var attrVal = $("option[value='"+val+"']",$(field)).attr("systemKey");
	$("#user_document option").each(function() {
	    $(this).remove();
	});
	$("#user_document").append('<option value=""><liferay-ui:message key="SELECT"/></option>');
	if(val!=""){
		<%
		if(userDocumentsDocNames!=null){
			Iterator<String> iter = userDocumentsDocTypes.keySet().iterator();
			while(iter.hasNext()){
			    String key = iter.next();
			      if(userDocumentsDocNames.containsKey(key)){
			  		String values[] =userDocumentsDocNames.get(key).split(","); 
					for(String value :values){
						%>	
						if(attrVal == '<%=key%>'){
							$("#user_document").append('<option value="<%=value%>"><%=value%></option>');
						}
						<%
					}
			    }
			}
		}
		%>
		
	}
 }

function verificationStatus(obj){
if(obj=="Pending"){
$('#verifiedBy1').hide();
}else{
$('#verifiedBy1').show();
}
}

</script>
<div class="container-fluid">
<form id="alepo-userdocuments-editfm" class="crudform" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		<div class="taglib-search-iterator row px-4">
							<alepo-core:div class="col-md-6 pb-2" dependson="documentType">
									<alepo-core:div class="row">
										<label><alepo-core:message key="USERDOCUMENTS_DOCUMENTTYPE" dependson="documentType"/></label>
									</alepo-core:div>
									<alepo-core:div class="row">
										<alepo-core:select name="documentType"  id="documentType" onchange="populateDocumentEdit(this)">
											<option value=""><liferay-ui:message key="SELECT"/></option>
											<%
											String documentType = GetterUtil.getString(document.getDocumentType());
											if(userDocumentsDocTypes!=null){
												Iterator<String> iter = userDocumentsDocTypes.keySet().iterator();
												while(iter.hasNext()){
												    String key = iter.next();

											%>
												<option systemKey="<%=key %>" value="<%=userDocumentsDocTypes.get(key)%>" <%=documentType.equals(userDocumentsDocTypes.get(key))?"selected=selected":"" %>><%= userDocumentsDocTypes.get(key)%></option>
											<%	}
											}
											%>
										</alepo-core:select>
										<input type="hidden" class="userIndex" name="<portlet:namespace/>subscriberIndex" value="<%=document.getSubscriberIndex()%>" />
									</alepo-core:div>
							</alepo-core:div>

							<alepo-core:div class="col-md-6 pb-2" dependson="document">
									<alepo-core:div class="row">
										<label><alepo-core:message key="USERDOCUMENTS_DOCUMENT" dependson="document"/></label>
									</alepo-core:div>
									<alepo-core:div class="row">
										<alepo-core:select name="document"  id="user_document">
											<option value=""><liferay-ui:message key="SELECT"/></option>
										</alepo-core:select>
									</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2 px-0">
								<alepo-core:div class="row px-0 pb-2 mt-1">
									<alepo-core:div class="col-3">
									<label><alepo-core:message key="USERDOCUMENTS_FILE"/></label>
									</alepo-core:div>
									<alepo-core:div class="col-6">
									<b> <%=document.getFilename()%>  </b>
								</alepo-core:div>
								</alepo-core:div>
								
							</alepo-core:div>

							<alepo-core:div class="col-md-6 pb-2" dependson="verificationStatus">
									<alepo-core:div class="row">
										<label><alepo-core:message key="USERDOCUMENTS_VERIFICATIONSTATUS" dependson="verificationStatus"/></label>
									</alepo-core:div>
									<alepo-core:div class="row">
										<alepo-core:select name="verificationStatus"  id="verificationStatus1" onchange="verificationStatus(this.value)">
											<%
											String varificationStatus = GetterUtil.getString(document.getVerificationStatus());
											if(userDocumentsVerificationStatus!=null){
												Iterator<String> iter = userDocumentsVerificationStatus.keySet().iterator();
												while(iter.hasNext()){
												    String key = iter.next();
											%>
												<option value="<%=userDocumentsVerificationStatus.get(key)%>" <%=varificationStatus.equals(userDocumentsVerificationStatus.get(key))?"selected=selected":"" %>><%= userDocumentsVerificationStatus.get(key)%></option>
											<%	}
											}
											%>
										</alepo-core:select>
									</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2" dependson="verifiedBy1">
								<alepo-core:div class="row">
									<label><alepo-core:message key="USERDOCUMENTS_VERIFIEDBY"/></label>
								</alepo-core:div>
								<alepo-core:div class="row">
									<input type="text" size="30"  name="<portlet:namespace/>verifiedBy" readonly="readonly"	value="<%=user.getScreenName() %>" />
								</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2" dependson="" valign="top">
								<alepo-core:div class="row">
									<label><alepo-core:message key="USERDOCUMENTS_DESCRIPTION"/></label>
								</alepo-core:div>
								<alepo-core:div class="row">
									<textarea  name="<portlet:namespace/>description" maxlengh="250"  maxlength="50" ><%=document.getDescription() %></textarea>
								</alepo-core:div>
							</alepo-core:div>
		</div>

		<div class="actions alepo-card-footer mx-2">
			<button class="save-button" type="submit">
				<i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="SAVE" />
			</button>		
			<button class="reset-button" type="button" onclick="resetEditForm()">
				<i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
			</button>
			<button class="cancel-button" type="button" onclick="Liferay.Popup.close(this);">
				<i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL" />
			</button>
			
		</div>
</form>
</div>
