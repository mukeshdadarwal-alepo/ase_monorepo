<jsp:directive.include file="../init.jsp"/>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.liferay.portal.kernel.json.JSONObject"/>
<jsp:directive.page import="com.alepo.utils.UIHelper"/>
<jsp:directive.page import="com.alepo.utils.AjaxHelper"/>
<jsp:directive.page import="org.apache.commons.lang.StringUtils"/>
<jsp:directive.page import="com.alepo.product.ase.provisioning.helper.ProvisioningHelper"/>
<jsp:directive.page import="com.alepo.product.ase.service.ProvisioningTargetParametersLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.ProvisioningTargetParameters"/>
<jsp:directive.page import="com.alepo.product.ase.service.CustomQueryLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.ProvisioningTargetsLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.ProvisioningTargets"/>
<jsp:directive.page import="com.alepo.product.ase.service.ServiceParametersLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.ServiceParameters"/>
<jsp:directive.page import="com.liferay.portal.kernel.language.LanguageUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.Order"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="java.util.Iterator"/>
<jsp:directive.page import="java.util.Set"/>
<jsp:directive.page import="java.util.Map"/>
<jsp:directive.page import="javax.portlet.PortletRequest"/>
<jsp:directive.page import="com.liferay.portal.service.LayoutLocalServiceUtil"/>
<jsp:directive.page import="com.liferay.portlet.PortletURLImpl"/>
<jsp:directive.page import="javax.portlet.PortletURL"/>
<jsp:directive.page import="com.alepo.product.ase.model.InventoryType"/>
<jsp:directive.page import="java.util.List"/>
<jsp:directive.page import="org.apache.commons.lang.StringEscapeUtils"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.InventoryTypeLocalServiceUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<div class="content-tab">

