<%@ include file="../init.jsp"%>

<%
	RoleBasedAccessUtility rbaUtility = RoleBasedAccessUtility.getInstance();
	String pushVariables="ADD_NO_SELECT=ADD_NO_SELECT";
	long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
	if (loggedInAffiliateIndex > 0) 
	{
		pushVariables += "#appFilter=table.dor.affiliateIndex:" + loggedInAffiliateIndex;
	}
    renderURL.setParameter("mvcPath", "/airtimereversal/airtimereversal.jsp");
    renderURL.setParameter("CMD", "return");
	renderURL.setParameter("dispatchOrderItem","replaceDispatchOrderItem");
    renderURL.setWindowState(LiferayWindowState.POP_UP);
%>

<script type="text/javascript">
	var orderItem = "";
	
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
				loadDataTable(row.data());
				icon.removeClass('fa-angle-down').addClass('fa-angle-up');
			}
		});
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	});
	
	function displayPopup() 
	{
		var renderURL='<%=renderURL.toString()%>';
		renderURL = renderURL.replace('replaceDispatchOrderItem', orderItem);
		modalPopup('Reverse Airtime', renderURL,'450','210');
	}

	function getTable(row) 
	{
        var str = "";
        str = str + "<table id='alepo-dispatch-order-table-" + row['dispatchorderindex'] + "' class='display' >";
        str = str + "<thead>";
        str = str + "<tr class='portlet-section-header results-header'>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key='SR_NO' />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key='DISPATCHORDERINDEX' />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key='INVENTORYITEM' />";
        str = str + "</th>";
		str = str + "<th>";
        str = str + "<liferay-ui:message key='INVENTORYTYPENAME' />";
        str = str + "</th>";
        str = str + "<th>";	
        str = str + "<liferay-ui:message key='SERIALNUMBER' />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key='COST' />";
        str = str + "</th>";
		str = str + "<th>";
        str = str + "<liferay-ui:message key='ISRETURNED' />";
        str = str + "</th>";
		str = str + "<th>";
        str = str + "<liferay-ui:message key='ACTION' />";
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
	
	function loadDataTable(row) 
	{
        jQuery('#alepo-dispatch-order-table-' + row['dispatchorderindex']).DataTable({
            'processing': true,
            'serverSide': true,
            'colReorder': true,
            'pagingType': 'numbers',
            'dom': '<"alptabletop">r<"alptablewrapper"t>ip<"alptablebottom">',
            'autoWidth': false,
            'sTaglibTable': 'true',
            'ajax': 
            {
                'url': '<%=cleanResourceURL.toString()%>',
                'type': 'POST',
                'data': function(data,callback) 
                {
                    data['processorType'] = 'com.alepo.se.administrator.datatable.list.DataTableAjaxProcessor';
                    data['queryId'] = 'reverseairtime.list.child';
                    data['appFilter'] = 'table.do.dispatchorderindex:' + row['dispatchorderindex'];
                    data['ADD_NO_SELECT'] = 'ADD_NO_SELECT';
                    return data;
                }
            },
            'drawCallback': function(settings) 
            {
                var api = this.api();
                loadInnerDatatableCss();
            },
            'columnDefs': [
            	{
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
                    'visible': false,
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
                    'visible': true,
                    'orderable': false
                }
            ],
            'columns': [
	            {
                    'data': 'dispatchorderdetailindex',
                    'name': 'table.dod.dispatchorderdetailindex',
                    'title': '<liferay-ui:message key="DISPATCHORDERDETAILINDEX" />'
                },
                {
                    'data': 'dispatchorderindex',
                    'name': 'table.do.dispatchorderindex',
                    'title': '<liferay-ui:message key="DISPATCHORDERINDEX" />'
                },
                {
                    'data': 'inventoryitem',
                    'name': 'table.ir.inventoryitem',
                    'title': '<liferay-ui:message key="INVENTORYITEM" />'
                },
                {
                    'data': 'inventorytypename',
                    'name': 'table.it.inventorytypename',
                    'title': '<liferay-ui:message key="INVENTORYTYPENAME" />'
                },
                {
                    'data': 'serialnumber',
                    'name': 'table.dod.serialnumber',
                    'title': '<liferay-ui:message key="SERIALNUMBER" />'
                },
                {
                    'data': 'cost',
                    'name': 'table.dod.cost',
                    'title': '<liferay-ui:message key="COST" />',
                    'render': function (data, type, row) 
                    {
                    	return currencyFormater(row['cost'],'<%=currencyPattern%>');
                    }
                },
                {
                    'data': 'isreturned',
                    'name': 'table.dod.isreturned',
                    'title': '<liferay-ui:message key="ISRETURNED" />',
                    'render': function (data, type, row) 
                    {
                    	return row['isreturned'] == 0 ? "No" : "Yes";
                    }
                },
                {
                	'data': 'action',
                	'name': 'action',
                	'title': '<liferay-ui:message key="ACTION" />',
                	'render': function (data, type, row)
                	{
                		orderItem = row['dispatchorderdetailindex'];
                		return '<a style="cursor:pointer" onClick="displayPopup();">' + "Reverse" +'<a>';
                	}
                }
            ]
        });
    }
</script>

<alepo-datatable:datatable tableIdentifier="oTableDispatchOrder" 
		datatableColumns="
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
            details" 
		searchColumns="
			table.dor.dispatchorderindex,
			table.dor.customername,
			table.dor.customermobile,
			table.affiliates.affiliatename,
			table.user_.screenname,
			[d]table.dor.dispatchdate,
			table.dod.serialnumber
			"
		queryId="reverseairtime.list"
		aaSorting="[[ 9, 'desc' ]]" 
		languageKeyPrefix="AIRTIMEREVERSAL"
		sAjaxSource="<%=cleanResourceURL.toString() %>"
		pushVariables="<%=pushVariables%>"
		entityClass="" 
		processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
		hiddenColumnsIndex="5,6,7,10" 
		deleteVisible="false" 
		addVisible="false" 
		usePostMethod="true"
        addUpdateWithPopup="false">
</alepo-datatable:datatable>