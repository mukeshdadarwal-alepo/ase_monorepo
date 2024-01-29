






<%@ page import="com.alepo.se.crm.inventory.model.InventoryRepository"%>
<%@ page import="com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil"%>
<%@ page import="com.alepo.se.workflow.utils.AjaxHelper"%>
<%@page import="com.liferay.portal.kernel.model.Layout"%>

<%@ include file="../init.jsp" %>
<%@ page import="java.io.File"%>
<%
long timeStamp=new Date().getTime();
%>
<script type="text/javascript" src="<%=ctxPath%>/js/inventoryrepository.js?t=<%=timeStamp%>">
</script>
<%
	ResourceURL downloadResource = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
  	downloadResource.setParameter("mvcPath", "/inventorytype/inventorytype_view.jsp");
  	downloadResource.setParameter("dir", "stock_transfer_notes");
  	downloadResource.setParameter("group", "Misc");
  	downloadResource.setParameter("key", "GlobalFileBasePath");
  	downloadResource.setParameter("downloadRequest", "downloadRequest");
	String dir =  "logs" + File.separator + "import" + File.separator;
	ResourceURL downloaderrorResource = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
  	downloaderrorResource.setParameter("mvcPath", "/inventorytype/inventorytype_view.jsp");
  	downloaderrorResource.setParameter("dir", dir);
  	downloaderrorResource.setParameter("downloadRequest", "downloadRequest");
	
	int countColumn = 0;
    String strutsPath = "/ase/inventoryrepository_action";
    
    actionURL.setParameter("CMD", "deleteInventoryItem");
    actionURL.setParameter("ENTITY", InventoryRepository.class.getName());
    String checkBox1 = "<input type='checkbox' name='" + plns + "check' onClick='checkAllInventory(this);'/>";
    
    PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    editURL.setParameter("mvcPath","/inventoryrepository/inventorytransfer_form.jsp");
    editURL.setParameter("CMD","transfer");
	editURL.setParameter("origAffiliateName","origAffiliateNameVal");
    editURL.setParameter("deleteItem","deleteItemVal");
    editURL.setWindowState(LiferayWindowState.POP_UP);
        
   
    PortletURL historyURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    historyURL.setParameter("mvcPath","/inventoryrepository/inventoryRepoHistory_list.jsp");
    historyURL.setParameter("CMD","inventoryRepHistory");
    historyURL.setParameter("inventoryRepositoryIndex","inventory_Repository_Index");
    historyURL.setWindowState(LiferayWindowState.POP_UP);

 
    PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    addURL.setParameter("mvcPath", "/inventoryrepository/inventoryrepository_form.jsp");
    addURL.setParameter("CMD", "form");
    addURL.setWindowState(LiferayWindowState.NORMAL);
    
    PortletURL blackListURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	blackListURL.setParameter("CMD", "doBlackList");
	blackListURL.setParameter("ENTITY", InventoryRepository.class.getName());
	
	PortletURL whiteListURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	whiteListURL.setParameter("CMD", "doWhiteList"); 
	whiteListURL.setParameter("ENTITY", InventoryRepository.class.getName());
	
	 PortletURL editURL2 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    editURL2.setParameter("mvcPath", "/inventoryrepository/inventoryrepository_edit.jsp");
     editURL2.setParameter("CMD", "edit");
     editURL2.setParameter("recId", "recId_value");
     editURL2.setWindowState(LiferayWindowState.NORMAL);
	
	PortletURL depletion = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    depletion.setParameter("mvcPath", "/inventoryrepository/inventorydepletion_form.jsp");
    depletion.setParameter("CMD", "depletion");
    depletion.setWindowState(LiferayWindowState.POP_UP);
    
	PortletURL bulkTransferPopupUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    bulkTransferPopupUrl.setParameter("mvcPath","/inventoryrepository/bulkTransfer_view.jsp");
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

