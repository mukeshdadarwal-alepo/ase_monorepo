<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.page import="com.liferay.portal.security.auth.UserObjectThreadLocal"/>
<jsp:directive.page  import="com.alepo.product.ase.service.AffiliatesLocalServiceUtil"/>
<jsp:directive.page  import="com.alepo.product.ase.model.Affiliates"/>
<jsp:directive.include file="../init.jsp"/>

<%
	UserDocuments document = UserDocumentsLocalServiceUtil.getUserDocuments(GetterUtil.getLong(request.getParameter("documentIndex")));
	request.setAttribute("document",document);
	actionURL.setParameter("struts_action", "/ase/affiliatesuserdocuments_action");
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
	
	populateDocumentEdit($("[name=<portlet:namespace/>documentType]",$("#alepo-userdocuments-editfm")));
	$("[name=<portlet:namespace/>document]",$("#alepo-userdocuments-editfm")).val('<%=document.getDocument()%>');
 }); 
 
 function onSuccessExecute(data){		
		$('#reload-account-summary').click();
		$('.updateDocument').hide();
	}
  
 function resetEditForm(){
	$("#alepo-userdocuments-editfm").resetForm();
	populateDocumentEdit($("[name=<portlet:namespace/>documentType]",$("#alepo-userdocuments-editfm")));
	$("[name=<portlet:namespace/>document]",$("#alepo-userdocuments-editfm")).val('<%=document.getDocument()%>');
 }
 function populateDocumentEdit(field){
	var val = $(field).val();
	var attrVal = $("option[value="+val+"]",$(field)).attr("systemKey");
	$("[name=<portlet:namespace/>document] option",$("#alepo-userdocuments-editfm")).each(function() {
	    $(this).remove();
	});
	$("[name=<portlet:namespace/>document]",$("#alepo-userdocuments-editfm")).append('<option value=""><liferay-ui:message key="SELECT"/></option>');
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
							$("[name=<portlet:namespace/>document]",$("#alepo-userdocuments-editfm")).append('<option value="<%=value%>"><%=value%></option>');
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
$("[name=<portlet:namespace/>verifiedBy]",$("#alepo-userdocuments-editfm")).val('<%=document.getVerifiedBy()%>');
$('#verifiedBy1').hide();
}else{
var verified = '<%=document.getVerifiedBy() %>';
	if(verified == null ||  verified.length <= 0)
	{	
		verified = '<%=user.getScreenName() %>';
	}
$("[name=<portlet:namespace/>verifiedBy]",$("#alepo-userdocuments-editfm")).val(verified);
$('#verifiedBy1').show();
}
}

</script>
<fieldset>
<legend><alepo-core:message key="USERDOCUMENTS_UPLOAD"/></legend>
<form id="alepo-userdocuments-editfm" class="crudform" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		<table class="taglib-search-iterator">
			<alepo-core:tr>	
				<alepo-core:td valign="top">
						<table class="taglib-search-iterator">
							<alepo-core:tr dependson="affiliateDocumentType">			
									<alepo-core:td>
										<label><alepo-core:message key="USERDOCUMENTS_DOCUMENTTYPE" dependson="affiliateDocumentType"/></label>
									</alepo-core:td>
									<alepo-core:td>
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
									</alepo-core:td>
							</alepo-core:tr>					
							<alepo-core:tr>	
									<alepo-core:td>
										<input type="hidden" class="userIndex" name="<portlet:namespace/>subscriberIndex" value="<%=document.getSubscriberIndex()%>" />
									</alepo-core:td>
								</alepo-core:tr>	
							<alepo-core:tr dependson="affiliateDocument">					
									<alepo-core:td>
										<label><alepo-core:message key="USERDOCUMENTS_DOCUMENT" dependson="affiliateDocument"/></label>
									</alepo-core:td>
									<alepo-core:td>
										<alepo-core:select name="document"  id="document">
											<option value=""><liferay-ui:message key="SELECT"/></option>										
										</alepo-core:select>
									</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>					
								<alepo-core:td>
									<label><alepo-core:message key="USERDOCUMENTS_FILE"/></label>
								</alepo-core:td>
								<alepo-core:td>
									<b> <%=document.getFilename()%>  </b>								
								</alepo-core:td>	
							</alepo-core:tr>
						</table>
					</alepo-core:td>
					<alepo-core:td>
						<table class="taglib-search-iterator">
							<alepo-core:tr dependson="affiliateVerificationStatus">		
									<alepo-core:td>
										<label><alepo-core:message key="USERDOCUMENTS_VERIFICATIONSTATUS" dependson="affiliateVerificationStatus"/></label>
									</alepo-core:td>
									<%
										if(updateViewStatusFlag) {	%>
									<alepo-core:td>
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
									</alepo-core:td>
									<%	} else  { %>
									<alepo-core:td>
										<b> <%=document.getVerificationStatus()%>  </b>
									</alepo-core:td>
									<%	} %>
							</alepo-core:tr>
							<%
							String verificationStatus = GetterUtil.getString(document.getVerificationStatus());
										if(!verificationStatus.equals("Pending") || updateViewStatusFlag) {	%>
							<alepo-core:tr dependson="" id="verifiedBy1">	
									<alepo-core:td>
										<label><alepo-core:message key="USERDOCUMENTS_VERIFIEDBY"/></label>
									</alepo-core:td>
									<alepo-core:td>
										<input type="text" size="30"  name="<portlet:namespace/>verifiedBy" readonly="readonly"	value="<%=verifiedBy %>" />
									</alepo-core:td>
							</alepo-core:tr>
							<%	} %>
							<alepo-core:tr dependson="" valign="top">	 
								<alepo-core:td>
									<label><alepo-core:message key="USERDOCUMENTS_DESCRIPTION"/></label>
								</alepo-core:td>
								<alepo-core:td>			
									<textarea  name="<portlet:namespace/>description" maxlengh="250"  maxlength="50" ><%=document.getDescription() %></textarea>
								</alepo-core:td>
							</alepo-core:tr>
						</table>					
					</alepo-core:td>
			</alepo-core:tr>
		</table>					
		<hr/>
		<br/>
		<div class="actions">
			<alepo-core:submit class="updateDocument" id="update-button" languageKey="UPDATE" dependson="update"/> 
			<input class="reset-button" type="button" onclick="resetEditForm()" value="<liferay-ui:message key="RESET" />">			
			<input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL" />" onclick="Liferay.Popup.close(this);">
			
		</div>
</form>
</fieldset>