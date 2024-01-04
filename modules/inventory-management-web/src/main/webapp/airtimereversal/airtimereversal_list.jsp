<jsp:directive.page isELIgnored="false" />
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState" />
<jsp:directive.page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor" />
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="java.util.Map" />
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil" />
<jsp:directive.page import="com.liferay.portal.kernel.util.HttpUtil" />
<%
	RoleBasedAccessUtility rbaUtility = RoleBasedAccessUtility.getInstance();
	String pushVariables="ADD_NO_SELECT=ADD_NO_SELECT";
	long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
	if (loggedInAffiliateIndex > 0) {
		pushVariables += "#appFilter=table.dor.affiliateIndex:" + loggedInAffiliateIndex;
	}

    renderURL.setParameter("struts_action", "/ase/airtimereversal_action");
    renderURL.setParameter("CMD", "return");
	renderURL.setParameter("dispatchOrderItem","replaceDispatchOrderItem");
    renderURL.setWindowState(LiferayWindowState.POP_UP);
%>
<style type="text/css">

</style>
<script type="text/javascript">
	var orderItem = "";
	
	function displayPopup() {
		var url = returnRenderURL(orderItem);
		console.log(url);
		modalPopup('Reverse Airtime', url);
	}

	function returnRenderURL(recId){
		console.log(recId);
		var renderURL='<%=renderURL%>';
		renderURL = renderURL.replace('replaceDispatchOrderItem', recId);
		return renderURL;
	}
    
	function details(dispatchOrderIndex) {
		var img = document.getElementById("img-" + dispatchOrderIndex);
		var nTr = img.parentNode.parentNode;
		
		if (img.src.match('plus')){
			img.src = "/wintersky-theme/images/ase/minus.png";
			var aData = oTableDispatchOrder.fnGetData(nTr);
			oTableDispatchOrder.fnOpen(nTr, getTable(dispatchOrderIndex), 'details');
			loadDataTable(dispatchOrderIndex,"");
		}
		else if (img.src.match('minus')) {
			/* This row is already open - close it */
			img.src = "/wintersky-theme/images/ase/plus.png";
			oTableDispatchOrder.fnClose(nTr);
			var aData = oTableDispatchOrder.fnGetData(nTr);
		} 
	}
	function getTable(dispatchOrderIndex) {
        var str = "";
        str = str + "<table id='alepo-dispatch-order-table-" + dispatchOrderIndex + "' class='display' >";
        str = str + "<thead>";
        str = str + "	<tr class='portlet-section-header results-header'>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="SR_NO" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="DISPATCHORDERINDEX" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="INVENTORYITEM" />";
        str = str + "</th>";
		str = str + "<th>";
        str = str + "<liferay-ui:message key="INVENTORYTYPENAME" />";
        str = str + "</th>";
        str = str + "<th>";	
        str = str + "<liferay-ui:message key="SERIALNUMBER" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="COST" />";
        str = str + "</th>";
		str = str + "<th>";
        str = str + "<liferay-ui:message key="ISRETURNED" />";
        str = str + "</th>";
		str = str + "<th>";
        str = str + "<liferay-ui:message key="ACTION" />";
        str = str + "</th>";
        str = str + "</tr>";
        str = str + "</thead>";
        str = str + "<tbody>";
        str = str + "<tr class='odd'>";
        str = str + "<td colspan='14' class='dataTables_empty' >Loading data from server</td>";
        str = str + "</tr>";
        str = str + "</tbody>";
        str = str + "</table>";
        return str;
    }
	function loadDataTable(dispatchOrderIndex,checked) {
        var oTableChildMbrUsers;
        var searchColumnsChild = '';
        var searchValuesChild = '';
        var searchConditionsChild = '';
        //code to start data Table
		//console.log("checking " + checked + " **" +dispatchOrderIndex);
        TableToolsInit.sSwfPath = swfPath;
        TableToolsInit.oFeatures.bPrint = false;
        TableToolsInit.oFeatures.bCopy = false;
        TableToolsInit.oFeatures.bXls = false;
        oTableChildMbrUsers = jQuery('#alepo-dispatch-order-table-' + dispatchOrderIndex + '').dataTable({
            "bProcessing": true,
            "bServerSide": true,
            "sAjaxSource": serverProcessingPath,
            "fnServerData": function(sSource, aoData, fnCallback) {
                aoData.push({
                    "name": "processorType",
                    "value": '<%=SQLTableAjaxProcessor.class.getName()%>'
                }, {
                    "name": "queryId",
                    "value": "airtimereversal.list.child"
                }, {
                    "name": "appFilter",
                    "value": 'table.do.dispatchorderindex:' + dispatchOrderIndex
                }, {
                    "name": "ADD_NO_SELECT",
                    "value": "ADD_NO_SELECT"
                });
                jQuery.getJSON(sSource, aoData, function(json) {
                    fnCallback(json);
                });
            },
            "sPaginationType": "full_numbers",
            "sDom": 'rRt',
            "iDisplayLength": 1000,
            "bAutoWidth": false,
            "aaSorting": [[3, "asc"]],
            "aoColumnDefs": [{
                "sName": "table.dod.dispatchorderdetailindex",
                "bVisible": true,
                "bSortable": false,
                "aTargets": [0]
            }, {
                "sName": "table.do.dispatchorderindex",
                "bVisible": false,
                "bSortable": false,
                "aTargets": [1]
				
            }, {
                "sName": "table.ir.inventoryitem",
                "bVisible": true,
                "bSortable": true,
                "aTargets": [2]
            },{
                "sName": "table.it.inventorytypename",
                "bVisible": true,
                "bSortable": true,
                "aTargets": [3]
            }, {
                "sName": "table.dod.serialnumber",
                "bVisible": false,
                "bSortable": false,
                "aTargets": [4]
            }, {
                "sName": "table.dod.cost",
                "bVisible": true,
                "bSortable": false,
                "aTargets": [5],
				"fnRender": function ( oObj ) {
		               return currencyFormater(oObj.aData[5],'<%=currencyPattern%>');
				}	
            }
			, {
                "sName": "table.dod.isreturned",
                "bVisible": false,
                "bSortable": false,
                "aTargets": [6]
            }
			,  {
                "sName": "action",
                "bVisible": true,
                "bSortable": false,
                "aTargets": [7],
				"fnRender": function(oObj)
				{
					orderItem = oObj.aData[0];
					return '<a style="cursor:pointer" onClick="displayPopup();">' + "Reverse" +'<a>';
				}
            }]
        });
        // code end to populate dataTable
    }
