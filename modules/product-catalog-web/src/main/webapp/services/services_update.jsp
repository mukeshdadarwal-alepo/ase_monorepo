<%@ include file="../init.jsp"%>
<%@page import="org.json.JSONObject"%>
<%@page import="com.alepo.se.crm.provisioning.model.ProvisioningTargets" %>
<%@page import="com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil" %>
<%@page import="com.alepo.se.crm.provisioning.model.ProvisioningScript" %>
<%@page import="com.alepo.se.crm.provisioning.service.ProvisioningScriptLocalServiceUtil" %>

<div class="content-tab">
<%
    String mode = request.getParameter("CMD");   
    String recId = request.getParameter("recId");
    Services entityImpl = ServicesLocalServiceUtil.getServices(Long.valueOf(recId)); 
    
    PortletURL updateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    updateURL.setParameter("CMD","updateServiceDefinition");
    updateURL.setParameter("recId",recId);
    updateURL.setParameter("ENTITY",Services.class.getName());
    
	PortletURL cloneURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    cloneURL.setParameter("CMD","cloneServiceDefinition");
    cloneURL.setParameter("mvcPath","/services/services_clone.jsp");
	cloneURL.setParameter("clone","cloned");
    cloneURL.setParameter("recId",recId);
    cloneURL.setWindowState(LiferayWindowState.POP_UP);
    cloneURL.setParameter("ENTITY",Services.class.getName());
    cloneURL.setParameter("serviceIndexForClone", request.getParameter("recId"));

    actionURL.setParameter("ENTITY",Services.class.getName());
    actionURL.setParameter("CMD","cloneServiceDefinition");
    actionURL.setParameter("generatePrimaryKey", String.valueOf(true));
    actionURL.setParameter("serviceIndexForClone", request.getParameter("recId"));
	
  
	
	Map<String,String[]> result = new HashMap<String,String[]>();
	Services services=null;
	String serviceName="";
	long serviceIndex=0;
	String[] pks=  recId.split(",",-1);
    serviceIndex=Long.parseLong(pks[0]);
	services=ServicesLocalServiceUtil.getServices(serviceIndex);
	serviceName=services.getServiceName();
	String tags=  TagsAndTokensLocalServiceUtil.getTag(serviceIndex,Services.class); 
	List<ProvisioningTargets> provisioningTargetsList = ProvisioningTargetsLocalServiceUtil.getActiveProvisioningTargets();
	Map<String, String> serviceType = ConfUtil.getInstance().getKeyValues("[serviceType]", "Message.properties");
    Map<String, String> subscriptionType = ConfUtil.getInstance().getKeyValues("[SubscriptionTypes]", "Message.properties");     
  //request.setAttribute("serviceType", serviceType);
    //request.setAttribute("storeType", services.getServiceType());
    request.setAttribute("tags", tags);
%>




<script type="text/javascript">

function onSuccessExecute(data)	{
	$('#serviceName').html($("[name='<portlet:namespace/>serviceName']").val());
<%if(request.getParameter("clone")!=null){%>
	location.href='<%=renderURL.toString()%>'
<%}%>
}	

 jQuery(document).ready(function() {
	<%if(!"cloned".equals(request.getParameter("clone"))){%>
		   $("#subscriptionType").attr("disabled", "disabled");
	<%}%>
	makeAjaxSubmit('alepo-services-fm', false, true);
	$('#serviceName').html($("[name='<portlet:namespace/>serviceName']").val());	
	$('#serviceIndex').val($("[name='<portlet:namespace/>serviceIndex']").val());
	<%if(request.getParameter("clone")!=null){%>
    	$('#servicename').val("");
    <%}%>
	$.validator.addMethod("serviceName", function(value, element) {
		var patt1 = /_/g;
		return this.optional(element) || (!value.match(patt1));				
 	}, "<br />Underscore not allowed!");
	jQuery.validator.addClassRules("serviceName", {
		serviceName: true
	});
 });


 function closeService(){
	 location.href='<%=renderURL.toString()%>';
 }
