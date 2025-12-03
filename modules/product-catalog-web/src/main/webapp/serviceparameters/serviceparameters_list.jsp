<%@ include file="../init.jsp"%>
<%@ include file="serviceparameters.js.jsp"%>
<%@page import="com.alepo.se.crm.inventory.model.InventoryType"%>
<%@page import="com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil"%>
<%	
	String serviceIndex="-1",serviceName="";
	String serviceOptionIndex="-1",serviceOptionName="" ;
		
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
	
    PortletURL addParameterURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
    		themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    addParameterURL.setParameter("mvcPath", "/serviceparameters/serviceparameters_form.jsp");
    addParameterURL.setParameter("CMD", "popup");
    addParameterURL.setParameter("ENTITY", ServiceParameters.class.getName());
    addParameterURL.setParameter("serviceIndex","SERVICE_INDEX");
    addParameterURL.setWindowState(LiferayWindowState.POP_UP);
    
	actionURL.setParameter("CMD","deleteServiceParameter");
	actionURL.setParameter("ENTITY",ServiceParameters.class.getName());
	
	PortletURL parameterupdateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
			themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	parameterupdateURL.setParameter("mvcPath", "/serviceparameters/serviceparameters_form.jsp");
	parameterupdateURL.setParameter("CMD", "edit");
	parameterupdateURL.setWindowState(LiferayWindowState.POP_UP);
	
	cleanResourceURL.setParameter("BLOCK_MODE", "true");
	cleanResourceURL.setParameter("appFilter", "table.serviceparameters.serviceIndex:"+request.getParameter("recId"));
	
	List<InventoryType> inventoryTypesList = InventoryTypeLocalServiceUtil.getInventoryTypes(0, InventoryTypeLocalServiceUtil.getInventoryTypesCount());
	
	List<ServiceParameters> serviceparametersList = ServiceParametersLocalServiceUtil.getServiceParameterses(0, ServiceParametersLocalServiceUtil.getServiceParametersesCount());
%>
<script type="text/javascript">

