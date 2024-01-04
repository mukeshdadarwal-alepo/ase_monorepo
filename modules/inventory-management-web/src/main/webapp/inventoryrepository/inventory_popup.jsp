<%@page import="com.alepo.product.ase.model.InventoryType"%>
<%@page import="com.alepo.product.ase.service.InventoryTypeLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.InventoryRepository"%>
<%@page import="com.alepo.product.ase.service.AffiliatesLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.constant.RoleBasedAccessConstants"%>
<%@page import="org.apache.commons.lang.StringUtils"%>

<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>

<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>

<%@ include file="../init.jsp" %>

<head>
	<meta http-equiv="X-UA-Compatible" content="IE=8">
</head>
<%
	Log logger = LogFactoryUtil.getLog("inventory_popup_jsp");
	boolean fromAddSubscriber = ParamUtil.getBoolean(request, "fromAddSubscriber",false);
	long subscriberIndex = ParamUtil.getLong(request, "subscriberIndex",0);
	String queryId="inventory_allocation.list";
	String queryUserFilter="userIndex=0";
	if(!fromAddSubscriber){
	    queryId="inventory_allocation_services.list";
	   	if(subscriberIndex>0){
	   	 	queryUserFilter="userIndex="+subscriberIndex;	    
	   	}
	}
	
	String inventoryTypeIndex = request.getParameter("inventoryTypeIndex");   
    logger.debug("inventoryTypeIndex : "+inventoryTypeIndex);
    
    String counter = request.getParameter("counter");
    logger.debug("counter : "+counter); 
	
	String serviceOptionElementName = request.getParameter("serviceOptionElementName");
	
    logger.debug("loginuserid : "+session.getAttribute(RoleBasedAccessConstants.AFFILIATEUSERID));
    
    String parameter=request.getParameter("parameter");   
    logger.debug("parameter : "+parameter); 
    
    String serviceOptionIndex = request.getParameter("serviceOptionIndex"); 
    String affiliateName = "";
    if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null)
    {
    	Long affiliateIndex = (Long)session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);
        affiliateName = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex).getAffiliateName();
        logger.info("affiliateName : "+affiliateName);
    }
    
    if(request.getParameter("fromAddUserAffiliateName") != null) {
        
        affiliateName = request.getParameter("fromAddUserAffiliateName");
    }
    
    Map<String,String> keyValueMap = new HashMap<String,String>();
    StringBuilder columns = new StringBuilder();
    if(parameter != null && StringUtils.isNotEmpty(parameter))
    {
		String[] paramArray = parameter.split(",");
		for(int index=0; index < paramArray.length; index++)
		{
			String[] value = paramArray[index].split(":");
			if(index == 0)
				columns.append(value[1]);
			else
				columns.append("%2C"+value[1]);
			keyValueMap.put(value[1], value[0]);
		}
		logger.debug("keyValueMap : "+keyValueMap.toString()); 
	}
  	StringBuilder templatePath1 = new StringBuilder(); 
  	templatePath1.append(renderResponse.createResourceURL()+"&");
  	templatePath1.append("iDisplayLength=1&");
  	templatePath1.append("modelClass="+InventoryRepository.class.getName()+"&");    
  	templatePath1.append("sColumns="+columns+"&");    
  	templatePath1.append("appFilter=inventoryRepositoryIndex:");
  	StringBuilder inputColumns = new StringBuilder();
  	inputColumns.append("InputData1%2CInputData2%2CInputData3%2CInputData4%2CInputData5%2CInputData6%2CInputData7%2CInputData8%2CInputData9%2CInputData10%2CInputData11%2CInputData12%2CInputData13%2CInputData14%2CInputData15%2CInputData16"+
  	  		"%2CInputData17%2CInputData18%2CInputData19%2CInputData20%2CInputData21%2CInputData22%2CInputData23%2CInputData24%2CInputData25%2CInputData26%2CInputData27%2CInputData28%2CInputData29%2CInputData30");
  	StringBuilder getInputParam = new StringBuilder();
  	getInputParam.append(renderResponse.createResourceURL()+"&");
  	getInputParam.append("iDisplayLength=1&");
  	getInputParam.append("modelClass="+InventoryRepository.class.getName()+"&");    
  	getInputParam.append("sColumns="+inputColumns+"&");
  	getInputParam.append("appFilter=inventoryRepositoryIndex:");
	
	InventoryType typedata = InventoryTypeLocalServiceUtil.getInventoryType(GetterUtil.getLong(inventoryTypeIndex));
