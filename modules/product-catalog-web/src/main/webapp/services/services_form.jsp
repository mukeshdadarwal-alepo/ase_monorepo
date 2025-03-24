<%@include file="../init.jsp" %>
<%@page import="com.alepo.se.crm.provisioning.model.ProvisioningTargets" %>
<%@page import="com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil" %>
<%@page import="com.alepo.se.crm.provisioning.model.ProvisioningScript" %>
<%@page import="com.alepo.se.crm.provisioning.service.ProvisioningScriptLocalServiceUtil" %>

<div class="content-tab">
<%
	Services services = null;
	long serviceIndex = 0;
	String serviceName = "";
	String onAddCommand = "";
	String onRemoveCommand = "";
	String onUnSuspendCommand = "";
	String onUpdateCommand = "";
	String onSuspendCommand = "";
	String description = "";
	String readonly = "";
	
	PortletURL servicecost_viewURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	servicecost_viewURL.setParameter("mvcPath", "/serviceOptions/servicescost_list.jsp");
	servicecost_viewURL.setParameter("CMD", "view");
	servicecost_viewURL.setParameter("ENTITY",ServiceOptions.class.getName());
	servicecost_viewURL.setWindowState(LiferayWindowState.POP_UP);
	servicecost_viewURL.setParameter("serviceName","serviceNameValue");
	servicecost_viewURL.setParameter("recId","serviceIndexValue");
	servicecost_viewURL.setParameter("isOptionAddEvent","1");
	
	PortletURL serviceparameterviewURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	serviceparameterviewURL.setParameter("mvcPath", "/serviceparameters/serviceparameters_list.jsp");
	serviceparameterviewURL.setParameter("CMD", "viewparameter");
	serviceparameterviewURL.setWindowState(LiferayWindowState.POP_UP);
	serviceparameterviewURL.setParameter("serviceName","serviceNameValue");
	serviceparameterviewURL.setParameter("recId","serviceIndexValue");
	serviceparameterviewURL.setParameter("isOptionAddEvent","1");
   
    PortletURL createURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    createURL.setParameter("CMD", "createServiceDefinition");
    createURL.setParameter("ENTITY",Services.class.getName());
    createURL.setParameter("generatePrimaryKey", String.valueOf(true));
    
    String mode= request.getParameter("CMD");
    
	if (mode.equals("clone"))
    {
		readonly = "readonly=\"readonly\"";
		String recId = (String) request.getParameter("recId");
		
		String[] pks =  recId.split(",",-1);
		serviceIndex = Long.parseLong(pks[0]);
		serviceName = pks[0];
		services = ServicesLocalServiceUtil.getServices(serviceIndex);
		serviceName = services.getServiceName();
		onAddCommand = services.getOnAddCommand();
		description = services.getDescription();
		onRemoveCommand = services.getOnRemoveCommand();
		onUpdateCommand = services.getOnUpdateCommand();
		if (mode.equals("clone"))
		{
			actionURL.setParameter("CMD","process");
		}
    	actionURL.setParameter("recId", recId);
    }
	
	List<ProvisioningTargets> provisioningTargetsList = ProvisioningTargetsLocalServiceUtil.getActiveProvisioningTargets();
	Map<String, String> serviceType = ConfUtil.getInstance().getKeyValues("[serviceType]", "Message.properties");
    Map<String, String> subscriptionType = ConfUtil.getInstance().getKeyValues("[SubscriptionTypes]", "Message.properties");
    request.setAttribute("serviceType", serviceType);
%>

