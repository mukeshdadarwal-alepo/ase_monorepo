<%@include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.alepo.se.extension.constants.RoleBasedAccessConstants"%>

<%
	Log logger = LogFactoryUtil.getLog("inventory_popup_jsp");

	boolean fromAddSubscriber = ParamUtil.getBoolean(request, "fromAddSubscriber",false);
	long subscriberIndex = ParamUtil.getLong(request, "subscriberIndex",0);
	String queryId="inventory_allocation.list";
	String queryUserFilter="userIndex=0";
	if(!fromAddSubscriber)
	{
    	queryId="inventory_allocation_services.list";
   		if(subscriberIndex>0)
		{
   	 		queryUserFilter="userIndex="+subscriberIndex;	    
   		}
	}

	String inventoryTypeIndex = request.getParameter("inventoryTypeIndex");   
    logger.debug("inventoryTypeIndex : "+inventoryTypeIndex);
    
    String counter = request.getParameter("counter");
    logger.debug("counter : "+counter);
    
    String serviceOptionElementName = request.getParameter("serviceOptionElementName");
    
    logger.debug("loginuserid : "+sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEUSERID));
    
    String parameter=request.getParameter("parameter");   
    logger.debug("parameter : "+parameter); 
    
    String serviceOptionIndex = request.getParameter("serviceOptionIndex"); 
    String affiliateName = "";
    if(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null)
    {
    	Long affiliateIndex = (Long)sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);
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
    
    PortletURL inventoryParamURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
    inventoryParamURL.setParameter("iDisplayLength", "1");
    inventoryParamURL.setParameter("modelClass", InventoryRepository.class.getName());
    inventoryParamURL.setParameter("sColumns", columns.toString());
    inventoryParamURL.setParameter("appFilter", "inventoryRepositoryIndex:invRepoIndex");
    
  	StringBuilder inputColumns = new StringBuilder();
  	inputColumns.append("InputData1%2CInputData2%2CInputData3%2CInputData4%2CInputData5%2CInputData6%2CInputData7%2CInputData8%2CInputData9%2CInputData10%2CInputData11%2CInputData12%2CInputData13%2CInputData14%2CInputData15%2CInputData16"+
  	  		"%2CInputData17%2CInputData18%2CInputData19%2CInputData20%2CInputData21%2CInputData22%2CInputData23%2CInputData24%2CInputData25%2CInputData26%2CInputData27%2CInputData28%2CInputData29%2CInputData30");
  	StringBuilder getInputParam = new StringBuilder();
  	getInputParam.append(PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE)+"&");
  	getInputParam.append("iDisplayLength=1&");
  	getInputParam.append("modelClass="+InventoryRepository.class.getName()+"&");    
  	getInputParam.append("sColumns="+inputColumns+"&");
  	getInputParam.append("appFilter=inventoryRepositoryIndex:");
	
	InventoryType typedata = InventoryTypeLocalServiceUtil.getInventoryType(GetterUtil.getLong(inventoryTypeIndex));
	
	boolean fromServParam = GetterUtil.getBoolean(GetterUtil.getString(request.getParameter("fromServParam")),false);