<%
	Log logger=LogFactoryUtil.getLog("com.alepo.serviceslist_jsp");
	ServiceParameters serviceParametersEntity=new ServiceParametersImpl();
	long serviceParameterIndex=ParamUtil.getLong(request, "serviceParameterIndex", 0);
	boolean isOverrideCall=ParamUtil.getBoolean(request, "override", false);
	String[] storeValueInForEdit=null;
	JSONObject serviceParametersJSONObject=null;
	long serviceIndex=ParamUtil.getLong(request, "serviceIndex", 0);
	int serviceOptionIndex=ParamUtil.getInteger(request, "serviceOptionIndex", 0);
	logger.info("serviceOptionIndex:"+serviceOptionIndex);
	request.setAttribute("serviceIndex", serviceIndex);
	String ParameterUpdateEvent=request.getParameter("isParameterUpdateEvent");
	actionURL.setParameter("ENTITY",ServiceParameters.class.getName());
	actionURL.setParameter("struts_action", "/ase/servicesparameters_action");
	String languageKey="";
	if(serviceParameterIndex==0){
	    actionURL.setParameter("CMD", "createServiceParameter");
		actionURL.setParameter("generatePrimaryKey", String.valueOf(true));
		serviceParametersEntity.setServiceParameterIndex(0L);
		serviceParametersEntity.setDisplayType(1);
		languageKey="SAVE";
	}else if(isOverrideCall){
	    serviceParametersEntity=ServiceParametersLocalServiceUtil.getServiceParameters(serviceParameterIndex);
	    actionURL.setParameter("CMD", "createServiceParameter");
		actionURL.setParameter("generatePrimaryKey", String.valueOf(true));
		serviceParametersJSONObject=UIHelper.getJSONObject(serviceParametersEntity);
		languageKey="OVERRIDE";
	}else{
	    serviceParametersEntity=ServiceParametersLocalServiceUtil.getServiceParameters(serviceParameterIndex);
	    serviceParametersJSONObject=UIHelper.getJSONObject(serviceParametersEntity);
	    actionURL.setParameter("CMD", "updateServiceParameater");
	    languageKey="UPDATE";
	}
	request.setAttribute("languageKey",languageKey);
	request.setAttribute("serviceParametersEntity", serviceParametersEntity);
	PortletURL externalSystemList = renderResponse.createRenderURL();
	externalSystemList.setWindowState(LiferayWindowState.EXCLUSIVE);
	externalSystemList.setParameter("struts_action","/ase/servicesparameters_action");
	externalSystemList.setParameter("CMD","externalSystemList");

	String pInventoryName = "inventoryrepository_WAR_inventorymanagement5231";
	long plidInventoryVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"inventoryrepository_WAR_inventorymanagement5231");
	PortletURL inventoryListURL = new PortletURLImpl(request, pInventoryName, plidInventoryVal, PortletRequest.RENDER_PHASE);
	inventoryListURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	inventoryListURL.setParameter("struts_action","/ase/inventoryrepository_action");
	inventoryListURL.setParameter("CMD","popup");
	inventoryListURL.setParameter("serviceOptionIndex","0");
	
	String pCUGName = "cug_WAR_ratingcharging5231";
	long plidCUGVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"cug_WAR_ratingcharging5231");
	PortletURL cugListURL = new PortletURLImpl(request, pCUGName, plidCUGVal, PortletRequest.RENDER_PHASE);
	cugListURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	cugListURL.setParameter("struts_action","/ase/cug_action");
	cugListURL.setParameter("showAddButton","false");
	
	String portletPLPName = "plp_WAR_ratingcharging5231";
	long plidPLPVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"plp_WAR_ratingcharging5231");
	PortletURL plpListURL = new PortletURLImpl(request, portletPLPName, plidPLPVal, PortletRequest.RENDER_PHASE);
	plpListURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	plpListURL.setParameter("struts_action","/ase/plp_action");
	plpListURL.setParameter("showAddButton","false");
	
	Map<String, String> serviceParamDataSourceMap = ConfUtil.getInstance().getKeyValues("[ServiceParameterDatasourceEntityColumn]","admin.conf");
	Set<Map.Entry<String, String>> serviceParamDataSourceValues = serviceParamDataSourceMap.entrySet();
	Iterator<Map.Entry<String, String>> serviceParamDataSourceIterator = serviceParamDataSourceValues.iterator();
	Iterator<Map.Entry<String, String>> serviceParamDataSourceIterator1 = serviceParamDataSourceValues.iterator();
	
	logger.info("serviceParametersEntity:"+serviceParametersEntity);
	List<ServiceParameters> serviceParamList=ServiceParametersLocalServiceUtil.getOverridenServiceParamters
	        ((int)serviceIndex,serviceOptionIndex);
	Iterator<ServiceParameters> serviceParamIterator=serviceParamList.iterator();
	
	//For provisioning enhancement
	Map<Long,Map<Long,String>> targetMap=ProvisioningHelper.getProvisionigTargetParameterMapByService(serviceIndex);
	List<ProvisioningTargets> provisioningTargetsList = ProvisioningTargetsLocalServiceUtil.getActiveProvisioningTargets();
	
	PortletURL getServiceNameURL = renderResponse.createActionURL();
	getServiceNameURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	getServiceNameURL.setParameter("struts_action","/ase/servicesparameters_action");
	getServiceNameURL.setParameter("operationIdentifer","getServiceList");
	
	PortletURL getServiceParamNameURL = renderResponse.createActionURL();
	getServiceParamNameURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	getServiceParamNameURL.setParameter("struts_action","/ase/servicesparameters_action");
	getServiceParamNameURL.setParameter("operationIdentifer","getServiceParamList");
	
	PortletURL getChannelListURL = renderResponse.createRenderURL();
	getChannelListURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	getChannelListURL.setParameter("struts_action","/ase/servicesparameters_action");
	getChannelListURL.setParameter("CMD","channellist");
	
	PortletURL getPackageListURL = renderResponse.createRenderURL();
	getPackageListURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	getPackageListURL.setParameter("struts_action","/ase/servicesparameters_action");
	getPackageListURL.setParameter("CMD","packagelist");
	
	String actionLink = serviceParametersEntity.getActionLink();
	String operation1="",actionLink1="";
	if(!StringUtils.isEmpty(actionLink)){
		String[] text = actionLink.split("/");
		String actionString1 [] = text[0].split(":");		
		if(actionString1.length > 1){			
			actionLink1 = actionString1[0];
			operation1 =actionString1[1];
		}else{
			actionLink1 = actionString1[0];
			
		}
	}
	
	boolean flag=ServiceParametersLocalServiceUtil.isAnyOtherSubscriptionIdentifierAlreadyExist((int)serviceIndex, serviceOptionIndex,serviceParameterIndex);
	
