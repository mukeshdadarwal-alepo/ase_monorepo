<%@page import="org.json.JSONObject"%>
<jsp:directive.page import="com.alepo.product.ase.service.ProvisioningTargetsLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.ProvisioningTargets"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="javax.portlet.PortletURL"/>
<jsp:directive.page import="com.alepo.product.ase.model.Services"/>
<jsp:directive.page import="com.alepo.product.ase.service.ServicesLocalServiceUtil"/>
<jsp:directive.page isELIgnored="false" />

<%@ include file="../init.jsp"%>
<div class="content-tab">
<%
   
    String mode = request.getParameter("CMD");   
    String recId = request.getParameter("recId");
   
    Services entityImpl = ServicesLocalServiceUtil.getServices(Long.valueOf(recId)); 
    
    PortletURL updateURL = renderResponse.createActionURL();
    updateURL.setParameter("struts_action", "/ase/services_action");
    updateURL.setParameter("CMD","updateServiceDefinition");
    updateURL.setParameter("recId",recId);
    updateURL.setParameter("ENTITY",Services.class.getName());
    
	PortletURL cloneURL = renderResponse.createActionURL();
	cloneURL.setParameter("struts_action", "/ase/services_action");
    cloneURL.setParameter("CMD","cloneServiceDefinition");
	cloneURL.setParameter("clone","cloned");
    cloneURL.setParameter("recId",recId);
    cloneURL.setParameter("ENTITY",Services.class.getName());
	
  
	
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

<%@page	import="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"%>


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
	    $(".serviceName").val($.trim($(".serviceName").val()));	
		var onAddCommand="";
		for(var i=0;i<document.getElementsByName("<portlet:namespace/>onAddCommandInput").length;i++){
				onAddCommand+=document.getElementsByName("<portlet:namespace/>onAddCommandInput")[i].value+":"+document.getElementsByName("<portlet:namespace/>onAddCommandText")[i].value+" #";
		}
		onAddCommand=onAddCommand.trim().substr(0, onAddCommand.length - 1);
		$("textarea[name='<portlet:namespace/>onAddCommand']").val(onAddCommand);
		
		var onRemoveCommand="";
		for(var i=0;i<document.getElementsByName("<portlet:namespace/>onRemoveCommandInput").length;i++){
				onRemoveCommand+=document.getElementsByName("<portlet:namespace/>onRemoveCommandInput")[i].value+":"+document.getElementsByName("<portlet:namespace/>onRemoveCommandText")[i].value+" #";
		}
		onRemoveCommand=onRemoveCommand.trim().substr(0, onRemoveCommand.length - 1);
		$("textarea[name='<portlet:namespace/>onRemoveCommand']").val(onRemoveCommand);
		
		var onUpdateCommand="";
		for(var i=0;i<document.getElementsByName("<portlet:namespace/>onUpdateCommandInput").length;i++){
				onUpdateCommand+=document.getElementsByName("<portlet:namespace/>onUpdateCommandInput")[i].value+":"+document.getElementsByName("<portlet:namespace/>onUpdateCommandText")[i].value+" #";
		}
		onUpdateCommand=onUpdateCommand.trim().substr(0, onUpdateCommand.length - 1);
		$("textarea[name='<portlet:namespace/>onUpdateCommand']").val(onUpdateCommand);
		
		if($(".serviceDisplayName").val() == "" || $(".serviceDisplayName").val() == null){
			$(".serviceDisplayName").val($(".serviceName").val());
		}
		
		return true;
	}
	
