






<%@ page import="com.alepo.se.crm.inventory.model.InventoryRepository"%>
<%@ page import="com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil"%>
<%@ page import="com.alepo.se.workflow.utils.AjaxHelper"%>
<%@ page import="java.io.File"%>
<%
long timeStamp=new Date().getTime();
%>

<%@ include file="../init.jsp" %>

<script type="text/javascript" src="/inventory-management-5.2.3.1/js/inventoryrepository.js?t=<%=timeStamp %>">
</script>
<%
	ResourceURL downloadResource = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
  	downloadResource.setParameter("mvcPath", "/ase/inventorytype_view");
  	downloadResource.setParameter("dir", "stock_transfer_notes");
  	downloadResource.setParameter("group", "Misc");
  	downloadResource.setParameter("key", "GlobalFileBasePath");
  	downloadResource.setParameter("downloadRequest", "downloadRequest");
	String dir =  "logs" + File.separator + "import" + File.separator;
	ResourceURL downloaderrorResource = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
  	downloaderrorResource.setParameter("mvcPath", "/ase/inventorytype_view");
  	downloaderrorResource.setParameter("dir", dir);
  	downloaderrorResource.setParameter("downloadRequest", "downloadRequest");
	
	int countColumn = 0;
    String strutsPath = "/ase/inventoryrepository_action";
    actionURL.setParameter("mvcPath", strutsPath);
    actionURL.setParameter("CMD", "deleteInventoryItem");
    actionURL.setParameter("ENTITY", InventoryRepository.class.getName());
    String checkBox1 = "<input type='checkbox' name='" + plns + "check' onClick='checkAllInventory(this);'/>";
    
    PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    editURL.setParameter("mvcPath",strutsPath);
    editURL.setParameter("CMD","transfer");
    editURL.setWindowState(LiferayWindowState.EXCLUSIVE);
        
   
    PortletURL historyURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    historyURL.setParameter("mvcPath",strutsPath);
    historyURL.setParameter("CMD","inventoryRepHistory");
    historyURL.setParameter("inventoryRepositoryIndex","inventory_Repository_Index");
    historyURL.setWindowState(LiferayWindowState.POP_UP);

 
    PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    addURL.setParameter("mvcPath", strutsPath);
    addURL.setParameter("CMD", "form");
    addURL.setWindowState(LiferayWindowState.EXCLUSIVE);
    
    PortletURL blackListURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    blackListURL.setParameter("mvcPath", strutsPath);
	blackListURL.setParameter("CMD", "doBlackList");
	blackListURL.setParameter("ENTITY", InventoryRepository.class.getName());
	
	PortletURL whiteListURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	whiteListURL.setParameter("mvcPath", strutsPath);
	whiteListURL.setParameter("CMD", "doWhiteList");
	whiteListURL.setParameter("ENTITY", InventoryRepository.class.getName());
	
	PortletURL editURL2 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    editURL2.setParameter("mvcPath", strutsPath);
    editURL2.setParameter("CMD", "edit");
    editURL2.setParameter("recId", "recId_value");
    editURL2.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	PortletURL depletion = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    depletion.setParameter("mvcPath", strutsPath);
    depletion.setParameter("CMD", "depletion");
    depletion.setWindowState(LiferayWindowState.EXCLUSIVE);
    
	PortletURL bulkTransferPopupUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    bulkTransferPopupUrl.setParameter("mvcPath",strutsPath);
    bulkTransferPopupUrl.setParameter("CMD","bulkTransfer");
    bulkTransferPopupUrl.setWindowState(LiferayWindowState.POP_UP);
	
	
    String affiliateName = "";
    if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null)
    {
    	Long affiliateIndex = (Long)session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);
        affiliateName = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex).getAffiliateName();
    }
    Map<String,String> states =  ConfUtil.getConfiguration("admin", "", "InventoryStatus");
    boolean showHistoryLink=false;
	if ((session.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER)+"").equals("admin") || UserLocalServiceUtil.hasRoleUser(user.getCompanyId(), "Co-Admin", user.getUserId(), true) || isShowable("showHistoryLink"))  
    {
        showHistoryLink=true;
    }