%>
<script type="text/javascript">
	
	$(document).ready(function() {
	// Add event listener for opening and closing details
	$('#oTableInventoryPopup-table tbody').on('click', 'td.dt-control', function() {
		var tr = $(this).closest('tr');
		var row = oTableInventoryPopup.row(tr);
        var icon = $(this).find('i');
		if (row.child.isShown()) {
			// This row is already open - close it
			row.child.hide();
			tr.removeClass('shown');
			icon.removeClass('fa-angle-up').addClass('fa-angle-down');
		} else {
			// Open this row
			row.child(getTableData()).show();
			tr.addClass('shown');
			icon.removeClass('fa-angle-down').addClass('fa-angle-up');
		}
	});
});

	function getAppFilterInventoryPopup(formId, data)
	{
		// Constructing additional filter based on affiliate name
		var appendFilter = '<%=StringUtils.isEmpty(affiliateName) ? "" : ",table.location:" + affiliateName %>';
		// Setting the app filter based on inventory type and additional filter
		data['appFilter'] = "table.inventorytype.inventorytypeindex:" + '<%=inventoryTypeIndex%>' + appendFilter;
		// Replacing specific values within the data object
		data['replaceValues'] = '<%=queryUserFilter%>';
	}

	function setInventory(inventoryRepositoryIndex) {
        var columns = '<%=columns%>'.split('%2C');
        var inventoryParamURL = '<%=inventoryParamURL%>';
        inventoryParamURL = inventoryParamURL.replace("invRepoIndex", inventoryRepositoryIndex);

        <%if(!fromServParam){%>
        $.ajax({
            url: inventoryParamURL,
            type: 'GET',
            dataType: 'json',
            success: function(data) {
                if(data.aaData && data.aaData.length > 0) {
                    var obj = data.aaData[0];
                    var parentWindow = Liferay.Util.getOpener();
                    if (parentWindow) {
                        for(var i = 0; i < columns.length; i++) {
                            var columnName = columns[i];
                            var columnValue = obj[i];
                            <%
                            Iterator<String> iterator = keyValueMap.keySet().iterator();
                            while(iterator.hasNext()) {
                                String key = iterator.next();
                            %>
                            var objMapKey = '<%=key%>';
                            var objMapValue = "<%=keyValueMap.get(key)%>";
                            if(objMapKey == columnName) {
                                var id = "<%=keyValueMap.get(key)%>";
                                if(columnValue != undefined && columnValue != '' && columnValue != null && columnValue.length > 0) {
                                    try {
                                        parentWindow.$('#outputDataId<%=serviceOptionElementName%>_' + id).val(columnValue);
                                        parentWindow.$('#' + id + "_" + <%=serviceOptionIndex%>).val(columnValue);
                                    } catch (error) {
                                        console.error("An error occurred while setting inventory values:", error);
                                    }
                                }
                            }
                            <%  } %>
                        }
                    }
                    updateParentWindow(inventoryRepositoryIndex);
                   Liferay.Util.getWindow().destroy();
                } else {
                   Liferay.Util.getWindow().destroy();
                }
            },
            error: function(xhr, status, error) {
                console.error("Error: " + error);
               Liferay.Util.getWindow().destroy();
            }
        });
        <%} else {%>
        updateParentWindow(inventoryRepositoryIndex);
       Liferay.Util.getWindow().destroy();
        <%}%>
    }

    function updateParentWindow(inventoryRepositoryIndex) {
        var parentWindow = Liferay.Util.getOpener();
        if (parentWindow) {
            var inventoryItem = $("#" + inventoryRepositoryIndex + "-inventoryItem").html();
            parentWindow.$('#outputDataId<%=counter%>').val(inventoryItem);
            parentWindow.$('#defaultValue').val(inventoryItem);
        }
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
</script>

<alepo-datatable:datatable tableIdentifier="oTableInventoryPopup" 
		datatableColumns="
				table.inventoryRepository.inventoryrepositoryindex,
				table.inventoryRepository.inventoryitem,
				table.inventoryRepository.batchNumber,
				table.inventoryRepository.location,
				table.inventoryRepository.inputData1,
				table.inventoryRepository.inputData2,
				table.inventoryRepository.inputData3,
				table.inventoryRepository.inputData4,
				table.inventoryRepository.inputData5,
				table.inventoryType.inventoryTypeIndex,
				null"
		searchColumns="table.inventoryRepository.inventoryitem"
		queryId="<%=queryId%>"
		entityClass="<%=InventoryRepository.class.getName()%>"
		processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
		languageKeyPrefix="INVENTORY_REPOSITORY"
		sortedColumnIndex="0,2,3,4,5,6,7,8" 
		hiddenColumnsIndex="0,4,5,6,7,8,9" 
		deleteVisible="false" 
		addVisible="false" 
		showUpdateLink="false" 
		beforecallbackfunction="getAppFilterInventoryPopup">
		
		<fnrender columnIndex="1">
        	return "<a id="+row['inventoryrepositoryindex']+"-inventoryItem href='javascript:;;' onClick=javascript:setInventory('"+row['inventoryrepositoryindex']+"');>"+row['inventoryitem']+"</a>";
    	</fnrender>

</alepo-datatable:datatable>