function cloneTheService(){
	$(".serviceName").val($.trim($(".serviceName").val()));	
	var oldserviceName="<%=services.getServiceName()%>";
	var newserviceName=$("#serviceName").val();
		if(oldserviceName==newserviceName){
	  alert("Please select a different service name.");
	   return false;
	}else{
	 
	  return true;
	}

}
function convertCommand(){
    checkUserLoggedStatus(); //checking login status before proceeding
    $(".serviceName").val($.trim($(".serviceName").val()));    
    
    var onAddCommand="";
    for(var i=0;i<document.getElementsByName("<portlet:namespace/>onAddCommandInput").length;i++){
        var dropdownValue = document.getElementsByName("scriptDropdown")[i].value;
        onAddCommand+=document.getElementsByName("<portlet:namespace/>onAddCommandInput")[i].value+":" + dropdownValue + " #";
    }
    onAddCommand=onAddCommand.trim().substr(0, onAddCommand.length - 1);
    $("textarea[name='<portlet:namespace/>onAddCommand']").val(onAddCommand);
    
    var onRemoveCommand="";
    for(var i=0;i<document.getElementsByName("<portlet:namespace/>onRemoveCommandInput").length;i++){
        var dropdownValue = document.getElementsByName("removeScriptDropdown")[i].value;
        onRemoveCommand+=document.getElementsByName("<portlet:namespace/>onRemoveCommandInput")[i].value+":" + dropdownValue + " #";
    }
    onRemoveCommand=onRemoveCommand.trim().substr(0, onRemoveCommand.length - 1);
    $("textarea[name='<portlet:namespace/>onRemoveCommand']").val(onRemoveCommand);
    
    var onUpdateCommand="";
    for(var i=0;i<document.getElementsByName("<portlet:namespace/>onUpdateCommandInput").length;i++){
        var dropdownValue = document.getElementsByName("updateScriptDropdown")[i].value;
        onUpdateCommand+=document.getElementsByName("<portlet:namespace/>onUpdateCommandInput")[i].value+":" + dropdownValue + " #";
    }
    onUpdateCommand=onUpdateCommand.trim().substr(0, onUpdateCommand.length - 1);
    $("textarea[name='<portlet:namespace/>onUpdateCommand']").val(onUpdateCommand);
    
    if($(".serviceDisplayName").val() == "" || $(".serviceDisplayName").val() == null){
        $(".serviceDisplayName").val($(".serviceName").val());
    }
    
    return true;
}

function cloneServices()
	{
	 modalPopup('<liferay-ui:message key="CLONE" />', '<%=cloneURL%>', 440, 230);
	}
	function clone(){
    				var serviceName=$("#servicename").val();
    				$("#alepo-services-fm").attr("action", '<%=actionURL%>');
    				return true;
	}
	
</script>