$(document).ready(function() {
	// Add event listener for opening and closing details
	$('#oTableServiceParameters-table tbody').on('click', 'td.dt-control', function() {
		var tr = $(this).closest('tr');
		var row = oTableServiceParameters.row(tr);
         var icon = $(this).find('i');
		if (row.child.isShown()) {
			// This row is already open - close it
			row.child.hide();
			tr.removeClass('shown');
			icon.removeClass('fa-angle-up').addClass('fa-angle-down');
		} else {
			// Open this row
			row.child(getTable(row.data())).show();
			tr.addClass('shown');
			icon.removeClass('fa-angle-down').addClass('fa-angle-up');
			loadDataTable(row.data());
		}
	});
});

	function getUpdateUrl(serviceParameterIndex){
		var url = '<%=parameterupdateURL%>' + '&' + '<%=plns%>' + 'serviceParameterIndex='+ serviceParameterIndex+'&serviceIndex='+$("#serviceIndex").val();		
		modalPopup('<liferay-ui:message key="SERVICE_PARAMETER_UPDATE"/>', url, '1000', '900','serviceParamPopup');
	}

	function addServiceIndex(){
		modalPopup('<liferay-ui:message key="SERVICE_PARAMETER_ADD"/>',"<%=addParameterURL.toString()%>".replace("SERVICE_INDEX",$("#serviceIndex").val()),'1000','900','serviceParamPopup');
	}
	
	function getTable(row){
		var str ="";
		str = str+"<table id='alepo-parametermapping-table-"+ row['serviceParameterIndex'] +"' class='display' >";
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
	
	
	function loadDataTable(row){
		oTableParameterMapping = jQuery('#alepo-parametermapping-table-'+row['serviceParameterIndex']).DataTable({
	        'processing': true,
	        'serverSide': true,
	        'colReorder': true,
	        'pagingType': 'full_numbers',
	        'dom': '<"alptabletop">r<"alptablewrapper"t>ip<"alptablebottom">',
	        'autoWidth': false,
	        'sTaglibTable': 'true',
	        'ajax': {
	            'url': '<%=cleanResourceURL.toString()%>',
	            'type': 'POST',
	            'data': function(data, callback) {
	            	console.log('data:',data);
	                data['processorType'] = 'com.alepo.se.administrator.datatable.list.DataTableAjaxProcessor';
	                data['queryId'] = 'ALLPARAMETERMAPPING.QUERY';
	                data['appFilter'] = 'table.sp.serviceparameterindex:'+row['serviceParameterIndex'];
	                return data;
	            }
	        },
	        'drawCallback': function(settings) {
	            var api = this.api();
	        },
	        'columnDefs': [{
	            'targets': 0,
	            'visible': true,
	            'orderable': true
	        },{
	            'targets': 1,
	            'visible': true,
	            'orderable': true
	        },{
	            'targets': 2,
	            'visible': true,
	            'orderable': true
	        }],
			'columns': [{
	            'data': 'PROVISIONINGTARGETNAME',
	            'name': 'table.mapping.PROVISIONINGTARGETNAME',
	            'title': '<liferay-ui:message key="mapping_PROVISIONINGTARGETNAME" />'
	        },
	        {
	            'data': 'TARGETPARAMETERNAME',
	            'name': 'table.mapping.TARGETPARAMETERNAME',
	            'title': '<liferay-ui:message key="mapping_TARGETPARAMETERNAME" />'
	        },
	        {
	            'data': 'SERVICEOPTIONNAME',
	            'name': 'table.mapping.SERVICEOPTIONNAME',
	            'title': '<liferay-ui:message key="mapping_SERVICEOPTIONNAME" />'
	        }]
	    });
	}
	
	 jQuery(document).ready(function() {
			$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
		});
	
</script>
<alepo-datatable:datatable tableIdentifier="oTableServiceParameters"
			datatableColumns="
			  checkbox,
	          table.serviceparameters.serviceParameterIndex,
			  table.serviceparameters.parameterName,
		      table.serviceparameters.storevalueIn,
	          table.inventoryType.inventoryTypename,
			  table.serviceparameters.defaultValue,
			  table.serviceparameters.accessMode,
			  table.serviceparameters.displayOrder,
			  table.serviceparameters.valueInputControl,
			  table.serviceparameters.displayType,
			  table.serviceparameters.validation,
			  null"			  
			searchColumns="
	        	table.serviceparameters.parameterName,
				table.serviceparameters.displayType"
			queryId="serviceparameters.list"
			deleteVisible="true"
			deleteCMD="deleteServiceParameter"
			deleteKeyColumnIndex="1"
			languageKeyPrefix="serviceparameters"
			entityClass="<%=ServiceParameters.class.getName() %>"
			processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
			hiddenColumnsIndex="1,3,6,9"
			addVisible="false"
			sAjaxSource="<%=cleanResourceURL.toString() %>">
	
	<actionHTML>
		<input type="hidden" id="serviceIndex" value="<%=serviceIndex%>"/>
		
		<alepo-core:button id="add-button" iconClass="fa-solid fa-plus btn-icon" class="float-right" languageKey="SERVICE_PARAMETER_ADD_BUTTON" onClick="addServiceIndex()" dependson="addServiceParameter"/>
			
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
				return '<a href="javascript: ;;" onclick=getUpdateUrl("'+row['serviceParameterIndex']+'") >'+row['parameterName']+'</a>';
		</fnrender>	
		
		<fnrender columnIndex="6"> 
				return serviceParameterAccessModeArray[row['accessMode']];
		</fnrender>	
		
		<fnrender columnIndex="8"> 
				if(parseInt(row['valueInputControl'])==1)
					return "Textbox - Plain Text";
				else if(parseInt(row['valueInputControl'])==9)
					return "Textbox - Encrypted";
				else if(parseInt(row['valueInputControl'])==11)
					return "Select from Popup List";
				else if(parseInt(row['valueInputControl'])==0)
					return "Select from Dropdown";
				else if(parseInt(row['valueInputControl'])==12)
					return "Textarea";
				else if(parseInt(row['valueInputControl'])==2)
					return "MultiSelect List";
				else if(parseInt(row['valueInputControl'])==10)
					return "Textbox - Auto Generated";
		</fnrender>	
		
		<fnrender columnIndex="9"> 
				if(row['displayType']==1)
					return "Updatable";
				else if(parseInt(row['displayType'])==2)
					return "Admin Updatable";
				else if(parseInt(row['displayType'])==3)
					return "Read Only";
				else if(parseInt(row['displayType'])==4)
					return "Hidden";
		</fnrender>
			
</alepo-datatable:datatable>