</script>

<alepo-datatable:datatable tableIdentifier="oTableDispatchOrder" 
		datatableColumns="
			details,
			table.dor.dispatchorderindex,
			table.affiliates.affiliatename,
			table.user_.screenname,
			table.dor.customername,
			table.dor.customermobile,
			[cf]table.dor.taxtotal,
			[cf]table.dor.discounttotal,
			[cf]table.dor.costtotal,
			[cf]table.dor.totalpayable,
			[d]table.dor.dispatchdate,
			table.dor.downloadfilepath" 
		searchColumns="
			table.dor.dispatchorderindex,
			table.dor.customername,
			table.dor.customermobile,
			table.affiliates.affiliatename,
			table.user_.screenname,
			[d]table.dor.dispatchdate,
			table.dod.serialnumber
			"
		queryId="returnInventory.list"
		aaSorting="[[ 10, 'desc' ]]" 
		languageKeyPrefix="AIRTIMEREVERSAL"
		pushVariables="<%=pushVariables%>"
		entityClass="" 
		hidddenColumnsIndex="6,7,8,11" 
		deleteVisible="false" 
		addVisible="false" 
		addUpdateWithPopup="false">
		
		<fnrender columnIndex="0"> 
		  return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" id="img-' + oObj.aData[1] + '" onclick="details('+oObj.aData[1]+')">';
		  </fnrender>
		
		 <actionHTML>
		
		</actionHTML>
</alepo-datatable:datatable>