%>
<script type="text/javascript">
	
	function setInventory(inventoryRespositoryIndex)
	{
		var columns = '<%=columns%>'.split('%2C');
		var path = '<%=templatePath1%>'+inventoryRespositoryIndex;
		jQuery.getJSON( path, null, function (json) {
			var obj = json.aaData[0];
			for(var i = 0; i<columns.length; i++)
			{
				var id;
				var columnName = columns[i];
				var columnValue = obj[i];
				<% 
					Iterator<String> iterator = keyValueMap.keySet().iterator();
					while(iterator.hasNext()) {
					String key = iterator.next();
				%>
				var objMapKey = '<%=key%>';
				var objMapValue = "<%=keyValueMap.get(key)%>";
				if(objMapKey == columnName)
				{
					id = "<%=keyValueMap.get(key)%>";
					if(columnValue != undefined && columnValue != '' && columnValue != null && columnValue.length>0)
					{
						jQuery('#service-renderer #'+id+"_"+<%=serviceOptionIndex%>).val(columnValue);
						jQuery('#outputDataId<%=serviceOptionElementName%>_'+id).val(columnValue);
					}
				}
				<%  } %>
			}
		});
		jQuery('#alepo-serviceparameters-fm #defaultValue').val($("#"+inventoryRespositoryIndex+"-inventoryItem").html());
		jQuery('#service-renderer #outputDataId<%=counter%>' ).val($("#"+inventoryRespositoryIndex+"-inventoryItem").html());
		jQuery('#outputDataId<%=counter%>').val($("#"+inventoryRespositoryIndex+"-inventoryItem").html());
		$('#searchInventoryRepository .cancel-button').click();
	}
	
	function getTableData()
	{
		var obj = new Array();
		var sOut = '';
		var i = 0;
		sOut += "<table class='taglib-search-iterator' width='90%'>";
		sOut += "<tr>";
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel1()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel1())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_1' /></label></td><td>" +obj[i++] + "</td>";		
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel2()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel2())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_2' /></label></td><td>" +obj[i++] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel3()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel3())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_3' /></label></td><td>" +obj[i++] + "</td>";			
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel4()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel4())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_4' /></label></td><td>" +obj[i++] + "</td>";	
		sOut += "</tr>";
		sOut += "<tr>";
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel5()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel5())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_5' /></label></td><td>" +obj[i++] + "</td>";			
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel6()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel6())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_6' /></label></td><td>" +obj[i++] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel7()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel7())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_7' /></label></td><td>" + obj[i++] + "</td>";
		
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel8()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel8())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_8' /></label></td><td>" + obj[i++] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel9()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel9())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_9' /></label></td><td>" + obj[i++] + "</td>"
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel10()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel10())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_10' /></label></td><td>" + obj[i++] + "</td>";
			sOut += "</tr>";
			sOut += "<tr>";	
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel11()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel11())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_11' /></label></td><td>" + obj[i++] + "</td>";

		if(<%= !GetterUtil.getString(typedata.getInputDataLabel12()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel12())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_12' /></label></td><td>" + obj[i++] + "</td>";
			sOut += "</tr>";
			sOut += "<tr>";
			
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel13()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel13())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_13' /></label></td><td>" + obj[i++] + "</td>";

			
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel14()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel14())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_14' /></label></td><td>" + obj[i++] + "</td>";
			sOut += "</tr>";
			sOut += "<tr>";
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel15()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel15())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_15' /></label></td><td>" + obj[i++] + "</td>";

		if(<%= !GetterUtil.getString(typedata.getInputDataLabel16()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel16())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_16' /></label></td><td>" + obj[i++] + "</td>";
			sOut += "</tr>";
			sOut += "<tr>";
				
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel17()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel17())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_17' /></label></td><td>" + obj[i++] + "</td>";

			
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel18()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel18())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_18' /></label></td><td>" + obj[i++] + "</td>";
			sOut += "</tr>";
			sOut += "<tr>";
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel19()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel19())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_19' /></label></td><td>" + obj[i++] + "</td>";

			
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel20()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel20())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_20' /></label></td><td>" + obj[i++] + "</td>";
			sOut += "</tr>";
			sOut += "<tr>";
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel21()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel21())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_21' /></label></td><td>" + obj[i++] + "</td>";
			
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel22()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel22())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_22' /></label></td><td>" + obj[i++] + "</td>";
			sOut += "</tr>";
			sOut += "<tr>";
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel23()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel23())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_23' /></label></td><td>" + obj[i++] + "</td>";
			
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel24()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel24())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_24' /></label></td><td>" + obj[i++] + "</td>";
		
			sOut += "</tr>";
			sOut += "<tr>";
			
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel25()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel25())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_25' /></label></td><td>" + obj[i++] + "</td>";

		if(<%= !GetterUtil.getString(typedata.getInputDataLabel26()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel26())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_26' /></label></td><td>" + obj[i++] + "</td>";
			
			sOut += "</tr>";
			sOut += "<tr>";
				
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel27()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel27())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_27' /></label></td><td>" + obj[i++] + "</td>";

		
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel28()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel28())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_28' /></label></td><td>" + obj[i++] + "</td>";
		
			sOut += "</tr>";
			sOut += "<tr>";
			
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel29()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel29())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_29' /></label></td><td>" + obj[i++] + "</td>";

			
		if(<%= !GetterUtil.getString(typedata.getInputDataLabel30()).equals("")%>)
			sOut += "<td width='5%'><label><%=GetterUtil.getString(typedata.getInputDataLabel30())%></label></td><td>" + obj[i++] + "</td>";
		else
			sOut += "<td width='5%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_30' /></label></td><td>" + obj[i++] + "</td>";
		sOut += "</tr>";
		sOut += "</table>";
		return sOut;
	}
	
	var oTableInventoryPopup;
	function sessionCallsDetails(id) 
	{
		var nTr = id.parentNode.parentNode;
		if ( id.src.match('minus') )
		{
		    /* This row is already open - close it */
		    id.src = "/wintersky-theme/images/ase/plus.png";
		    oTableInventoryPopup.fnClose( nTr );
		}
		else
		{
           	/* Open this row */
           	id.src = "/wintersky-theme/images/ase/minus.png";
           	var aData = oTableInventoryPopup.fnGetData(nTr);
	        var obj = new Array();
			var tableData = getTableData();
			var url = '<%=getInputParam%>'+aData[1];
			jQuery.getJSON( url, null, function (json) 
			{
				obj = json.aaData[0];
				for(var j = 0; j < obj.length; j++)
				{
					tableData = tableData.replace('undefined', obj[j]);
				}
				oTableInventoryPopup.fnOpen(nTr, tableData, 'details');
			});
		}
	}
	
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = '<%=ctxPath%>/html/media/swf/ZeroClipboard.swf';
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableInventoryPopup = jQuery('#alepo-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
			 	var searches = getSearchCriteria('searchInventoryRepository');
				<%	String criteriastr = request.getParameter("advanceCriteria");
					if(!StringUtils.isEmpty(criteriastr)){
					    String[] criterials = criteriastr.split(":",-1);
					    %>
					    searches['SEARCH_COLUMNS'] = searches['SEARCH_COLUMNS']+'<%=criterials[0]%>';
					    searches['SEARCH_VALUES'] = searches['SEARCH_VALUES']+'<%=criterials[2]%>';
					    searches['SEARCH_CONDITIONS'] = searches['SEARCH_CONDITIONS']+'<%=criterials[1]%>';
				<%	}	%>
				aoData.push( 
					{"name": "processorType","value": '<%=SQLTableAjaxProcessor.class.getName()%>'},
					{"name": "appFilter","value": 'table.inventorytype.inventorytypeindex:'  + '<%=inventoryTypeIndex%>'
					<%if(!StringUtils.isEmpty(affiliateName)) { %>+',table.location:'  + '<%=affiliateName%>' <%}%>
					},
   					{"name": "queryId",				"value": '<%=queryId%>'},
   					{"name": "searchColumns", 		"value": searches['SEARCH_COLUMNS']},
					{"name": "searchValues", 		"value": searches['SEARCH_VALUES']},
					{"name": "searchConditions", 	"value": searches['SEARCH_CONDITIONS']},
					{"name": "replaceValues", 	"value": "<%=queryUserFilter%>"}
				);
				jQuery.getJSON( sSource, aoData, function (json) { 
					fnCallback(json)
				});
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 0, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "details",
									"fnRender": function ( oObj ) {
										return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="sessionCallsDetails(this)">';
									}, "sClass": "table_colapse","bSortable": false, "aTargets": [0]
								},	
								{"sName" : "table.inventoryrepositoryindex", "bVisible": false, "bSortable": true,  "aTargets": [1]},
								{"sName" : "table.inventoryitem", "bVisible": true, "bSortable": false ,"aTargets": [2],
									"fnRender": function ( oObj ) 
									{
										return "<a id="+oObj.aData[1]+"-inventoryItem href='javascript:;;' onClick=javascript:setInventory('"+oObj.aData[1]+"');>"+oObj.aData[2]+"</a>";
									}
								},
								{"sName" : "table.batchNumber" , "bVisible": true, "bSortable": true,  "aTargets": [3]},
								{"sName" : "table.location" , "bVisible": true, "bSortable": true,  "aTargets": [4]},
								{"sName" : "table.inputData1" , "bVisible": false, "bSortable": true,  "aTargets": [5]},
								{"sName" : "table.inputData2" , "bVisible": false, "bSortable": true,  "aTargets": [6]},
								{"sName" : "table.inputData3" , "bVisible": false, "bSortable": true,  "aTargets": [7]},
								{"sName" : "table.inputData4" , "bVisible": false, "bSortable": true,  "aTargets": [8]},
								{"sName" : "table.inputData5" , "bVisible": false, "bSortable": true,  "aTargets": [9]},
								{"sName" : "table.inventoryType.inventoryTypeIndex" , "bVisible": false, "bSortable": true,  "aTargets": [10]}
								]
		});
	});
