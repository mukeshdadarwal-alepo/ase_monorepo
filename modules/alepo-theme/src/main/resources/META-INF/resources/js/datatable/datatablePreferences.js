AUI().ready('liferay-portlet-url', function(A) {
	Liferay.PortletURL.createActionURL();
});

function datatableDrawCallback(tableId, portletId, plid, dataTableSettings, userId) {
	console.log('Variables:',tableId, portletId, plid, dataTableSettings, userId);
	var dtTable = $('#' + tableId).DataTable();
	//
	var portletURL = Liferay.PortletURL.createActionURL();
	portletURL.setParameter("CMD", "manageDatatablePreferences");
	portletURL.setPortletId(portletId);
	portletURL.setParameter('p_auth', Liferay.authToken);
	portletURL.setParameter('plid', plid+"");
	portletURL.setParameter('tableId', tableId+"");
	portletURL.setParameter('userId', userId+"");
	portletURL.setPlid(plid);
	//
	$.ajax({
		"dataType" : 'json',
		"type" : "GET",
		"url" : portletURL,
		"async" : false,
		success : function(data) {
			console.log('data', data);
			if (isSucceeded(data.statusCode)) {
				applyPreferences(dtTable,data.additional);
			} else {
				console.warn('Failed to get datatable preferences');
			}
		},
		error : function(error) {
			console.log('error', error);
		}
	});
}

function applyPreferences(dtTable,entity){
	var hiddenColumnPref = entity.hiddenColumns.split(",");
	//hide columns logic 
	var aOColumns = dtTable.context[0].aoColumns;
	var reDraw = false;
	for (var index = 0; index < aOColumns.length; index++) {
		var column = aOColumns[index];
		if (hiddenColumnPref.includes(column.sName)) {
			dtTable.column( index ).visible( false, false );
		}
	}
		
	//Column order logic 
	var colOrder = entity.columnOrder.trim();	
	if(colOrder!=null && colOrder!="" ){
		//colOrderPref = $.parseJSON(colOrder);
	}
}

function extendVisibility(e, dt, node, config) {
	console.log(e, ' dt:', dt, ' node:', node, 'config :', config);
	// $.fn.dataTable.ext.buttons.columnsToggle.action.call(this, e, dt, node, config);
}