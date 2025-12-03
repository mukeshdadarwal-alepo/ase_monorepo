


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
    renderURL.setWindowState(LiferayWindowState.POP_UP);
%>
<style type="text/css">

</style>
<script type="text/javascript">
var orderItems = new Set();
$(document).ready(function() {
		$('#oTableDispatchOrder-table').on('click', 'td.dt-control', function() {
			var tr = $(this).closest('tr');
			var row = oTableDispatchOrder.row(tr);
			var icon = $(this).find('i');
			if (row.child.isShown()) {
				row.child.hide();
				tr.removeClass('shown');
				icon.removeClass('fa-angle-up').addClass('fa-angle-down');
			} else {
				row.child(getTable(row.data())).show();
				tr.addClass('shown');
				icon.removeClass('fa-angle-down').addClass('fa-angle-up');
				loadDataTable(row.data(),"");
			}
		});
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	});


function goToReturn(){
	console.log(orderItems.size);
	if(orderItems.size==0){
		alert("Please select 1 or more order item(s) to return or inventory is already returned");
		return;
	}
	var url='<%=renderURL%>';

	console.log(orderItems);
	var dispatchOrderItems = Array.from(orderItems).join(',');
	//alert(dispatchOrderItems);
	url = url.replace('replaceDispatchOrderItems', dispatchOrderItems);
	//alert(url);
	modalPopup('Return Inventory', url , 600 ,350);
}
	function getTable(row) {
        var str = "";
        str = str + "<table id='alepo-dispatch-order-table-" + row['dispatchorderindex'] + "' class='display' >";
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
            'pagingType': 'numbers',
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
                loadInnerDatatableCss();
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
                    'visible': true,
                    'orderable': false
                },
                {
                    'targets': 7,
                    'visible': false,
                    'orderable': false
                }
            ],
            'columns': [
	             {
		             'data': 'action',
		             'name': 'action',
		             'title': 'Action',
		             'render': function (  data, type, row  ) { 
		            	 if(checked==="checked" && row['isreturned']==0){
							orderItems.add( row['dispatchorderdetailindex'] );
						}
						else if(checked=="unchecked" && row['isreturned']==0){
							orderItems.delete( row['dispatchorderdetailindex'] );
						}
						var checkBox = '<input type="checkbox" name="dispatchOrderItem-' + row['dispatchorderindex'] + '" id="orderItemDetail-' + row['dispatchorderdetailindex'] + '" onClick="checkAllSelected(' + row['dispatchorderindex'] + ',' + row['dispatchorderdetailindex'] + '); " ' + (row['isreturned']==1?'disabled':(checked=='checked'||orderItems.has(row['dispatchorderdetailindex'])?'checked':' ' )) + ' />';
						
						return checkBox; }
	             },
	            {
                    'data': 'dispatchorderdetailindex',
                    'name': 'table.dod.dispatchorderdetailindex',
                    'title': 'Sr. No.'
                },
                {
                    'data': 'dispatchorderindex',
                    'name': 'table.do.dispatchorderindex',
                    'title': 'Dispatchorderindex'
                },
                {
                    'data': 'inventoryitem',
                    'name': 'table.ir.inventoryitem',
                    'title': 'INVENTORYITEM'
                },
                {
                    'data': 'inventorytypename',
                    'name': 'table.it.inventorytypename',
                    'title': 'Inventory Type'
                },
                {
                    'data': 'serialnumber',
                    'name': 'table.dod.serialnumber',
                    'title': 'Serial Number'
                },
                {
                    'data': 'cost',
                    'name': 'table.dod.cost',
                    'title': 'Cost',
                    'render': function (  data, type, row  ) { return currencyFormater(data,'<%=currencyPattern%>'); }
                },
                {
                    'data': 'isreturned',
                    'name': 'table.dod.isreturned',
                    'title': 'is Returned'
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
		$('#oTableDispatchOrder-table').on('click', 'td input[type="checkbox"][name="deleteItem"]', function() {
			var parent = document.getElementById("dispatchOrder-" + dispatchOrderIndex);
			var tr = $(this).closest('tr');
			var row = oTableDispatchOrder.row(tr);
			if (parent.checked==true){
				row.child(getTable(row.data())).show();
				tr.addClass('shown');
				loadDataTable(row.data(),"checked");
				checkAllItems(dispatchOrderIndex);

			}
			else if (parent.checked==false){
				loadDataTable(row.data(),"unchecked");
			}
			
		});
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
		hiddenColumnsIndex="6,7,8,11"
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