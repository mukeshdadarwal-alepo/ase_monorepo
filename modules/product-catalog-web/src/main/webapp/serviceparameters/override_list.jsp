<%@page import="com.alepo.product.ase.service.ServicesLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.ServiceOptionsLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ServiceParameters"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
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
	String checkBox1 = "<input type='checkbox' name='check' onClick='checkAll(this);'/>";

    String serviceparamsStrutsPath = "/ase/servicesparameters_action";
    actionURL.setParameter("struts_action", serviceparamsStrutsPath);
	actionURL.setParameter("CMD","deleteOverrideServiceParameter");
	actionURL.setParameter("deletOverride","deletOverride");
	actionURL.setParameter("ENTITY",ServiceParameters.class.getName());

	PortletURL overrideURL = renderResponse.createRenderURL();
	overrideURL.setParameter("struts_action", "/ase/services_action");
	overrideURL.setParameter("CMD", "edit");
	overrideURL.setWindowState(LiferayWindowState.EXCLUSIVE);

	
	PortletURL overrideUpdateURL = renderResponse.createRenderURL();
	overrideUpdateURL.setParameter("struts_action", "/ase/services_action");
	overrideUpdateURL.setParameter("CMD", "edit");
	overrideUpdateURL.setParameter("isParameterUpdateEvent","1");
	overrideUpdateURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	int countColumn=0;
    int countColumns=1;
    
%>
<script type="text/javascript">
	function getUpdateUrl(recordId,serviceOptionIndex){
		var url = '<%=overrideUpdateURL%>' + '&' + '<%=plns%>' + 'serviceParameterIndex='+ recordId+'&serviceOptionIndex='+serviceOptionIndex;		
		modalPopup('<liferay-ui:message key="SERVICE_PARAMETER_UPDATE"/>', url);
	}
	<%%>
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
			oTableServiceParameters.fnDraw(true);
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
		var url = '<%=overrideURL%>' + '&' + '<%=plns%>' + 'serviceParameterIndex='+ serviceParameterIndex+'&serviceOptionIndex='+serviceOptionIndex+'&override=true';
		modalPopup('<liferay-ui:message key="SERVICE_PARAMETER_OVERRIDE"/>', url);
	}
	function testpush(searchFormId,aoData){
	          var serviceOptionindex=$('#serviceOptionIndex').val();
			  <%if(request.getParameter("recId")==null){%>
			   aoData.push({ 'name': 'replaceValues','value':'SERVICEINDEX='+'<%=serviceIndex%>'+','+'SERVICEOPTIONINDEX='+serviceOptionindex});
			   <%}else{%>
			   aoData.push({ 'name': 'replaceValues','value':'SERVICEINDEX='+'<%=serviceIndex%>'+','+'SERVICEOPTIONINDEX='+'<%=request.getParameter("recId")%>'});
			   <%}%>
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
		var oTableParameterMapping;
		var searchColumnsChild='';
		var searchValuesChild='';
		var searchConditionsChild='';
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
				$("#delete-button").css('display', 'none');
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
			  Override"   

	queryId="SERVICEPARAM.LIST"
	deleteVisible="false"
	hidddenColumnsIndex="0"
    languageKeyPrefix="ServiceParameters"
    entityClass="<%=ServiceParameters.class.getName() %>"
	beforecallbackfunction="testpush"
	addVisible="false" >
	
	<searchColumnCriterias columnName="table.SER.serviceParameterIndex">
				eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
	<searchColumnCriterias columnName="table.SER.serviceOptionIndex">
				eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.SER.displayOrder">
				eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
	<fnrender columnIndex="2"> 
		return oObj.aData[2];
	</fnrender>	
	<fnrender columnIndex="6"> 
		return serviceParameterAccessModeArray[oObj.aData[6]];
    </fnrender>	
	<fnrender columnIndex="12"> 
        var checkboxHtml ='<input type="checkbox" style="display:none" name="deleteItem" onclick="checkAllRev(this);" value="'+(oObj.aData[0])+'"  />';
							    		if(oObj.aData[11] != 0){
										return '<a href="javascript: ;;" onclick=getUpdateUrl("'+oObj.aData[0]+'","'+oObj.aData[11]+'") >Update</a>/' 
											+ '' 
											+ '<a href="javascript: ;;" onclick="return getDeleteUrl('+oObj.aData[0]+')" >Delete</a>'
											+ checkboxHtml ;
										}else{
										return '<a href="javascript: ;;" class="override" onclick=getOverrideUrl("'+oObj.aData[0]+'","'+oObj.aData[11]+'") >Override</a>';
										}
    </fnrender>	
	<fnrender columnIndex="1"> 
			return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="details(this,'+oObj.aData[0]+')" />';
	</fnrender>	
</alepo-datatable:datatable>		
