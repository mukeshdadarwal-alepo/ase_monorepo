



<%@ include file="../init.jsp"%>

<%
	
	String pName = "userdocuments_WAR_subscribermanagement";
	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pName);
	actionURL = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.ACTION_PHASE);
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
	
	String extensionsToValidate = allowedFileExtensions;
	if(uploadPhoto != null)
	{
	    extensionsToValidate = allowedImageExtensions;
	}
	
	Subscriber mainUser = SubscriberLocalServiceUtil.getSubscriber(GetterUtil.getLong(request.getParameter("recId")));
	SubscriberDetail mainUserDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(GetterUtil.getLong(request.getParameter("recId")));
	Map<String,String> mbrUserMap = new HashMap<String,String>();
	if(mainUserDetails.getIsMbr()){
	    String customerQuery = "SELECT u.userIndex, u.userid FROM users u INNER JOIN userDetails ud ON ud.userIndex = u.userIndex AND u.companyId = ud.companyId INNER JOIN plans p ON p.planindex = u.planindex AND u.companyId = p.companyId INNER JOIN billingpolicies bp ON bp.billingpolicyindex = u.billingpolicyindex AND u.companyId = bp.companyId WHERE u.companyId = ${CompanyId} and ud.mbrUserIndex = "
                + mainUser.getSubscriberIndex();
		
		List<Object> items = CustomQueryLocalServiceUtil.queryResultSet(customerQuery, 0, 10000);
		 for (Object item : items)
	    {
			 Object[] innerObj = (Object[])item; 
			 mbrUserMap.put(String.valueOf(innerObj[0]),String.valueOf(innerObj[1]));
	    }
	}
	boolean isUser360 = false;
	String user360=request.getParameter("isFromCust360");
	if(StringUtils.isNotEmpty(user360)){
		isUser360 = true;
		actionURL.setParameter("subscriberIndex", mainUser.getSubscriberIndex()+"");	
	}	
   
%>

