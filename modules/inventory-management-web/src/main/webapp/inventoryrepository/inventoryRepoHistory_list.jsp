<%@ include file="../init.jsp" %>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="org.apache.commons.lang.StringUtils"%>

<script type="text/javascript">

<%
	String inventoryRepositoryIndex=ParamUtil.getString(request, "inventoryRepositoryIndex");
	String pushVariables="appFilter=table.inventoryrepositoryhistory.INVENTORYREPOSITORYINDEX:" +inventoryRepositoryIndex;
	Map<String,String> states =  ConfUtil.getConfiguration("admin", "", "InventoryStatus");
	
%>

var statusMap =  new Object();
<%
	Iterator<Map.Entry<String, String>>itr1 = states.entrySet().iterator();
	while (itr1.hasNext())
	{
		Map.Entry<String, String> entry = itr1.next();
%>
	statusMap['<%=entry.getKey()%>'] = '<%=entry.getValue()%>';
<%}%>

function renderStatus(inveRepoQuranTime,releasedOn,status)
{		
	if(status==0 && inveRepoQuranTime > 0 && releasedOn){
		var releaseDate = new Date(releasedOn);
		releaseDate.setDate(releaseDate.getDate() + parseInt(inveRepoQuranTime));
		if (releaseDate > currentDate) {  
			return 'Held';
        } 
	}
	return statusMap[status];
}

</script>

<alepo-datatable:datatable tableIdentifier="oTableCustomerDetails"
	datatableColumns="
	table.inventoryrepositoryhistory.inventoryRepositoryHistoryIndex,
	[d]table.inventoryrepositoryhistory.performedOn,
	table.inventoryrepositoryhistory.operation,
	table.inventoryrepositoryhistory.fromLocation,
	table.inventoryrepositoryhistory.fromLocationType,
	table.inventoryrepositoryhistory.toLocation,
    table.inventoryrepositoryhistory.toLocationType,
	table.inventoryrepositoryhistory.oldStatus,
	table.inventoryrepositoryhistory.newStatus,
	table.inventoryrepositoryhistory.PERFORMEDBY,
	table.inventoryrepositoryhistory.PERFORMEDBYType,
	table.inventoryrepositoryhistory.quarantineperiod,
	table.inventoryrepositoryhistory.ReleaseDate"
	searchColumns=""
	queryId="INVENTORYREPO_HISTORY.LIST"
	pushVariables="<%=pushVariables%>"
	languageKeyPrefix="INVENTORYREPO_HISTORY"
	entityClass="<%=InventoryRepositoryHistory.class.getName()%>" 
	hidddenColumnsIndex="0,4,6,10,11,12" addVisible="false" >
	<fnrender columnIndex="3"> 
		if(oObj.aData[4] && oObj.aData[4]!=''){
			return oObj.aData[3] +" ("+oObj.aData[4]+")";
		}else{
		    return oObj.aData[3]	
		}
	</fnrender>
      <fnrender columnIndex="5"> 
		if(oObj.aData[6] && oObj.aData[6]!=''){
			return oObj.aData[5]+" ("+oObj.aData[6]+")";
		 }else{
			return oObj.aData[5]
		 }
	</fnrender>
	<fnrender columnIndex="7"> 
		return renderStatus(oObj.aData[11],oObj.aData[12],oObj.aData[7]);
	</fnrender>
	<fnrender columnIndex="8"> 
		return renderStatus(oObj.aData[11],oObj.aData[12],oObj.aData[8]);
	</fnrender>
	<fnrender columnIndex="9"> 
		if(oObj.aData[10] && oObj.aData[10]!=''){
			return oObj.aData[9]+" ("+oObj.aData[10]+")";
		}else{
			return oObj.aData[9]
		 }
	</fnrender>
</alepo-datatable:datatable>