<script type="text/javascript">
	function onSuccessExecute(data)	
	{
		if(data.statusCode == 0) 
		{	
			$('#serviceName').html($("[name='<portlet:namespace/>serviceName']").val());	
			$('#serviceIndex').val(data.entity.ServiceIndex);
			$('#serviceNameForOption').html($("[name='serviceName']").val());	
			$('#serviceIndexForOption').val(data.entity.ServiceIndex);				
			$('#showHideParamsList').show();
			$('#showHideServiceOPtion').show();
			serName=data.entity.ServiceName;
		    serIndex=data.entity.ServiceIndex;
			var servicecostviewURL="<%=servicecost_viewURL%>";
			servicecostviewURL=servicecostviewURL.replace("serviceNameValue",serName);
			servicecostviewURL=servicecostviewURL.replace("serviceIndexValue",serIndex);	
			var serviceparameterviewURL="<%=serviceparameterviewURL%>";
			serviceparameterviewURL=serviceparameterviewURL.replace("serviceNameValue",serName);
			serviceparameterviewURL=serviceparameterviewURL.replace("serviceIndexValue",serIndex);
			$("#servicetabs-1").html();
			$(".tabs li").show();
			$('#servicetab').html('Service: '+serName);
			$('#servicetabs-2').attr("href",servicecostviewURL);
			$('#servicetabs-3').attr("href",serviceparameterviewURL);
			loadTabs("servicetabs");
		}
		else
		{
			$('#showHideParamsList').hide();
			$('#showHideServiceOPtion').hide();
			$("servicetabs-2").hide();
			
		}
	}	

	jQuery(document).ready(function() 
	{ 
		makeAjaxSubmit('alepo-services-fm', false, true);
		$.validator.addMethod("serviceName", function(value, element) 
		{
			var patt1 = /_/g;
			return this.optional(element) || (!value.match(patt1));				
	 	}, "<br />Underscore not alllowed!");
		jQuery.validator.addClassRules("serviceName", 
		{
			serviceName: true
		});
    });
		
    function convertCommand()
	{
		checkUserLoggedStatus(); //checking login status before proceeding
		$(".serviceName").val($.trim($(".serviceName").val()));		
		
		var onAddCommand="";
		for(var i=0;i<document.getElementsByName("onAddCommandInput").length;i++){
			var dropdownValue = document.getElementsByName("scriptDropdown")[i].value;
			onAddCommand+=document.getElementsByName("onAddCommandInput")[i].value+":" + dropdownValue + " #";
		}
		onAddCommand=onAddCommand.trim().substr(0, onAddCommand.length - 1);
		$("textarea[name='<portlet:namespace/>onAddCommand']").val(onAddCommand);
		
		var onRemoveCommand="";
		for(var i=0;i<document.getElementsByName("onRemoveCommandInput").length;i++){
			var dropdownValue = document.getElementsByName("removeScriptDropdown")[i] ? document.getElementsByName("removeScriptDropdown")[i].value : "";
			onRemoveCommand+=document.getElementsByName("onRemoveCommandInput")[i].value+":" + dropdownValue + " #";
		}
		onRemoveCommand=onRemoveCommand.trim().substr(0, onRemoveCommand.length - 1);
		$("textarea[name='<portlet:namespace/>onRemoveCommand']").val(onRemoveCommand);
		
		var onUpdateCommand="";
		for(var i=0;i<document.getElementsByName("onUpdateCommandInput").length;i++){
			var dropdownValue = document.getElementsByName("updateScriptDropdown")[i] ? document.getElementsByName("updateScriptDropdown")[i].value : "";
			onUpdateCommand+=document.getElementsByName("onUpdateCommandInput")[i].value+":" + dropdownValue + " #";
		}
		onUpdateCommand=onUpdateCommand.trim().substr(0, onUpdateCommand.length - 1);
		$("textarea[name='<portlet:namespace/>onUpdateCommand']").val(onUpdateCommand);
		
		if($(".serviceDisplayName").val() == "" || $(".serviceDisplayName").val() == null){
			$(".serviceDisplayName").val($(".serviceName").val());
		}
		
		return true;
	}

    function Close()
   	{
		location.href="<%=renderURL.toString()%>";
   	}
