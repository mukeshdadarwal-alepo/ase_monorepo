<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<%@include file="../init.jsp" %>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portlet.PortletURLFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"/>
<jsp:directive.page isELIgnored="false" />
<jsp:directive.page import="com.alepo.product.ase.model.Services"/>
<jsp:directive.page import="com.alepo.product.ase.model.InventoryType"/>
<jsp:directive.page import="com.alepo.product.ase.model.ServiceOptions"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.ProvisioningTargets"/>
<jsp:directive.page import="com.alepo.product.ase.model.InventoryRepository"/>
<jsp:directive.page import="com.alepo.product.ase.service.ServicesLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.ProvisioningTargetsLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.InventoryRepositoryLocalServiceUtil"/>
 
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
	
	String strutsPath1 = "/ase/servicescost_action";
	PortletURL servicecost_viewURL = renderResponse.createRenderURL();
	servicecost_viewURL.setParameter("struts_action", strutsPath1);
	servicecost_viewURL.setParameter("CMD", "view");
	servicecost_viewURL.setParameter("ENTITY",ServiceOptions.class.getName());
	servicecost_viewURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	servicecost_viewURL.setParameter("serviceName","serviceNameValue");
	servicecost_viewURL.setParameter("recId","serviceIndexValue");
	servicecost_viewURL.setParameter("isOptionAddEvent","1");
	
	String strutsPath2 = "/ase/services_action";
	PortletURL serviceparameterviewURL = renderResponse.createRenderURL();
	serviceparameterviewURL.setParameter("struts_action", strutsPath2);
	serviceparameterviewURL.setParameter("CMD", "viewparameter");
	serviceparameterviewURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	serviceparameterviewURL.setParameter("serviceName","serviceNameValue");
	serviceparameterviewURL.setParameter("recId","serviceIndexValue");
	serviceparameterviewURL.setParameter("isOptionAddEvent","1");
   
    PortletURL createURL = renderResponse.createActionURL();
    createURL.setParameter("struts_action", "/ase/services_action");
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
	
    renderURL.setParameter("struts_action","/ase/services_action");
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
		$(".serviceName").val($.trim($(".serviceName").val()));		
		var onAddCommand="";
		for(var i=0;i<document.getElementsByName("onAddCommandInput").length;i++){
				onAddCommand+=document.getElementsByName("onAddCommandInput")[i].value+":"+document.getElementsByName("<portlet:namespace/>onAddCommandText")[i].value+" #";
		}
		onAddCommand=onAddCommand.trim().substr(0, onAddCommand.length - 1);
		$("textarea[name='<portlet:namespace/>onAddCommand']").val(onAddCommand);
		
		var onRemoveCommand="";
		for(var i=0;i<document.getElementsByName("onRemoveCommandInput").length;i++){
				onRemoveCommand+=document.getElementsByName("onRemoveCommandInput")[i].value+":"+document.getElementsByName("<portlet:namespace/>onRemoveCommandText")[i].value+" #";
		}
		onRemoveCommand=onRemoveCommand.trim().substr(0, onRemoveCommand.length - 1);
		$("textarea[name='<portlet:namespace/>onRemoveCommand']").val(onRemoveCommand);
		
		
		var onUpdateCommand="";
		for(var i=0;i<document.getElementsByName("onUpdateCommandInput").length;i++){
				onUpdateCommand+=document.getElementsByName("onUpdateCommandInput")[i].value+":"+document.getElementsByName("<portlet:namespace/>onUpdateCommandText")[i].value+" #";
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

<body>
<fieldset>
	<form id="alepo-services-fm" name="fm" action="<%=createURL%>" method="POST">	
		<input type="hidden" name="serviceIndex" id="serviceIndex" value="" />	
		
			<legend>
				<alepo-core:message key="GENERAL_INFORMATION" />
			</legend>
			<div class="colapse-section">
				<table class="taglib-search-iterator" width="90%">
					<alepo-core:tr valign="top" dependson="serviceName">
						<alepo-core:td>
							<table class="taglib-search-iterator">
								<alepo-core:tr >
									<alepo-core:td >
										<label><alepo-core:message key="SERVICES_SERVICE_NAME"  dependson="serviceName" /></label></alepo-core:td>
									<alepo-core:td>
										<alepo-core:input name="serviceName" id="serviceName" maxchars="240" class="serviceName " style="width:138px"/>
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr >
									<alepo-core:td >
										<label><alepo-core:message key="SERVICES_DISPLAY_NAME"  dependson="serviceDisplayName" /></label></alepo-core:td>
									<alepo-core:td>
										<alepo-core:input name="serviceDisplayName" id="serviceDisplayName" maxchars="240" class="serviceDisplayName " style="width:138px"/>
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr dependson="serviceType">
									<alepo-core:td >
										<label><alepo-core:message key="SERVICES_SERVICE_TYPE"  dependson="serviceType" /></label></alepo-core:td>
									<alepo-core:td>
										<alepo-core:select name="serviceType" style="width:145px">
                                            <% for (Map.Entry<String, String> entry : serviceType.entrySet()) {
                                                JSONObject jObject = JSONFactoryUtil.createJSONObject(entry.getValue());
                                            %>
                                            <option value="<%=entry.getKey() %>" <%=entry.getKey().equals("0") ? "selected" :"" %>><%=jObject.getString("name") %></option>
                                                   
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

                                              <option value="<%=entry.getKey() %>" ><%=entry.getValue()%></option>
                                                   
                                            <%} %>
                                        </alepo-core:select>
									</alepo-core:td>
								</alepo-core:tr>
							</table>
						</alepo-core:td>
						<alepo-core:td>
							<table class="taglib-search-iterator">
								<alepo-core:tr dependson="description">	
									<alepo-core:td>
										<label><alepo-core:message key="SERVICES_DESCRITPION" dependson="description" /></label></alepo-core:td>
									<alepo-core:td style="display: inline-block; margin-right: 18em;">
										<alepo-core:textarea name="description" class="" id="description" maxchars="720" style=" width: 283px; height: 40px;"></alepo-core:textarea>
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr dependson="serviceTag">	
									<alepo-core:td>
										<label><alepo-core:message key="SERVICES_TAGS" dependson="serviceTag" /></label></alepo-core:td>
									<alepo-core:td>
										<input name="serviceTag" id="serviceTag" type="text" placeholder="Enter tags" maxchars="720" class="serviceTag " style=" width: 283px; height: 17px;">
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
										<alepo-core:tr dependson="onAddCommand" >
											<alepo-core:td>
												<label><alepo-core:message key="SERVICES_ON_ADD_COMMAND"  dependson="onAddCommand"/></label></alepo-core:td>
											<alepo-core:td>
												<%for(Object object:provisioningTargetsList){
												    ProvisioningTargets provisioningTargets=(ProvisioningTargets)object;
												%>
												<table ><alepo-core:tr>
													<alepo-core:td width="20%"><%=provisioningTargets.getProvisioningTargetName() %></alepo-core:td>
													<alepo-core:td width="80%">
														<input type="hidden" name="onAddCommandInput" value="<%=provisioningTargets.getProvisioningTargetName()%>"/> 
														<alepo-core:textarea name="onAddCommandText" size="100" style="height:20px; width:600px;"  maxchars="1000"></alepo-core:textarea>
													</alepo-core:td>
												 </alepo-core:tr>
												</table>
												<%}%>
											  <alepo-core:textarea style="display: none;" maxchars="1000" name="onAddCommand"></alepo-core:textarea>
											</alepo-core:td>
										</alepo-core:tr>
										<alepo-core:tr><alepo-core:td colspan="2"><hr></alepo-core:td> </alepo-core:tr>
										<alepo-core:tr  dependson="onRemoveCommand">
											<alepo-core:td>
												<label><alepo-core:message key="SERVICES_ON_REMOVE_COMMAND"  dependson="onRemoveCommand" /></label></alepo-core:td>
											<alepo-core:td>
												<%for(Object object:provisioningTargetsList){
												    ProvisioningTargets provisioningTargets=(ProvisioningTargets)object;
												%>
												<table ><alepo-core:tr>
													<alepo-core:td width="20%"><%=provisioningTargets.getProvisioningTargetName() %></alepo-core:td>
													<alepo-core:td width="80%">
														<input type="hidden" name="onRemoveCommandInput" value="<%=provisioningTargets.getProvisioningTargetName()%>"/>
														<alepo-core:textarea  name="onRemoveCommandText" size="100" style="height:20px; width:600px;"  maxchars="1000"></alepo-core:textarea>
													</alepo-core:td></alepo-core:tr>
												</table>
												<%}%>
												<alepo-core:textarea style="display: none;" maxchars="1000" name="onRemoveCommand"></alepo-core:textarea>
											</alepo-core:td>
										</alepo-core:tr>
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
													<alepo-core:td width="80%">
														<input type="hidden" name="onUpdateCommandInput" value="<%=provisioningTargets.getProvisioningTargetName()%>"/>
														<alepo-core:textarea name="onUpdateCommandText" size="100" style="height:20px; width:600px;"  maxchars="1000"></alepo-core:textarea>
													</alepo-core:td></alepo-core:tr>
												</table>
												<%}%>
												<alepo-core:textarea style="display: none;" maxchars="1000" name="onUpdateCommand"></alepo-core:textarea>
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
				<alepo-core:div class="actions">
					<alepo-core:submit class="save-button" languageKey="SAVE" onclick="return convertCommand();" dependson="save"/>
					<input class="reset-button" type="reset" value='<alepo-core:message key="RESET" />'>
					<alepo-core:button class="cancel-button" languageKey="CANCEL"  onclick="Close()"/>
				 </alepo-core:div>	
			</div>
	</form>
</fieldset>
</body>
</div>