%>
<script type="text/javascript">
	var currentDate = new Date(getServerTime());
	function getServerTime() 
	{
	  return $.ajax({async: false}).getResponseHeader( 'Date' );
	}
	var statusMap =  new Object();
	<%
		Iterator<Map.Entry<String, String>>itr1 = states.entrySet().iterator();
		while (itr1.hasNext())
		{
			Map.Entry<String, String> entry = itr1.next();
	%>
		statusMap['<%=entry.getKey()%>'] = '<%=entry.getValue()%>';
	<%}%>
	
	function fnFormatSessionDetails (aData)
	{
		var sOut = '';
		sOut += "<table class='taglib-search-iterator' width='90%'>";
		sOut += "<tr>";
		if(aData[22].length > 1)
		sOut += "<td width='15%'><label>"+ aData[22] +"</label></td><td>" + aData[12] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_1' /></label></td><td>" + aData[12] + "</td>";	
		if(aData[23].length > 1)
		sOut += "<td width='15%'><label>"+ aData[23] +"</label></td><td>" + aData[13] + "</td>";
		else	
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_2' /></label></td><td>" + aData[13] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(aData[24].length > 1)
		sOut += "<td width='15%'><label>"+ aData[24] +"</label></td><td>" + aData[14] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_3' /></label></td><td>" + aData[14] + "</td>";
		if(aData[25].length > 1)
		sOut += "<td width='15%'><label>"+ aData[25] +"</label></td><td>" + aData[15] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_4' /></label></td><td>" + aData[15] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(aData[26].length > 1)
		sOut += "<td width='15%'><label>"+ aData[26] +"</label></td><td>" + aData[16] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_5' /></label></td><td>" + aData[16] + "</td>";
		if(aData[27].length > 1)
		sOut += "<td width='15%'><label>"+ aData[27] +"</label></td><td>" + aData[17] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_6' /></label></td><td>" + aData[17] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(aData[28].length > 1)
		sOut += "<td width='15%'><label>"+ aData[28] +"</label></td><td>" + aData[18] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_7' /></label></td><td>" + aData[18] + "</td>";
		if(aData[29].length > 1)
		sOut += "<td width='15%'><label>"+ aData[29] +"</label></td><td>" + aData[19] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_8' /></label></td><td>" + aData[19] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(aData[30].length > 1)
		sOut += "<td width='15%'><label>"+ aData[30] +"</label></td><td>" + aData[20] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_9' /></label></td><td>" + aData[20] + "</td>";
		if(aData[31].length > 1)
		sOut += "<td width='15%'><label>"+ aData[31] +"</label></td><td>" + aData[21] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_10' /></label></td><td>" + aData[21] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(aData[42].length > 1)
		sOut += "<td width='15%'><label>"+ aData[42] +"</label></td><td>" + aData[32] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_11' /></label></td><td>" + aData[32] + "</td>";
		if(aData[43].length > 1)
		sOut += "<td width='15%'><label>"+ aData[43] +"</label></td><td>" + aData[33] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_12' /></label></td><td>" + aData[33] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(aData[44].length > 1)
		sOut += "<td width='15%'><label>"+ aData[44] +"</label></td><td>" + aData[34] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_13' /></label></td><td>" + aData[34] + "</td>";
		if(aData[45].length > 1)
		sOut += "<td width='15%'><label>"+ aData[45] +"</label></td><td>" + aData[35] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_14' /></label></td><td>" + aData[35] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(aData[46].length > 1)
		sOut += "<td width='15%'><label>"+ aData[46] +"</label></td><td>" + aData[36] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_15' /></label></td><td>" + aData[36] + "</td>";
		if(aData[47].length > 1)
		sOut += "<td width='15%'><label>"+ aData[47] +"</label></td><td>" + aData[37] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_16' /></label></td><td>" + aData[37] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(aData[48].length > 1)
		sOut += "<td width='15%'><label>"+ aData[48] +"</label></td><td>" + aData[38] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_17' /></label></td><td>" + aData[38] + "</td>";
		if(aData[49].length > 1)
		sOut += "<td width='15%'><label>"+ aData[49] +"</label></td><td>" + aData[39] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_18' /></label></td><td>" + aData[39] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(aData[50].length > 1)
		sOut += "<td width='15%'><label>"+ aData[50] +"</label></td><td>" + aData[40] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_19' /></label></td><td>" + aData[40] + "</td>";
		if(aData[41].length > 1)
		sOut += "<td width='15%'><label>"+ aData[51] +"</label></td><td>" + aData[41] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_20' /></label></td><td>" + aData[41] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(aData[62].length > 1)
		sOut += "<td width='15%'><label>"+ aData[62] +"</label></td><td>" + aData[52] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_21' /></label></td><td>" + aData[52] + "</td>";
		if(aData[63].length > 1)
		sOut += "<td width='15%'><label>"+ aData[63] +"</label></td><td>" + aData[53] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_22' /></label></td><td>" + aData[53] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(aData[64].length > 1)
		sOut += "<td width='15%'><label>"+ aData[64] +"</label></td><td>" + aData[54] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_23' /></label></td><td>" + aData[54] + "</td>";
		if(aData[65].length > 1)
		sOut += "<td width='15%'><label>"+ aData[65] +"</label></td><td>" + aData[55] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_24' /></label></td><td>" + aData[55] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(aData[66].length > 1)
		sOut += "<td width='15%'><label>"+ aData[66] +"</label></td><td>" + aData[56] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_25' /></label></td><td>" + aData[56] + "</td>";
		if(aData[67].length > 1)
		sOut += "<td width='15%'><label>"+ aData[67] +"</label></td><td>" + aData[57] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_26' /></label></td><td>" + aData[57] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(aData[68].length > 1)
		sOut += "<td width='15%'><label>"+ aData[68] +"</label></td><td>" + aData[58] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_27' /></label></td><td>" + aData[58] + "</td>";
		if(aData[69].length > 1)
		sOut += "<td width='15%'><label>"+ aData[69] +"</label></td><td>" + aData[59] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_28' /></label></td><td>" + aData[59] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(aData[70].length > 1)
		sOut += "<td width='15%'><label>"+ aData[70] +"</label></td><td>" + aData[60] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_29' /></label></td><td>" + aData[60] + "</td>";
		if(aData[71].length > 1)
		sOut += "<td width='15%'><label>"+ aData[71] +"</label></td><td>" + aData[61] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_30' /></label></td><td>" + aData[61] + "</td>";
		sOut += "</tr>";
		sOut += "</table>";
		return sOut;
	}
	
	var oTable;
	function sessionCallsDetails(id) 
	{
		
		var nTr = id.parentNode.parentNode;
		if ( id.src.match('minus') )
		{
		    /* This row is already open - close it */
		    id.src = "/wintersky-theme/images/ase/plus.png";
		    oTable.fnClose( nTr );
		}
		else
		{
           /* Open this row */
           id.src = "/wintersky-theme/images/ase/minus.png";
           var aData = oTable.fnGetData( nTr );
           oTable.fnOpen( nTr, fnFormatSessionDetails(aData), 'details');
		}
	}

	function createLink(id)
	{
		var tempurl = '<%=editURL2%>';
		tempurl = tempurl.replace("recId_value",id+"");
		displayPage(tempurl,"content-panel","showPage");	
	} 
	
	function historyPopup(id)
	{
		var tempurl = '<%=historyURL%>';
		tempurl = tempurl.replace("inventory_Repository_Index",id+"");
		modalPopup('<liferay-ui:message key="Inventory_Repo_History" />', tempurl);
	}   

	function renderURL(userId,userIndex)
	{
		<%
		long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement5231");
		String pName = "customerview_WAR_subscribermanagement5231";
		PortletURL pUsersURL = new PortletURLImpl(request, pName, plidVal, PortletRequest.RENDER_PHASE);
		pUsersURL.setWindowState(WindowState.NORMAL);
		pUsersURL.setParameter("mvcPath", "/ase/customerview_action");
		pUsersURL.setParameter("CMD", "view");
		String currentTime = String.valueOf(System.currentTimeMillis());
		%>
		var url = '<%=pUsersURL%>' + 
					'&_' + '<%=pName%>' + 
					'_recId=' + userIndex + 
					'&userId=' + userId + 
					'&refreshTime=<%=currentTime%>';
		return '<a href="' + url + '">' + userId + '</a>'
	}
	
	var oTable;
	//var searchColumns='table.customstatus';
	//var searchValues=''+$("#status").val();
	//var searchConditions=''+$("#statusCheck").val();
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls  = false;
		$('#whiteList-button').css('display', 'none');
		$('#blackList-button').css('display', 'none');
		$('#delete-button').css('display', 'none');
		$('#transfer-button').css('display', 'none');
		oTable = jQuery('#alepo-table').dataTable({
			"oColVis": {
                            "aiExclude": [ 22,23,24,25,26,27,28,29,30,31,42,43,44,45,46,47,48,49,50,51,62,63,64,65,66,67,68,69,70,71]
                     },
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				var ssearch = getSearchCriteria('searchInventoryRepository');
				var inventoryStatus = $('#status').val();	
				var inventoryStatusCheck = $('#status').find('option:selected').attr("class");
				var queryID = "inventoryrepositoryheldstatus.list";
				var searchColumns='SEARCH_COLUMNS';
				var searchValues='SEARCH_VALUES';
				var searchConditions='SEARCH_CONDITIONS';				
				if(inventoryStatusCheck == 'HELD') {
					queryID = "inventoryrepositoryheldstatus.list";						
				}else if(inventoryStatus == '' || inventoryStatus == 1 || inventoryStatus == 2 || inventoryStatus  == 3) {
					queryID = "allinventoryrepository.list";
				}else {							
					queryID = "inventoryrepository.list";
				}
				//alert(ssearch[searchColumns]);
				aoData.push( 						
						{ "name": "processorType",		"value": '<%=SQLTableAjaxProcessor.class.getName()%>'},
						{ "name": "queryId",			"value": queryID},
						{ "name": "searchColumns", 		"value": ssearch[searchColumns]},
						{ "name": "searchValues", 		"value": ssearch[searchValues]},
						{ "name": "searchConditions", 	"value": ssearch[searchConditions]}
					<%	if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null) {	%>
						,{ "name" : "appFilter", "value": 'table.inventoryrepository.location:'  + '<%=affiliateName%>' }
					<%	}	%>
				);
				$.ajax( {
						"dataType": 'json',
						"type": "POST",
						"url": sSource,
						"data": aoData,
						"success": function (json) {
							
							if (json.iTotalDisplayRecords == 0){
								showSearch('#searchInventoryRepository','#alepo-list');
							}
							else{
								hideSearch('#searchInventoryRepository','#alepo-list');
							}
							
							fnCallback(json);
						}
					});
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aoColumnDefs": [
								{"sName" : "details",
									"fnRender": function ( oObj ) {
										return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="sessionCallsDetails(this)">';
									}, "sClass": "table_colapse","bSortable": false, "aTargets": [0]
								},
								{"sName" : "table.inventoryrepository.inventoryitem", "bVisible": true, "bSortable": true ,"aTargets": [1]
								,
									"fnRender": function ( oObj ) {	
										return '<a href="javascript:;;" onclick="return createLink('+row[11]+')">' + row[1] + '</a>';
											}										
								},
								{"sName" : "table.users.userid", "bVisible": true, "bSortable": true,  "aTargets": [2],
									"fnRender": function ( oObj ) {									
										return renderURL(row[2],row[10]) ;
									}
								},
								{"sName" : "[d]table.inventoryrepository.dateofuse" , "bVisible": true, "bSortable":false,  "aTargets": [3],
									"fnRender": function ( oObj ) {
		                				return toDateTimeFormat(row[3]);
									}
								},
								{"sName" : "table.inventorytype.inventorytypename" , "bVisible": true, "bSortable":false,  "aTargets": [4]},
								{"sName" : "table.inventoryrepository.quarantineperiod repopqp" , "bVisible": false, "bSortable":false,  "aTargets": [5]},
								{"sName" : "[d]table.inventoryrepository.releasedate" , "bVisible": true, "bSortable": false,  "aTargets": [6],
											"fnRender": function ( oObj ) {
				                				return toDateTimeFormat(row[6]);
											}
								},
								{"sName" : "table.inventoryrepository.status" , "bVisible": true, "bSortable": false,  "aTargets": [7],
										"fnRender": function ( oObj ) {									
										 return renderStatus(row[5],row[79],row[7],row[72]);
									}
								},
								{"sName" : "table.inventoryrepository.batchNumber" , "bVisible": true, "bSortable": false,  "aTargets": [8]},
								{"sName" : "table.inventoryrepository.location" , "bVisible": true, "bSortable": false,  "aTargets": [9],
										
								},
								{"sName" : "table.inventoryrepository.userIndex" , "bVisible": false, "bSortable": false,  "aTargets": [10]},
								{"sName" : "table.inventoryrepository.inventoryrepositoryindex", "bVisible": false, "bSortable": false,  "aTargets": [11]},
								{"sName" : "table.inventoryrepository.inputdata1", "bVisible": false, "bSortable": false,  "aTargets": [12]},
								{"sName" : "table.inventoryrepository.inputdata2", "bVisible": false, "bSortable": false,  "aTargets": [13]},
								{"sName" : "table.inventoryrepository.inputdata3", "bVisible": false, "bSortable": false,  "aTargets": [14]},
								{"sName" : "table.inventoryrepository.inputdata4", "bVisible": false, "bSortable": false,  "aTargets": [15]},
								{"sName" : "table.inventoryrepository.inputdata5", "bVisible": false, "bSortable": false,  "aTargets": [16]},
								{"sName" : "table.inventoryrepository.inputdata6", "bVisible": false, "bSortable": false,  "aTargets": [17]},
								{"sName" : "table.inventoryrepository.inputdata7", "bVisible": false, "bSortable": false,  "aTargets": [18]},
								{"sName" : "table.inventoryrepository.inputdata8", "bVisible": false, "bSortable": false,  "aTargets": [19]},
								{"sName" : "table.inventoryrepository.inputdata9", "bVisible": false, "bSortable": false,  "aTargets": [20]},
								{"sName" : "table.inventoryrepository.inputdata10", "bVisible": false, "bSortable": false,  "aTargets": [21]},
								{"sName" : "table.inventorytype.inputdatalabel1" , "bVisible": false, "bSortable": false,  "aTargets": [22]},
								{"sName" : "table.inventorytype.inputdatalabel2" , "bVisible": false, "bSortable": false,  "aTargets": [23]},
								{"sName" : "table.inventorytype.inputdatalabel3" , "bVisible": false, "bSortable": false,  "aTargets": [24]},
								{"sName" : "table.inventorytype.inputdatalabel4" , "bVisible": false, "bSortable": false,  "aTargets": [25]},
								{"sName" : "table.inventorytype.inputdatalabel5" , "bVisible": false, "bSortable": false,  "aTargets": [26]},
								{"sName" : "table.inventorytype.inputdatalabel6" , "bVisible": false, "bSortable": false,  "aTargets": [27]},
								{"sName" : "table.inventorytype.inputdatalabel7" , "bVisible": false, "bSortable": false,  "aTargets": [28]},
								{"sName" : "table.inventorytype.inputdatalabel8" , "bVisible": false, "bSortable": false,  "aTargets": [29]},
								{"sName" : "table.inventorytype.inputdatalabel9" , "bVisible": false, "bSortable": false,  "aTargets": [30]},
								{"sName" : "table.inventorytype.inputdatalabel10" , "bVisible": false, "bSortable": false,  "aTargets": [31]},
								{"sName" : "table.inventoryrepository.inputdata11", "bVisible": false, "bSortable": false,  "aTargets": [32]},
								{"sName" : "table.inventoryrepository.inputdata12", "bVisible": false, "bSortable": false,  "aTargets": [33]},
								{"sName" : "table.inventoryrepository.inputdata13", "bVisible": false, "bSortable": false,  "aTargets": [34]},
								{"sName" : "table.inventoryrepository.inputdata14", "bVisible": false, "bSortable": false,  "aTargets": [35]},
								{"sName" : "table.inventoryrepository.inputdata15", "bVisible": false, "bSortable": false,  "aTargets": [36]},
								{"sName" : "table.inventoryrepository.inputdata16", "bVisible": false, "bSortable": false,  "aTargets": [37]},
								{"sName" : "table.inventoryrepository.inputdata17", "bVisible": false, "bSortable": false,  "aTargets": [38]},
								{"sName" : "table.inventoryrepository.inputdata18", "bVisible": false, "bSortable": false,  "aTargets": [39]},
								{"sName" : "table.inventoryrepository.inputdata19", "bVisible": false, "bSortable": false,  "aTargets": [40]},
								{"sName" : "table.inventoryrepository.inputdata20", "bVisible": false, "bSortable": false,  "aTargets": [41]},
								{"sName" : "table.inventorytype.inputdatalabel11" , "bVisible": false, "bSortable": false,  "aTargets": [42]},
								{"sName" : "table.inventorytype.inputdatalabel12" , "bVisible": false, "bSortable": false,  "aTargets": [43]},
								{"sName" : "table.inventorytype.inputdatalabel13" , "bVisible": false, "bSortable": false,  "aTargets": [44]},
								{"sName" : "table.inventorytype.inputdatalabel14" , "bVisible": false, "bSortable": false,  "aTargets": [45]},
								{"sName" : "table.inventorytype.inputdatalabel15" , "bVisible": false, "bSortable": false,  "aTargets": [46]},
								{"sName" : "table.inventorytype.inputdatalabel16" , "bVisible": false, "bSortable": false,  "aTargets": [47]},
								{"sName" : "table.inventorytype.inputdatalabel17" , "bVisible": false, "bSortable": false,  "aTargets": [48]},
								{"sName" : "table.inventorytype.inputdatalabel18" , "bVisible": false, "bSortable": false,  "aTargets": [49]},
								{"sName" : "table.inventorytype.inputdatalabel19" , "bVisible": false, "bSortable": false,  "aTargets": [50]},
								{"sName" : "table.inventorytype.inputdatalabel20" , "bVisible": false, "bSortable": false,  "aTargets": [51]},
								{"sName" : "table.inventoryrepository.inputdata21", "bVisible": false, "bSortable": false,  "aTargets": [52]},
								{"sName" : "table.inventoryrepository.inputdata22", "bVisible": false, "bSortable": false,  "aTargets": [53]},
								{"sName" : "table.inventoryrepository.inputdata23", "bVisible": false, "bSortable": false,  "aTargets": [54]},
								{"sName" : "table.inventoryrepository.inputdata24", "bVisible": false, "bSortable": false,  "aTargets": [55]},
								{"sName" : "table.inventoryrepository.inputdata25", "bVisible": false, "bSortable": false,  "aTargets": [56]},
								{"sName" : "table.inventoryrepository.inputdata26", "bVisible": false, "bSortable": false,  "aTargets": [57]},
								{"sName" : "table.inventoryrepository.inputdata27", "bVisible": false, "bSortable": false,  "aTargets": [58]},
								{"sName" : "table.inventoryrepository.inputdata28", "bVisible": false, "bSortable": false,  "aTargets": [59]},
								{"sName" : "table.inventoryrepository.inputdata29", "bVisible": false, "bSortable": false,  "aTargets": [60]},
								{"sName" : "table.inventoryrepository.inputdata30", "bVisible": false, "bSortable": false,  "aTargets": [61]},
								{"sName" : "table.inventorytype.inputdatalabel21" , "bVisible": false, "bSortable": false,  "aTargets": [62]},
								{"sName" : "table.inventorytype.inputdatalabel22" , "bVisible": false, "bSortable": false,  "aTargets": [63]},
								{"sName" : "table.inventorytype.inputdatalabel23" , "bVisible": false, "bSortable": false,  "aTargets": [64]},
								{"sName" : "table.inventorytype.inputdatalabel24" , "bVisible": false, "bSortable": false,  "aTargets": [65]},
								{"sName" : "table.inventorytype.inputdatalabel25" , "bVisible": false, "bSortable": false,  "aTargets": [66]},
								{"sName" : "table.inventorytype.inputdatalabel26" , "bVisible": false, "bSortable": false,  "aTargets": [67]},
								{"sName" : "table.inventorytype.inputdatalabel27" , "bVisible": false, "bSortable": false,  "aTargets": [68]},
								{"sName" : "table.inventorytype.inputdatalabel28" , "bVisible": false, "bSortable": false,  "aTargets": [69]},
								{"sName" : "table.inventorytype.inputdatalabel29" , "bVisible": false, "bSortable": false,  "aTargets": [70]},
								{"sName" : "table.inventorytype.inputdatalabel30" , "bVisible": false, "bSortable": false,  "aTargets": [71]},
								{"sName" : "table.inventorytype.quarantineperiod typeqp" , "bVisible": false, "bSortable": false,  "aTargets": [72]},
								{"sName" : "[d]table.inventoryrepository.createDate" , "bVisible": false, "bSortable": false,  "aTargets": [73],
									"fnRender": function ( oObj ) {
		                				return toDateTimeFormat(row[73]);
									}	
								},
								{"sName" : "table.inventoryrepository.cost" , "bVisible": false, "bSortable": false,  "aTargets": [74],
									"fnRender": function ( oObj ) {
		                					return currencyFormater(row[74],'<%=currencyPattern%>');
									}	
								},
								{"sName" : "table.inventoryrepository.serialNumber" , "bVisible": false, "bSortable": false,  "aTargets": [75]},
								{"sName" : "table.inventoryrepository.totalCapacity" , "bVisible": false, "bSortable": false,  "aTargets": [76]},
								{"sName" : "table.inventoryrepository.availableCapacity" , "bVisible": false, "bSortable": false,  "aTargets": [77],
									"fnRender": function( oObj ){
										 return row[77];
									}
								},
								{"sName" : "table.inventoryrepository.reservedCapacity" , "bVisible": false, "bSortable": false,  "aTargets": [78]},
								{"sName" : "[d]table.inventoryrepository.releasedate" , "bVisible": false, "bSortable": false,  "aTargets": [79]},
								{"sName" : "table.inventorytype.isAutoAccept" , "bVisible": false, "bSortable":false,        "aTargets": [80],
										"fnRender": function( oObj ){
										 return capitalize(row[80]);
									}
								},
								<%if(showHistoryLink){%>
								{"sName" : "history" , "bSortable": false, "aTargets": [81],
									"fnRender": function( oObj ){
										 return '<a href="javascript:;;" onclick="return historyPopup('+row[11]+')">History</a>';
									}
								},
								{"sName" : "checkBox" , "bSortable": false, "aTargets": [82],
									"fnRender": function( oObj ){
										 return "<center>&nbsp;&nbsp;<input type='checkbox' name='" + "<%=plns%>" + "deleteItem' value='" + row[11] + "-"+row[7]+"-"+row[9]+"' onClick='"
											+ "" + "checkAllRevInventory(this);' /></center>"
											+"<input type='hidden' id='isAutoAccept-" + row[11]+"' value='"+row[80]+"'/>";
									}
								}
								<%}else{%>
								{"sName" : "checkBox" , "bSortable": false, "aTargets": [81],
									"fnRender": function( oObj ){
										 return "<center>&nbsp;&nbsp;<input type='checkbox' name='" + "<%=plns%>" + "deleteItem' value='" + row[11] + "-"+row[7]+"-"+row[9]+"' onClick='"
											+ "" + "checkAllRevInventory(this);' /></center>"
											+"<input type='hidden' id='isAutoAccept-" + row[11]+"' value='"+row[80]+"'/>";
									}
								}
								<%}%>
				     		]
		});
	});
	
	function renderStatus(inveRepoQuranTime,releasedOn,status, ineventypeQuarTime)
	{		
		if(status==0 && inveRepoQuranTime > 0 && releasedOn){
			var releaseDate = new Date(releasedOn);
			releaseDate.setDate(releaseDate.getDate() + parseInt(inveRepoQuranTime));
			if (releaseDate > currentDate) {  
				return 'Held';
	        } 
		}
		else if(status==0 && ineventypeQuarTime > 0 && releasedOn){
			var releaseDate = new Date(releasedOn);
			releaseDate.setDate(releaseDate.getDate() + parseInt(ineventypeQuarTime));
			if (releaseDate > currentDate) {  
				return 'Held';
	        } 
		}
		return statusMap[status];
	}
	
	
	
	function showPage(data){
		$("#search-list-panel").hide();
		$("#content-panel").show();
	}
	
		function openTransferNotePopUp(downloadFilePath){
			if(downloadFilePath.endsWith(".pdf"))
			{
				window.open('<%=downloadResource%>&fileName='+downloadFilePath);	
			}
			else
			{
				window.open('<%=downloaderrorResource%>&fileName='+downloadFilePath);	
			}

		
		return false;
	}
	