</script>
<input type="hidden" id ="index" name="indexData">
<fieldset>
		<legend>List</legend>
		<jsp:include page="/html/inventoryrepository/inventoryrepository_search.jsp" />
<table id="alepo-table" class="display"> 
	<thead> 
		<tr class="portlet-section-header results-header">
			<th></th> 
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INDEX" /></th> 
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INVENTORY_ITEM" /></th> 
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_BATCH_NUMBER" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_LOCATION" /></th>
			<% if(!GetterUtil.getString(typedata.getInputDataLabel1()).equals("")){%>
				<th><%=typedata.getInputDataLabel1() %></th>
			<% }else {%>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_1" /></th>
			<%}%>
			<% if(!GetterUtil.getString(typedata.getInputDataLabel2()).equals("")){%>
				<th><%=typedata.getInputDataLabel2() %></th>
			<% }else {%>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_2" /></th>
			<% }%>
			<% if(!GetterUtil.getString(typedata.getInputDataLabel3()).equals("")){%>
				<th><%=typedata.getInputDataLabel3() %></th>
			<% }else {%>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_3" /></th>
			<%}%>
			<% if(!GetterUtil.getString(typedata.getInputDataLabel4()).equals("")){%>
				<th><%=typedata.getInputDataLabel4() %></th>
			<% }else {%>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_4" /></th>
			<%}%>
			<% if(!GetterUtil.getString(typedata.getInputDataLabel5()).equals("")){%>
				<th><%=typedata.getInputDataLabel5() %></th>
			<% }else {%>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_5" /></th>
			<%}%>
			<th><liferay-ui:message key="INVENTORYTYPE_INVENTORY_TYPE_INDEX" /></th> 
		</tr>
	</thead>
	<tbody>
		<tr>
			<td colspan="5" class="dataTables_empty">Loading data from server</td>
		</tr>
	</tbody>
</table>
</fieldset>