<alepo-core:div class="card">
	<form id="alepo-services-fm" name="<portlet:namespace/>fm"
		action="<%=(request.getParameter("clone")!=null)?cloneURL:updateURL%>" method="POST">
		<input type="hidden" name="<portlet:namespace/>serviceIndex" value="<%=recId %>" />
		<h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="GENERAL_INFORMATION"/></h4>
			<alepo-core:div class="alepo-card-body border-bottom card-border-color">
			<div class="colapse-section">
	
				<alepo-core:div class="row px-4 taglib-search-iterator">
				        <alepo-core:div class="col-md-6 pb-2" dependson="serviceName">
					            <alepo-core:div class="row">
				            			<label><alepo-core:message key="SERVICES_SERVICE_NAME" dependson="serviceName"/></label>
				        		</alepo-core:div>
				        		 <alepo-core:div class="row">
				           			 <alepo-core:input name="serviceName" maxchars="240" id="servicename" class="serviceName" value="<%=entityImpl.getServiceName() %>"/>
				        		</alepo-core:div>
				        </alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
									<alepo-core:div class="row">
										<label><alepo-core:message key="SERVICES_DISPLAY_NAME"  dependson="serviceDisplayName" /></label></alepo-core:div>
									<alepo-core:div class="row">
										<alepo-core:input name="serviceDisplayName" id="serviceDisplayName" maxchars="240" class="serviceDisplayName "value="<%=entityImpl.getServiceDisplayName() %>" />
									</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2" dependson="description">
							<alepo-core:div class="row">
								<label><alepo-core:message key="SERVICES_DESCRITPION" dependson="description"/></label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:textarea name="description" class="" maxchars="720"><%=entityImpl.getDescription() %></alepo-core:textarea>
							</alepo-core:div>
						</alepo-core:div>
						
				        <alepo-core:div class="col-md-6 pb-2">
				        		 <alepo-core:div class="row">
				            			<label><alepo-core:message key="SERVICES_SERVICE_TYPE" dependson="serviceType" /></label>
				       			 </alepo-core:div>
				        		<alepo-core:div class="row">
							            <alepo-core:select name="serviceType">
							                <% for (Map.Entry<String, String> entry : serviceType.entrySet()) {
							                    JSONObject jObject = new JSONObject(entry.getValue());
							                %>
							                <option value="<%=entry.getKey() %>" <%=entry.getKey().equals(String.valueOf(services.getServiceType())) ? "selected" :"" %>><%=jObject.get("name") %></option>
							                <%} %>
							            </alepo-core:select>
				       			</alepo-core:div>
				        </alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2" dependson="subscriptionType">
									<alepo-core:div class="row">
										<label><alepo-core:message key="SERVICES_SUBSCRIPTION_TYPE"  dependson="subscriptionType" /></label></alepo-core:div>
									<alepo-core:div class="row">
										<alepo-core:select name="subscriptionType">
										     <option value=" " >None</option>	
										   <% for (Map.Entry<String, String> entry : subscriptionType.entrySet()) {%>

                                              <option value="<%=entry.getKey() %>" <%=entry.getKey().equals(String.valueOf(services.getSubscriptionType())) ? "selected" :"" %> ><%=entry.getValue()%></option>
                                                   
                                            <%} %>
                                        </alepo-core:select>
									</alepo-core:div>
							</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2" dependson="serviceTag">
							<alepo-core:div class="row">
								<label><alepo-core:message key="SERVICES_TAGS" dependson="serviceTag" /></label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<input name="serviceTag" id="serviceTag" type="text" placeholder="Enter tags" maxchars="720" class="serviceTag " value="${tags}">
							</alepo-core:div>
						</alepo-core:div>
						
				</alepo-core:div>
				<fieldset>
					<legend><label><alepo-core:message key="SERVICES_PROVISIONING" /></label></legend>
					<div class="colapse-section">
					<%if(provisioningTargetsList.size()>0){ %>
						<alepo-core:div class="taglib-search-iterator">
							 <alepo-core:div dependson="onAddCommand" class="row px-4">
									<alepo-core:div class="col-md-2 pb-2">
											<label><alepo-core:message key="SERVICES_ON_ADD_COMMAND" dependson="onAddCommand" /></label>
									</alepo-core:div>
									 <alepo-core:div class="col-md-10 pb-2">
									<%for(Object object:provisioningTargetsList){
											ProvisioningTargets provisioningTargets=(ProvisioningTargets)object;
									%>			
												 <alepo-core:div class="row">
													 <alepo-core:div class="col-md-2"><%=provisioningTargets.getProvisioningTargetName() %></alepo-core:div>
													 <alepo-core:div class="col-md-10 <%=provisioningTargets.getProvisioningTargetName() %>">
														<input type="hidden" name="<portlet:namespace/>onAddCommandInput" value="<%=provisioningTargets.getProvisioningTargetName()%>"/> 
														<select name="scriptDropdown" class="form-control">
														    <option value="">Select a script</option>
														    <% 
														    List<ProvisioningScript> scriptsList = ProvisioningScriptLocalServiceUtil.getProvisioningScripts(0, ProvisioningScriptLocalServiceUtil.getProvisioningScriptsCount());
														    for(ProvisioningScript script : scriptsList) { 
														        String currentCommand = services.getAddCommmandByTarget(provisioningTargets.getProvisioningTargetName()).trim();
														    %>
														        <option value="<%= script.getScriptName() %>" <%= script.getScriptName().equals(currentCommand) ? "selected" : "" %>><%= script.getScriptName() %></option>
														    <% } %>
														</select>
													  </alepo-core:div>
												</alepo-core:div>
									<%}%>
									<textarea style="display:none" maxchars="1000" name="<portlet:namespace/>onAddCommand"><%=services.getOnAddCommand()%></textarea>
									</alepo-core:div>
							 </alepo-core:div>
						    <alepo-core:div class="row px-4">
						        <alepo-core:div class="col-md-12 pb-2">
						            <hr><br/>
						        </alepo-core:div>
						    </alepo-core:div>
						    <alepo-core:div dependson="onRemoveCommand" class="row px-4">
						        <alepo-core:div class="col-md-2 pb-2">
						            <label><alepo-core:message key="SERVICES_ON_REMOVE_COMMAND" dependson="onRemoveCommand"/></label>
						        </alepo-core:div>
						        <alepo-core:div class="col-md-10 pb-2">
						            <%for(Object object:provisioningTargetsList){
						                ProvisioningTargets provisioningTargets=(ProvisioningTargets)object;
						            %>
						            <alepo-core:div class="row">
						                <alepo-core:div class="col-md-2"><%=provisioningTargets.getProvisioningTargetName() %></alepo-core:div>
						                <alepo-core:div class="col-md-10 <%=provisioningTargets.getProvisioningTargetName() %>">
						                    <input type="hidden" name="<portlet:namespace/>onRemoveCommandInput" value="<%=provisioningTargets.getProvisioningTargetName()%>"/>
						                    <select name="removeScriptDropdown" class="form-control">
											    <option value="">Select a script</option>
											    <% 
											    List<ProvisioningScript> scriptsList = ProvisioningScriptLocalServiceUtil.getProvisioningScripts(0, ProvisioningScriptLocalServiceUtil.getProvisioningScriptsCount());
											    for(ProvisioningScript script : scriptsList) { 
											        String currentCommand = services.getRemoveCommmandByTarget(provisioningTargets.getProvisioningTargetName()).trim();
											    %>
											        <option value="<%= script.getScriptName() %>" <%= script.getScriptName().equals(currentCommand) ? "selected" : "" %>><%= script.getScriptName() %></option>
											    <% } %>
											</select>
						                </alepo-core:div>
						            </alepo-core:div>
						            <%}%>
						            <alepo-core:textarea style="display:none" maxchars="1000" name="onRemoveCommand"><%=services.getOnRemoveCommand()%></alepo-core:textarea>
						        </alepo-core:div>
						    </alepo-core:div>
						    <alepo-core:div class="row px-4">
						        <alepo-core:div class="col-md-12 pb-2">
						            <hr><br/>
						        </alepo-core:div>
						    </alepo-core:div>
						    <alepo-core:div dependson="onUpdateCommand" class="row px-4">
						        <alepo-core:div class="col-md-2 pb-2">
						            <label><alepo-core:message key="SERVICES_ON_UPDATE_COMMAND" dependson="onUpdateCommand"/></label>
						        </alepo-core:div>
						        <alepo-core:div class="col-md-10 pb-2">
						            <%for(Object object:provisioningTargetsList){
						                ProvisioningTargets provisioningTargets=(ProvisioningTargets)object;
						            %>
						            <alepo-core:div class="row">
						                <alepo-core:div class="col-md-2"><%=provisioningTargets.getProvisioningTargetName() %></alepo-core:div>
						                <alepo-core:div class="col-md-10 <%=provisioningTargets.getProvisioningTargetName() %>">
						                    <input type="hidden" name="<portlet:namespace/>onUpdateCommandInput" value="<%=provisioningTargets.getProvisioningTargetName()%>"/>
						                    <select name="updateScriptDropdown" class="form-control">
											    <option value="">Select a script</option>
											    <% 
											    List<ProvisioningScript> scriptsList = ProvisioningScriptLocalServiceUtil.getProvisioningScripts(0, ProvisioningScriptLocalServiceUtil.getProvisioningScriptsCount());
											    for(ProvisioningScript script : scriptsList) { 
											        String currentCommand = services.getUpdateCommmandByTarget(provisioningTargets.getProvisioningTargetName()).trim();
											    %>
											        <option value="<%= script.getScriptName() %>" <%= script.getScriptName().equals(currentCommand) ? "selected" : "" %>><%= script.getScriptName() %></option>
											    <% } %>
											</select>
						                </alepo-core:div>
						            </alepo-core:div>
						            <%}%>
						            <alepo-core:textarea style="display:none" maxchars="1000" name="onUpdateCommand"><%=services.getOnUpdateCommand()%></alepo-core:textarea>
						        </alepo-core:div>
						    </alepo-core:div>
						</alepo-core:div>
						
							
					<%}else{%>
				    	<div><br><label><alepo-core:message key="NO_PROVISIONING_TARGET_DEFINED"/></label><br></div>
				    <%} %>
					</div>
				</fieldset>
				<alepo-core:div class="actions alepo-card-footer mx-2">
				 <%if(request.getParameter("clone")!=null){%>
				  <alepo-core:submit  class="save-button" iconClass="fa-solid fa-clone btn-icon"  languageKey="CLONE" onclick="return clone();"/>
				 <%}else{%>
				<alepo-core:submit  class="update-button"  languageKey="UPDATE"  iconClass="fa-solid fa-floppy-disk btn-icon" onclick="return convertCommand();return validateServicesForm();" dependson="update"/>
				<alepo-core:button  class="save-button" iconClass="fa-solid fa-clone btn-icon"  languageKey="CLONE" onclick="return cloneServices();"/>
					<%} %>
				<alepo-core:button class="cancel-button" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon"  onclick="closeService()"/>
				</alepo-core:div>
			</div>
			</alepo-core:div>
		</form>
</alepo-core:div>
</div>