</script>
<form id="alepo-list" name="<portlet:namespace/>fm" action="<%=actionURL%>"
	method="post">
	<div class="actions">
	
	<% if(isShowable("addButton")){%>
	<input id="add-button" type="Button"
		value="<liferay-ui:message key="ADD_INVENTORY_REPOSITORY"/>"
		onClick="displayPage('<%=addURL.toString()%>','content-panel','showPage');"/>
	
	<% }%>
	<% if(isShowable("deleteButton")){%>
	<input id="delete-button" class="delete-button" type="Button"
		value="<liferay-ui:message key="DELETE"/>"
		onClick="javascript: confirmDelRecordsInventory('delmultiple', '<%=actionURL.toString()%>',oTable,'#alepo-list');" style="display: none;" />
	<% }%>
	
	<input id="blackList-button" type="Button" value="<liferay-ui:message key="INVENTORY_REPOSITORY_BUTTON_BLACKLIST"/>" style="display: none;"
		   onClick="javascript:confirmDelRecordsInventory('multipleBlackList','<%=blackListURL.toString()%>',oTable,'#alepo-list');"/>
	
	
	<input id="whiteList-button" type="Button" value="<liferay-ui:message key="INVENTORY_REPOSITORY_BUTTON_WHITELIST"/>" style="display: none;"
		   onClick="javascript:confirmDelRecordsInventory('multipleWhiteList','<%=whiteListURL.toString()%>',oTable,'#alepo-list');"/>	

	<% if(isShowable("transferButton")){%>
	<input id="transfer-button" type="Button" value="<liferay-ui:message key="INVENTORY_REPOSITORY_BUTTON_TRANSFER"/>" style="display:none;"
		   onClick="javascript:transferInventory('<%= editURL %>','<%=plns%>');"/>	
	<% }%>
	<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchInventoryRepository','#alepo-list');" />
	<%if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null && RoleBasedAccessUtility.getInstance().hasRole("POS Admin",user.getUserId())){%>
	<input id="Inventory_depletion" type="Button" value="<liferay-ui:message key="Inventory_depletion"/>" 
		   onClick="modalPopup('<liferay-ui:message key="Inventory_depletion" />','<%=depletion%>','');"/>
	
	<%}%>
	<% if(isShowable("bulktransferButton")){%>
		<input id="bulk-transfer-button" type="Button" value="&#8644  <liferay-ui:message key="INVENTORY_REPOSITORY_BUTTON_BULK_TRANSFER"/>" style=""
		   onClick="javascript:modalPopup('<liferay-ui:message key="INVENTORY_REPOSITORY_BULK_TRANSFER" />', '<%= bulkTransferPopupUrl %>', '');"/>	
	<%}%>
	</div>
	<br/>
