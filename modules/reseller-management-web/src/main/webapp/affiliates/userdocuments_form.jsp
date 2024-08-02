<%@page import="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.alepo.se.utils.user.UserObjectThreadLocal"%>
<%@page import="com.alepo.se.administrator.service.CustomQueryLocalServiceUtil"%>
<%@ include file="../init.jsp"%>

<%
	String pName = "userdocuments_WAR_subscribermanagement"; 
	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pName);
	actionURL = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.ACTION_PHASE);	
	actionURL.setParameter("CMD","process");	
	actionURL.setParameter("ENTITY", UserDocuments.class.getName());
	actionURL.setParameter("generatePrimaryKey", String.valueOf(true));	
	
	
	Map<String,String> userDocumentsConfig = ConfUtil.getConfiguration("admin","","UserDocuments");
	
	Map<String,String> userDocumentsDocNames = ConfUtil.getConfiguration("admin","","AffiliateDocumentNames");	
	Map<String,String> userDocumentsDocTypes = ConfUtil.getConfiguration("admin","","AffiliateDocumentTypes");	
	Map<String,String> userDocumentsVerificationStatus = ConfUtil.getConfiguration("admin","","UserDocuments_VerificationStatus");	
	boolean isFromCustomerList = GetterUtil.getBoolean(request.getParameter("isFromCustomerList"));	
	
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
		actionURL.setParameter("isAffiliateDocument", "true");	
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
	var attrVal = $("option[value='"+val+"']",$(field)).attr("systemKey");
	$("#affiliateDocument option").each(function() {
	    $(this).remove();
	});
	$("#affiliateDocument").append('<option value=""><liferay-ui:message key="SELECT"/></option>');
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
							$("#affiliateDocument").append('<option value="<%=value%>"><%=value%></option>');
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
</script>

<br>
    <form id="alepo-userdocuments-fm" class="crudform" name="_<%= pName %>_fm"  action="<%= actionURL %>" method="POST">
        <div class="alepo-card-body">
            <div class="row px-4 taglib-search-iterator">
                            <alepo-core:div class="col-md-12 px-0" dependson="subscriberIndex">		
                                <alepo-core:div class="row">
                                	<alepo-core:div class="col-md-2 pb-2">
                                			<label><alepo-core:message key="AFFILIATE_NAME" dependson="subscriberIndex"/></label>
                                	</alepo-core:div>
                                	<alepo-core:div class="col-md-6 pb-2">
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
                                	</alepo-core:div>                                  
                                </alepo-core:div>
                            </alepo-core:div>

                            <alepo-core:div class="col-md-6 pb-2" dependson="affiliateDocumentType">			
                                <alepo-core:div class="row">
                                    <label><alepo-core:message key="USERDOCUMENTS_DOCUMENTTYPE" dependson="affiliateDocumentType"/></label>
                                </alepo-core:div>
                                <alepo-core:div class="row">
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
                                </alepo-core:div>
                            </alepo-core:div>
                            						
                            <alepo-core:div class="col-md-6 pb-2" dependson="affiliateDocument">		
                                <alepo-core:div class="row">
                                    <label><alepo-core:message key="USERDOCUMENTS_DOCUMENT" dependson="affiliateDocument"/></label>
                                </alepo-core:div>
                                <alepo-core:div class="row">
                                    <select class="alepo-customtag-element required" name="_<%= pName %>_document"  id="affiliateDocument">
                                        <option value=""><liferay-ui:message key="SELECT"/></option>
                                    </select>
                                </alepo-core:div>
                            </alepo-core:div>
                            
                            <alepo-core:div class="col-md-6 pb-2" dependson="affiliateVerificationStatus">
                                <alepo-core:div class="row">
                                    <label><alepo-core:message key="USERDOCUMENTS_VERIFICATIONSTATUS" dependson="affiliateVerificationStatus"/></label>
                                </alepo-core:div>
                                <alepo-core:div class="row">
                                    <select class="alepo-customtag-element" name="_<%= pName %>_verificationStatus">										
                                        <%
                                        if(userDocumentsVerificationStatus!=null){
                                            Iterator<String> iter = userDocumentsVerificationStatus.keySet().iterator();
                                            while(iter.hasNext()){
                                                String key = iter.next();
                                                if(!key.equalsIgnoreCase("Verified")) {
                                        %>
                                            <option value="<%=userDocumentsVerificationStatus.get(key)%>"><%= userDocumentsVerificationStatus.get(key)%></option>
                                        <%	} }
                                        }
                                        %>
                                    </select>
                                </alepo-core:div>
                            </alepo-core:div>                      
                            
                            <alepo-core:div class="col-md-6 pb-2" dependson="affiliateDataFile">
                                <alepo-core:div class="row">
                                    <label><alepo-core:message key="USERDOCUMENTS_FILE" dependson="affiliateDataFile"/></label>
                                </alepo-core:div>
                                <alepo-core:div class="row">
                                    <input type="file"  style="display:none;" name="_<%= pName %>_dataFile"  id="uploadDocument" class="documentFile inputDataFile required"/>
                                    <button type ="button" class="btn btn-primary documentFile required" onclick="document.getElementById('uploadDocument').click();" name="_<%= pName %>_dataFile"><i class="fa-solid fa-file btn-icon"></i><alepo-core:message key="CHOOSE_FILE"/></button>
              						<span class="file-name pt-2" id="fileName"><alepo-core:message key="NO_FILE_CHOSEN"/></span>
                                </alepo-core:div>
                                <alepo-core:div class="row">
                                    <span class="imagefiles"> (Only <%=allowedImageExtensions%> file extensions allowed to upload)</span>
                                    <span class="allfiles">(Only <%=allowedFileExtensions%> file extensions allowed to upload) </span>									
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

        </div>
        <div class="actions alepo-card-footer p-3 mx-2">
            <alepo-core:submit  id="save-button"  languageKey="SAVE" iconClass="fa-solid fa-floppy-disk btn-icon" dependson="save"/>
            <button class="reset-button" type="reset" onclick="removeLabels()"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET" />
			</button>
		    <button type="button" class="cancel-button" onclick="closeForm('<%=renderURL.toString()%>')"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL" />
			</button>
        </div>
    </form>
