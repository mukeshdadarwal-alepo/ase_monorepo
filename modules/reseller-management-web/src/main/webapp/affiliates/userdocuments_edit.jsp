





<%@ include file="../init.jsp"%>

<%
	UserDocuments document = UserDocumentsLocalServiceUtil.getUserDocuments(GetterUtil.getLong(request.getParameter("documentIndex")));
	request.setAttribute("document",document);
	String pName = "userdocuments_WAR_subscribermanagementweb"; 
	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pName);
	actionURL = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.ACTION_PHASE);	
	actionURL.setParameter("CMD","updateSubscriberDocument");	
	actionURL.setParameter("ENTITY", UserDocuments.class.getName());
	actionURL.setParameter("documentIndex", String.valueOf(request.getParameter("documentIndex")));	
	
	
	Boolean updateViewStatusFlag = true;
	Map<String,String> userDocumentsConfig = ConfUtil.getConfiguration("admin","","UserDocuments");
	
	Map<String,String> userDocumentsDocNames = ConfUtil.getConfiguration("admin","","AffiliateDocumentNames");	
	Map<String,String> userDocumentsDocTypes = ConfUtil.getConfiguration("admin","","AffiliateDocumentTypes");	
	Map<String,String> userDocumentsVerificationStatus = ConfUtil.getConfiguration("admin","","UserDocuments_VerificationStatus");	
	boolean isFromCustomerList = GetterUtil.getBoolean(request.getParameter("isFromCustomerList"));	
	
	String allowedFileExtensions = "";
	if(userDocumentsConfig.containsKey("allowedFileExtensions")){
		allowedFileExtensions = GetterUtil.getString(userDocumentsConfig.get("allowedFileExtensions"));
	}
	long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
	if (loggedInAffiliateIndex > 0) {
		Affiliates affiliates = AffiliatesLocalServiceUtil.getAffiliates(loggedInAffiliateIndex);
		if(String.valueOf(affiliates.getUserIndex()).equalsIgnoreCase(String.valueOf(document.getSubscriberIndex())))
		{
			updateViewStatusFlag = false;
		}
	}
	String verifiedBy = document.getVerifiedBy();
	request.setAttribute("verifiedBy",verifiedBy);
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
	
	populateDocumentEdit($("[name=_<%= pName %>_documentType]",$("#alepo-userdocuments-editfm")));
	$("[name=_<%= pName %>_document]",$("#alepo-userdocuments-editfm")).val('<%=document.getDocument()%>');
 }); 
 
 function onSuccessExecute(data){		
		$('#reload-account-summary').click();
		$('.updateDocument').hide();
	}
  
 function resetEditForm(){
	$("#alepo-userdocuments-editfm").resetForm();
	populateDocumentEdit($("[name=_<%= pName %>_documentType]",$("#alepo-userdocuments-editfm")));
	$("[name=_<%= pName %>_document]",$("#alepo-userdocuments-editfm")).val('<%=document.getDocument()%>');
 }
 function populateDocumentEdit(field){
	var val = $(field).val();
	var attrVal = $("option[value="+val+"]",$(field)).attr("systemKey");
	$("[name=_<%= pName %>_document] option",$("#alepo-userdocuments-editfm")).each(function() {
	    $(this).remove();
	});
	$("[name=_<%= pName %>_document]",$("#alepo-userdocuments-editfm")).append('<option value=""><liferay-ui:message key="SELECT"/></option>');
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
							console.log("Values:",values);
    	                    console.log("Value:",value);
                        	console.log("key",<%=key%>);
                        	console.log("attrVal2:", attrVal);
							$("[name=_<%= pName %>_document]",$("#alepo-userdocuments-editfm")).append('<option value="<%=value%>"><%=value%></option>');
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
$("[name=_<%= pName %>_verifiedBy]",$("#alepo-userdocuments-editfm")).val('<%=document.getVerifiedBy()%>');
$('#verifiedBy1').hide();
}else{
var verified = '<%=document.getVerifiedBy() %>';
	if(verified == null ||  verified.length <= 0)
	{	
		verified = '<%=user.getScreenName() %>';
	}
$("[name=_<%= pName %>_verifiedBy]",$("#alepo-userdocuments-editfm")).val(verified);
$('#verifiedBy1').show();
}
}