%>
<script src="${pageContext.request.contextPath}/html/js/service_parameter.js?t=<%=new Date()%>"></script>
<script type="text/javascript">
var isSubscriptionIdentifierExist='<%=flag %>';
var getServiceNameURL='<%=getServiceNameURL%>';
var getServiceParamURL='<%=getServiceParamNameURL.toString()%>';
var jsonObjectStr='<%=serviceParametersJSONObject%>';
var mode='<%=languageKey%>';
var serviceParamDataSourceMap = new Map();
var serviceTransactionColumns='';
<%
while (serviceParamDataSourceIterator.hasNext())
{
	Map.Entry<String, String> serviceParamDataSourceEntry = serviceParamDataSourceIterator.next();
	%>
		serviceParamDataSourceMap.set("<%=serviceParamDataSourceEntry.getKey()%>", "<%=serviceParamDataSourceEntry.getValue()%>");
	<%
}

while(serviceParamIterator.hasNext()){
    ServiceParameters serviceParameters=serviceParamIterator.next();
    //Avoiding to add INPUTDATA of this service parameter
    if(serviceParameters.getServiceParameterIndex().longValue()!=serviceParametersEntity.getServiceParameterIndex().longValue()){
	    %>
	    serviceTransactionColumns+="@"+'<%=""+serviceParameters.getStoreValueIn()+"@ "%>';
	    <%
    }
}
%>
serviceTransactionColumns+="@";
$(document).ready(function() {
	
	jQuery("#accordion").accordion( {
		header : 'h5',
		autoHeight : false
	});
	$(".selector").accordion( {
		icons : {
			'header' : 'ui-icon-plus',
			'headerSelected' : 'ui-icon-minus'
		}
	});
	$('.portlet-msg-accordian .head').click(function() {
		$(this).next().toggle('slow');
		return false;
	}).next().hide();
	
	
	<%if(serviceParameterIndex==0){%>
		makeAjaxSubmit('alepo-serviceparameters-fm', true, true);
	<%}else{%>
		makeAjaxSubmit('alepo-serviceparameters-fm', false, true);
	<%}%>
	valueInputControlClick();
	externalProcessorChange();
	serviceListChange();
	$('#dataSourceEntity').change(function(){
		dataSourceEntityChange();
	});
	$("#dataSourceColumn").change(function (){
		dataSourceColumnChange();
	});
	serviceParamListChange();
	hidePopupList();
	hideServiceParameterList();
	hideInventoryType();
	hidePackageList();
	setValuesInUpdate(jsonObjectStr);
	updateIfServiceIdentifier();
	validateParameterName();
});

function validateParameterName(){
	jQuery.validator.addMethod("parameterName", function(value, element,regex) {			
		var filter = /^[a-zA-Z0-9_]+$/;  
		return this.optional(element) || filter.test(value); 
	}, "Invalid Parameter Name");		
	jQuery.validator.addClassRules("parameterName", {
		parameterName: true
	});
}

function updateIfServiceIdentifier(){
	$('#serviceIdentifierCheckBox').click(function(){
		if(isSubscriptionIdentifierExist!='true'){
			if($('#serviceIdentifierCheckBox').is(':checked')){
				$('#serviceIdentifier').val(true);
		  	}else{
		  		$('#serviceIdentifier').val(false);
		  	}
		}	
	});
}
function disableChange(){
	$('.alertMessage').remove();
	if(isSubscriptionIdentifierExist=='true'){
		$('#serviceIdentifierCheckBox').after('<b htmlfor="serviceIdentifierCheckBox" class="alertMessage error" style="display: inline;"><br>Subscription Identifier Already Exist In This Service.</b>');
		return false;
	}else{
		return true;
	}
}

function onSuccessExecute(data)	{	
	dataSourceEntityChange();
	if(selectedDataSourceEntity !="" && selectedDataSourceColumn!=""){
		var columnArray=serviceParamDataSourceMap.get(selectedDataSourceEntity).split(",");
		var finalStringToSet ="";
		for (var i = 0; i < columnArray.length; i++) {
			if(columnArray[i]!=selectedDataSourceColumn){
				finalStringToSet += finalStringToSet ==""?columnArray[i]:","+columnArray[i];
			}
		}			
		serviceParamDataSourceMap.remove(selectedDataSourceEntity);	
		serviceParamDataSourceMap.set(selectedDataSourceEntity,finalStringToSet);
	}
	oTableServiceParameters.fnDraw(true);
}

