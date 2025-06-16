<jsp:directive.include file="../init.jsp"/>
<%@page import="com.alepo.se.crm.pc.model.impl.*" %>
<%@page import="com.alepo.se.crm.provisioning.model.*" %>
<%@page import="com.alepo.se.crm.inventory.model.*" %>
<%@page import="com.alepo.se.crm.provisioning.helper.ProvisioningHelper" %>
<%@page import="com.alepo.se.crm.provisioning.service.*" %>
<%@page import="com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil" %>

<div class="content-tab">

<%
	Log logger=LogFactoryUtil.getLog("com.alepo.serviceslist_jsp");
	ServiceParameters serviceParametersEntity=ServiceParametersLocalServiceUtil.createServiceParameters(0L);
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
		serviceParametersEntity.setServiceIndex((int)serviceIndex);
		serviceParametersEntity.setServiceOptionIndex(serviceOptionIndex);
		serviceParametersJSONObject=UIHelper.getJSONObject(serviceParametersEntity);
		languageKey="OVERRIDE";
	}else{
	    serviceParametersEntity=ServiceParametersLocalServiceUtil.getServiceParameters(serviceParameterIndex);
	    serviceParametersEntity.setServiceIndex((int)serviceIndex);
		serviceParametersEntity.setServiceOptionIndex(serviceOptionIndex);
	    serviceParametersJSONObject=UIHelper.getJSONObject(serviceParametersEntity);
	    actionURL.setParameter("CMD", "updateServiceParameater");
	    languageKey="UPDATE";
	}
	request.setAttribute("languageKey",languageKey);
	request.setAttribute("serviceParametersEntity", serviceParametersEntity);
	PortletURL externalSystemList = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	externalSystemList.setWindowState(LiferayWindowState.POP_UP);
	externalSystemList.setParameter("mvcPath","/serviceparameters/externalSystemList.jsp");
	externalSystemList.setParameter("CMD","externalSystemList");
	externalSystemList.setParameter("eleID","defaultValue");

	long plidInventoryVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"inventoryrepository_WAR_inventorymanagement");
	PortletURL inventoryListURL = PortletURLFactoryUtil.create(request,"inventoryrepository_WAR_inventorymanagement", plidInventoryVal, PortletRequest.RENDER_PHASE);
	inventoryListURL.setWindowState(LiferayWindowState.POP_UP);
	inventoryListURL.setParameter("mvcPath","/inventoryrepository/inventory_popup.jsp");
	inventoryListURL.setParameter("CMD","popup");
	inventoryListURL.setParameter("serviceOptionIndex","0");
	inventoryListURL.setParameter("fromServParam","true");
	
	long plidCUGVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"cug_WAR_ratingcharging");
	PortletURL cugListURL = PortletURLFactoryUtil.create(request,"cug_WAR_ratingcharging", plidCUGVal, PortletRequest.RENDER_PHASE);
	cugListURL.setWindowState(LiferayWindowState.POP_UP);
	cugListURL.setParameter("mvcPath","/cug/cug_list.jsp");
	cugListURL.setParameter("showAddButton","false");
	cugListURL.setParameter("eleID","defaultValue");
	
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
	
	PortletURL getServiceNameURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	getServiceNameURL.setWindowState(LiferayWindowState.NORMAL);
	getServiceNameURL.setParameter("operationIdentifer","getServiceList");
	
	PortletURL getServiceParamNameURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	getServiceParamNameURL.setWindowState(LiferayWindowState.NORMAL);
	getServiceParamNameURL.setParameter("operationIdentifer","getServiceParamList");
	
	PortletURL getChannelListURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	getChannelListURL.setWindowState(LiferayWindowState.POP_UP);
	getChannelListURL.setParameter("mvcPath","/serviceparameters/channelList_popup.jsp");
	getChannelListURL.setParameter("CMD","channellist");
	
	PortletURL getPackageListURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	getPackageListURL.setWindowState(LiferayWindowState.POP_UP);
	getPackageListURL.setParameter("mvcPath","/serviceparameters/packagelist_popup.jsp");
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
<script src="${pageContext.request.contextPath}/js/service_parameter.js?t=<%=new Date()%>"></script>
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
    if(serviceParameters.getServiceParameterIndex() != serviceParametersEntity.getServiceParameterIndex()){
	    %>
	    serviceTransactionColumns+="@"+'<%=""+serviceParameters.getStoreValueIn()+"@ "%>';
	    <%
    }
}
%>
serviceTransactionColumns+="@";
$(document).ready(function() {
	//$('.coolfieldset').coolfieldset({collapsed:true});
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
	//hidePackageList();
	setValuesInUpdate(jsonObjectStr);
	updateIfServiceIdentifier();
	validateParameterName();
});

