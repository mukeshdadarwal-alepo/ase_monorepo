<%@ include file="../init.jsp"%>
<jsp:include page="serviceparameters.js.jsp"></jsp:include>
<%	
	Log logger=LogFactoryUtil.getLog(ServiceParameters.class);
	String mode = request.getParameter("CMD");
	logger.info("mode service parameter list: "+mode);
	String serviceIndex="-1",serviceName="";
	String serviceOptionIndex="-1",serviceOptionName="" ;
	String OptionAddEvent="";
	OptionAddEvent=request.getParameter("isOptionAddEvent");
	logger.debug("OptionAddEvent:::::: "+OptionAddEvent);
	
	if(serviceOptionIndex!=null && !serviceOptionIndex.equals("-1"))
	{
		
		serviceOptionName=ServiceOptionsLocalServiceUtil.getServiceOptions(new Long(serviceOptionIndex)).getServiceOptionName();
	}
	
	
	if(request.getParameter("serviceIndex")!=null && !request.getParameter("serviceIndex").equals("")){
		serviceIndex=(String)request.getParameter("serviceIndex");
	}
	
	
	if(serviceIndex!=null && !serviceIndex.equals("-1"))
	{
		serviceName=ServicesLocalServiceUtil.getServices(new Long(serviceIndex)).getServiceName();
	}
	logger.debug("serviceIndex+++++++++++++++++++++++++++++"+serviceIndex);
	logger.debug("serviceOption index +++++++ :::::::"+request.getParameter("recId"));
	String strutsPath = "/ase/services_action";

	actionURL.setParameter("CMD","deleteOverrideServiceParameter");
	actionURL.setParameter("deletOverride","deletOverride");
	actionURL.setParameter("ENTITY",ServiceParameters.class.getName());

	PortletURL overrideURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	overrideURL.setParameter("mvcPath", "/serviceparameters/serviceparameters_form.jsp");
	overrideURL.setParameter("CMD", "edit");
	overrideURL.setParameter("override", "true");
	overrideURL.setWindowState(LiferayWindowState.POP_UP);

	
	PortletURL overrideUpdateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	overrideUpdateURL.setParameter("mvcPath", "/serviceparameters/serviceparameters_form.jsp");
	overrideUpdateURL.setParameter("CMD", "edit");
	overrideUpdateURL.setParameter("isParameterUpdateEvent","1");
	overrideUpdateURL.setWindowState(LiferayWindowState.POP_UP);
	
	int countColumn=0;
    int countColumns=1;
    
%>
<script type="text/javascript">

