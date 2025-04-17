var htmlForm = "<form id='datatable-preferences-fm' name='datatable-preferences-fm' method='POST'>" +
		"<div id='preferenesContainer'></div>"+
		"<div class='actions'>" +
		//"<input type='button' class='save-button btn btn-outline-primary' onclick='return savePreferences();' value='"+Liferay.Language.get('SAVE_PREFERENCES')+"'/>" +
		//"<input type='button' class='remove-button btn btn-outline-primary' onclick='return clearPreferences();' value='"+Liferay.Language.get('CLEAR_PREFERENCES')+"'/>" +
		//"<input type='button' class='cancel-button btn btn-outline-secondary' onclick='return closePreferencesDialog();' value='"+Liferay.Language.get('CLOSE')+"'\/>" +
		"</div></form>";

function datatableDrawCallback(tableId, portletId, plid, dataTableSettings, userId) {
	$('.cancel-button').click(function(){ 
		$('#preferences-dialog').dialog("close").dialog("destroy");
		$('.min-vh-100').removeClass('popupoverlay');
	});
	loadInnerDatatableCss();
	
	var dtTable = $('#' + tableId).DataTable();
	//
	var dataObj = new Array();
	dataObj.push({"name":"plid","value":plid});
	dataObj.push({"name":"CMD","value":"get"});
	dataObj.push({"name":"userid","value":userId});
	dataObj.push({"name":"tableId","value":tableId});
	//
	$.ajax({
		"dataType" : 'json',
		"type" : "POST",
		"url" : "/o/alepo-theme/html/datatable_preference.jsp",
		"data": dataObj,
		"async" : false,
		success : function(data) {
			if (isSucceeded(data.statusCode)) {
				applyPreferences(dtTable,data.entity);
			} else {
				//console.warn('Failed to get datatable preferences');
			}
		},
		error : function(error) {
			//console.warn('Failed to get datatable preferences',error);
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
		if (hiddenColumnPref.includes(column.sName) && column.sName !== "" ) {
			dtTable.column( index ).visible( false, false );
		}else{
			dtTable.column( index ).visible( true, true );
		}
	}
		
	//Column order logic 
	var colOrder = entity.columnOrder.trim();	
	if(colOrder!=null && colOrder!="" ){
		//colOrderPref = $.parseJSON(colOrder);
	}
}

function showHideColumn(checkBoxElement,tableId,index){
	var isChecked = $(checkBoxElement).prop('checked');
	var dtTable = $('#' + tableId).DataTable();
	dtTable.column( index ).visible(isChecked, isChecked );
}

function loadInnerDatatableCss(){
	$('.dt-button').removeClass('dt-button').addClass('btn btn-outline-primary btn-sm');
	$('.dataTables_paginate').addClass('btn-group btn-group-toggle');
	$('.paginate_button').addClass('btn btn-outline-primary btn-sm').removeClass('paginate_button');
	$('.btn-group-toggle .current').removeClass('btn-outline-primary').addClass('btn-primary');
}

function toggelSearchColumn(tableId,index){
}

function extendVisibility(e, dt, node, config, tableId, portletId, plid, userId, searchColumns, preferredSearchColumn) {
		//Check if the user is logged in or not, if not then logout
		checkUserLoggedStatus();
		var aoColumns = dt.context[0].aoColumns;
			var mergedColumns = searchColumns +","+preferredSearchColumn;
			var parameterContainer = '<input type="hidden" id="command" name="command">'+ 
				'<input type="hidden" id="plid" name="plid" value="'+plid+'">'+
				'<input type="hidden" id="tableId" name="tableId" value="'+tableId+'">'+
				'<input type="hidden" id="liferayuserId" name="userId" value="'+userId+'">';
			
			var preferencesTable = '<div class="preferences-container">'+
				'<div class="row preferences-header">'+
				'<div class="col"><label>'+Liferay.Language.get('SHOW_HIDE_COLUMS')+'</label></div>';
				//If default search columns are not declared then , dont show search column preferences
				if(searchColumns){
					preferencesTable += '<div class="col"><label>'+Liferay.Language.get('SEARCH_ENABLE')+'</label></div>';	
				}
				preferencesTable += '<div class="col"><label>'+Liferay.Language.get('TITLE')+'</label></div>'+
				'</div>';
			
			for(var i=0; i<aoColumns.length; i++){
				var column = aoColumns[i];
				if(column.sName && column.title.trim() !== ''){
					var visibleCheck = column.bVisible ? 'checked': '';
					var searchableCheck = (mergedColumns.toLowerCase().includes(column.sName.toLowerCase()) || column.sName.toLowerCase().indexOf('group_concat') > 0) ? 'checked' : '';
                    var disableSearchCheck = (searchColumns.toLowerCase().includes(column.sName.toLowerCase()) || column.sName.toLowerCase().indexOf('group_concat') > 0) ? 'disabled' : '';
					if((column.sName).indexOf("table.") == -1){
						disableSearchCheck = 'disabled';
						searchableCheck = '';
					}
					preferencesTable += '<div class="row">'+
					'<div class="col">'+'<input class="showHideCheckbox" onChange="showHideColumn(this,\''+tableId+'\','+i+');" name="'+column.sName+'" '+visibleCheck+' type="checkbox">'+'</div>';
					if(searchColumns){
						preferencesTable += '<div class="col">'+'<input class="searchCheckbox" onChange="toggelSearchColumn(\''+tableId+'\','+i+');" name="'+column.sName+'" '+searchableCheck+' '+disableSearchCheck+' type="checkbox">'+'</div>';
					}
					preferencesTable += '<div class="col">'+column.title+'</div>'+
					'</div>';
				}
			}
			preferencesTable +='</div>';
			
			$("#preferences-dialog").html(htmlForm);
			$("#preferences-dialog").addClass('preferences-dialog');
			
			
			$("#preferenesContainer").append(parameterContainer);
			$("#preferenesContainer").append(preferencesTable);
		//$("#preferences-dialog").dialog("open" );
			$("#preferences-dialog").dialog({
			    title: Liferay.Language.get('PREFERENCES'),
			    autoOpen: true,
			    height: 400,
			    width: 650,
			    modal: true,
			    dialogClass: "aleposewrapper",
			    buttons: [
			        {
			            text: Liferay.Language.get('SAVE_PREFERENCES'),
			            click: function() {
			                savePreferences();
			            },
			            class: "save-button"
			        },
			        {
			            text: Liferay.Language.get('CLEAR_PREFERENCES'),
			            click: function() {
			                clearPreferences();
			            },
			            class: "restore-button"
			        },
			        {
			            text: Liferay.Language.get('CLOSE_PREFERENCES'),
			            click: function() {
			                $('.min-vh-100').removeClass('popupoverlay');
			                $(this).dialog("close").dialog("destroy");
			            },
			            class: "close-button"
			        }
			    ],
			    close: function (event, ui) {
			        $('.min-vh-100').removeClass('popupoverlay');
			        $(this).dialog("close").dialog("destroy");
			    },
			    // Using the create callback to modify buttons after dialog creation
			    create: function(event, ui) {
			        $('.ui-dialog-buttonpane .save-button')
			            .addClass('btn btn-primary')
			            .html('<i class="fa-solid fa-floppy-disk btn-icon"></i> ' + Liferay.Language.get('SAVE_PREFERENCES'));
			            
			        $('.ui-dialog-buttonpane .restore-button')
			            .addClass('btn btn-outline-secondary')
			            .html('<i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> ' + Liferay.Language.get('CLEAR_PREFERENCES'));
			            
			        $('.ui-dialog-buttonpane .close-button')
			            .addClass('btn btn-outline-secondary')
			            .html('<i class="fa-solid fa-xmark btn-outline-icon"></i> ' + Liferay.Language.get('CLOSE_PREFERENCES'));
			            
			        // Remove default jQuery UI button classes if needed
			        $('.ui-dialog-buttonpane button')
			        	.removeClass('ui-button ui-corner-all ui-widget')
			        	.css({
			        		'padding': '0px 15px 0px 15px'
			        	})
			        	.each(function() {
			                // This applies the style directly to the element, which will override CSS rules
			                this.style.setProperty('height', '27px', 'important');
			            });
			    }
			});
		$('.min-vh-100').addClass('popupoverlay');
		$("#preferences-dialog").closest('.ui-dialog').css("top","60px");
}

function closePreferencesDialog(){
	$('#preferences-dialog').dialog("close").dialog("destroy");
	$('.min-vh-100').removeClass('popupoverlay');
}

function savePreferences(){
	var plid= $('#plid').val();
	var tableId= $('#tableId').val();
	var userId= $('#liferayuserId').val();
	var hiddenColumns = "";
	$("[type=checkbox].showHideCheckbox").each(function() {
		if (!$(this).is(":checked")) {
			hiddenColumns += hiddenColumns == "" ? $(this).attr("name") : "," + $(this).attr("name");
		}
	});

	var searchColumns = "";
	$("[type=checkbox].searchCheckbox").each(function() {
		if ($(this).is(":checked") && !$(this).is(":disabled")) {
			searchColumns += searchColumns == "" ? $(this).attr("name") : "," + $(this).attr("name");
		}
	});
	//
	var dataObj = new Array();
	dataObj.push({"name":"plid","value":plid});
	dataObj.push({"name":"CMD","value":"save"});
	dataObj.push({"name":"userid","value":userId});
	dataObj.push({"name":"tableId","value":tableId});
	dataObj.push({"name":"hiddenColumns","value":hiddenColumns});
	dataObj.push({"name":"searchColumns","value":searchColumns});
	//
	$.ajax({
		"dataType" : 'json',
		"type" : "POST",
		"url" : "/o/alepo-theme/html/datatable_preference.jsp",
		"data": dataObj,
		"async" : false,
		success : function(data) {
			if (isSucceeded(data.statusCode)) {
				showSuccessAlert($('#datatable-preferences-fm'), data.statusText);
			} else {
				showErrorAlert($('#datatable-preferences-fm'), data.statusText);
			}
		},
		error : function(error) {
			showErrorAlert($('#datatable-preferences-fm'), error);
		}
	});
}

function clearPreferences(){
	
	var plid= $('#plid').val();
	var tableId= $('#tableId').val();
	var userId= $('#liferayuserId').val();
	var dataObj = new Array();
	dataObj.push({"name":"plid","value":plid});
	dataObj.push({"name":"CMD","value":"clear"});
	dataObj.push({"name":"userid","value":userId});
	dataObj.push({"name":"tableId","value":tableId});
	//
	$.ajax({
		"dataType" : 'json',
		"type" : "POST",
		"url" : "/o/alepo-theme/html/datatable_preference.jsp",
		"data": dataObj,
		"async" : false,
		success : function(data) {
			if (isSucceeded(data.statusCode)) {
				showSuccessAlert($('#datatable-preferences-fm'), data.statusText);
			} else {
				showErrorAlert($('#datatable-preferences-fm'), data.statusText);
			}
		},
		error : function(error) {
			showErrorAlert($('#datatable-preferences-fm'), error);
		}
	});
}