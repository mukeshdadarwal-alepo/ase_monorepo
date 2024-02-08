


<%@ include file="../init.jsp"%>



<%
	RoleBasedAccessUtility rbaUtility = RoleBasedAccessUtility.getInstance();
	String pushVariables="ADD_NO_SELECT=ADD_NO_SELECT";
	long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
	if (loggedInAffiliateIndex > 0) {
		pushVariables += "#appFilter=table.dor.affiliateIndex:" + loggedInAffiliateIndex;
	}

    renderURL.setParameter("mvcPath", "/returninventory/return.jsp");
    renderURL.setParameter("CMD", "return");
	renderURL.setParameter("dispatchOrderItems","replaceDispatchOrderItems");
    renderURL.setWindowState(LiferayWindowState.NORMAL);
%>
<style type="text/css">

</style>
<script type="text/javascript">
var orderItems = new Set();
$(document).ready(function() {
		// Add event listener for opening and closing details
		$('#oTableDispatchOrder-table').on('click', 'td.dt-control', function() {
			var tr = $(this).closest('tr');
			var row = oTableDispatchOrder.row(tr);

			if (row.child.isShown()) {
				// This row is already open - close it
				row.child.hide();
				tr.removeClass('shown');
			} else {
				// Open this row

				row.child(getTable(row.data())).show();
				tr.addClass('shown');
				loadDataTable(row.data(),"");
			}
		});
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	});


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
	function getTable(row) {
        var str = "";
        str = str + "<table id='alepo-dispatch-order-table-" + row['dispatchOrderIndex'] + "' class='display' >";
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

	function loadDataTable(row, checked) {

        jQuery('#alepo-dispatch-order-table-' + row['dispatchorderindex']).DataTable({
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
                'data': function(data,callback) {
                console.log("table.do.dispatchorderindex:" + row['dispatchorderindex']);
                    data['processorType'] = 'com.alepo.se.administrator.datatable.list.DataTableAjaxProcessor';
                    data['queryId'] = 'returnInventory.list.child';
                    data['appFilter'] = 'table.do.dispatchorderindex:' + row['dispatchorderindex'];
                    data['ADD_NO_SELECT'] = 'ADD_NO_SELECT';
                    return data;
                }
            },
            'drawCallback': function(settings) {
                var api = this.api();
            },
            'columnDefs': [{
                    'targets': 0,
                    'visible': true,
                    'orderable': false
                },
                {
                    'targets': 1,
                    'visible': false,
                    'orderable': false
                },
                {
                    'targets': 2,
                    'visible': true,
                    'orderable': true
                },
                {
                    'targets': 3,
                    'visible': true,
                    'orderable': true
                },
                {
                    'targets': 4,
                    'visible': true,
                    'orderable': false
                },
                {
                    'targets': 5,
                    'visible': true,
                    'orderable': false
                },
                {
                    'targets': 6,
                    'visible': false,
                    'orderable': false
                },
                {
                    'targets': 7,
                    'visible': true,
                    'orderable': false
                }
            ],
            'columns': [
             {
             'data': 'action',
             'name': 'action',
             'title': 'mapping_action'
             },
            {
                    'data': 'dispatchorderdetailindex',
                    'name': 'table.dod.dispatchorderdetailindex',
                    'title': 'mapping_dispatchorderdetailindex'
                },
                {
                    'data': 'dispatchorderindex',
                    'name': 'table.do.dispatchorderindex',
                    'title': 'mapping_dispatchorderindex'
                },
                {
                    'data': 'inventoryitem',
                    'name': 'table.ir.inventoryitem',
                    'title': 'mapping_inventoryitem'
                },
                {
                    'data': 'inventorytypename',
                    'name': 'table.it.inventorytypename',
                    'title': 'mapping_inventorytypename'
                },
                {
                    'data': 'serialnumber',
                    'name': 'table.dod.serialnumber',
                    'title': 'mapping_serialnumber'
                },
                {
                    'data': 'cost',
                    'name': 'table.dod.cost',
                    'title': 'mapping_cost'
                },
                {
                    'data': 'isreturned',
                    'name': 'table.dod.isreturned',
                    'title': 'mapping_isreturned'
                }

            ]
        });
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
			Action,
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
			null"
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
        processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
		hidddenColumnsIndex="6,7,8,11"
		deleteVisible="false"
		addVisible="false"
		addUpdateWithPopup="false">

		<fnrender columnIndex="0">
			var checkBox = '<input type="checkbox" name="deleteItem" id="dispatchOrder-' + row['dispatchorderindex'] + '"
						onClick="checksAllRev(' + row['dispatchorderindex'] + ');" />';
		return checkBox;
		</fnrender>

		 <actionHTML>
		  <alepo-core:button id="return-button" class="return-button btn btn-primary" style="" languageKey="RETURN"  onClick="javascript:goToReturn();"/>
		
		</actionHTML>
</alepo-datatable:datatable>