</script>

<div class="container-fluid">
<form id="alepo-userdocuments-editfm" class="crudform" name="_<%= pName %>_fm" action="<%= actionURL %>" method="POST">
	<h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="USERDOCUMENTS_UPLOAD"/></h4>
		<div class="taglib-search-iterator row px-4">
			<alepo-core:div class="col-md-6 pb-2">	
				<alepo-core:div class="row" valign="top">
						<div class="taglib-search-iterator row px-4">
							<alepo-core:div class="col-md-6 pb-2" dependson="affiliateDocumentType">			
									<alepo-core:div class="row">
										<label><alepo-core:message key="USERDOCUMENTS_DOCUMENTTYPE" dependson="affiliateDocumentType"/></label>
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
									</alepo-core:div>
							</alepo-core:div>					
							<alepo-core:div class="col-md-6 pb-2">	
									<alepo-core:div class="row">
										<input type="hidden" class="userIndex" name="_<%= pName %>_subscriberIndex" value="<%=document.getSubscriberIndex()%>" />
									</alepo-core:div>
								</alepo-core:div>	
							<alepo-core:div class="col-md-6 pb-2" dependson="affiliateDocument">					
									<alepo-core:div class="row">
										<label><alepo-core:message key="USERDOCUMENTS_DOCUMENT" dependson="affiliateDocument"/></label>
									</alepo-core:div>
									<alepo-core:div class="row">
										<alepo-core:select name="document"  id="document">
											<option value=""><liferay-ui:message key="SELECT"/></option>										
										</alepo-core:select>
									</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2">					
								<alepo-core:div class="row">
									<label><alepo-core:message key="USERDOCUMENTS_FILE"/></label>
								</alepo-core:div>
								<alepo-core:div class="row">
									<b> <%=document.getFilename()%>  </b>								
								</alepo-core:div>	
							</alepo-core:div>
						</div>
					</alepo-core:div>
					<alepo-core:div class="row">
						<div class="taglib-search-iterator row px-4">
							<alepo-core:div class="col-md-6 pb-2" dependson="affiliateVerificationStatus">		
									<alepo-core:div class="row">
										<label><alepo-core:message key="USERDOCUMENTS_VERIFICATIONSTATUS" dependson="affiliateVerificationStatus"/></label>
									</alepo-core:div>
									<%
										if(updateViewStatusFlag) {	%>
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
									<%	} else  { %>
									<alepo-core:div class="row">
										<b> <%=document.getVerificationStatus()%>  </b>
									</alepo-core:div>
									<%	} %>
							</alepo-core:div>
							<%
							String verificationStatus = GetterUtil.getString(document.getVerificationStatus());
										if(!verificationStatus.equals("Pending") || updateViewStatusFlag) {	%>
							<alepo-core:div class="col-md-6 pb-2" dependson="" id="verifiedBy1">	
									<alepo-core:div class="row">
										<label><alepo-core:message key="USERDOCUMENTS_VERIFIEDBY"/></label>
									</alepo-core:div>
									<alepo-core:div class="row">
										<input type="text" size="30"  name="_<%= pName %>_verifiedBy" readonly="readonly"	value="<%=verifiedBy %>" />
									</alepo-core:div>
							</alepo-core:div>
							<%	} %>
							<alepo-core:div class="col-md-6 pb-2" dependson="" valign="top">	 
								<alepo-core:div class="row">
									<label><alepo-core:message key="USERDOCUMENTS_DESCRIPTION"/></label>
								</alepo-core:div>
								<alepo-core:div class="row">			
									<textarea  name="_<%= pName %>_description" maxlengh="250"  maxlength="50" ><%=document.getDescription() %></textarea>
								</alepo-core:div>
							</alepo-core:div>
						</div>					
					</alepo-core:div>
			</alepo-core:div>
		</div>					

		<div class="actions alepo-card-footer p-3 mx-2">
			<alepo-core:submit class="updateDocument" id="update-button" languageKey="UPDATE" dependson="update"/> 
			<input class="reset-button" type="button" onclick="resetEditForm()" value="<liferay-ui:message key="RESET" />">			
			<input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL" />" onclick="Liferay.Popup.close(this);">	
		</div>
</form>
</div>
