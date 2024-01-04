


<jsp:directive.include file="../init.jsp" />



<%
	RoleBasedAccessUtility rbaUtility = RoleBasedAccessUtility.getInstance();
	String pushVariables="ADD_NO_SELECT=ADD_NO_SELECT";
	long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
	if (loggedInAffiliateIndex > 0) {
		pushVariables += "#appFilter=table.dor.affiliateIndex:" + loggedInAffiliateIndex;
	}

    renderURL.setParameter("mvcPath", "/ase/returninventory_action");
    renderURL.setParameter("CMD", "return");
	renderURL.setParameter("dispatchOrderItems","replaceDispatchOrderItems");
    renderURL.setWindowState(LiferayWindowState.POP_UP);
%>
<style type="text/css">

</style>
<script type="text/javascript">
var orderItems = new Set();

    
function goToReturn(){
	console.log(orderItems.size);
	if(orderItems.size==0){
		alert("Please select 1 or more order item(s) to return");
		return;
	}
	var url='<%=renderURL%>';
	
	console.log(orderItems);
	var dispatchOrderItems = Array.from(orderItems).join(',');
	//alert(dispatchOrderItems);
	url = url.replace('replaceDispatchOrderItems', dispatchOrderItems);
	//alert(url);
	modalPopup('Return Inventory', url);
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
                    "value": "returnInventory.list.child"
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
                "bVisible": true,
                "bSortable": false,
                "aTargets": [4]
            }, {
                "sName": "table.dod.cost",
                "bVisible": true,
                "bSortable": false,
                "aTargets": [5],
				"fnRender": function ( oObj ) {
		               return currencyFormater(row[5],'<%=currencyPattern%>');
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
					//console.log("checked ::::" + checked +""+row[6]);
					if(checked==="checked" && row[6]==0){
						//console.log("checked " + row[0]);
						orderItems.add( row[0] );
					}
					else if(checked=="unchecked" && row[6]==0){
						orderItems.delete( row[0] );
						//console.log("unchecked " + row[0] + "asjdhjsaf" + dispatchOrderIndex + "aw");
						
					}
					//alert(row[5]);
					var checkBox = '<input type="checkbox" name="dispatchOrderItem-' + row[1] + '" id="orderItemDetail-' + row[0] + '" onClick="checkAllSelected(' + row[1] + ',' + row[0] + '); " ' + (row[6]==1?'disabled':(checked=='checked'||orderItems.has(row[0])?'checked':' ' )) + ' />';
					
					return checkBox;
				}
            }]
        });
        // code end to populate dataTable
		console.log(orderItems);
    }
	function checkAllSelected(dispatchOrderIndex,orderItemDetail){
		var orderItemDetail = document.getElementById("orderItemDetail-" + orderItemDetail);
		
		if(orderItemDetail.checked == true){
			orderItems.add(orderItemDetail.getAttribute('id').split('-')[1]);
		}
		else{
			orderItems.delete(orderItemDetail.getAttribute('id').split('-')[1]);
		}
		console.log(orderItems);
		var items = document.getElementsByName("dispatchOrderItem-" + dispatchOrderIndex);
		for (var i = 0; i < items.length; i++){ 
			if(items[i].checked == false){
				document.getElementById("dispatchOrder-" + dispatchOrderIndex).checked = false;
				return;
			}
		}
		document.getElementById("dispatchOrder-" + dispatchOrderIndex).checked = true;
	}
	function checksAllRev(dispatchOrderIndex){
		var parent = document.getElementById("dispatchOrder-" + dispatchOrderIndex);
		var img = document.getElementById("img-" + dispatchOrderIndex);
		var nTr = img.parentNode.parentNode;
		if (parent.checked==true && img.src.match('plus')){
			img.src = "/wintersky-theme/images/ase/minus.png";
			var aData = oTableDispatchOrder.fnGetData(nTr);
			oTableDispatchOrder.fnOpen(nTr, getTable(dispatchOrderIndex), 'details');
			loadDataTable(dispatchOrderIndex,"checked");
					
		}
		else if (parent.checked==false && img.src.match('plus')){
			var aData = oTableDispatchOrder.fnGetData(nTr);
			oTableDispatchOrder.fnOpen(nTr, getTable(dispatchOrderIndex), 'details');
			loadDataTable(dispatchOrderIndex,"unchecked");
			oTableDispatchOrder.fnClose(nTr);
		}
		checkAllItems(dispatchOrderIndex);	
		console.log(orderItems);
	}
	function checkAllItems(dispatchOrderIndex){
		var parent = document.getElementById("dispatchOrder-" + dispatchOrderIndex);
		var items = document.getElementsByName("dispatchOrderItem-" + dispatchOrderIndex);
		if(parent.checked){			
			//alert(items.length);
			for (var i = 0; i < items.length && !items[i].disabled; i++){ 			
				items[i].checked = parent.checked;	
				//alert(items[i].getAttribute('id'));
				orderItems.add(items[i].getAttribute('id').split('-')[1]);
			}
		}
		else{
			for (var i = 0; i < items.length; i++){ 			
				items[i].checked = parent.checked;	
				orderItems.delete(items[i].getAttribute('id').split('-')[1]);
			}
		}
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
			table.dor.downloadfilepath,
			Action" 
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
		languageKeyPrefix="DISPATCHORDER"
		pushVariables="<%=pushVariables%>"
		entityClass="" 
		hidddenColumnsIndex="6,7,8,11" 
		deleteVisible="false" 
		addVisible="false" 
		addUpdateWithPopup="false">
		
		<fnrender columnIndex="0"> 
		  return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" id="img-' + row[1] + '" onclick="details('+row[1]+')">';
		  </fnrender>
		<fnrender columnIndex="12"> 
			var checkBox = '<input type="checkbox" name="deleteItem" id="dispatchOrder-' + row[1] + '" 
						onClick="checksAllRev(' + row[1] + ');" />';
		return checkBox;
		</fnrender>
		
		 <actionHTML>
		  <alepo-core:button id="return-button" class="return-button" style="" languageKey="RETURN"  onClick="javascript:goToReturn();"/>
		
		</actionHTML>
</alepo-datatable:datatable>