</script>
<body>
<fieldset>
	<form id="alepo-services-fm" name="<portlet:namespace/>fm"
		action="<%=(request.getParameter("clone")!=null)?cloneURL:updateURL%>" method="POST">
		<input type="hidden" name="<portlet:namespace/>serviceIndex" value="<%=recId %>" />
			<legend>
				<alepo-core:message key="GENERAL_INFORMATION" />
			</legend>
			<div class="colapse-section">
				<table class="taglib-search-iterator" width="90%">
					<alepo-core:tr valign="top">
						<alepo-core:td>
							<table class="taglib-search-iterator">
								<alepo-core:tr dependson="serviceName">
									<alepo-core:td>
										<label style="padding-right:1px;"><alepo-core:message key="SERVICES_SERVICE_NAME" dependson="serviceName"/></label></alepo-core:td>
									<alepo-core:td>
										<alepo-core:input name="serviceName" maxchars="240" id="servicename" class="serviceName" value="<%=entityImpl.getServiceName() %>" style="width:137px"/>
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr >
									<alepo-core:td >
										<label><alepo-core:message key="SERVICES_DISPLAY_NAME"  dependson="serviceDisplayName" /></label></alepo-core:td>
									<alepo-core:td>
										<alepo-core:input name="serviceDisplayName" id="serviceDisplayName" maxchars="240" class="serviceDisplayName "value="<%=entityImpl.getServiceDisplayName() %>" style="width:138px"/>
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr >
									<alepo-core:td >
										<label><alepo-core:message key="SERVICES_SERVICE_TYPE"  dependson="serviceType" /></label></alepo-core:td>
									<alepo-core:td>
										<alepo-core:select name="serviceType" style="width:145px">  
                                            <% for (Map.Entry<String, String> entry : serviceType.entrySet()) {
                                                JSONObject    jObject = new JSONObject(entry.getValue());  
                                            %>
                                            <option value="<%=entry.getKey() %>" <%=entry.getKey().equals(String.valueOf(services.getServiceType())) ? "selected" :"" %>><%=jObject.get("name") %></option>
                                                   
                                            <%} %>
                                        </alepo-core:select>
									</alepo-core:td>
								</alepo-core:tr>
							<alepo-core:tr dependson="subscriptionType">
									<alepo-core:td >
										<label><alepo-core:message key="SERVICES_SUBSCRIPTION_TYPE"  dependson="subscriptionType" /></label></alepo-core:td>
									<alepo-core:td>
										<alepo-core:select name="subscriptionType" style="width:145px">
										     <option value=" " >None</option>	
										   <% for (Map.Entry<String, String> entry : subscriptionType.entrySet()) {%>

                                              <option value="<%=entry.getKey() %>" <%=entry.getKey().equals(String.valueOf(services.getSubscriptionType())) ? "selected" :"" %> ><%=entry.getValue()%></option>
                                                   
                                            <%} %>
                                        </alepo-core:select>
									</alepo-core:td>
							</alepo-core:tr>
							</table>
						</alepo-core:td>
						<alepo-core:td>
							<table class="taglib-search-iterator">								
								<alepo-core:tr dependson="description" >
									<alepo-core:td>
										<label><alepo-core:message key="SERVICES_DESCRITPION" dependson="description"/></label></alepo-core:td>
									<alepo-core:td style="display: inline-block; margin-right: 17em;">
										<alepo-core:textarea name="description"  style="width: 283px; height: 40px;" class=""
											 maxchars="720"><%=entityImpl.getDescription() %></alepo-core:textarea>
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr dependson="serviceTag">	
									<alepo-core:td>
										<label><alepo-core:message key="SERVICES_TAGS" dependson="serviceTag" /></label></alepo-core:td>
									<alepo-core:td>
										<input name="serviceTag" id="serviceTag" type="text" placeholder="Enter tags" maxchars="720" class="serviceTag " style=" width: 283px; height: 17px;" value="${tags}">
									</alepo-core:td>
								</alepo-core:tr>
							</table>
						</alepo-core:td>
					</alepo-core:tr>
				</table>

					<legend>
						<alepo-core:message key="SERVICES_PROVISIONING" />
					</legend>
					<div class="colapse-section">
					<%if(provisioningTargetsList.size()>0){ %>
						<table class="taglib-search-iterator" width="90%">
							<alepo-core:tr valign="top">
								<alepo-core:td>
									<table class="taglib-search-iterator">
										<alepo-core:tr dependson="onAddCommand">
											<alepo-core:td>
												<label><alepo-core:message key="SERVICES_ON_ADD_COMMAND" dependson="onAddCommand" /></label></alepo-core:td>
											<alepo-core:td>
												<%for(Object object:provisioningTargetsList){
												    ProvisioningTargets provisioningTargets=(ProvisioningTargets)object;
												%>
												<table ><alepo-core:tr>
													<alepo-core:td width="20%"><%=provisioningTargets.getProvisioningTargetName() %></alepo-core:td>
													<alepo-core:td width="80%" class="<%=provisioningTargets.getProvisioningTargetName() %>">
														<input type="hidden" name="<portlet:namespace/>onAddCommandInput" value="<%=provisioningTargets.getProvisioningTargetName()%>"/> 
														<alepo-core:textarea name="onAddCommandText" style="height:20px; width:600px;"
														size="100"  maxchars="1000"><%=services.getAddCommmandByTarget(provisioningTargets.getProvisioningTargetName()) %> </alepo-core:textarea>
													</alepo-core:td>
													</alepo-core:tr>
												</table>
												<%}%>
												<textarea style="display:none" maxchars="1000" name="<portlet:namespace/>onAddCommand"><%=services.getOnAddCommand()%></textarea>
											</alepo-core:td>
										</alepo-core:tr>
										<alepo-core:tr><alepo-core:td colspan="2"><hr></alepo-core:td></alepo-core:tr>
										<alepo-core:tr dependson="onRemoveCommand">
											<alepo-core:td>
												<label><alepo-core:message key="SERVICES_ON_REMOVE_COMMAND" dependson="onRemoveCommand"/></label></alepo-core:td>
											<alepo-core:td>
												<%for(Object object:provisioningTargetsList){
												    ProvisioningTargets provisioningTargets=(ProvisioningTargets)object;
												%>
												<table ><alepo-core:tr>
													<alepo-core:td width="20%"><%=provisioningTargets.getProvisioningTargetName() %></alepo-core:td>
													<alepo-core:td width="80%" class="<%=provisioningTargets.getProvisioningTargetName() %>">
														<input type="hidden" name="<portlet:namespace/>onRemoveCommandInput" value="<%=provisioningTargets.getProvisioningTargetName()%>"/>
														<alepo-core:textarea
															name="onRemoveCommandText" size="100" style="height:20px; width:600px;" 
															 maxchars="1000"><%=services.getRemoveCommmandByTarget(provisioningTargets.getProvisioningTargetName()) %></alepo-core:textarea>
													</alepo-core:td></alepo-core:tr>
												</table>
												<%}%>
												<alepo-core:textarea style="display:none" maxchars="1000" name="onRemoveCommand"><%=services.getOnRemoveCommand()%></alepo-core:textarea>
											</alepo-core:td>
										</alepo-core:tr >
										<alepo-core:tr><alepo-core:td colspan="2"><hr></alepo-core:td> </alepo-core:tr>
										<alepo-core:tr dependson="onUpdateCommand">
											<alepo-core:td>
												<label><alepo-core:message key="SERVICES_ON_UPDATE_COMMAND" dependson="onUpdateCommand"/></label></alepo-core:td>
											<alepo-core:td>
												<%for(Object object:provisioningTargetsList){
												    ProvisioningTargets provisioningTargets=(ProvisioningTargets)object;
												%>
												<table ><alepo-core:tr>
													<alepo-core:td width="20%"><%=provisioningTargets.getProvisioningTargetName() %></alepo-core:td>
													<alepo-core:td width="80%" class="<%=provisioningTargets.getProvisioningTargetName() %>">
														<input type="hidden" name="<portlet:namespace/>onUpdateCommandInput" value="<%=provisioningTargets.getProvisioningTargetName()%>"/>
														<alepo-core:textarea
															name="onUpdateCommandText" size="100" style="height:20px; width:600px;"
															 maxchars="1000"><%=services.getUpdateCommmandByTarget(provisioningTargets.getProvisioningTargetName()) %> </alepo-core:textarea>
													</alepo-core:td></alepo-core:tr>
												</table>
												<%}%>
												<alepo-core:textarea style="display:none" maxchars="1000" name="onUpdateCommand"><%=services.getOnUpdateCommand()%></alepo-core:textarea>
											</alepo-core:td>
										</alepo-core:tr>
									</table>
								</alepo-core:td>
							</alepo-core:tr>
						</table>
					<%}else{%>
				    	<div><br><label><alepo-core:message key="NO_PROVISIONING_TARGET_DEFINED"/></label><br></div>
				    <%} %>
					</div>
			
				<br />
				<div class="actions">
				 <%if(request.getParameter("clone")!=null){%>
				  <alepo-core:submit  class="save-button"  languageKey="CLONE" onclick="return cloneTheService()"/>
				  <input class="reset-button" type="reset" value="<alepo-core:message key="RESET" />" />
				 <%}else{%>
				<alepo-core:submit  class="update-button"  languageKey="UPDATE"  onclick="return convertCommand();return validateServicesForm();" dependson="update"/>
					<%} %>
				<alepo-core:button class="cancel-button" languageKey="CANCEL"  onclick="closeService()"/>
				</div>
			</div>
		</form>
</fieldset>
	</div>
</body>