<table id="alepo-table" class="display">
	<thead> 
		<tr class="portlet-section-header results-header">
			<th></th> 
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INVENTORY_ITEM" /></th> 
			<th><liferay-ui:message key="USER_ID" /></th> 
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_DATE_OF_USE" /></th> 
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INVENTORYTYPE_NAME" /></th> 
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_QUARANTINE_PERIOD" /></th> 
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_RELEASE_DATE" /></th> 
			<th><liferay-ui:message key="STATUS" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_BATCH_NUMBER" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_LOCATION" /></th>
			<th><liferay-ui:message key="USER_INDEX" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INDEX" /></th> 
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_1" /></th> 
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_2" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_3" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_4" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_5" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_6" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_7" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_8" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_9" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_10" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL1" /></th> 
			<th><liferay-ui:message key="INPUT_DATA_LABEL2" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL3" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL4" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL5" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL6" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL7" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL8" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL9" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL10" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_11" /></th> 
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_12" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_13" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_14" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_15" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_16" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_17" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_18" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_19" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_20" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL11" /></th> 
			<th><liferay-ui:message key="INPUT_DATA_LABEL12" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL13" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL14" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL15" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL16" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL17" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL18" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL19" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL20" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_21" /></th> 
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_22" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_23" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_24" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_25" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_26" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_27" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_28" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_29" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_30" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL21" /></th> 
			<th><liferay-ui:message key="INPUT_DATA_LABEL22" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL23" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL24" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL25" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL26" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL27" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL28" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL29" /></th>
			<th><liferay-ui:message key="INPUT_DATA_LABEL30" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_QUARANTINE_PERIOD" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_CREATE_DATE" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_COST" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_SERIAL_NO" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_TOTALCAPACITY" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_AVAILABLECAPACITY" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_RESERVEDCAPACITY" /></th>
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_RELEASE_DATE" /></th> 
			<th><liferay-ui:message key="inventorytype_isAutoAccept" /></th>
			<%if(showHistoryLink){%> 
			<th><liferay-ui:message key="INVENTORY_REPOSITORY_HISTORY" /></th> 
			<th><%=checkBox1%></th>
			<%}else{ %>
			<th><%=checkBox1%></th>
			<%} %>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td colspan="11" class="dataTables_empty">Loading data from server</td>
		</tr>
	</tbody>
</table>
</form>