</script>
<alepo-core:div class="card">
	<form id="alepo-services-fm" name="fm" action="<%=createURL%>" method="POST">	
		<input type="hidden" name="serviceIndex" id="serviceIndex" value="" />	
		<h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="GENERAL_INFORMATION"/></h4>
			<alepo-core:div class="alepo-card-body border-bottom card-border-color">
			<div class="colapse-section">
					<alepo-core:div class="row px-4 taglib-search-iterator" >
					        <alepo-core:div class="col-md-6 pb-2" dependson="serviceName">
					            <alepo-core:div class="row">
					                    <label><alepo-core:message key="SERVICES_SERVICE_NAME" dependson="serviceName" /></label>
					            </alepo-core:div>
					            <alepo-core:div class="row">
					                    <alepo-core:input name="serviceName" id="serviceName" maxchars="240" class="serviceName" />
					            </alepo-core:div>
					        </alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2" >
									<alepo-core:div class="row">
										<label><alepo-core:message key="SERVICES_DISPLAY_NAME"  dependson="serviceDisplayName" /></label></alepo-core:div>
									<alepo-core:div class="row">
										<alepo-core:input name="serviceDisplayName" id="serviceDisplayName" maxchars="240" class="serviceDisplayName " />
									</alepo-core:div>
								</alepo-core:div>
					        <alepo-core:div class="col-md-6 pb-2" dependson="description">
					            <alepo-core:div class="row">
					                    <label><alepo-core:message key="SERVICES_DESCRITPION" dependson="description" /></label>
					            </alepo-core:div>
					            <alepo-core:div class="row">
					                    <alepo-core:textarea name="description" class="" id="description" maxchars="720" ></alepo-core:textarea>
					            </alepo-core:div>
					        </alepo-core:div>
					        <alepo-core:div class="col-md-6 pb-2"  dependson="serviceType">
					            <alepo-core:div class="row">
					                    <label><alepo-core:message key="SERVICES_SERVICE_TYPE" dependson="serviceType" /></label>
					            </alepo-core:div>
					            <alepo-core:div class="row">
					                    <alepo-core:select name="serviceType" >
					                        <% for (Map.Entry<String, String> entry : serviceType.entrySet()) {
					                            JSONObject jObject = JSONFactoryUtil.createJSONObject(entry.getValue());
					                        %>
					                        <option value="<%=entry.getKey() %>" <%=entry.getKey().equals("0") ? "selected" : "" %>><%=jObject.getString("name") %></option>
					                        <% } %>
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

                                              <option value="<%=entry.getKey() %>" ><%=entry.getValue()%></option>
                                            <%} %>
                                        </alepo-core:select>
									</alepo-core:div>
								</alepo-core:div>
					        <alepo-core:div class="col-md-6 pb-2" dependson="serviceTag">
					            <alepo-core:div class="row">
					                    <label><alepo-core:message key="SERVICES_TAGS" dependson="serviceTag" /></label>
					            </alepo-core:div>
					            <alepo-core:div class="row">
									<input name="serviceTag" id="serviceTag" type="text" placeholder="Enter tags" maxchars="720" class="serviceTag ">
					            </alepo-core:div>
					        </alepo-core:div>
					</alepo-core:div>
					<fieldset>
					<legend><label><alepo-core:message key="SERVICES_PROVISIONING" /></label></legend><br/>
					<div class="colapse-section">
					<%if(provisioningTargetsList.size()>0){ %>
						<alepo-core:div class="taglib-search-iterator">
							<alepo-core:div class="row px-4" dependson="onAddCommand">
								<alepo-core:div class="col-md-2 pb-2">
									<label><alepo-core:message key="SERVICES_ON_ADD_COMMAND" dependson="onAddCommand"/></label>
								</alepo-core:div>
									<alepo-core:div class="col-md-10 pb-2">
									    <% for (Object object : provisioningTargetsList) {
									        ProvisioningTargets provisioningTargets = (ProvisioningTargets) object;
									    %>
									    <alepo-core:div class="row">
									        <alepo-core:div class="col-md-2"><%= provisioningTargets.getProvisioningTargetName() %></alepo-core:div>
									        <alepo-core:div class="col-md-10">
									            <input type="hidden" name="onAddCommandInput" value="<%= provisioningTargets.getProvisioningTargetName() %>"/>
									            
									            <select name="scriptDropdown" class="form-control">
									                <option value="">Select a script</option>
									                <% 
									                List<ProvisioningScript> scriptsList = ProvisioningScriptLocalServiceUtil.getProvisioningScripts(0, ProvisioningScriptLocalServiceUtil.getProvisioningScriptsCount());
									                for(ProvisioningScript script : scriptsList) { 
									                %>
									                    <option value="<%= script.getScriptName() %>"><%= script.getScriptName() %></option>
									                <% } %>
									            </select>
									        </alepo-core:div>
									    </alepo-core:div>
									    <% } %>
									    <alepo-core:textarea style="display: none;" maxchars="1000" name="onAddCommand"></alepo-core:textarea>
									</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="row px-4">
								<alepo-core:div class="col-md-12">
									<hr><br/>
								</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="row px-4" dependson="onRemoveCommand">
								<alepo-core:div class="col-md-2 pb-2">
									<label><alepo-core:message key="SERVICES_ON_REMOVE_COMMAND" dependson="onRemoveCommand"/></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-10 pb-2">
									<% for (Object object : provisioningTargetsList) {
										ProvisioningTargets provisioningTargets = (ProvisioningTargets) object;
									%>
									<alepo-core:div class="row">
										<alepo-core:div class="col-md-2"><%= provisioningTargets.getProvisioningTargetName() %></alepo-core:div>
										<alepo-core:div class="col-md-10">
											<input type="hidden" name="onRemoveCommandInput" value="<%= provisioningTargets.getProvisioningTargetName() %>"/>
									        <select name="removeScriptDropdown" class="form-control">
									            <option value="">Select a script</option>
									            <% 
									            List<ProvisioningScript> scriptsList = ProvisioningScriptLocalServiceUtil.getProvisioningScripts(0, ProvisioningScriptLocalServiceUtil.getProvisioningScriptsCount());
									            for(ProvisioningScript script : scriptsList) { 
									            %>
									                <option value="<%= script.getScriptName() %>"><%= script.getScriptName() %></option>
									            <% } %>
									        </select>
										</alepo-core:div>
									</alepo-core:div>
									<% } %>
								<alepo-core:textarea style="display: none;" maxchars="1000" name="onRemoveCommand"></alepo-core:textarea>	
								</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="row px-4">
								<alepo-core:div class="col-md-12">
									<hr><br/>
								</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="row px-4" dependson="onUpdateCommand">
								<alepo-core:div class="col-md-2 pb-2">
									<label><alepo-core:message key="SERVICES_ON_UPDATE_COMMAND" dependson="onUpdateCommand"/></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-10 pb-2">
									<% for (Object object : provisioningTargetsList) {
										ProvisioningTargets provisioningTargets = (ProvisioningTargets) object;
									%>
									<alepo-core:div class="row">
										<alepo-core:div class="col-md-2"><%= provisioningTargets.getProvisioningTargetName() %></alepo-core:div>
										<alepo-core:div class="col-md-10">
											<input type="hidden" name="onUpdateCommandInput" value="<%= provisioningTargets.getProvisioningTargetName() %>"/>
											<!-- Dropdown for update command -->
									        <select name="updateScriptDropdown" class="form-control">
									            <option value="">Select a script</option>
									            <% 
									            List<ProvisioningScript> scriptsList = ProvisioningScriptLocalServiceUtil.getProvisioningScripts(0, ProvisioningScriptLocalServiceUtil.getProvisioningScriptsCount());
									            for(ProvisioningScript script : scriptsList) { 
									            %>
									                <option value="<%= script.getScriptName() %>"><%= script.getScriptName() %></option>
									            <% } %>
									        </select>
										</alepo-core:div>
									</alepo-core:div>
									<% } %>
								<alepo-core:textarea style="display: none;" maxchars="1000" name="onUpdateCommand"></alepo-core:textarea>	
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
					<%}else{%>
				    	<div><br><label><alepo-core:message key="NO_PROVISIONING_TARGET_DEFINED"/></label><br></div>
				    <%} %>
					   </div>
					   </fieldset>
				<alepo-core:div class="actions alepo-card-footer mx-2">
					<alepo-core:submit class="save-button" languageKey="SAVE" onclick="return convertCommand();" iconClass="fa-solid fa-floppy-disk btn-icon" dependson="save"/>
					<button type="reset" class="reset-button"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <alepo-core:message key="RESET"/>
					</button>
					<alepo-core:button class="cancel-button" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon"  onclick="Close()"/>
				 </alepo-core:div>	
			</div>
			</alepo-core:div>
	</form>
</alepo-core:div>
</div>