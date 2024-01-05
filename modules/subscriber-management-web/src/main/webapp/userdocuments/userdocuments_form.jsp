<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil"/>
<%@page import="org.apache.commons.lang.StringUtils"%>
<jsp:directive.page import="com.liferay.portal.security.auth.UserObjectThreadLocal"/>
<jsp:directive.include file="../init.jsp"/>

<%
	actionURL.setParameter("struts_action", "/ase/userdocuments_action");
	actionURL.setParameter("CMD","process");	
	actionURL.setParameter("ENTITY", UserDocuments.class.getName());
	actionURL.setParameter("generatePrimaryKey", String.valueOf(true));	
	
	
	Map<String,String> userDocumentsConfig = ConfUtil.getConfiguration("admin","","UserDocuments");
	
	Map<String,String> userDocumentsDocNames = ConfUtil.getConfiguration("admin","","UserDocuments_Names");	
	Map<String,String> userDocumentsDocTypes = ConfUtil.getConfiguration("admin","","UserDocuments_Types");	
	Map<String,String> userDocumentsVerificationStatus = ConfUtil.getConfiguration("admin","","UserDocuments_VerificationStatus");	
	boolean isFromCustomerList = GetterUtil.getBoolean(request.getParameter("isFromCustomerList"));	
	
	String uploadPhoto = request.getParameter("uploadPhoto");
	String allowedFileExtensions = "";
	String allowedImageExtensions ="";
	if(userDocumentsConfig.containsKey("allowedFileExtensions")){
		allowedFileExtensions = GetterUtil.getString(userDocumentsConfig.get("allowedFileExtensions"));
	}
	if(userDocumentsConfig.containsKey("allowedImageExtensions")){
		allowedImageExtensions = GetterUtil.getString(userDocumentsConfig.get("allowedImageExtensions"));
	}
	
	Subscriber mainUser = SubscriberLocalServiceUtil.getSubscriber(GetterUtil.getLong(request.getParameter("recId")));
	SubscriberDetail mainUserDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(GetterUtil.getLong(request.getParameter("recId")));
	Map<String,String> mbrUserMap = new HashMap<String,String>();
	if(mainUserDetails.getIsMbr()){
		String customerQuery = "select users.userIndex,users.userid from users users, userDetails userDetails, plans plans, billingpolicies billingpolicies  "+
		" where userDetails.userIndex=users.userIndex "+		
		"	and plans.planindex = users.planindex  "+
		"	and billingpolicies.billingpolicyindex = users.billingpolicyindex  "+
		"	and userdetails.mbrUserIndex = "+mainUser.getSubscriberIndex();
		
		List<Object> items = CustomQueryLocalServiceUtil.queryResultSet(customerQuery, 0, 10000);
		 for (Object item : items)
	    {
			 Object[] innerObj = (Object[])item; 
			 mbrUserMap.put(String.valueOf(innerObj[0]),String.valueOf(innerObj[1]));
	    }
	}
	boolean isUser360 = false;
	String user360=request.getParameter("from360");
	if(StringUtils.isNotEmpty(user360)){
		isUser360 = true;
		actionURL.setParameter("subscriberIndex", mainUser.getSubscriberIndex()+"");	
	}
   
%>
<style>
#subscriberIndexlabel{
    display: block;
    font-variant: normal;
    font-weight: bold;
    padding-right: 0;
    text-align: left;
    white-space: nowrap;
}
</style>
<script type="text/javascript">
 jQuery(document).ready(function() {
	 	$(".imagefiles").hide();
	 	makeAjaxSubmit("alepo-userdocuments-fm",true,true);
		$.validator.addMethod("documentFile", function(value, element) {					
			var param1 = '<%=allowedFileExtensions%>'.replace(/,/g, '|');
			return this.optional(element) || value.match(new RegExp("(.(" + param1 + "))$", "i"));				
	 }, "<br />Incorect file type");
	jQuery.validator.addClassRules("documentFile", {
		documentFile: true
	});
	
	$("#document").change(function(){
		//alert("called");
			if($(this).val()=="Subscriber photograph"){
				$(".imagefiles").show();
				$(".allfiles").hide();
			}else{
				$(".imagefiles").hide();
				$(".allfiles").show();
			}
		
		
	});
 }); 
 
 function onSuccessExecute(data){		
		$('#reload-account-summary').click();
		$('.save-button').hide();
	}
  
 
 function populateDocument(field){
	var val = $(field).val();
	var attrVal = $("option[value="+val+"]",$(field)).attr("systemKey");
	$("[name=<portlet:namespace/>document] option",$("#alepo-userdocuments-fm")).each(function() {
	    $(this).remove();
	});
	$("[name=<portlet:namespace/>document]",$("#alepo-userdocuments-fm")).append('<option value=""><liferay-ui:message key="SELECT"/></option>');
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
							$("[name=<portlet:namespace/>document]",$("#alepo-userdocuments-fm")).append('<option value="<%=value%>"><%=value%></option>');
						}
						<%
					}
			    }
			}
		}
		%>
		
	}
 }
