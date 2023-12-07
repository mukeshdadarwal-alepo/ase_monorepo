<jsp:directive.page import="com.alepo.product.ase.model.InventoryType"/>
<jsp:directive.page import="com.alepo.product.ase.service.ServiceParametersLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.InventoryTypeLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.ServicesLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.ServiceOptionsLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.ServiceParameters"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.HttpUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
<%@ include file="../init.jsp"%>
<jsp:include page="serviceparameters.js.jsp"></jsp:include>
<%	
	Log logger=LogFactoryUtil.getLog(ServiceParameters.class);
	String mode = request.getParameter("CMD");
	logger.info("mode service paremeter list: "+mode);
	String serviceIndex="-1",serviceName="";
	String serviceOptionIndex="-1",serviceOptionName="" ;
	String OptionAddEvent="";
	OptionAddEvent=request.getParameter("isOptionAddEvent");
		
	if(serviceOptionIndex!=null && !serviceOptionIndex.equals("-1"))
	{
		serviceOptionName=ServiceOptionsLocalServiceUtil.getServiceOptions(new Long(serviceOptionIndex)).getServiceOptionName();
	}
	if(request.getParameter("recId")!=null && !request.getParameter("recId").equals("")){
		serviceIndex= (String)request.getParameter("recId");
	}
	if(request.getParameter("serviceIndex")!=null && !request.getParameter("serviceIndex").equals("")){
		serviceIndex=(String)request.getParameter("serviceIndex");
	}
	
	
	if(serviceIndex!=null && !serviceIndex.equals("-1"))
	{
		serviceName=ServicesLocalServiceUtil.getServices(new Long(serviceIndex)).getServiceName();
	}
	logger.debug("serviceIndex+++++++++++++++++++++++++++++"+serviceIndex);
	String strutsPath = "/ase/services_action";
	
    PortletURL addParameterURL = renderResponse.createRenderURL();
    addParameterURL.setParameter("struts_action", strutsPath);
    addParameterURL.setParameter("CMD", "popup");
    addParameterURL.setParameter("ENTITY", ServiceParameters.class.getName());
    addParameterURL.setParameter("serviceIndex","SERVICE_INDEX");
    addParameterURL.setWindowState(LiferayWindowState.POP_UP);
    
    String serviceparamsStrutsPath = "/ase/servicesparameters_action";
    actionURL.setParameter("struts_action", serviceparamsStrutsPath);
	actionURL.setParameter("CMD","deleteServiceParameter");
	actionURL.setParameter("ENTITY",ServiceParameters.class.getName());
	
	PortletURL parameterupdateURL = renderResponse.createRenderURL();
	parameterupdateURL.setParameter("struts_action", "/ase/services_action");
	parameterupdateURL.setParameter("CMD", "edit");
	parameterupdateURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	ResourceURL resourceURL = renderResponse.createResourceURL();
	resourceURL.setParameter("BLOCK_MODE", "true");
	resourceURL.setParameter("appFilter", "table.serviceparameters.serviceIndex:"+request.getParameter("recId"));
	
	List<InventoryType> inventoryTypesList = InventoryTypeLocalServiceUtil.getInventoryTypes(0, InventoryTypeLocalServiceUtil.getInventoryTypesCount());
	
	List<ServiceParameters> serviceparametersList = ServiceParametersLocalServiceUtil.getServiceParameterses(0, ServiceParametersLocalServiceUtil.getServiceParametersesCount());