$(document).ready(function() {
	// Add event listener for opening and closing details
	$('#oTableServiceParameters-table tbody').on('click', 'td.dt-control', function() {
		var tr = $(this).closest('tr');
		var row = oTableServiceParameters.row(tr);

		if (row.child.isShown()) {
			// This row is already open - close it
			row.child.hide();
			tr.removeClass('shown');
		} else {
			// Open this row
			row.child(getTable(row.data())).show();
			tr.addClass('shown');
			loadDataTable(row.data());
		}
	});
});

	function getUpdateUrl(recordId,serviceOptionIndex){
		var optionIndex  = $('#serviceOptionIndex').val();
		var url = '<%=overrideUpdateURL%>' + '&' + '<%=plns%>' + 'serviceParameterIndex='+ recordId+'&serviceOptionIndex='+optionIndex+'&serviceIndex=<%=serviceIndex%>';		
		modalPopup('<liferay-ui:message key="SERVICE_PARAMETER_UPDATE"/>', url, '1000', '600');
	}
	function getDeleteUrl(serviceParameterIndex){			
		deleteOverridenParameter(serviceParameterIndex,function(error,data){
			if(error){
				console.log('error : ',error);
			}
			var boundary = $(oTableServiceParameters).parent().parent();
			if(data.statusCode==0){
				$(boundary).before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
			}else{
				$(boundary).before('<span class="response portlet-msg-error"> '+ getResponseMessageWithCovertedCode(data) +' </span>');	
			}
			oTableServiceParameters.draw(true);
			return false;
		});
	}
	function deleteOverridenParameter(serviceParameterIndex,callback){
		var postData={'serviceParameterIndex':serviceParameterIndex,'CMD':'deleteOverrideServiceParameter'};
		processAjaxPostRequest('<%=actionURL%>',postData,function(error,data){
			if(error){
				console.log('error:',error);
			}
			callback(error,data);
		});
	}
	function getOverrideUrl(serviceParameterIndex,serviceOptionIndex){
		var optionIndex  = $('#serviceOptionIndex').val();
		var url = '<%=overrideURL%>' + '&' + '<%=plns%>' + 'serviceParameterIndex='+ serviceParameterIndex+'&serviceOptionIndex='+optionIndex+'&override=true&serviceIndex=<%=serviceIndex%>';
		modalPopup('<liferay-ui:message key="SERVICE_PARAMETER_OVERRIDE"/>', url,'800','500');
	}
	function testpush(formId, data){
	          var serviceOptionindex=$('#serviceOptionIndex').val();
			  <%if(request.getParameter("recId")==null){%>
			   
			   data['replaceValues']='SERVICEINDEX='+'<%=serviceIndex%>'+','+'SERVICEOPTIONINDEX='+serviceOptionindex;
			   
			   <%}else{%>
			   
			   data['replaceValues']='SERVICEINDEX='+'<%=serviceIndex%>'+','+'SERVICEOPTIONINDEX='+'<%=request.getParameter("recId")%>';

			   <%}%>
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
	            'title': 'mapping_PROVISIONINGTARGETNAME'
	        },
	        {
	            'data': 'TARGETPARAMETERNAME',
	            'name': 'table.mapping.TARGETPARAMETERNAME',
	            'title': 'mapping_TARGETPARAMETERNAME'
	        },
	        {
	            'data': 'SERVICEOPTIONNAME',
	            'name': 'table.mapping.SERVICEOPTIONNAME',
	            'title': 'mapping_SERVICEOPTIONNAME',
	        }]
	    });
	}
	
</script>
    	
	<alepo-datatable:datatable tableIdentifier="oTableServiceParameters"
	datatableColumns="
	          table.SER.serviceParameterIndex,
	          serviceparameters.details,
			  table.SER.parameterName,
			  table.SER.storevalueIn,
			  table.inventoryType.inventoryTypename,
			  table.SER.defaultValue,
			  table.SER.accessMode,
			  table.SER.displayOrder,
			  table.SER.valueInputControl,
			  table.SER.displayType,
			  table.SER.validation,
			  table.SER.serviceOptionIndex,
			  Override,
			  null"   

	queryId="SERVICEPARAM.LIST"
	deleteVisible="false"
	hidddenColumnsIndex="0"
    languageKeyPrefix="ServiceParameters"
    entityClass="<%=ServiceParameters.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	beforecallbackfunction="testpush"
	addVisible="false"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	sortedColumnIndex="1"
	aaSorting="[[1,'asc']]">

	<searchColumnCriterias columnName="table.SER.serviceParameterIndex">
				eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
	<searchColumnCriterias columnName="table.SER.serviceOptionIndex">
				eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.SER.displayOrder">
				eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
	<fnrender columnIndex="3"> 
		return row[3];
	</fnrender>	
	<fnrender columnIndex="6"> 
		return serviceParameterAccessModeArray[row['accessMode']];
    </fnrender>	
	<fnrender columnIndex="12"> 
		var checkboxHtml ='<input type="checkbox" style="display:none" name="deleteItem" onclick="checkAllRev(this);" value="'+(row['serviceParameterIndex'])+'"  />';
   		if(row['serviceOptionIndex'] != 0)
   		{
			return '<a href="javascript: ;;" onclick=getUpdateUrl("'+row['serviceParameterIndex']+'","'+row['serviceOptionIndex']+'") >Update</a>/' 
				+ '' 
				+ '<a href="javascript: ;;" onclick="return getDeleteUrl('+row['serviceParameterIndex']+')" >Delete</a>'
				+ checkboxHtml ;
		}
		else
		{
			return '<a href="javascript: ;;" class="override" onclick=getOverrideUrl("'+row['serviceParameterIndex']+'","'+row['serviceOptionIndex']+'") >Override</a>';
		}
    </fnrender>	
	<fnrender columnIndex="2"> 
			return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="details(this,'+row[0]+')" />';
	</fnrender>	
</alepo-datatable:datatable>		