function verifyPackageDisplay() {
    var packageInput = $('#packageName');
    var currentValue = packageInput.val();
    var attributeValue = packageInput.attr('value');

    // If there's a mismatch between value and attribute
    if (currentValue !== attributeValue) {
        packageInput.val(attributeValue);
        packageInput.trigger('change');
    }

    // If the input is empty but should have a value
    if (!currentValue && attributeValue) {
        packageInput.val(attributeValue);
        packageInput.trigger('change');
    }
}

// Call this after document ready
$(document).ready(function() {
    verifyPackageDisplay();

    // Watch for changes to package name
    $('#packageName').on('change', function() {
        var value = $(this).val();
        $(this).attr('value', value);
    });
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
	if(isSubscriptionIdentifierExist==='true'){
       $('#serviceIdentifierDiv').append('<label htmlfor="serviceIdentifierCheckBox" class="alertMessage error" style="display: inline;"><br>Subscription Identifier Already Exist In This Service.</label>');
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
		serviceParamDataSourceMap.delete(selectedDataSourceEntity);	
		serviceParamDataSourceMap.set(selectedDataSourceEntity,finalStringToSet);
	}
	parent.oTableServiceParameters.draw(true);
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
			if (invTypeIndex && invTypeIndex !== '0') {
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
		modalPopup(popupWindowTitle,url,'800','500','listsPopup');	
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
	modalPopup(popupWindowTitle,url,'950','650','channelPopup');
}

function openPackageList(){
	var url = '';
    var popupWindowTitle = 'Package List';
	url = '<%=getPackageListURL%>';	
	modalPopup(popupWindowTitle,url,'1200','800','packagePopup');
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
function setDefaultValue(defaultValue,eleID){
		jQuery('#'+eleID).val(defaultValue);
	}
</script>
<style>
#packageListTD{
 border-radius:30px;
 margin-top:3px;
}
</style>

<alepo-core:div class="accordion" id="alepo-serviceparameters-accordion">
   <form id="alepo-serviceparameters-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST" >
      <alepo-core:div class="card">
         <alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseOne" aria-expanded="true">
            <a class="accordion-toggle generic-text-color" data-toggle="collapse" href="#collapseOne">
               <liferay-ui:message key="GENERAL"/>
            </a>
         </alepo-core:div>
         <alepo-core:div id="collapseOne" class="collapse show" data-parent="#alepo-serviceparameters-accordion">
            <alepo-core:div class="card-body">
               <input type="hidden" name="serviceIndex" value="${serviceIndex}" />
               <input type="hidden" name="<portlet:namespace/>serviceParameterIndex" value="${serviceParametersEntity.serviceParameterIndex}" />
               <input type="hidden" name="serviceOptionIndex"	value="${serviceParametersEntity.serviceOptionIndex}" />
               <div class="taglib-search-iterator row px-4">
                  <alepo-core:div dependson="parameterName" class="col-md-6 pb-2">
                     <alepo-core:div class="row">
                        <label>
                           <alepo-core:message key="serviceparameters_parameterName" dependson="parameterName" />
                        </label>
                     </alepo-core:div>
                     <alepo-core:div class="row">
                        <alepo-core:input id="parameterName"   name="parameterName" class="parameterName" size="30" maxchars="50" value='${serviceParametersEntity.parameterName}'/>
                     </alepo-core:div>
                  </alepo-core:div>
                  <alepo-core:div dependson="displayOrder" class="col-md-6 pb-2">
                     <alepo-core:div class="row">
                        <label>
                           <alepo-core:message key="serviceparameters_displayOrder" dependson="displayOrder" />
                        </label>
                     </alepo-core:div>
                     <alepo-core:div class="row">
                        <alepo-core:input id="displayOrder" name="displayOrder" class="digits" min="1" size="5" maxchars="30" value='${serviceParametersEntity.displayOrder}'/>
                     </alepo-core:div>
                  </alepo-core:div>
                  <alepo-core:div dependson="accessMode" class="col-md-6 pb-2">
                     <alepo-core:div class="row">
                        <label>
                           <alepo-core:message key="serviceparameters_accessMode" dependson="accessMode"/>
                        </label>
                     </alepo-core:div>
                     <alepo-core:div class="row">
                        <alepo-core:configselect name="accessMode" configGroup="ServiceParameterAccessMode"/>
                     </alepo-core:div>
                  </alepo-core:div>
                  <alepo-core:div dependson="dataSourceEntity" class="col-md-6 pb-2">
                     <alepo-core:div class="row">
                        <label>
                           <alepo-core:message key="serviceparameters_storevalueIn" dependson="dataSourceEntity"/>
                        </label>
                     </alepo-core:div>
                     <alepo-core:div class="row">
                           <alepo-core:div class="col-md-6 mr-0 pl-0 pr-0">
                           <alepo-core:select  name="dataSourceEntity" id="dataSourceEntity">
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
                           </alepo-core:div>
                           <alepo-core:div class="col-md-6 pl-0 pr-4">
                             <alepo-core:select	 name="dataSourceColumn" id="dataSourceColumn">
                              <option value="">None</option>
                           </alepo-core:select>
                           </alepo-core:div>
                           <input  type="hidden" name="<portlet:namespace/>storeValueIn" id="storeValueIn" value="${serviceParametersEntity.storeValueIn}"/>
                           <input  type="hidden" name="<portlet:namespace/>serviceTransactionColumn" id="serviceTransactionColumn" value="${serviceParametersEntity.serviceTransactionColumn}"/>
                        
                     </alepo-core:div>
                  </alepo-core:div>
                  <alepo-core:div dependson="valueInputControl" class="col-md-6 pb-2">
                     <alepo-core:div class="row">
                        <label>
                           <alepo-core:message key="serviceparameters_valueInputControl"/>
                        </label>
                     </alepo-core:div>
                     <alepo-core:div class="row">
                        <select name="<portlet:namespace/>valueInputControl" id="valueInputControl">
                           <option value="1">
                              <alepo-core:message key="serviceparameters_valueInputControl1"/>
                           </option>
                           <option value="9">
                              <alepo-core:message key="serviceparameters_valueInputControl9"/>
                           </option>
                           <option value="11">
                              <alepo-core:message key="serviceparameters_valueInputControl11"/>
                           </option>
                           <option value="0">
                              <alepo-core:message key="serviceparameters_valueInputControl0"/>
                           </option>
                           <option value="12">
                              <alepo-core:message key="serviceparameters_valueInputControl12"/>
                           </option>
                           <option value="2">
                              <alepo-core:message key="serviceparameters_valueInputControl2"/>
                           </option>
                           <option value="10">
                              <alepo-core:message key="serviceparameters_valueInputControl10"/>
                           </option>
                        </select>
                        
                     </alepo-core:div>
                  </alepo-core:div>
                  <alepo-core:div class="col-md-6 pb-2" id="externalProcessorContainer" dependson="valueInputControl" style="display:none">
                        <alepo-core:div class="row">
                            <br>
                        </alepo-core:div>
                     <alepo-core:div class="row">
                    <alepo-core:select name="externalProcessor" id="externalProcessor">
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
                     <button name="search" id="packageListTD" type="button" onclick="openPackageList();" class="btn btn-outline-secondary"><i class="fa-solid fa-magnifying-glass btn-outline-icon"></i><alepo-core:message key="BROWSE_LIST"/></button>
                  </alepo-core:div>
                </alepo-core:div>
                  <alepo-core:div class="col-md-6 pb-2">
                     <alepo-core:div class="row" dependson="defaultValue">
                        <label>
                           <alepo-core:message key="serviceparameters_defaultValue" />
                        </label>
                     </alepo-core:div>
                     <alepo-core:div class="row">
                       <div class="search-input-container">
                        <input type="text" id="defaultValue" name="defaultValue" size="14" maxchars="50" value="${serviceParametersEntity.defaultValue}">
                        <div id="defaultListTR">
                            <div id="externalSystemListPopupButtonDiv">
                                <button name="search" type="button" onclick="openExternalPopup();" class="search-icon-button"><i class="fa-solid fa-magnifying-glass gray-icon"></i></button>
                            </div>
                        </div>
                        </div>
                     </alepo-core:div>
                  </alepo-core:div>
                  <alepo-core:div id="serviceParamListTR" class="col-md-6 pb-2">
                     <alepo-core:div class="row">&nbsp;</alepo-core:div>
                        <alepo-core:select name="associatedService" id="associatedService">
                           <option value="">None</option>
                        </alepo-core:select>
                        <alepo-core:select name="serviceParameterList">
                           <option value="">None</option>
                        </alepo-core:select>
                  </alepo-core:div>
                  <alepo-core:div  id="inventoryTypeIndexTR" class="col-md-6 pb-2">
                     <alepo-core:div id="inventoryTypeIndexTD" class="row">
                        <label>
                           <alepo-core:message key="SERVICE_PARAMETER_INVENTORYTYPE"/>
                        </label>
                     </alepo-core:div >
                     <alepo-core:div id="inventoryTypeIndexTD1" class="row">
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
                     </alepo-core:div>
                  </alepo-core:div>
                  <alepo-core:div id="packageListTR" class="col-md-6 pb-2">
                        <alepo-core:div dependson="packageName" class="row">
                        <label>
                           <alepo-core:message key="PACKAGE_DEFAULTVALUE" />
                        </label>
                     </alepo-core:div>
                     <alepo-core:div class="row actions">
                           <input type="text" id="packageName" name="packageName" class="form-control" size="20" maxchars="50" value="${serviceParametersEntity.packageName}" style="width:63%" readonly />
                            <button name="search" id="viewItemDetails" type="button" onclick="openChannelList();" class="btn btn-primary"><i class="fa-solid fa-eye btn-icon"></i><alepo-core:message key="BROWSE_CHANNELS"/></button>
                     </alepo-core:div>
                  </alepo-core:div>
                  <alepo-core:div dependson="defaultValue" class="col-md-6 pb-2">
   					<div class="row pt-4" id="serviceIdentifierDiv">
      					<input type="checkbox" id="serviceIdentifierCheckBox" <%=serviceParametersEntity.isServiceIdentifier()?"checked":"" %> onclick="return disableChange();" />
      					<input type="hidden" id="serviceIdentifier" name="serviceIdentifier" value="<%=serviceParametersEntity.isServiceIdentifier()%>" />
      					<label><alepo-core:message key="serviceparameters_serviceIdentifier" /></label>
   					</div>
				  </alepo-core:div>
               </div>
               <alepo-core:div class="col-md-12 pb-2" dependson="displayType">
                  <fieldset id="displayTypeFieldSet">
                     <legend>
                        <label>
                           <alepo-core:message key="serviceparameters_displayType"/>
                        </label>
                     </legend>
                     <alepo-core:div class="row px-4">
                        <alepo-core:div class="col-md-3">
                           <alepo-core:div class="row">
                              <input type ="radio" id="valueInputControlDisplayType1" name="displayType" checked='checked' value ="1" class=""/>&nbsp;&nbsp;
                              <label>
                                 <alepo-core:message key="UPDATABLE_PARAM"/>
                              </label>
                           </alepo-core:div>
                        </alepo-core:div>
                        <alepo-core:div class="col-md-3">
                           <alepo-core:div class="row">
                              <input type ="radio" id="valueInputControlDisplayType2" name="displayType" value="2" class=""/>&nbsp;&nbsp;
                              <label>
                                 <alepo-core:message key="ADMIN_UPDATABLE_PARAM"/>
                              </label>
                           </alepo-core:div>
                        </alepo-core:div>
                        <alepo-core:div class="col-md-3">
                           <alepo-core:div class="row">
                              <input type ="radio" id="valueInputControlDisplayType3"name="displayType" value="3" class=""/>&nbsp;&nbsp;
                              <label>
                                 <alepo-core:message key="READONLY_PARAM"/>
                              </label>
                           </alepo-core:div>
                        </alepo-core:div>
                        <alepo-core:div class="col-md-3">
                           <alepo-core:div class="row">
                              <input type ="radio" id="valueInputControlDisplayType4"name="displayType" value="4" class=""/>&nbsp;&nbsp;
                              <label>
                                 <alepo-core:message key="HIDDEN_PARAM"/>
                              </label>
                           </alepo-core:div>
                        </alepo-core:div>
                     </alepo-core:div>
                  </fieldset>
               </alepo-core:div>
               <alepo-core:div class="col-md-12 pb-2" dependson="validation">
                  <fieldset id="validationFieldset">
                     <legend>
                        <label>
                           <alepo-core:message key="SERVICE_PARAMETER_INPUTCONTROL_VALIDATION"/>
                        </label>
                     </legend>
                     <alepo-core:div class="row px-4">
                        <alepo-core:div class="col-md-2">
                           <alepo-core:div class="row">
                              <span id="mandatoryValidation">
                                 <input type="checkbox" value="required"  align="bottom"  id="mandatoryValidationCheckbox"   
                                    <%=serviceParametersEntity.getValidation().contains("required") ? "checked" : ""%>/>
                                 <label>
                                    <alepo-core:message key="SERVICE_PARAMETER_MANDATORY"/>
                                 </label>
                              </span>
                           </alepo-core:div>
                        </alepo-core:div>
                        <alepo-core:div class="col-md-2">
                           <alepo-core:div class="row">
                              <span id="maskValidation">
                                 <input type="checkbox" value="mask" align="bottom"  id="maskValidationCheckbox"   
                                    <%=serviceParametersEntity.getValidation().contains("mask") ? "checked" : ""%> />
                                 <label>
                                    <alepo-core:message key="SERVICE_PARAMETER_MASKING"/>
                                 </label>
                                 <input type="hidden" name="validation" id="validationText" value="<%=serviceParametersEntity.getValidation()%>">
                              </span>
                           </alepo-core:div>
                        </alepo-core:div>
                     </alepo-core:div>
                     <div id="validationRadioGroup">
                        <br/>	
                        <alepo-core:div class="row px-4">
                           <alepo-core:div class="col-md-2">
                              <alepo-core:div class="row">
                                 <input type ="radio" value="email" align="bottom" name="validation" class=""  
                                    <%=serviceParametersEntity.getValidation().contains("email") ? "checked" : ""%>/>&nbsp;&nbsp;
                                 <label>
                                    <alepo-core:message key="SERVICE_PARAMETER_EMAIL"/>
                                 </label>
                              </alepo-core:div>
                           </alepo-core:div>
                           <alepo-core:div class="col-md-2">
                              <alepo-core:div class="row">
                                 <input type ="radio"   value="digits" align="bottom" name="validation" class=""  
                                    <%=serviceParametersEntity.getValidation().contains("digits") ? "checked" : ""%> />&nbsp;&nbsp;
                                 <label>
                                    <alepo-core:message key="SERVICE_PARAMETER_NUMERIC"/>
                                 </label>
                              </alepo-core:div>
                           </alepo-core:div>
                           <alepo-core:div class="col-md-2">
                              <alepo-core:div class="row">
                                 <input type ="radio" value="ipv4" align="bottom" name="validation" class=""   
                                    <%=serviceParametersEntity.getValidation().contains("ipv4") ? "checked" : ""%>/>&nbsp;&nbsp;
                                 <label>
                                    <alepo-core:message key="SERVICE_PARAMETER_IPV4"/>
                                 </label>
                              </alepo-core:div>
                           </alepo-core:div>
                           <alepo-core:div class="col-md-2">
                              <alepo-core:div class="row">
                                 <input type ="radio" value="ipv6" align="bottom" name="validation" class=""   
                                    <%=serviceParametersEntity.getValidation().contains("ipv6") ? "checked" : ""%>/>&nbsp;&nbsp;
                                 <label>
                                    <alepo-core:message key="SERVICE_PARAMETER_IPV6"/>
                                 </label>
                              </alepo-core:div>
                           </alepo-core:div>
                           <alepo-core:div class="col-md-2">
                              <alepo-core:div class="row">
                                 <input type ="radio" value="" align="bottom" name="validation" class=""  
                                    <%=(!serviceParametersEntity.getValidation().trim().contains("email") &&
                                       !serviceParametersEntity.getValidation().trim().contains("digits") &&
                                       !serviceParametersEntity.getValidation().trim().contains("ipv4") &&
                                       !serviceParametersEntity.getValidation().trim().contains("ipv6") ) ? "checked" : ""%>/>&nbsp;&nbsp;
                                 <label>
                                    <alepo-core:message key="None"/>
                                 </label>
                              </alepo-core:div>
                           </alepo-core:div>
                        </alepo-core:div>
                     </div>
                     <br>
                     <alepo-core:div class="col-md-12 pb-2">
                        <alepo-core:div class="row">
                           <label>
                              <alepo-core:message key="SERVICE_PARAMETER_REGEX"/>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                        <input type="text" name="regex" id="regex" size="10" value="<%=serviceParametersEntity.getRegex()%>"></label>
                        </alepo-core:div>
                     </alepo-core:div>
                  </fieldset>
               </alepo-core:div>
               <alepo-core:div class="col-md-12 pb-2" id="defaultValueTD" valign="top" >
                  <fieldset>
                     <legend><label><alepo-core:message key="PARAMETER_UPDATE_OPERATION" /></label></legend>
                     <alepo-core:div class="row px-4" dependson="actionLink1">
                        <b>
                           <alepo-core:message key="SERVICE_PARAMETER_ACTIONLINK" />
                        </b>
                        &nbsp;
                        <liferay-ui:icon-help message="actionLink-help" />
                        <input type=hidden name="actionLink" id="actionLink" value="${serviceParametersEntity.actionLink}">
                        <alepo-core:input name="actionLink1" id="actionLink1" class="" size="10" maxchars="30" value="<%=actionLink1%>"/>
                     </alepo-core:div>
                  </fieldset>
               </alepo-core:div>
            </alepo-core:div>
         </alepo-core:div>
      </alepo-core:div>
      <% if(GetterUtil.getBoolean(PropsUtil.get("legacy.application"), false) || GetterUtil.getBoolean(PropsUtil.get("provisioning.legacy.application"), true))
		{  %>
	      <alepo-core:div class="card" dependson="provisioningMapping">
	         <alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseTwo" aria-expanded="false">
	            <a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" href="#collapseTwo">
	               <liferay-ui:message key="SERVICE_PARAMETER_ADVANCEDOPTIONS"/>
	            </a>
	         </alepo-core:div>
	         <alepo-core:div id="collapseTwo" class="collapse" data-parent="#alepo-serviceparameters-accordion">
	            <alepo-core:div class="card-body">
				<%if(provisioningTargetsList.size()>0){ %>
					<alepo-core:div class="taglib-search-iterator">
					    <% for (ProvisioningTargets provTargets : provisioningTargetsList) {
					        Map<Long, String> finalTargetParamMap = targetMap.get(provTargets.getProvisioningTargetIndex());
					    %>
					    <alepo-core:div class="row px-4" dependson="provisioningTargetIndex">
					        <alepo-core:div class="col-md-3 pb-2">
					            <label><%= provTargets.getProvisioningTargetName() %></label>
					        </alepo-core:div>
					        <alepo-core:div class="col-md-9 pb-2">
					            <input type="hidden" name="provisioningTargetName" value="<%= provTargets.getProvisioningTargetName() %>" />
					            <select id="<%= provTargets.getProvisioningTargetName() %>"
					                name="<portlet:namespace/>targetParameterIndex" >
					                <option value="">None</option>
					                <% ParameterMapping parameterMapping = ParameterMappingLocalServiceUtil.createParameterMapping(0L);
					                    try {
					                        parameterMapping = ParameterMappingLocalServiceUtil.findByProvisioningTargetAndServiceParameter(
					                                provTargets.getProvisioningTargetIndex(), serviceParametersEntity.getServiceParameterIndex());
					                    } catch (Exception e) {}
					                    List<ProvisioningTargetParameters> targetParamList = ProvisioningTargetParametersLocalServiceUtil
					                            .findByProvisioningTargetIndex(provTargets.getProvisioningTargetIndex());
					                    for (ProvisioningTargetParameters targetParam : targetParamList) {
					                        if (!finalTargetParamMap.containsKey(targetParam.getTargetParameterIndex())
					                                || targetParam.getTargetParameterIndex() == parameterMapping.getTargetParameterIndex()) {
					                %>
					                <option value="<%= targetParam.getTargetParameterIndex() %>"
					                    <%= (targetParam.getTargetParameterIndex() == parameterMapping.getTargetParameterIndex() ? "selected" : "") %>>
					                    <%= targetParam.getTargetParameterName() %>
					                </option>
					                <%
					                            }
					                        }
					                %>
					            </select>
					        </alepo-core:div>
					        <alepo-core:div class="col-md-6 pb-2">
					            <input type="hidden" name="provisioningTargetIndex" value="<%= provTargets.getProvisioningTargetIndex() %>" />
					        </alepo-core:div>
					    </alepo-core:div>
					    <%
					        } %>
					</alepo-core:div>
					
				<%}else{%>
			    	<div><br><label><alepo-core:message key="NO_PROVISIONING_TARGET_DEFINED"/></label><br></div>
			    <%} %>
	            </alepo-core:div>
	         </alepo-core:div>
	      </alepo-core:div>
      <%} %>
      <alepo-core:div class="actions alepo-card-footer mx-2">
	<%if(serviceParameterIndex==0){ %>
		<alepo-core:submit class="save-button" id="save-button" languageKey="${languageKey}" iconClass="fa-solid fa-floppy-disk btn-icon" onclick="setActionLinkAndValdiationText();" dependson="saveServiceParameter"/>
		<button type="reset" class="reset-button">
         <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <alepo-core:message key="RESET"/>
     </button>
	<%}else{ %>
		<alepo-core:submit class="save-button" id="save-button" languageKey="${languageKey}" iconClass="fa-solid fa-floppy-disk btn-icon" onclick="setActionLinkAndValdiationText();" dependson="updateServiceParameter"/>
	<%} %>
		<alepo-core:button class="cancel-button" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon"  onclick='closePopup("serviceParamPopup");'/>
	</alepo-core:div>
	
   </form>
</alepo-core:div>