function openExternalPopup(){
	var externalProcessor=$('#externalProcessor').val();
	if(externalProcessor!=''){
		var url='';
		var popupWindowTitle='';
		if(externalProcessor=='listAccessprofiletemplate'){
			popupWindowTitle='Access Profile Template';
			url='<%=externalSystemList.toString()%>&operation='+externalProcessor;
		}else if(externalProcessor=='inventorylist'){
			
			popupWindowTitle='Inventory List';
			var invTypeIndex=$('#inventoryTypeIndexVal').val();
			if(invTypeIndex!='0'){
				url = '<%=inventoryListURL%>&inventoryTypeIndex='+invTypeIndex;	
			}else{ 
				alert('Please Select Inventory Type');
				return false;
			}
		}
		else if(externalProcessor=='CUGLIst'){
			popupWindowTitle='CUG List';
			url = '<%=cugListURL.toString()%>';
		}
		modalPopup(popupWindowTitle,url);	
	}else{
		 if($('#msgText').html()==null){
			 $('#externalSystemListPopupButtonDiv').append('<span id="msgText"><font color="red">Please Select Operation</font></span>');
			 $('#externalProcessor').css('border-color','red');
		 }else{
			 $('#msgText').html('<font color="red">Please Select Operation</font>');
				$('#externalProcessor').css('border-color','red');
		 }
	}
}
function openChannelList(){
	var url='';
	var popupWindowTitle='';
	var packageName=$('#alepo-serviceparameters-fm #packageName').val();
	popupWindowTitle='Items List';
	url = '<%=getChannelListURL%>&packageName='+packageName;	
	modalPopup(popupWindowTitle,url);	
}

function openPackageList(){
	var url='';
	var popupWindowTitle='';
	popupWindowTitle='Package List';
	url = '<%=getPackageListURL%>';	
	modalPopup(popupWindowTitle,url);	
}


function setActionLinkAndValdiationText(){
	$(".parameterName").val($.trim($(".parameterName").val()));	
	if($('#mandatoryValidationCheckbox').is(':checked')){
    	$('#validationText').val('required');
  	}else if($('#maskValidationCheckbox').is(':checked')){
    	$('#validationText').val('mask');
  	}else{
		$('#validationText').val('');
		var input_none =document.getElementsByName("validation")[6];
		if($('#validationRadioGroup').css('display') == 'none')
		{
			input_none.checked = true;
		}
	}	
	
	
	var actionLink1 = $('#actionLink1').val();
	
	
	if(actionLink1.length == 0 ){
		$('#actionLink').val('');
	}else if(actionLink1.length > 0){
		$('#actionLink').val(actionLink1 + ':'+ operationLink1);
	}else{
		$('#actionLink').val(actionLink1 + ':'+ operationLink1);
	}
	
	selectedDataSourceColumn = $("#dataSourceColumn").val();
  	
	selectedDataSourceEntity = $('#dataSourceEntity').val();
  	
}

</script>