%>
<script type="text/javascript">
 
	

	function getUpdateUrl(serviceParameterIndex){
		var url = '<%=parameterupdateURL%>' + '&' + '<%=plns%>' + 'serviceParameterIndex='+ serviceParameterIndex+'&serviceIndex='+$("#serviceIndex").val();		
		modalPopup('<liferay-ui:message key="SERVICE_PARAMETER_UPDATE"/>', url);
	}
	


	function addServiceIndex(){
		popup('<liferay-ui:message key="SERVICE_PARAMETER_ADD"/>',"<%=addParameterURL.toString()%>".replace("SERVICE_INDEX",$("#serviceIndex").val()),850,700);
	}
	
				
	function getTable(sIndex){
		var str ="";
		str = str+"<table id='alepo-parametermapping-table-"+sIndex+"' class='display' >";
		str = str+"<thead>";
		str = str+"	<tr class='portlet-section-header results-header'>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='TARGET_SYSTEM_NAME' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='TARGET_PARAMETER_NAME' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='SERVICES_SERVICEOPTIONNAME' />";
		str = str+"</th>";
		str = str+"</tr>";
		str = str+"</tbody>";
		str = str+"</table>";
		return str;
	}
	function loadDataTable(sIndex){
		var oTableParameterMapping="";
		
		//code to start data Table
		
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableParameterMapping = jQuery('#alepo-parametermapping-table-'+sIndex+'').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
			
				aoData.push( 
						{ "name": "processorType", 	"value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
						{ "name": "queryId",		"value": "ALLPARAMETERMAPPING.QUERY"},
						{ "name" : "appFilter", 	"value": 'table.sp.serviceparameterindex:'+sIndex}
						);
				jQuery.getJSON( sSource, aoData, function (json) { 
				
					fnCallback(json);
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'rRt',
			"iDisplayLength":1000,
			"bAutoWidth": false,
			"aaSorting": [[ 0, "asc" ]],
			"aoColumnDefs": [
							{"sName" : "table.mapping.PROVISIONINGTARGETNAME", "bVisible": true, "bSortable": true ,"aTargets": [ 0 ]},
							{"sName" : "table.mapping.TARGETPARAMETERNAME", "bVisible": true, "bSortable": true ,"aTargets": [ 1 ]},
							{"sName" : "table.mapping.SERVICEOPTIONNAME", "bVisible": true, "bSortable": true ,"aTargets": [ 2 ]}
				     		]
		});
		// code end to populate dataTable
	}
	
	function details(obj,sIndex){
		var nTr = obj.parentNode.parentNode;
       if ( obj.src.match('minus') )
       {
           /* This row is already open - close it */
           obj.src = "/wintersky-theme/images/ase/plus.png";
           oTableServiceParameters.fnClose( nTr );
           var aData = oTableServiceParameters.fnGetData( nTr );
       }
       else
       {
           obj.src = "/wintersky-theme/images/ase/minus.png";
           var aData = oTableServiceParameters.fnGetData( nTr );
           oTableServiceParameters.fnOpen( nTr, getTable(sIndex), 'details' );
		   loadDataTable(sIndex);
       }
	}
</script>
<alepo-datatable:datatable tableIdentifier="oTableServiceParameters"
			datatableColumns="
	          table.serviceparameters.serviceParameterIndex,
			  serviceparameters.details,
			  table.serviceparameters.parameterName,
		      table.serviceparameters.storevalueIn,
	          table.inventoryType.inventoryTypename,
			  table.serviceparameters.defaultValue,
			  table.serviceparameters.accessMode,
			  table.serviceparameters.displayOrder,
			  table.serviceparameters.valueInputControl,
			  table.serviceparameters.displayType,
			  table.serviceparameters.validation,
			  checkbox"			  
			
			searchColumns="
	        table.serviceparameters.parameterName,
			table.serviceparameters.displayType"
			    
			queryId="serviceparameters.list"
			deleteVisible="false"
			languageKeyPrefix="serviceparameters"
			entityClass="<%=ServiceParameters.class.getName() %>"
			hidddenColumnsIndex="0,3,6,9,12"
			addVisible="false" sAjaxSource="<%=resourceURL.toString()%>">
	
	<actionHTML>
		<input type="hidden" id="serviceIndex" value="<%=serviceIndex%>"/>
		
		<alepo-core:button id="add-button" languageKey="SERVICE_PARAMETER_ADD_BUTTON" onClick="addServiceIndex()" dependson="addServiceParameter"/>
	
		<input id="serviceParameterDeleteButton" class="delete-button" type="Button"
			value="<liferay-ui:message key="SERVICE_PARAMETER_DELETE"/>"
			onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableServiceParameters,'oTableServiceParameters-list','','json','deleteParameter','check');"  style="display: none;"/>
			
	</actionHTML>
		<searchColumnCriterias columnName="table.serviceparameters.serviceParameterIndex">
				eq=Is,ge=Greater Than Equals,le=Less Than Equals
		</searchColumnCriterias>
		<searchColumnCriterias columnName="table.serviceparameters.displayOrder">
				eq=Is,ge=Greater Than Equals,le=Less Than Equals
		</searchColumnCriterias>
		<searchColumnCriterias columnName="table.serviceparameters.storevalueIn">
				in=IN
		</searchColumnCriterias>
		<searchColumnValues columnName="table.serviceparameters.storevalueIn">
			 [multiselect]=All,<% 
			int count4=0;
			for (Object obj : serviceparametersList) 
			{
				ServiceParameters serviceparametersObj = (ServiceParameters) obj;
				String value=serviceparametersObj.getStoreValueIn();
			 count4++;
			%>
			<%=value%>=<%=value%>
			<%if(count4!=serviceparametersList.size()) {%>,<%}%>
			<%          
			 }
			%> 	
		</searchColumnValues>
		
		<searchColumnCriterias columnName="table.serviceparameters.valueInputControl">
				eq=Is
		</searchColumnCriterias>
		<searchColumnValues columnName="table.serviceparameters.valueInputControl">
			 [multiselect]=Select,1=Textbox - Plain Text,9=Textbox - Encrypted,11=Select from Popup List,0=Select from Dropdown,12=Textarea,2=MultiSelect List,10=Textbox - Auto Generated
		</searchColumnValues>
		
		<searchColumnCriterias columnName="table.serviceparameters.accessMode">
				eq=Is
		</searchColumnCriterias>
		<searchColumnValues columnName="table.serviceparameters.accessMode">
			  =All,<%
				Map<String, String> serviceParameterAccessModeList = ConfUtil.getInstance().getKeyValues("[ServiceParameterAccessMode]", "admin.conf");
				int count2=0;
				Set<String> keySet3=serviceParameterAccessModeList.keySet();
				for (Object key : serviceParameterAccessModeList.keySet().toArray())
				{
					String value=serviceParameterAccessModeList.get(key);
				    count2++;
					%>
					<%=value%>=<%=serviceParameterAccessModeList.get((String) key)%>
					<%if(count2!=keySet3.size()) {%>,<%}%>
				<%
					}
				%>
		</searchColumnValues>
		
		
		<searchColumnCriterias columnName="table.inventoryType.inventoryTypename">
				eq=Is
		</searchColumnCriterias>
		<searchColumnValues columnName="table.inventoryType.inventoryTypename">
			[multiselect]=All,<% 
			int count3=0;
			for (Object obj : inventoryTypesList) 
			{
				InventoryType inventoryTypesObj = (InventoryType) obj;
				String value=inventoryTypesObj.getInventoryTypeName();
			 count3++;
			%>
			<%=value%>=<%=value%>
			<%if(count3!=inventoryTypesList.size()) {%>,<%}%>
			<%          
			 }
			%> 

		</searchColumnValues>
						
		<searchColumnCriterias columnName="table.serviceparameters.displayType">
				eq=Is
		</searchColumnCriterias>
		<searchColumnValues columnName="table.serviceparameters.displayType">
			 [multiselect]=Select,1=Updatable,2=Admin Updatable,3=Read Only,4=Hidden
		</searchColumnValues>
		
		
		<searchColumnCriterias columnName="table.serviceparameters.validation">
				eq=Is
		</searchColumnCriterias>
		<searchColumnValues columnName="table.serviceparameters.validation">
			[multiselect]=select,Required=Required,mask=mask,email=email,digits=digits,ipAddress=ipv4,ipv6=ipv6		
		</searchColumnValues>
		
		<fnrender columnIndex="2"> 
				return '<a href="javascript: ;;" onclick=getUpdateUrl("'+oObj.aData[0]+'") >'+oObj.aData[2]+'</a>';
		</fnrender>	
		
		<fnrender columnIndex="6"> 
				return serviceParameterAccessModeArray[oObj.aData[6]];
		</fnrender>	
		
		<fnrender columnIndex="8"> 
				if(parseInt(oObj.aData[8])==1)
					return "Textbox - Plain Text";
				else if(parseInt(oObj.aData[8])==9)
					return "Textbox - Encrypted";
				else if(parseInt(oObj.aData[8])==11)
					return "Select from Popup List";
				else if(parseInt(oObj.aData[8])==0)
					return "Select from Dropdown";
				else if(parseInt(oObj.aData[8])==12)
					return "Textarea";
				else if(parseInt(oObj.aData[8])==2)
					return "MultiSelect List";
				else if(parseInt(oObj.aData[8])==10)
					return "Textbox - Auto Generated";
		</fnrender>	
		
		<fnrender columnIndex="9"> 
				if(oObj.aData[9]==1)
					return "Updatable";
				else if(parseInt(oObj.aData[9])==2)
					return "Admin Updatable";
				else if(parseInt(oObj.aData[9])==3)
					return "Read Only";
				else if(parseInt(oObj.aData[9])==4)
					return "Hidden";
		</fnrender>	
		
		
		<fnrender columnIndex="11"> 
				return "<input type='checkbox' class='deleteItem' name='deleteParameter'" +  " value='"+ oObj.aData[0] + "'" + " onClick=\"checkAllRev('deleteParameter','check' ,'serviceParameterDeleteButton');\" />";
		</fnrender>
		<fnrender columnIndex="1"> 
				return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="details(this,'+oObj.aData[0]+')" />';
		</fnrender>	
</alepo-datatable:datatable>