<script type="text/javascript">
 jQuery(document).ready(function() {
	 	$(".imagefiles").hide();
	 	makeAjaxSubmit("alepo-userdocuments-fm",false,true);
		$.validator.addMethod("documentFile", function(value, element) {
			var param1 = '<%=extensionsToValidate%>'.replace(/,/g, '|');
			return this.optional(element) || value.match(new RegExp("(.(" + param1 + "))$", "i"));				
	 },'<liferay-ui:message key="INCORRECT_FILE_TYPE"/>');
	jQuery.validator.addClassRules("documentFile", {
		documentFile: true
	});
	$("#user_document").change(function(){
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
        resetDocument();
	 	parent.oTableUserDocuments.draw(true);
		$('.save-button').hide();
 }
  
 function resetDocument(){
	        $('#documentType').val('');
	        $('#user_document').val('');
	        $('#uploadDocument').val('');
	        const fileNameDisplay = document.getElementById('fileName');
	        fileNameDisplay.textContent = 'No file chosen';
	        $('#description').val('');
			document.querySelector('.save-button').disabled = true;
 }
 
 function populateDocument(field){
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
 
 document.addEventListener('DOMContentLoaded', function() {
	  document.getElementById('uploadDocument').addEventListener('change', function(event) {
	    const file = event.target.files[0];
	    const fileNameDisplay = document.getElementById('fileName');
	    if (file) {
	      fileNameDisplay.textContent = file.name;
	    } else {
	      fileNameDisplay.textContent = 'No file chosen';
	    }
	  });
	});

document.addEventListener('DOMContentLoaded', function() {
  const uploadInput = document.getElementById('uploadDocument');
  const saveButton = document.querySelector('.save-button');
  
  uploadInput.addEventListener('change', function(event) {
    const file = event.target.files[0];
    const fileNameDisplay = document.getElementById('fileName');
    if (file) {
      fileNameDisplay.textContent = file.name;
      saveButton.disabled = false;  // Enable save button when file is selected
    } else {
      fileNameDisplay.textContent = 'No file chosen';
      saveButton.disabled = true;   // Disable save button when no file
    }
  });
});
</script>
    <form id="alepo-userdocuments-fm" class="crudform" name="_<%= pName %>_fm" action="<%= actionURL %>" method="POST">
		<div class='alepo-card-body'>
			<div class="taglib-search-iterator row px-4">
				<alepo-core:div class="col pb-2">
					<alepo-core:div class="row">
						<div class="taglib-search-iterator row px-4">
							<alepo-core:div class="col-md-6 pb-2" dependson="documentType">
									<alepo-core:div class="row">
										<label><alepo-core:message key="USERDOCUMENTS_DOCUMENTTYPE" dependson="documentType"/></label>
									</alepo-core:div>
									<alepo-core:div class="row">
									<%if(uploadPhoto != null ){%>
										<select class="alepo-customtag-element required" name="_<%= pName %>_documentType"  id="documentType" onchange="populateDocument(this)">
											<option value="Identity Proof">Identity Proof</option>											
										</select>
									<%}else{ %>
										<select class="alepo-customtag-element required" name="_<%= pName %>_documentType"  id="documentType" onchange="populateDocument(this)">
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
										</select>
									<%} %>
									</alepo-core:div>
							</alepo-core:div>						
							<alepo-core:div class="col-md-6 pb-2" dependson="document">		
									<alepo-core:div class="row">
										<label><alepo-core:message key="USERDOCUMENTS_DOCUMENT" dependson="document"/></label>
									</alepo-core:div>
									<alepo-core:div class="row">
										<%if(uploadPhoto != null){%>
											<select class="alepo-customtag-element required" name="_<%= pName %>_document"  id="user_document" onchange="populateDocument(this)">
												<option value="Subscriber photograph">Subscriber photograph</option>											
											</select>
										<%}else{ %>
											<select class="alepo-customtag-element required" name="_<%= pName %>_document"  id="user_document">
												<option value=""><liferay-ui:message key="SELECT"/></option>
											</select>
										<%} %>										
									</alepo-core:div>
							</alepo-core:div>
							<%if(!isUser360){%>
							<alepo-core:div class="col-md-6 pb-2" dependson="subscriberIndex">
								<alepo-core:div class="row">
							      <label><alepo-core:message key="USERDOCUMENTS_USERID" dependson="subscriberIndex"/></label>
							   </alepo-core:div>
							   <alepo-core:div class="row">
							      <select class="alepo-customtag-element" name="subscriberIndex"  id="subscriberIndex">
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
							      </select>
							   </alepo-core:div>
							</alepo-core:div>
							<%}else{%>
							<alepo-core:div class="col-md-6 pt-4" dependson="subscriberIndex">
							   <alepo-core:div class="row">
							      <label class="mr-3"><alepo-core:message key="USERDOCUMENTS_USERID" dependson="subscriberIndex"/></label>
							      <label id="subscriberIndexlabel" ><%=mainUser.getSubscriberId()%></label>
							   </alepo-core:div>
							</alepo-core:div>
							<%}%>
							<alepo-core:div class="col-md-6 pb-2" dependson="dataFile">		
								<alepo-core:div class="row">
									<label><alepo-core:message key="USERDOCUMENTS_FILE" dependson="dataFile"/> <font color="red">*</font></label>
								</alepo-core:div>
								<alepo-core:div class="row">
									 <input type="file" style="display:none;" name="_<%= pName %>_dataFile" id="uploadDocument" class="documentFile dataInputFile required"/>
									 <button type ="button" class="btn btn-primary chooseButton documentFile required" onclick="document.getElementById('uploadDocument').click();" name="_<%= pName %>_dataFile"><i class="fa-solid fa-file btn-icon"></i><alepo-core:message key="CHOOSE_FILE"/></button>
              						 <span class="file-name pt-2" id="fileName"><alepo-core:message key="NO_FILE_CHOSEN"/></span>
								</alepo-core:div>
								<alepo-core:div class="row" colspan="2">
									<%if(uploadPhoto != null){%>
										<span class="imagefiless"> (Only <%=allowedImageExtensions%> file extensions allowed to upload)</span>
									<%}else{ %>
										<span class="imagefiles"> (Only <%=allowedImageExtensions%> file extensions allowed to upload)</span>
										<span class="allfiles">(Only <%=allowedFileExtensions%> file extensions allowed to upload) </span>
									<%} %>
									
									
								</alepo-core:div>				
							</alepo-core:div> 
							
						</div>
					</alepo-core:div>
					<alepo-core:div class="row" valign="top">
						<div class="taglib-search-iterator row px-4">
							<alepo-core:div class="col-md-6 pb-2" dependson="verificationStatus">
									<alepo-core:div class="row">
										<label><alepo-core:message key="USERDOCUMENTS_VERIFICATIONSTATUS" dependson="verificationStatus"/></label>
									</alepo-core:div>
									<alepo-core:div class="row">
										<select class="alepo-customtag-element" name="_<%= pName %>_verificationStatus"  id="verificationStatus">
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
										</select>
									</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2" dependson="description">
								<alepo-core:div class="row">
									<label><alepo-core:message key="USERDOCUMENTS_DESCRIPTION" dependson="description"/></label>
								</alepo-core:div>
								<alepo-core:div class="row">	
									<textarea name="_<%= pName %>_description" id="description" maxchars="250"	class=""></textarea>
								</alepo-core:div>
							</alepo-core:div>
						</div>					
					</alepo-core:div>
				</alepo-core:div>
			</div>
		</div>
		<div class='actions alepo-card-footer mx-2'>
			<button class="save-button" type="submit" disabled>
				<i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="SAVE" />
			</button>	
			<button class="reset-button" type="reset" onclick="removeFile()">
				<i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
			</button>
			<button class="cancel-button" type="button" onclick="Liferay.Popup.close(this);">
				<i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL" />
			</button>
			
		</div>
	</form>