<fieldset>
	<div id="accordion">
		<form id="alepo-serviceparameters-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST" >
		<h5 class="portlet-msg-accordian" ><a href="#"><alepo-core:message key="GENERAL" /></a></h5>
		<div class="ui-accordion ui-accordion-content ui-widget-content">
			<input type="hidden" name="<portlet:namespace/>serviceIndex" value="${serviceIndex}" />
			<input type="hidden" name="<portlet:namespace/>serviceParameterIndex" value="${serviceParametersEntity.serviceParameterIndex}" />
			<input type="hidden" name="<portlet:namespace/>serviceOptionIndex"	value="${serviceParametersEntity.serviceOptionIndex}" />
				<table class="taglib-search-iterator">		
					<alepo-core:tr dependson="parameterName">
							<alepo-core:td width="30%">
								<label>
									<alepo-core:message key="serviceparameters_parameterName" dependson="parameterName" />
								</label>		
							</alepo-core:td>
							<alepo-core:td width="70%">
								<alepo-core:input id="parameterName"   name="parameterName" class="parameterName" size="30" maxchars="50" value='${serviceParametersEntity.parameterName}'/>
							</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr dependson="displayOrder">
							<alepo-core:td>
								<label>
									<alepo-core:message key="serviceparameters_displayOrder" dependson="displayOrder" />
								</label>		
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:input id="displayOrder" name="displayOrder" class="digits" min="1" size="5" maxchars="30" value='${serviceParametersEntity.displayOrder}'/>
							</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr dependson="accessMode">
						<alepo-core:td><label><alepo-core:message key="serviceparameters_accessMode" dependson="accessMode"/></label></alepo-core:td>
						<alepo-core:td>
							<alepo-core:configselect name="accessMode" configGroup="ServiceParameterAccessMode"/>
						</alepo-core:td>
					</alepo-core:tr>
					
					<alepo-core:tr dependson="dataSourceEntity">
						<alepo-core:td><label><alepo-core:message key="serviceparameters_storevalueIn" dependson="dataSourceEntity"/></label></alepo-core:td>
						<alepo-core:td>
							<table>
							<alepo-core:tr>
								<alepo-core:td  style="padding-left:0px;">
									<alepo-core:select  name="dataSourceEntity" id="dataSourceEntity" class="" style="width: 209px;">
										<option value="">None</option>
										<%
										while (serviceParamDataSourceIterator1.hasNext())
										{
											Map.Entry<String, String> serviceParamDataSourceEntry = serviceParamDataSourceIterator1.next();
											%>
											<option value="<%=serviceParamDataSourceEntry.getKey()%>" ><%=serviceParamDataSourceEntry.getKey()%></option>
											<%
										}
										%>
									</alepo-core:select>
								
									<alepo-core:select	 name="dataSourceColumn" id="dataSourceColumn" class="" style="width: 180px;">
													<option value="">None</option>
									</alepo-core:select>
									<input  type="hidden" name="<portlet:namespace/>storeValueIn" id="storeValueIn" value="${serviceParametersEntity.storeValueIn}"/>
									<input  type="hidden" name="<portlet:namespace/>serviceTransactionColumn" id="serviceTransactionColumn" value="${serviceParametersEntity.serviceTransactionColumn}"/>
									</alepo-core:td>
								</alepo-core:tr>
							</table>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr dependson="valueInputControl">
						<alepo-core:td><label><alepo-core:message key="serviceparameters_valueInputControl"/></label></alepo-core:td>
						<alepo-core:td>
							<select name="<portlet:namespace/>valueInputControl" id="valueInputControl" class=""  style="width: 209px;">
								<option value="1"><alepo-core:message key="serviceparameters_valueInputControl1"/></option>	
								<option value="9"><alepo-core:message key="serviceparameters_valueInputControl9"/></option>
								<option value="11"><alepo-core:message key="serviceparameters_valueInputControl11"/></option>
								<option value="0"><alepo-core:message key="serviceparameters_valueInputControl0"/></option>	
								<option value="12"><alepo-core:message key="serviceparameters_valueInputControl12"/></option>
								<option value="2"><alepo-core:message key="serviceparameters_valueInputControl2"/></option>
								<option value="10"><alepo-core:message key="serviceparameters_valueInputControl10"/></option>
							</select>
								
							<alepo-core:select name="externalProcessor" id="externalProcessor" class=""  style="width: 180px;">
								<option value="">Select Processor</option>
									<%
										Map<String, String> externalServiceParameterOerationList = ConfUtil.getInstance()
												.getKeyValues("[ServiceParameterOperation]", "admin.conf");
										for (Object key : externalServiceParameterOerationList.keySet().toArray()) {
									%>
											<option value="<%=key.toString()%>" <%=(key.toString().equalsIgnoreCase(serviceParametersEntity.getExternalProcessor())) %> ><%=externalServiceParameterOerationList.get((String) key)%></option>
									<%
										}
									%>
							</alepo-core:select>
							<label id="packageListTD" class=""  style="width:40px;margin-top: -16px;margin-left: 398px;">
								<a href="javascript: ;;" onclick="openPackageList();">
								<alepo-core:message key="BROWSE_LIST"/>
								</a>
							</label>
						</alepo-core:td>
						
					</alepo-core:tr>
					<alepo-core:tr id="serviceParamListTR">
						<alepo-core:td>&nbsp;</alepo-core:td>
						<alepo-core:td  valign="top">
							<alepo-core:select name="associatedService" id="associatedService">
								<option value="">None</option>
							</alepo-core:select>
							<alepo-core:select name="serviceParameterList">
								<option value="">None</option>
							</alepo-core:select>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr  id="inventoryTypeIndexTR">			
						<alepo-core:td id="inventoryTypeIndexTD">
							<label>
								<alepo-core:message key="SERVICE_PARAMETER_INVENTORYTYPE"/>
							</label>
						</alepo-core:td >
						<alepo-core:td id="inventoryTypeIndexTD1">
							<select name="inventoryTypeIndex" id="inventoryTypeIndexVal" class="">
							<option value="0">None</option>
							<%List<InventoryType> inventoryTypesList = InventoryTypeLocalServiceUtil.getInventoryTypes(0, InventoryTypeLocalServiceUtil.getInventoryTypesCount());
							for(Object obj : inventoryTypesList) {
								InventoryType inventoryTypesObj = (InventoryType)obj;
								if(inventoryTypesObj.getCategory() != 7){
							%>
							<option value="<%=inventoryTypesObj.getInventoryTypeIndex() %>" 
							<%=inventoryTypesObj.getInventoryTypeIndex()==serviceParametersEntity.getInventoryTypeIndex()?"selected":""%>
							 ><%=inventoryTypesObj.getInventoryTypeName() %></option>
							<%} } %>
							</select>
						</alepo-core:td>
					</alepo-core:tr>
					
					<alepo-core:tr id="packageListTR">
						<alepo-core:td dependson="packageName">
							<label>
							<alepo-core:message key="PACKAGE_DEFAULTVALUE" /></label>
						</alepo-core:td>
						<td style="margin-left:0px;" >
							<table>
							<alepo-core:tr>
								<alepo-core:td style="padding-left:0px;">
									<input readonly id="packageName" name="packageName" class="" size="20" maxchars="50" value="${serviceParametersEntity.packageName}" />
								</alepo-core:td>
								<td class="" >
									<label id="viewItemDetails">
										<a href="javascript: ;;" onclick="openChannelList();">
										<alepo-core:message key="BROWSE_CHANNELS"/>
										</a>
									</label>
								</td>
							</alepo-core:tr>
							</table>
						</td>
						
					</alepo-core:tr>
					
					<alepo-core:tr>
						<alepo-core:td dependson="defaultValue">
							<label>
							<alepo-core:message key="serviceparameters_defaultValue" /></label>
						</alepo-core:td>

						<td style="margin-left:0px;">
							<table>
							<alepo-core:tr>
								<alepo-core:td style="padding-left:0px;">
									<alepo-core:input name="defaultValue" class="" size="14" maxchars="50" value="${serviceParametersEntity.defaultValue}" style="width: 208px;"/>
								</alepo-core:td>
								<alepo-core:td style="padding-left:0px;" id="defaultListTR">
									<div id="externalSystemListPopupButtonDiv">
									<input  type="button" name="search" id="search-button" onclick="openExternalPopup();">
									</div>
								</alepo-core:td>
							</alepo-core:tr>
							</table>
						</td>
						
					</alepo-core:tr>
	
					<alepo-core:tr>
						<alepo-core:td dependson="defaultValue">
							<label>
								<alepo-core:message key="serviceparameters_serviceIdentifier"/>
							</label>
						</alepo-core:td>
						<td style="margin-left:0px;">
										<input type="checkbox" id="serviceIdentifierCheckBox" <%=serviceParametersEntity.isServiceIdentifier()?"checked":"" %> onclick="return disableChange();" />
										<input type="hidden" id="serviceIdentifier" name="serviceIdentifier" value="<%=serviceParametersEntity.isServiceIdentifier()%>" />
						</td>
					</alepo-core:tr>
					<br/>
					<alepo-core:tr dependson="displayType">			
						<alepo-core:td  valign="top" >
							<fieldset id="displayTypeFieldSet">
								<legend><label><alepo-core:message key="serviceparameters_displayType"/></label></legend>					
								<label><alepo-core:message key="UPDATABLE_PARAM"/><input type ="radio" id="valueInputControlDisplayType1" align="bottom" name="displayType" checked='checked' value ="1" class=""/></label>				
								<label><alepo-core:message key="ADMIN_UPDATABLE_PARAM"/><input type ="radio" id="valueInputControlDisplayType2" align="bottom" name="displayType" value="2" class=""/></label>					
								<label><alepo-core:message key="READONLY_PARAM"/><input type ="radio" id="valueInputControlDisplayType3"  align="bottom" name="displayType" value="3" class=""/></label>
								<label><alepo-core:message key="HIDDEN_PARAM"/><input type ="radio" id="valueInputControlDisplayType4" align="bottom" name="displayType" value="4" class=""/></label>
							</fieldset> 
						</alepo-core:td>
						</alepo-core:tr>
							
						<alepo-core:tr dependson="validation">
							<alepo-core:td  valign="top" >
							<fieldset id="validationFieldset" style="margin-top: -11px;">
							<legend>
								<label><alepo-core:message key="SERVICE_PARAMETER_INPUTCONTROL_VALIDATION"/></label></legend> 
								<span id="mandatoryValidation">					
								<label><alepo-core:message key="SERVICE_PARAMETER_MANDATORY"/><input type="checkbox" name="validation" value="required"  align="bottom"  id="mandatoryValidationCheckbox" "   
								<%=serviceParametersEntity.getValidation().contains("required") ? "checked" : ""%>/></label>
								</span>
								<span id="maskValidation">					
								<label><alepo-core:message key="SERVICE_PARAMETER_MASKING"/><input type="checkbox" name="validation" value="mask" align="bottom"  id="maskValidationCheckbox"   
								<%=serviceParametersEntity.getValidation().contains("mask") ? "checked" : ""%> /></label>
								<input type="hidden"  id="validationText" value="<%=serviceParametersEntity.getValidation()%>">
								</span>
								
								<div id="validationRadioGroup"><hr>						
									<label><alepo-core:message key="SERVICE_PARAMETER_EMAIL"/><input type ="radio" value="email" align="bottom" name="validation" class=""  
									<%=serviceParametersEntity.getValidation().contains("email") ? "checked" : ""%>/></label>						
									<label><alepo-core:message key="SERVICE_PARAMETER_NUMERIC"/><input type ="radio"   value="digits" align="bottom" name="validation" class=""  
									<%=serviceParametersEntity.getValidation().contains("digits") ? "checked" : ""%> /></label>					
									<label><alepo-core:message key="SERVICE_PARAMETER_IPV4"/><input type ="radio" value="ipv4" align="bottom" name="validation" class=""   
									<%=serviceParametersEntity.getValidation().contains("ipv4") ? "checked" : ""%>/></label>						
									<label><alepo-core:message key="SERVICE_PARAMETER_IPV6"/><input type ="radio" value="ipv6" align="bottom" name="validation" class=""   
									<%=serviceParametersEntity.getValidation().contains("ipv6") ? "checked" : ""%>/></label>
									<label><alepo-core:message key="None"/><input type ="radio" value="" align="bottom" name="validation" class=""  
									<%=(!serviceParametersEntity.getValidation().trim().contains("email") &&
									        !serviceParametersEntity.getValidation().trim().contains("digits") &&
									        !serviceParametersEntity.getValidation().trim().contains("ipv4") &&
									        !serviceParametersEntity.getValidation().trim().contains("ipv6") ) ? "checked" : ""%>/></label>
								</div>
								<br>
						
								  <alepo-core:tr>
											 <alepo-core:td  > 
											   <div  class="serviceparameters-fm-regex" >
												<label><alepo-core:message key="SERVICE_PARAMETER_REGEX"/>
									
												<input type="text"  name="regex"  id="regex" size="10" value="<%=serviceParametersEntity.getRegex()%>"></label>
											   </div>
									   </alepo-core:td >
								 </alepo-core:tr> 
							
								</fieldset> 
							</alepo-core:td>
						</alepo-core:tr>
				</table>
					<br/>
				<table class="taglib-search-iterator">	
					<alepo-core:tr>
					<alepo-core:td  id="defaultValueTD" valign="top" >
							<table>
								<alepo-core:tr>
									<alepo-core:td >
										<fieldset>
											<legend>Parameter update operation</legend>
											<table>
												<alepo-core:tr>
													<alepo-core:td dependson="actionLink1">
														<b>
															<alepo-core:message key="SERVICE_PARAMETER_ACTIONLINK" />
														</b><liferay-ui:icon-help message="actionLink-help" />&nbsp;
														<input type=hidden name="actionLink" id="actionLink" value="${serviceParametersEntity.actionLink}">
														<alepo-core:input name="actionLink1" id="actionLink1" class="" style="width:141px;"   size="10" maxchars="30" value="<%=actionLink1%>"/>
													</alepo-core:td>
												</alepo-core:tr>
											</table>
										</fieldset>
									</alepo-core:td>
								</alepo-core:tr>
							</table>	
						</alepo-core:td>			
					</alepo-core:tr>
				</table>
			</div>
			<h5 class="portlet-msg-accordian" ><a href="#"><alepo-core:message key="SERVICE_PARAMETER_ADVANCEDOPTIONS" /></a></h5>
			<div class="ui-accordion ui-accordion-content ui-widget-content">
				<%if(provisioningTargetsList.size()>0){ %>
					<table class="taglib-search-iterator">
						<%for(ProvisioningTargets provTargets:provisioningTargetsList){
							Map<Long, String> finalTargetParamMap = targetMap.get(provTargets.getProvisioningTargetIndex());
						%>
						<alepo-core:tr dependson="provisioningTargetIndex">
							<alepo-core:td width="30%" align="center">
								<label><%=provTargets.getProvisioningTargetName()%> </label>
							</alepo-core:td>
							<alepo-core:td width="70%">
								<input type="hidden" name="provisioningTargetName"
									value="<%=provTargets.getProvisioningTargetName()%>" />
								<select id="<%=provTargets.getProvisioningTargetName()%>"
									name="<portlet:namespace/>targetParameterIndex"
									style="width: 145px; margin-right: 120px;">
									<option value="">None</option>
									<%
										ParameterMapping parameterMapping = new ParameterMappingImpl();
														try
														{
															parameterMapping = ParameterMappingLocalServiceUtil.findByProvisioningTargetAndServiceParameter(
																	provTargets.getProvisioningTargetIndex(), serviceParametersEntity.getServiceParameterIndex());
														}
														catch (Exception e)
														{
														}
														List<ProvisioningTargetParameters> targetParamList = ProvisioningTargetParametersLocalServiceUtil
																.findByProvisioningTargetIndex(provTargets.getProvisioningTargetIndex());
														for (ProvisioningTargetParameters targetParam : targetParamList)
														{
															if (!finalTargetParamMap.containsKey(targetParam.getTargetParameterIndex())
																	|| targetParam.getTargetParameterIndex() == parameterMapping.getTargetParameterIndex())
															{
															%>
															<option value="<%=targetParam.getTargetParameterIndex()%>"
																<%=(targetParam.getTargetParameterIndex() == parameterMapping.getTargetParameterIndex() ? "selected" : "")%>><%=targetParam.getTargetParameterName()%>
															</option>
															<%
															}
														}
									%>
								</select>
							</alepo-core:td>
							<alepo-core:td>
								<input type="hidden" name="provisioningTargetIndex"
									value="<%=provTargets.getProvisioningTargetIndex()%>" />
							</alepo-core:td>
						</alepo-core:tr>
				<%
					} %>
					</table>
					<%}else{%>
						<div><br><label><alepo-core:message key="NO_PROVISIONING_TARGET_DEFINED"/></label><br></div>
					<%} %>
					
			<hr/>
			<br/>
			</div>
			<alepo-core:div class="actions">
			<%if(serviceParameterIndex==0){ %>
				<alepo-core:submit class="save-button" id="save-button" languageKey="${languageKey}" onclick="setActionLinkAndValdiationText();" dependson="saveServiceParameter"/>
				<input type="reset" class="reset-button" value="<alepo-core:message key="RESET"/>">
			<%}else{ %>
				<alepo-core:submit class="save-button" id="save-button" languageKey="${languageKey}" onclick="setActionLinkAndValdiationText();" dependson="updateServiceParameter"/>
			<%} %>
				<alepo-core:button class="cancel-button" languageKey="CANCEL"  onclick="Liferay.Popup.close(this);"/>
			</alepo-core:div>
			
		</form>
	</div>
</fieldset>