</script>
<fieldset> 
<legend><liferay-ui:message key="USERDOCUMENTS_UPLOAD"/></legend>
<form id="alepo-userdocuments-fm" class="crudform" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		<table class="taglib-search-iterator">
			<alepo-core:tr>
				<alepo-core:td>
						<table class="taglib-search-iterator">
							<alepo-core:tr dependson="documentType">			
									<alepo-core:td>
										<label><alepo-core:message key="USERDOCUMENTS_DOCUMENTTYPE" dependson="documentType"/></label>
									</alepo-core:td>
									<alepo-core:td>
									<%if(uploadPhoto != null ){%>
										<alepo-core:select class="alepo-customtag-element" name="documentType"  id="documentType" onchange="populateDocument(this)">
											<option value="Identity Proof">Identity Proof</option>											
										</alepo-core:select>
									<%}else{ %>
										<alepo-core:select class="alepo-customtag-element" name="documentType"  id="documentType" onchange="populateDocument(this)">
											<option value=""><liferay-ui:message key="SELECT"/></option>
											<%
											if(userDocumentsDocTypes!=null){
												Iterator<String> iter = userDocumentsDocTypes.keySet().iterator();
												while(iter.hasNext()){
												    String key = iter.next();
											%>
												<option systemKey="<%=key %>" value="<%=userDocumentsDocTypes.get(key)%>"><%= userDocumentsDocTypes.get(key)%></option>
											<%	}
											}
											%>
										</alepo-core:select>
									<%} %>
									</alepo-core:td>
							</alepo-core:tr>						
							<alepo-core:tr dependson="document">		
									<alepo-core:td>
										<label><alepo-core:message key="USERDOCUMENTS_DOCUMENT" dependson="document"/></label>
									</alepo-core:td>
									<alepo-core:td>
										<%if(uploadPhoto != null){%>
											<alepo-core:select class="alepo-customtag-element" name="document"  id="document" onchange="populateDocument(this)">
												<option value="Subscriber photograph">Subscriber photograph</option>											
											</alepo-core:select>
										<%}else{ %>
											<alepo-core:select class="alepo-customtag-element" name="document"  id="document">
												<option value=""><liferay-ui:message key="SELECT"/></option>
											</alepo-core:select>
										<%} %>										
									</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr dependson="subscriberIndex">		
									<alepo-core:td>
										<label><alepo-core:message key="USERDOCUMENTS_USERID" dependson="subscriberIndex"/></label>
									</alepo-core:td>
									<alepo-core:td>
									  <%if(!isUser360){%>
										<alepo-core:select class="alepo-customtag-element" name="subscriberIndex"  id="subscriberIndex">										
											<option value="<%=mainUser.getSubscriberIndex()%>"><%=mainUser.getSubscriberId()%></option>
											<%
											if(mbrUserMap!=null){
												Iterator<String> iter = mbrUserMap.keySet().iterator();
												while(iter.hasNext()){
												    String key = iter.next();
											%>
												<option value="<%= key%>"><%= mbrUserMap.get(key)%></option>
											<%	}
											}
											%>
										</alepo-core:select>
									  <%}else{%>
										<label id="subscriberIndexlabel" ><%=mainUser.getSubscriberId()%></label>
									   <%}%>
									</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr dependson="dataFile">		
								<alepo-core:td>
									<label><alepo-core:message key="USERDOCUMENTS_FILE" dependson="dataFile"/> <font color="red">*</font></label>
								</alepo-core:td>
								<alepo-core:td>
									 <input type="file" style="width: 200px;" name="<portlet:namespace/>dataFile" class="documentFile required"/>	
								</alepo-core:td>				
							</alepo-core:tr> 
							<alepo-core:tr>			
								<alepo-core:td colspan="2">
									<%if(uploadPhoto != null){%>
										<span class="imagefiless"> (Only <%=allowedImageExtensions%> file extensions allowed to upload)</span>
									<%}else{ %>
										<span class="imagefiles"> (Only <%=allowedImageExtensions%> file extensions allowed to upload)</span>
										<span class="allfiles">(Only <%=allowedFileExtensions%> file extensions allowed to upload) </span>
									<%} %>
									
									
								</alepo-core:td>
							</alepo-core:tr>
						</table>
					</alepo-core:td>
					<alepo-core:td valign="top">
						<table class="taglib-search-iterator">
							<alepo-core:tr dependson="verificationStatus">
									<alepo-core:td>
										<label><alepo-core:message key="USERDOCUMENTS_VERIFICATIONSTATUS" dependson="verificationStatus"/></label>
									</alepo-core:td>
									<alepo-core:td>
										<alepo-core:select class="alepo-customtag-element" name="verificationStatus"  id="verificationStatus">										
											<%
											if(userDocumentsVerificationStatus!=null){
												Iterator<String> iter = userDocumentsVerificationStatus.keySet().iterator();
												while(iter.hasNext()){
												    String key = iter.next();
												    if(!key.equalsIgnoreCase("Verified") && !key.equalsIgnoreCase("Rejected")) {
											%>
												<option value="<%=userDocumentsVerificationStatus.get(key)%>"><%= userDocumentsVerificationStatus.get(key)%></option>
											<%	} }
											}
											%>
										</alepo-core:select>
									</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr dependson="description">
								<alepo-core:td>
									<label><alepo-core:message key="USERDOCUMENTS_DESCRIPTION" dependson="description"/></label>
								</alepo-core:td>
								<alepo-core:td>	
									<alepo-core:textarea name="description" id="description" maxchars="250"	class=""></alepo-core:textarea>	
								</alepo-core:td>
							</alepo-core:tr>
						</table>					
					</alepo-core:td>
			</alepo-core:tr>
		</table>					
		<hr/>
		<br/>
		<div class="actions">
			
			<input class="save-button" type="submit"  value="<liferay-ui:message key="SAVE" />" />		
			<input class="reset-button" type="reset" onclick="removeLabels()" value="<liferay-ui:message key="RESET" />">			
			<input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL" />" onclick="Liferay.Popup.close(this);">
			
		</div>
</form>
</fieldset>