$(document).ready(function() {
	// Add event listener for opening and closing details
	$('#oTableInventory-table tbody').on('click', 'td.dt-control', function() {
		var tr = $(this).closest('tr');
		var row = oTableInventory.row(tr);

		if (row.child.isShown()) {
			// This row is already open - close it
			row.child.hide();
			tr.removeClass('shown');
		} else {
			// Open this row
			row.child(fnFormatDetails(row.data())).show();
			tr.addClass('shown');
			
		}
	});
});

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

	

	
	function fnFormatDetails(row)
	{
		var sOut = '';
		sOut += "<table class='taglib-search-iterator' width='90%'>";
		sOut += "<tr>";
		if(row['inputdatalabel1'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel1'] +"</label></td><td>" + row['inputdata1'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_1' /></label></td><td>" + row['inputdata1'] + "</td>";	
		if(row['inputdatalabel2'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel2'] +"</label></td><td>" + row['inputdata2'] + "</td>";
		else	
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_2' /></label></td><td>" + row['inputdata2'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(row['inputdatalabel3'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel3'] +"</label></td><td>" + row['inputdata3'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_3' /></label></td><td>" + row['inputdata3'] + "</td>";
		if(row['inputdatalabel4'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel4'] +"</label></td><td>" + row['inputdata4'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_4' /></label></td><td>" + row['inputdata4'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(row['inputdatalabel5'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel5'] +"</label></td><td>" + row['inputdata5'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_5' /></label></td><td>" + row['inputdata5'] + "</td>";
		if(row['inputdatalabel6'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel6'] +"</label></td><td>" + row['inputdata6'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_6' /></label></td><td>" + row['inputdata6'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(row['inputdatalabel7'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel7'] +"</label></td><td>" + row['inputdata7'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_7' /></label></td><td>" + row['inputdata7'] + "</td>";
		if(row['inputdatalabel8'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel8'] +"</label></td><td>" + row['inputdata8'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_8' /></label></td><td>" + row['inputdata8'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(row['inputdatalabel9'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel9'] +"</label></td><td>" + row['inputdata9'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_9' /></label></td><td>" + row['inputdata9'] + "</td>";
		if(row['inputdatalabel10'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel10'] +"</label></td><td>" + row['inputdata10'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_10' /></label></td><td>" + row['inputdata10'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(row['inputdatalabel11'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel11'] +"</label></td><td>" + row['inputdata11'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_11' /></label></td><td>" + row['inputdata11'] + "</td>";
		if(row['inputdatalabel12'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel12'] +"</label></td><td>" + row['inputdata12'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_12' /></label></td><td>" + row['inputdata12'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(row['inputdatalabel13'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel13'] +"</label></td><td>" + row['inputdata13'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_13' /></label></td><td>" + row['inputdata13'] + "</td>";
		if(row['inputdatalabel14'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel14'] +"</label></td><td>" + row['inputdata14'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_14' /></label></td><td>" + row['inputdata14'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(row['inputdatalabel15'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel15'] +"</label></td><td>" + row['inputdata15'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_15' /></label></td><td>" + row['inputdata15'] + "</td>";
		if(row['inputdatalabel16'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel16'] +"</label></td><td>" + row['inputdata16'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_16' /></label></td><td>" + row['inputdata16'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(row['inputdatalabel17'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel17'] +"</label></td><td>" + row['inputdata17'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_17' /></label></td><td>" + row['inputdata17'] + "</td>";
		if(row['inputdatalabel18'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel18'] +"</label></td><td>" + row['inputdata18'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_18' /></label></td><td>" + row['inputdata18'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(row['inputdatalabel19'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel19'] +"</label></td><td>" + row['inputdata19'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_19' /></label></td><td>" + row['inputdata19'] + "</td>";
		if(row['inputdata20'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel20'] +"</label></td><td>" + row['inputdata20'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_20' /></label></td><td>" + row['inputdata20'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(row['inputdatalabel21'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel21'] +"</label></td><td>" + row['inputdata21'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_21' /></label></td><td>" + row['inputdata21'] + "</td>";
		if(row['inputdatalabel22'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel22'] +"</label></td><td>" + row['inputdata22'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_22' /></label></td><td>" + row['inputdata22'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(row['inputdatalabel23'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel23'] +"</label></td><td>" + row['inputdata23'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_23' /></label></td><td>" + row['inputdata23'] + "</td>";
		if(row['inputdatalabel23'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel23'] +"</label></td><td>" + row['inputdata24'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_24' /></label></td><td>" + row['inputdata24'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(row['inputdatalabel25'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel25'] +"</label></td><td>" + row['inputdata25'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_25' /></label></td><td>" + row['inputdata25'] + "</td>";
		if(row['inputdatalabel26'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel26'] +"</label></td><td>" + row['inputdata26'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_26' /></label></td><td>" + row['inputdata26'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(row['inputdatalabel27'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel27'] +"</label></td><td>" + row['inputdata27'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_27' /></label></td><td>" + row['inputdata27'] + "</td>";
		if(row['inputdatalabel28'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel28'] +"</label></td><td>" + row['inputdata28'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_28' /></label></td><td>" + row['inputdata28'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		if(row['inputdatalabel29'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel29'] +"</label></td><td>" + row['inputdata29'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_29' /></label></td><td>" + row['inputdata29'] + "</td>";
		if(row['inputdatalabel30'].length > 1)
		sOut += "<td width='15%'><label>"+ row['inputdatalabel30'] +"</label></td><td>" + row['inputdata30'] + "</td>";
		else
		sOut += "<td width='15%'><label><liferay-ui:message key='INVENTORY_REPOSITORY_INPUT_DATA_30' /></label></td><td>" + row['inputdata30'] + "</td>";
		sOut += "</tr>";
		sOut += "</table>";
		return sOut;
	}
	

	// function sessionCallsDetails(id) 
	// {
		
	// 	var nTr = id.parentNode.parentNode;
	// 	if ( id.src.match('minus') )
	// 	{
	// 	    /* This row is already open - close it */
	// 	    id.src = "/wintersky-theme/images/ase/plus.png";
	// 	    oTable.fnClose( nTr );
	// 	}
	// 	else
	// 	{
    //        /* Open this row */
    //        id.src = "/wintersky-theme/images/ase/minus.png";
    //        var aData = oTable.fnGetData( nTr );
    //        oTable.fnOpen( nTr, fnFormatSessionDetails(aData), 'details');
	// 	}
	// }

	function createLink(id)
	{
		var tempurl = '<%=editURL2%>';
		tempurl = tempurl.replace("recId_value",id+"");
		console.log(tempurl);
		location.href=tempurl;
		//displayPage(tempurl,"content-panel","showPage");	

	} 
	
	function historyPopup(id)
	{
		var tempurl = '<%=historyURL%>';
		tempurl = tempurl.replace("inventory_Repository_Index",id+"");
		modalPopup('<liferay-ui:message key="Inventory_Repo_History" />', tempurl,800,500);
	}   

	function renderURL(userId,userIndex)
	{
		<%
		Layout layout1=LayoutLocalServiceUtil.getFriendlyURLLayout(themeDisplay.getScopeGroupId(), true, "/360view");
		PortletURL pUsersURL =  PortletURLFactoryUtil.create(request, "customerview_WAR_subscribermanagement", layout1.getPlid(), PortletRequest.RENDER_PHASE);
		pUsersURL.setWindowState(LiferayWindowState.NORMAL);
		pUsersURL.setParameter("mvcPath", "/360customerview/view.jsp");
		pUsersURL.setParameter("CMD", "view");
		String currentTime = String.valueOf(System.currentTimeMillis());
		%>
		var url = '<%=pUsersURL%>' + 
					'&_customerview_WAR_subscribermanagement' + 
					'_recId=' + userIndex + 
					'&userId=' + userId + 
					'&refreshTime=<%=currentTime%>';
		return '<a href="' + url + '">' + userId + '</a>'
	}
	
	
	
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

	function getAppFilter(formId, data)
	{	
		var inventoryStatus = $('#status').val();	
		var inventoryStatusCheck = $('#status').find('option:selected').attr("class");
		var queryID = "inventoryrepositoryheldstatus.list";
		if(inventoryStatusCheck == 'HELD') {
			queryID = "inventoryrepositoryheldstatus.list";						
		}else if(inventoryStatus == '' || inventoryStatus == 1 || inventoryStatus == 2 || inventoryStatus  == 3) {
			queryID = "allinventoryrepository.list";
		}else {							
			queryID = "inventoryrepository.list";
		}
		data['queryId']=queryID;
		<%	if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null) {	%>
			data['appFilter']="table.inventoryrepository.location:"+ "<%=affiliateName%>";
	<%	}	%>
	}

	

</script>
<%-- <form id="alepo-list" name="<portlet:namespace/>fm" action="<%=actionURL%>"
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
</form> --%>
<alepo-datatable:datatable tableIdentifier="oTableInventory" 
		datatableColumns="
				checkbox,
				table.inventoryrepository.inventoryitem,
				table.users.userid,
				[d]table.inventoryrepository.dateofuse,
				table.inventorytype.inventorytypename,
				table.inventoryrepository.quarantineperiod@repopqp,
				table.inventoryrepository.status,
				table.inventoryrepository.batchNumber,
				table.inventoryrepository.location,
				table.inventoryrepository.userIndex,
				table.inventoryrepository.inventoryrepositoryindex,
				table.inventoryrepository.inputdata1,
				table.inventoryrepository.inputdata2,
				table.inventoryrepository.inputdata3,
				table.inventoryrepository.inputdata4,
				table.inventoryrepository.inputdata5,
				table.inventoryrepository.inputdata6,
				table.inventoryrepository.inputdata7,
				table.inventoryrepository.inputdata8,
				table.inventoryrepository.inputdata9,
				table.inventoryrepository.inputdata10,
				table.inventorytype.inputdatalabel1,
				table.inventorytype.inputdatalabel2,
				table.inventorytype.inputdatalabel3,
				table.inventorytype.inputdatalabel4,
				table.inventorytype.inputdatalabel5,
				table.inventorytype.inputdatalabel6,
				table.inventorytype.inputdatalabel7,
				table.inventorytype.inputdatalabel8,
				table.inventorytype.inputdatalabel9,
				table.inventorytype.inputdatalabel10,
				table.inventoryrepository.inputdata11,
				table.inventoryrepository.inputdata12,
				table.inventoryrepository.inputdata13,
				table.inventoryrepository.inputdata14,
				table.inventoryrepository.inputdata15,
				table.inventoryrepository.inputdata16,
				table.inventoryrepository.inputdata17,
				table.inventoryrepository.inputdata18,
				table.inventoryrepository.inputdata19,
				table.inventoryrepository.inputdata20,
				table.inventorytype.inputdatalabel11,
				table.inventorytype.inputdatalabel12,
				table.inventorytype.inputdatalabel13,
				table.inventorytype.inputdatalabel14,
				table.inventorytype.inputdatalabel15,
				table.inventorytype.inputdatalabel16,
				table.inventorytype.inputdatalabel17,
				table.inventorytype.inputdatalabel18,
				table.inventorytype.inputdatalabel19,
				table.inventorytype.inputdatalabel20,
				table.inventoryrepository.inputdata21,
				table.inventoryrepository.inputdata22,
				table.inventoryrepository.inputdata23,
				table.inventoryrepository.inputdata24,
				table.inventoryrepository.inputdata25,
				table.inventoryrepository.inputdata26,
				table.inventoryrepository.inputdata27,
				table.inventoryrepository.inputdata28,
				table.inventoryrepository.inputdata29,
				table.inventoryrepository.inputdata30,
				table.inventorytype.inputdatalabel21,
				table.inventorytype.inputdatalabel22,
				table.inventorytype.inputdatalabel23,
				table.inventorytype.inputdatalabel24,
				table.inventorytype.inputdatalabel25,
				table.inventorytype.inputdatalabel26,
				table.inventorytype.inputdatalabel27,
				table.inventorytype.inputdatalabel28,
				table.inventorytype.inputdatalabel29,
				table.inventorytype.inputdatalabel30,
				table.inventorytype.quarantineperiod@typeqp,
				[d]table.inventoryrepository.createDate,
				table.inventoryrepository.cost,
				table.inventoryrepository.serialNumber,
				table.inventoryrepository.totalCapacity,
				table.inventoryrepository.availableCapacity,
				table.inventoryrepository.reservedCapacity,
				[d]table.inventoryrepository.releasedate,
				table.inventorytype.isAutoAccept,
				history,
				null" 
		queryId="inventoryrepository.list"
		processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
		entityClass="<%=InventoryRepository.class.getName()%>"
		languageKeyPrefix="INVENTORY_REPOSITORY"
		sortedColumnIndex="1,2" 
		hidddenColumnsIndex="5,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34,35,36,37,38,39,40,41,42,43,44,45,46,47,48,49,50,51,52,53,54,55,56,57,58,59,60,61,62,63,64,65,66,67,68,69,70,71,72,73" 
		deleteVisible="false" 
		linkColumnIndex="1"
	    deleteKeyColumnIndex="1"
		addVisible="false" 
		showUpdateLink="false" 
		addUpdateWithPopup="false"
		usePostMethod="true"
		beforecallbackfunction="getAppFilter">
		
		<fnrender columnIndex="0">
        	return "<input type='checkbox' name='deleteItem' value='" + row['inventoryrepositoryindex'] 
        		+ "-"+renderStatus(row['quarantineperiod@repopqp'],row['releasedate'],row['status'],row['quarantineperiod@typeqp'])
        		+"-"+row['location']+"' onClick='"+ "" + "checkAllRevInventory(this);' />";
    	</fnrender>
		<fnrender columnIndex="1">
        	return  '<a href="javascript:;;" onclick="return createLink('+row['inventoryrepositoryindex']+')">' + row['inventoryitem'] + '</a>';
    	</fnrender>
    	<fnrender columnIndex="2">
        	return renderURL(row['userid'],row['userIndex']) ;
    	</fnrender>
		<fnrender columnIndex="3">
        	return toDateTimeFormat(row['dateofuse']);
    	</fnrender> 
    	<fnrender columnIndex="6">
        	return renderStatus(row['quarantineperiod@repopqp'],row['releasedate'],row['status'],row['quarantineperiod@typeqp']);
    	</fnrender>
    	

		<fnrender columnIndex="72">
        	return toDateTimeFormat(row['createDate']);
    	</fnrender>
		<fnrender columnIndex="73">
		    return currencyFormater(row['cost'],'<%=currencyPattern%>');
		</fnrender>
		<fnrender columnIndex="76">
		   return row['availableCapacity'];
		</fnrender>
		<fnrender columnIndex="78">
        	return toDateTimeFormat(row['releasedate']);
    	</fnrender>
		<fnrender columnIndex="79">
        	return capitalize(row['isAutoAccept']);
    	</fnrender>
		<fnrender columnIndex="80">
        	return '<a href="javascript:;;" onclick="return historyPopup('+row['inventoryrepositoryindex']+')">History</a>';
    	</fnrender>
    	
    	<actionHTML>
		<% if(isShowable("addButton")){%>
	
			<input id="add-button" type="Button" class="float-right" value="<liferay-ui:message key="ADD_INVENTORY_REPOSITORY"/>" onClick="location.href='<%=addURL.toString()%>'" />
			
		<% }%>
	
	
			<input id="blackList-button" type="Button" value="<liferay-ui:message key="INVENTORY_REPOSITORY_BUTTON_BLACKLIST"/>" style="display: none;"
				onClick="javascript:confirmDelRecordsInventory('multipleBlackList','<%=blackListURL.toString()%>',oTable,'#alepo-list');"/>
			
			
			<input id="whiteList-button" type="Button" value="<liferay-ui:message key="INVENTORY_REPOSITORY_BUTTON_WHITELIST"/>" style="display: none;"
				onClick="javascript:confirmDelRecordsInventory('multipleWhiteList','<%=whiteListURL.toString()%>',oTable,'#alepo-list');"/>	
		

			<input id="delete-button" class="delete-button oTableInventory_delete-button float-right" type="Button" value="<liferay-ui:message key="DELETE"/>"
						onClick="javascript: confirmDelRecordsInventory('delmultiple', '<%=actionURL.toString()%>','oTableInventory','#alepo-list');" style="display: none;" />

			<input id="transfer-button" class="update-button oTableInventory_delete-button float-right" type="Button" value="<liferay-ui:message key="INVENTORY_REPOSITORY_BUTTON_TRANSFER"/>" style="display:none;"
						onClick="javascript:transferInventory('<%= editURL %>','<%=plns%>');"/>
			
			<%if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null && RoleBasedAccessUtility.getInstance().hasRole("POS Admin",user.getUserId())){%>
			<input id="Inventory_depletion" type="Button" value="<liferay-ui:message key="Inventory_depletion"/>" 
				onClick="modalPopup('<liferay-ui:message key="Inventory_depletion" />','<%=depletion%>','');"/>
	
			<%}%>
			<% if(isShowable("bulktransferButton")){%>
				<input id="bulk-transfer-button" type="Button" class="btn btn-primary float-right" value="&#8644 <liferay-ui:message key="INVENTORY_REPOSITORY_BUTTON_BULK_TRANSFER"/>" 
				onClick="javascript:modalPopup('<liferay-ui:message key="INVENTORY_REPOSITORY_BULK_TRANSFER" />', '<%= bulkTransferPopupUrl %>', '');"/>	
			<%}%>
			
				
		</actionHTML>

</alepo-datatable:datatable>