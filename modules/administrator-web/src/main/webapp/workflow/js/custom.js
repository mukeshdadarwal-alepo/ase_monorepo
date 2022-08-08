var currentSelectObject;
function getProcessorData(){
	$(".statusDivPanel").hide();
	$(".ui-state-error").each(function(){
		$(this).removeClass("ui-state-error");
	});
	 
	var operationName = $("[name=operationName]").val();
	if(operationName == ""){
		$("[name=operationName]").addClass("ui-state-error");
		getErrorMessage("Please enter operation name");
		return false;
	}
	var regex = new RegExp("^[a-zA-Z0-9_]+$");
	if (!regex.test(operationName)) {
		$("[name=operationName]").addClass("ui-state-error");
		getErrorMessage("Please use only alphanumeric or alphabetic characters in operation name, space is not allowed");
		return false;
	 }
	 if(operationName.length > 150){
		$("[name=operationName]").addClass("ui-state-error");
		getErrorMessage("Please use only alphanumeric or alphabetic characters in operation name, space is not allowed");
		return false;
	}
	operationName =  $.trim(operationName);
	var obj = $(".mainOL");
	var json = getOperationJSON(obj);	
	if(json!==false && json.length==0){		
		getErrorMessage("Please add one or more processors");
		return false;	
	}
	return json;
}
function testCurrentOperation(){
	var json =getProcessorData();
	var operationName = $.trim($("[name=operationName]").val());
	if(json!==false){		
		$(".dialogcontainer").html("");
		$( "#test-dialog" ).dialog( "open" );
	}
}
function saveCurrentOperation(){
	var operationName = $.trim($("[name=operationName]").val());
	var json =getProcessorData();
	if(json!==false){
		if(confirm("Are you sure you want to save this operation? Please test selected operation by clicking on \"Test\" link before saving.")){
		// $("#loading-div-background").show();
		var jsonDateForm = JSON.stringify(json);
		
		$("#loading-div-background").show();
		var operationCommand = $("[name=operationCommand]").val();
		var operationIndex = $("[name=operationIndex]").val();
		var operationDescription = $("[name=description]").val();
		var aoLData = [];
		aoLData.push(
				{ "name": "OPERATION", 	"value": operationCommand},
				{ "name": "operationIndex", 	"value": operationIndex},
				{ "name": "operationName", 	"value": operationName},
				{ "name": "operationDescription", 	"value": operationDescription},
				{ "name": "processorData", 	"value": jsonDateForm},
				{ "name": "generatePrimaryKey", 	"value": true},
				{ "name": "CMD", 	"value": 'saveOperation'},
				{ "name": "uniqueCheckColumns", 	"value": "operationName"}				
			);
		$.ajax({
			url:  portletActionURL,
			type: 'POST', 
			dataType: 'json',
			data: aoLData,		
			beforeSend: function(){
				return true;
			}, 
			success: function(json) {
				console.log('json:',json);
				$("#loading-div-background").hide();
				if(json.statusCode == "0"){								
					if(operationCommand=="add"){
						getOperations($("[name=searchterm]").val(),0,10);	
						if($.trim(operationName)!=""){
							$(".operationProcessorClass").each(function(){
								if($("operation[value="+operationName+"]",$(this)).length==0){
									$(this).append('<option value="'+operationName+'">'+operationName+'</option>');
								}
							});
						}						
					}
					cancelCurrentOperation();					
					getSuccessMessage("Operation ["+operationName+"] saved successfully");	
				}else{
					getErrorMessage(json.statusText);	
				}
			},
			error: function(error, data){
				getErrorMessage("Failed to save operation");
				$("#loading-div-background").hide();
			}
		});
	}
	}
	return false;
}
function getErrorMessage(message,objecttoappend){
	var message =  '<div class="ui-widget"> '+
   ' <div class="ui-state-error ui-corner-all" style="padding: 0 5px;border-width:1px;"> '+
       ' <p style="padding:0px;margin:7px">'+
       '     <span class="ui-icon ui-icon-alert" '+
       '         style="float: left; margin-right: .3em;"></span>'+
      '      <strong>Alert:</strong> '+message+
     '   </p>'+
    '</div>'+
	'</div>';
	if(objecttoappend!=null && objecttoappend!=undefined && objecttoappend!=""){
		$(objecttoappend).html("");
		$(objecttoappend).append(message);
	}else{
		$(".statusDivPanel").html(message).show();
	}
	/*
	 * fadeOut(10000,function() { $(".ui-state-error").each(function(){
	 * $(this).removeClass("ui-state-error"); }); });
	 */
}
function getSuccessMessage(message,objecttoappend){
	var message ='<p class="alert alert-info" style="padding: 5px 10px;">'+message+'</p>';
	if(objecttoappend!=null && objecttoappend!=undefined && objecttoappend!=""){
		$(objecttoappend).html("");
		$(objecttoappend).append(message);		
	}else{
		$(".statusDivPanel").html(message).show();
	}	
	// .fadeOut(10000);
}
function getOperationJSON(obj){
	var jsonObject = [];
	if($(obj).length > 1) obj = $(obj)[0];
	var liObj = $(">li",$(obj));	
	var status = true;
	$(liObj).each(function(){
		if(!$(this).hasClass("placeholder")){
			if(!status){
				return false;
			}
			var headerObj = $(">h4",$(this));
			if($(headerObj).hasClass("luaPanel")){
				var tempObj = {};
				tempObj.processor="Lua";
				tempObj.value=$.trim($("textarea",$(headerObj)).val());
				tempObj.ctxKeys=$.trim($(".ctxKeys",$(headerObj)).val());
				if(tempObj.value==""){
					getErrorMessage("Please update lua of highlighted field");
					$(headerObj).addClass("ui-state-error");
					status =false;
					return false;
				}
				if(tempObj.value.length >10000){
					getErrorMessage("Lua script length should be less than 10000 chars");
					$(headerObj).addClass("ui-state-error");
					status =false;
					return false;
				}
				jsonObject.push(tempObj);
			}else if($(headerObj).hasClass("beanshellPanel")){
				var tempObj = {};
				tempObj.processor="BeanShell";
				tempObj.value=$.trim($("textarea",$(headerObj)).val());
				if(tempObj.value==""){
					getErrorMessage("Please update beanshell of highlighted field");
					$(headerObj).addClass("ui-state-error");
					status =false;
					return false;
				}
				if(tempObj.value.length >10000){
					getErrorMessage("Bean shell script length should be less than 10000 chars");
					$(headerObj).addClass("ui-state-error");
					status =false;
					return false;
				}
				jsonObject.push(tempObj);
			}else if($(headerObj).hasClass("processorPanel")){
				var tempObj = {};
				tempObj.processor="JavaProcessor";
				tempObj.className=$(".processorClass",$(headerObj)).val();
				if(tempObj.className==""){
					getErrorMessage("Please select processor class in highlighted field");
					$(headerObj).addClass("ui-state-error");
					status =false;
					return false;
				}
				tempObj.classArgument=$(".argumentText",$(headerObj)).val();
				if(tempObj.classArgument=="" && tempObj.className=="com.alepo.se.administrator.processor.list.SqlTableConfigProcessor"){
					getErrorMessage("Please configure processor properly by clicking on settings button");
					$(headerObj).addClass("ui-state-error");
					status =false;
					return false;
				}
				jsonObject.push(tempObj);			
			}else if($(headerObj).hasClass("operationPanel")){
				var tempObj = {};
				tempObj.processor="Operation";
				tempObj.operationName=$(".operationProcessorClass",$(headerObj)).val();
				if(tempObj.operationName==""){
					getErrorMessage("Please select operation in highlighted field");
					$(headerObj).addClass("ui-state-error");
					status =false;
					return false;
				}				
				jsonObject.push(tempObj);			
			}else if($(headerObj).hasClass("ifpanel")){
				var tempObj = {};
				tempObj.processor="ErrorCondition";
				tempObj.errorCode=$(".errorCode",$(headerObj)).val();
				if(tempObj.errorCode==""){
					getErrorMessage("Please enter error code in highlighted field");
					$(headerObj).addClass("ui-state-error");
					status =false;
					return false;
				}
				if($(".returnExecution",$(headerObj)).is(":checked")){
					tempObj.returnOnExection=true;
				}else{
					tempObj.returnOnExection=false;
				}			
				var jsonTempObj = getOperationJSON($("ol:first",$(this)));					
				if(jsonTempObj!==false && jsonTempObj.length==0){
					getErrorMessage("Please add one or more processors");
					$(">.ifcontaintpanel",$(this)).addClass("ui-state-error");
					status =false;
					return false;
				}
				if(jsonTempObj === false){
					status =false;
					return false;
				}
				tempObj.errorProcessors=jsonTempObj;
				jsonObject.push(tempObj);	
			}else if($(headerObj).hasClass("loopPanel")){
				var tempObj = {};
				tempObj.processor="LoopProcessor";
				tempObj.iterator=$(".iterator",$(headerObj)).val();
				if(tempObj.iterator == "" || tempObj.iterator.indexOf("|") == -1){
					getErrorMessage("Please note the LoopPanel takes input in the form of &tljava.lang.Iterable&gt | &lt Name of the key by which the Object will be accessible&gt . And it cannot be blank.");
					$(headerObj).addClass("ui-state-error");
					status =false;
					return false;
				}
				if($(".breakLoopOnError",$(headerObj)).is(":checked")){
					tempObj.breakLoopOnError=true;
				}else{
					tempObj.breakLoopOnError=false;
				}			
				var jsonTempObj = getOperationJSON($("ol:first",$(this)));					
				if(jsonTempObj!==false && jsonTempObj.length==0){
					getErrorMessage("Please add one or more processors");
					$(">.loopContaintpanel",$(this)).addClass("ui-state-error");
					status =false;
					return false;
				}
				if(jsonTempObj === false){
					status =false;
					return false;
				}
				tempObj.loopProcessors=jsonTempObj;
				jsonObject.push(tempObj);
			}
		}
	});	
	if(!status){ 
		return status;
	}
	return jsonObject;
}
function createBeanShellDialog(){
	editor1 = CodeMirror.fromTextArea(document.getElementById("beanshelltextarea"), {
	lineNumbers: true,
	matchBrackets: true,
	mode: "text/x-java"
	});
	 $( "#dialog-form" ).dialog({
		autoOpen: false,
		height: 420,
		width: 650,
		modal: true,
		buttons: {
			"Update": function() {
				console.log('editor1.getValue()',editor1.getValue());
				$(eventTextArea).val(editor1.getValue());
				$( this ).dialog( "close" );						
			},
			Cancel: function() {
				$( this ).dialog( "close" );		
			}
		}	
	}); 
}
function createResponseDialog(){	
	 $( "#operation-response-dialog" ).dialog({
		autoOpen: false,
		height: 420,
		width: 650,
		modal: true,
		buttons: {
			Cancel: function() {
				$( this ).dialog( "close" );		
			}
		}	
	}); 
}

function createSQLTableConfigDialog(){
	 $( "#SqlConfigDialog" ).dialog({
		autoOpen: false,
		width: 500,
		modal: true,
		buttons: {
			"Update": function() {
				var jsonObj = {};
				if($("#sqltableform [name=withoutWhereClauseParam]").is(":checked")){
					jsonObj.withoutWhereClause = "true";
				}else{
					jsonObj.withoutWhereClause = "false";
				}
				jsonObj.request = $.trim($("#sqltableform [name=requestParam]").val().replace("\\n",""));
				if(jsonObj.request=="" && jsonObj.withoutWhereClause == "false"){
					 getErrorMessage("Request is mandatory parameter",$("#SqlConfigDialog .dialogcontainer"));
					 $("#sqltableform [name=requestParam]").focus();
					return false;
				}
				jsonObj.response = $.trim($("#sqltableform [name=responseParam]").val().replace("\\n",""));
				if(jsonObj.response==""){
					 getErrorMessage("Response is mandatory parameter",$("#SqlConfigDialog .dialogcontainer"));
					 $("#sqltableform [name=responseParam]").focus();
					return false;
				}
				jsonObj.query = $.trim($("#sqltableform [name=queryParam]").val().replace("\\n",""));
				if(jsonObj.query==""){
					 getErrorMessage("Query is mandatory parameter",$("#SqlConfigDialog .dialogcontainer"));
					 $("#sqltableform [name=queryParam]").focus();
					return false;
				}
				jsonObj.maxresultset = $.trim($("#sqltableform [name=resultsetParam]").val());
				if(jsonObj.maxresultset!="" && !(/^\d+$/.test(jsonObj.maxresultset))){
					 getErrorMessage("Numeric value is expected in Max Results Count",$("#SqlConfigDialog .dialogcontainer"));
					 $("#sqltableform [name=resultsetParam]").focus();
					return false;
				}
				jsonObj.orderby = $.trim($("#sqltableform [name=orderbyParam]").val());
				
				$(currentSelectObject).find(".argumentText").val(JSON.stringify(jsonObj));
				$( this ).dialog( "close" );
			},
			Cancel: function() {
				$( this ).dialog( "close" );		
			}
		}	
	});
}
function createImportDialog(){
	 $( "#import-form" ).dialog({
		autoOpen: false,
		width: 750,
		modal: true,
		buttons: {
			"Import": function() {
				$("#import-form .dialogcontainer").html("");
				$("#import-form #operation_response").html("").hide();
				var fileName = $("[name=importfile]",$("#importform")).val();
				if(fileName ==""){
					getErrorMessage("Please select file to import",$("#import-form .dialogcontainer"));
				}else{
					$("#loading-div-background").show();
					//$("#importform").submit();
					uploadAndImport()				
				}
			},
			Cancel: function() {
				$( this ).dialog( "close" );		
			}
		}	
	});
}

function uploadAndImport(){
	var form = $('#importform')[0];
	var data = new FormData(form);
	$.ajax({
		type: "POST",
		enctype: 'multipart/form-data',
		url: importAction,
		data: data,
		processData: false,
		contentType: false,
		cache: false,
		timeout: 600000,
		success: function (data) {
			console.log("SUCCESS : ", data);
			var responseObj = $.parseJSON(data);
			console.log('responseObj:',responseObj);
			$("#loading-div-background").hide();
			$("#importform").reset();
			

			var responseObj = $.parseJSON(data);
			if(responseObj.statusCode == "0"){
				getSuccessMessage(responseObj.statusText,$("#import-form .dialogcontainer"));
				getOperations($("[name=searchterm]").val(),0,10);
				
				
			}else{
				getErrorMessage(responseObj.statusText,$("#import-form .dialogcontainer"));
			}
			var jsonObject = responseObj.entity;
			if(jsonObject!=null && jsonObject!=undefined && jsonObject!=""){
				var table ="<table class='responsetable' width='100%' class='responseClass'>";
				table +="<thead><tr><th>Operation</th><th>Response</th></tr></thead><tbody>"; 
				jQuery.each(jsonObject, function(key, val) {
					  table+="<tr><td>"+key+"</td><td>"+val+"</td></tr>";
					  if(responseObj.statusCode == "0"){
						  $(".operationProcessorClass").each(function(){
								if($("operation[value="+key+"]",$(this)).length==0){
									$(this).append('<option value="'+key+'">'+key+'</option>');
								}
						 }); 
					  }
				});
				table +="</tbody></table>";
				$("#import-form #operation_response").html(table).show();
				$(".responsetable").styleTable();
			}
		},
		error: function (e) {
			console.log("ERROR : ", e);
			$("#loading-div-background").hide();
			$("#importform").reset();
		}
	});
}
function createTestScreenDialog(){
	$("#t1").styleTable();
	$("#t1").dynoTable({"lastRowRemovable":false});
	$( "#test-dialog" ).dialog({
		autoOpen: false,
		height: 420,
		width: 650,
		modal: true,
		buttons: {
			"Test Operation": function() {			
				var json =getProcessorData();
				var operationName = $.trim($("[name=operationName]").val());
				// getErrorMessage(operationName,".dialogcontainer");
				var jsonObject = [];
				$("tr","#t1 tbody").each(function(){
					var tempObj = {};
					var key = $.trim($(".namedkey",$(this)).val());
					var val = $.trim($(".namedvalue",$(this)).val());
					if(key!=""){
						tempObj.key = key;
						tempObj.value = val;
						jsonObject.push(tempObj);	
					}
				});
			var jsonDataForm = JSON.stringify(json);
			var keyvaldata = JSON.stringify(jsonObject);
			
			$("#loading-div-background").show();
			var aoLData = [];
			aoLData.push(
					{ "name": "operationName", 	"value": operationName},
					{ "name": "processorData", 	"value": jsonDataForm},
					{ "name": "keyvalData", 	"value": keyvaldata},
					{ "name": "CMD", 	"value": 'testOperation'}					
			);
			$.ajax({
				url:  portletActionURL,
				type: 'POST', 
				dataType: 'json',
				data: aoLData,		
				beforeSend: function(){
					return true;
				}, 
				success: function(json) {
					$("#loading-div-background").hide();
					if(json.statusCode == "0"){	
						getSuccessMessage(json.statusText+" <a href='#' onclick='return showResponseDialog()'>View Response</a>",".dialogcontainer");
						
						var jsonObject = json.entity;
						if(jsonObject!=null && jsonObject!=undefined && jsonObject!=""){
							
							var table ="<table class='responsetable' width='100%' class='responseClass'>";
							table +="<thead><tr><th>Operation</th><th>Response</th></tr></thead><tbody>"; 
							jQuery.each(jsonObject, function(key, val) {
								  table+="<tr><td>"+key+"</td><td>"+JSON.stringify(val)+"</td></tr>";								  
							});
							table +="</tbody></table>";	
							$("#operation-response-dialog").html(table);
							$(".responsetable").styleTable();
						}	
					}else{
						getErrorMessage(json.statusText,".dialogcontainer");	
					}
				},
				error: function(error, data){
					getErrorMessage("Failed to test operation");
					$("#loading-div-background").hide();
				}
			});
			},
			Cancel: function() {
				$( this ).dialog( "close" );		
			}
		}	
	});
}
function showResponseDialog(){
	$("#operation-response-dialog").dialog('open');
	return false;
}

function showDialog(eventObj){
	editor1.setValue($(eventObj).prev().val());	
	eventTextArea = $(eventObj).prev();
	$( "#dialog-form" ).dialog( "open" );
	editor1.refresh();
}
function dropableEvent(idObj){
	$( idObj ).droppable({
		greedy: true,		
		activeClass: "ui-state-hover-active",
		hoverClass: "ui-state-hover-hover",
		accept: ":not(.ui-sortable-helper)",
		drop: function( event, ui ) {		
			// ui.draggable.text()
			// $( "<li></li>" ).text( ui.draggable.text() ).appendTo( this );
			// alert(ui.draggable.text());
			if($.trim(ui.draggable.text()) == "Processor"){
				var contentsObj = $('<li></li>').append(getProcessorDiv(ui.draggable.text()));	
				$(this).append(contentsObj);			
				$('select',$(contentsObj)).tooltip({
					content: function() {  return ( $(this).val() )}
				});
			}else if($.trim(ui.draggable.text()) == "BeanShell"){		
				$(this).append($('<li></li>').append(getBeanShellProcessorDiv(ui.draggable.text())));	
			}else if($.trim(ui.draggable.text()) == "Operation"){		
				$(this).append($('<li></li>').append(getOperationProcessorDiv(ui.draggable.text())));	
			}else if($.trim(ui.draggable.text()) == "Condition"){	
				var conditionalDiv = $($('<li></li>').append(getConditionDiv(ui.draggable.text())));
				conditionalDiv.appendTo($(this));	
				dropableEvent($(".dropable ol",conditionalDiv));
			}else if($.trim(ui.draggable.text()) == "Loop"){	
				var loopDiv = $($('<li></li>').append(getLoopDiv(ui.draggable.text())));
				loopDiv.appendTo($(this));	
				dropableEvent($(".dropable ol",loopDiv));
			}else if($.trim(ui.draggable.text()) == "Lua"){	
				var loopDiv = $($('<li></li>').append(getLuaDiv(ui.draggable.text())));
				loopDiv.appendTo($(this));	
				dropableEvent($(".dropable ol",loopDiv));
			}
			// $(this).append('<li class="placeholder" style="padding:5px">Add
			// your items here</li>');
			$("li",$( this )).siblings("li.placeholder").remove();
		}
	}).sortable({
		items: "li:not(.placeholder)",
		sort: function() {
		// gets added unintentionally by droppable interacting with sortable
		// using connectWithSortable fixes this, but doesn't allow you to
		// customize active/hoverClass options
			$( this ).removeClass( "ui-state-hover-active" );
		}
	});
}
function getProcessorDiv(text){
	var processorsOptions = '<option value="">Select Processor</option>'+$(".allprocessorsList").html();
	 var obj = $('<h4 class="ui-widget-header processorPanel" style="background:none repeat scroll 0 0 #E8F2F8;color:#336699;margin-bottom:2px;"><div style="float:left">Processor : <select style="width:250px" class="processorClass" onblur="changeProcessArguement(this);" onchange="changeProcessArguement(this)" title="Select">'+processorsOptions+'</select> <input type="text" size="30" class="argumentText" placeholder="Processor Arguments"/></div><a class="settingLink" href="#" style="display:none;float:left;padding:4px;" onclick="showSQLProcessorPopup(this);return false;"><span class="ui-icon ui-icon-circle-plus"></span></a><a href="#" style="float:right;padding-top:4px;" class="closeLink"  onclick="closeProcessor(this)"><span class="ui-icon ui-icon-closethick"></span></a>'+
	'<div style="clear:both"></div></h4>') ;
	return obj;
	
}
function changeProcessArguement(selectObj, argmentval){
	var selectVal = $(selectObj).val();
	var alreadyHidden = false;
	if(selectVal=="com.alepo.se.administrator.processor.list.SqlTableConfigProcessor"){
		if(!$(selectObj).next(".argumentText").is(":visible")){
			alreadyHidden = true;
		}
		$(selectObj).next(".argumentText").hide();		
		$(selectObj).parent().parent().find(".settingLink").css('display','block');
	}else{		
		$(selectObj).next(".argumentText").show();
		$(selectObj).parent().parent().find(".settingLink").css('display','none');
	}	
	if ( typeof(argmentval) =="undefined" && !alreadyHidden){
		$(selectObj).next(".argumentText").val("");		
	}else if(typeof(argmentval) !="undefined" ){
		$(selectObj).next(".argumentText").val(argmentval);
	}
}
function showSQLProcessorPopup(obj){
	currentSelectObject = $(obj).parent();
	$("#sqltableform").reset();
	$("#SqlConfigDialog .dialogcontainer").html("");
	
	if($(".argumentText",$(currentSelectObject)).val()!=""){
		var jsonObj = $.parseJSON($(".argumentText",$(currentSelectObject)).val());
		
		if(jsonObj.withoutWhereClause == "true"){
			$("#sqltableform [name=withoutWhereClauseParam]").attr("checked","checked")
		}else{
			$("#sqltableform [name=withoutWhereClauseParam]").removeAttr("checked")
		}
		$("#sqltableform [name=requestParam]").val(jsonObj.request);		
		$("#sqltableform [name=responseParam]").val(jsonObj.response);
		$("#sqltableform [name=queryParam]").val(jsonObj.query);
		$("#sqltableform [name=resultsetParam]").val(jsonObj.maxresultset);
		$("#sqltableform [name=orderbyParam]").val(jsonObj.orderby)
	}	
	$("#SqlConfigDialog").dialog('open');
	return false;	
}
function getBeanShellProcessorDiv(text){
	return $('<h4 class="ui-widget-header beanshellPanel" style="background:none repeat scroll 0 0 #E8F2F8;color:#336699;margin-bottom:2px;">Bean Shell :<textarea style="display:none"></textarea>  <button class="ui-button ui-widget ui-state-default ui-corner-all ui-button-text-icons" onclick="showDialog(this)"><span class="ui-button-icon-primary ui-icon ui-icon-gear"></span><span class="ui-button-text">Update</span></button></input><a href="#" style="float:right;padding-top:4px;" class="closeLink"  onclick="closeProcessor(this)"><span class="ui-icon ui-icon-closethick"></span></a>'+
	'<div style="clear:both"></div></h4>') ;
}

function getLuaDiv(text){
	return $('<h4 class="ui-widget-header luaPanel" style="background:none repeat scroll 0 0 #E8F2F8;color:#336699;margin-bottom:2px;">Lua :<textarea style="display:none"></textarea>  <button class="ui-button ui-widget ui-state-default ui-corner-all ui-button-text-icons" onclick="showDialog(this)"><span class="ui-button-icon-primary ui-icon ui-icon-gear"></span><span class="ui-button-text">Update</span></button></input><input type="text" class="ctxKeys" ></input><a href="#" style="float:right;padding-top:4px;" class="closeLink"  onclick="closeProcessor(this)"><span class="ui-icon ui-icon-closethick"></span></a>'+
	'<div style="clear:both"></div></h4>') ;
}

function getConditionDiv(text){
	return $('<h4 class="ui-widget-header ifpanel" style="background:none repeat scroll 0 0 #E8F2F8;color:#336699;margin-bottom:0px;">IF Error Code : <input type="text" class="errorCode" /> <input type="checkbox" value="true" class="returnExecution"/> Return execution after processing this condition<a href="#" style="float:right;padding-top:4px;" class="closeLink"  onclick="closeProcessor(this)"><span class="ui-icon ui-icon-closethick"></span></a>'+
	'<div style="clear:both"></div></h4><div class="dropable ui-widget-content ifcontaintpanel" style="background:#FFF;color:#222222;padding:10px 10px;margin-bottom:2px;">	 <ol><li class="placeholder" style="padding:5px">Add your items here</li></ol></div>');
}
function getOperationProcessorDiv(text){
	var processorsOptions = '<option value="">Select Operation</option>'+$(".allOperationsList").html();
	 var obj = $('<h4 class="ui-widget-header operationPanel" style="background:none repeat scroll 0 0 #E8F2F8;color:#336699;margin-bottom:2px;">Operation : <select style="width:40%" class="operationProcessorClass" title="Select">'+processorsOptions+'</select> <a href="#" style="float:right;padding-top:4px;" class="closeLink"  onclick="closeProcessor(this)"><span class="ui-icon ui-icon-closethick"></span></a>'+
	'<div style="clear:both"></div></h4>') ;
	return obj;
	
}
function getLoopDiv(text){
	return $('<h4 class="ui-widget-header loopPanel" style="background:none repeat scroll 0 0 #E8F2F8;color:#336699;margin-bottom:0px;">Loop : <input type="text" class="iterator" value="java.lang.Iterable|loopObject" /> <input type="checkbox" value="true" class="breakLoopOnError"/> Break the Loop on error<a href="#" style="float:right;padding-top:4px;" class="closeLink"  onclick="closeProcessor(this)"><span class="ui-icon ui-icon-closethick"></span></a>'+
	'<div style="clear:both"></div></h4><div class="dropable ui-widget-content loopContaintpanel" style="background:#FFF;color:#222222;padding:10px 10px;margin-bottom:2px;">	 <ol><li class="placeholder" style="padding:5px">Add your items here</li></ol></div>');
}

function closeProcessor(obj){	
	var parent = $(obj).parent().parent().parent();	
	$(obj).parent().parent().remove();		
	 if($(">li",$(parent)).length ==0){
		$(parent).append('<li class="placeholder" style="padding:5px">Add your items here</li>');
	}
}

function getOperations(operationName,start,end){
	var aoLData = [];
	aoLData.push(					
			{ "name": "iDisplayStart", 	"value": start},
			{ "name": "iDisplayLength", 	"value": 10},
			{ "name": "sEcho", 	"value": "1"},
			{ "name": "iSortCol_1", 	"value": "1"},
			{ "name": "sSortDir_1", 	"value": "asc"}
		);
	if(operationName !=""){
		aoLData.push(
			{ "name": "searchColumns", 		"value": "table.pipelineoperations.operationName"},
			{ "name": "searchValues", 		"value": ""+operationName},
			{ "name": "searchConditions", 	"value": "like"}
		);	
	}
	$(".operationsSearchPanel").html('<span class="processing">&nbsp;</span>');
	$.ajax({
		url:  operationsUrl,
		type: 'POST', 
		dataType: 'json',
		data: aoLData,		
		beforeSend: function(){
			return true;
		}, 
		success: function(json) {
			$(".operationsSearchPanel").find(".processing").remove();
			var container = $('<div class="operationsContainser"></div>');			
			var totalRecords = json.iTotalRecords;
			var aaData = json.aaData;                   
    	    for(i=0;i<aaData.length;i++){
				$(container).append('<div class="operation"><a href="#" style="float:left" onclick="return loadOperation(\''+aaData[i][0]+'\',\''+aaData[i][1]+'\')">'+aaData[i][1]+'</a> <a href="#" title="Delete Operation" style="float:right;" onclick="deleteOperation(\''+aaData[i][0]+'\',\''+aaData[i][1]+'\')"><span class="ui-icon ui-icon-circle-close"></span></a> <a href="#" title="Export Operation" style="float:right;" onclick="exportOperation(\''+aaData[i][0]+'\',\''+aaData[i][1]+'\')"><span class="ui-icon ui-icon-disk"></span></a> <div style="clear:both"></div></div>');
			}	
			$(".operationsSearchPanel").html(container);	
			var searchContainer = $('<div class="oprationscontrolls" style="text-align:right"></div>');
			
			if(parseInt(start) !=0){			
				$(searchContainer).append('<a href="#" onclick="getOperations(\''+operationName+'\',\''+(parseInt(start)-10)+'\',\''+(parseInt(end)-10)+'\')">Prev</a>');
			}
			if(totalRecords > parseInt(end)){
				$(searchContainer).append('<a href="#" onclick="getOperations(\''+operationName+'\',\''+(parseInt(start)+10)+'\',\''+(parseInt(end)+10)+'\')">Next</a>');
			}
			$(".operationsSearchPanel").append(searchContainer);	
			$(".operationsSearchPanel").tooltip();	
		},
		error: function(error, data){
		}
});
}
function importOperations(){
	$("#import-form .dialogcontainer").html("");
	$("#import-form #operation_response").hide();
	$("#importform").reset();
	$("#import-form").dialog('open');
}

function exportOperation(operationIndex,operationName){
	var exportUrlFinal = exportAction;
	if(operationIndex!=null && operationIndex!=undefined && operationIndex!=""){
		exportUrlFinal = exportUrlFinal+"&operationIndex="+operationIndex;	
		
	}
	var _iframe_dl = $('<iframe />')
	       .attr('src', exportUrlFinal)
	       .hide()
	       .appendTo('body');
return false;	
}
function getAllOperations(){
	var aoLData = [];
	aoLData.push(					
			{ "name": "iDisplayStart", 	"value": 0},
			{ "name": "iDisplayLength", 	"value": 100000},
			{ "name": "sEcho", 	"value": "1"},
			{ "name": "iSortCol_1", 	"value": "1"},
			{ "name": "sSortDir_1", 	"value": "asc"}
		);	
	$.ajax({
		url:  operationsUrl,
		type: 'POST', 
		dataType: 'json',
		data: aoLData,
		async:false,	
		beforeSend: function(){
			$(".allOperationsList").html("");
			return true;
		}, 
		success: function(json) {		
			var aaData = json.aaData;                   
    	    for(i=0;i<aaData.length;i++){
				$(".allOperationsList").append('<option value="'+aaData[i][1]+'">'+aaData[i][1]+'</option>');
			}		
		},
		error: function(error, data){
		}
	});
}

function deleteOperation(operationIndex,operationName){
	if(confirm("Are you sure you want to delete this operation? This items will be permanently deleted and cannot be recovered.")){
		$("#loading-div-background").show();
		$.ajax({
				url:  portletActionURL,
				type: 'POST', 
				dataType: 'json',
				data: {"primaryKey" : operationIndex,"operationName":operationName,"CMD":"deletePipelineOperation"},								
				success: function(data) {
					console.log('data',data);
					if(isSucceeded(data.statusCode)){
						getSuccessMessage(data.statusText);	
						getOperations($("[name=searchterm]").val(),0,10);
						$(".operationProcessorClass").each(function(){
							$("option[value="+operationName+"]",$(this)).remove();
						});
						var operationNameVal = $.trim($("[name=operationName]").val());
						if(operationNameVal == operationName){
							cancelCurrentOperation();
						}
					}else{ 
						getErrorMessage(data.statusText);	
					}
					$("#loading-div-background").hide();
				},
				error: function(error, data){
					getErrorMessage(data.statusText);
					$("#loading-div-background").hide();
				}
			});
	}
}
function loadOperation(operationIndex,operationName){
	$("#loading-div-background").show();
	$.ajax({
		url:  portletActionURL,
		type: 'POST', 
		dataType: 'json',
		data: {"operationIndex" : operationIndex,'CMD':'loadOperation'},								
		success: function(data) {
			console.log('data............',data);
			console.log('data.entity',data.entity);
			cancelCurrentOperation();
			var entityData = data.entity;	
			var processorTData  = entityData.Processors.replace(/\\'/g,'\'');
			populateProcessorEntityData($.parseJSON(processorTData),$(".dropable ol"));			
			if(!$(".second").is(":visible")){		
				$(".second").click();				
				$(".second").show();
			}
			$("[name=operationName]").val(operationName);
			$("[name=operationIndex]").val(operationIndex);
			$("[name=description]").val(entityData.OperationDescription);
			$("[name=operationName]").attr("readonly","readonly");
			$("[name=operationCommand]").val("edit");
			$(".operationProcessorClass").each(function(){
				$("option[value="+operationName+"]",$(this)).attr("disabled","disabled");
			});
			$("#loading-div-background").hide();
		},
		error: function(error, data){
			getErrorMessage("Failed to load operation");
			$("#loading-div-background").hide();
		}
	});
	
	return false;
}
function reinitializeOperation(){
	if(confirm("Are you sure you want(s) to reload all operations? This will re-initialize all the operations")){
		$("#loading-div-background").show();
		$.ajax({
			url:  portletActionURL,
			type: 'POST', 
			dataType: 'json',
			data: {'CMD':'reinitalizePipeline'},								
			success: function(data) {
				getSuccessMessage(data.statusText);	
				$("#loading-div-background").hide();
			},
			error: function(error, data){
				getErrorMessage("Failed to load operation");
				$("#loading-div-background").hide();
			}
		});
	}
	return false;
}
function populateProcessorEntityData(processorData,appendObject){
	$(".placeholder",$( appendObject)).remove();
	for(var i = 0;i <processorData.length; i++){
		var processorObj = processorData[i];
		//alert("processorObj: "+JSON.stringify(processorObj));
		if($.trim(processorObj.processorType) == "JavaProcessor"){
			var contentsObj = $('<li></li>').append(getProcessorDiv($.trim(processorObj.processorType)));	
			$(".processorClass",$(contentsObj)).val(processorObj.processorData);
			$(".argumentText",$(contentsObj)).val(processorObj.processorArguments);
			changeProcessArguement($(".processorClass",$(contentsObj)),processorObj.processorArguments);
			$(appendObject).append(contentsObj);			
			$('select',$(contentsObj)).tooltip({
				content: function() {  return ( $(this).val() )}
			});
		}else if($.trim(processorObj.processorType) == "BeanShell"){
			var contentsObj = $('<li></li>').append(getBeanShellProcessorDiv($.trim(processorObj.processorType)));
			$("textarea",$(contentsObj)).val(processorObj.beanShell);					
			$(appendObject).append(contentsObj);	
		}else if($.trim(processorObj.processorType) == "Operation"){	
			var contentsObj = getOperationProcessorDiv($.trim(processorObj.processorType));		
			$(".operationProcessorClass",$(contentsObj)).val(processorObj.processorData);
			$(appendObject).append($('<li></li>').append(contentsObj));	
		}else if($.trim(processorObj.processorType) == "ErrorCondition"){	
			var conditionalDiv = $($('<li></li>').append(getConditionDiv($.trim(processorObj.processorType))));
			$(".errorCode",$(conditionalDiv)).val(processorObj.processorData);
			if(processorObj.returnExecution == "true"){
				$(".returnExecution",$(conditionalDiv)).attr("checked","checked");
			}
			conditionalDiv.appendTo($(appendObject));	
			dropableEvent($(".dropable ol",conditionalDiv));
			populateProcessorEntityData(processorObj.processors,$(".dropable ol",conditionalDiv));
		}else if($.trim(processorObj.processorType) == "LoopProcessor"){
			//alert("LoopProcessor: "+JSON.stringify(processorObj));
			var loopDiv = $($('<li></li>').append(getLoopDiv($.trim(processorObj.processorType))));
			$(".iterator",$(loopDiv)).val(processorObj.processorData);
			if(processorObj.returnExecution == "true"){
				$(".breakLoopOnError",$(loopDiv)).attr("checked","checked");
			}
			loopDiv.appendTo($(appendObject));	
			dropableEvent($(".dropable ol",loopDiv));
			populateProcessorEntityData(processorObj.processors,$(".dropable ol",loopDiv));
		}else if($.trim(processorObj.processorType) == "Lua"){
			var contentsObj = $('<li></li>').append(getLuaDiv($.trim(processorObj.processorType)));
			$("textarea",$(contentsObj)).val(processorObj.beanShell);	
			$(".ctxKeys",$(contentsObj)).val(processorObj.ctxKeys);	
			$(appendObject).append(contentsObj);
		}	
	}
}
function cancelCurrentOperation(){
	$(".statusDivPanel").hide();
	$(".ui-state-error").each(function(){
		$(this).removeClass("ui-state-error");
	});	
	$("[name=operationName]").val("");
	$("[name=operationIndex]").val("0");
	$("[name=operationName]").removeAttr("readonly");
	$("[name=operationCommand]").val("add");
	if($(".second").is(":visible")){
		$(".second").click();
		$(".second").hide();
		
	}
	$(".operationProcessorClass").each(function(){
		$("option[disabled=disabled]",$(this)).removeAttr("disabled");
	});
	
	$(".closeLink",".contentDiv").each(function(){
		$(this).click();
	});
	
	$(".row-remover:not(:last)",$("#t1")).each(function(){
			$(this).click();
	});
	$(".namedkey,.namedvalue",$("#t1")).val("");
	$("[name=description]").val("");
	$(".descriptionPanel").hide('slow');
	 $(".descriptionButton").button('option',{
			icons: { primary: "ui-icon-plusthick" }
     });	
	 parent.$("iframe.auto-height").attr('height','616px');
	return false;
}

$(function() {
	$('select.allprocessorsList,select.allOperationsList').each(function( index ) {
		$(this).find('option').sort(NASort).appendTo($(this));
	});
	$( "input[type=submit],input[type=button], a.button, button" ).button();
});


function NASort(a, b) {
    if (a.innerHTML == 'NA') {
        return 1;
    }
    else if (b.innerHTML == 'NA') {
        return -1;
    }
    return (a.innerHTML > b.innerHTML) ? 1 : -1;
};

(function ($) {
    $.fn.styleTable = function (options) {
        var defaults = {
            css: 'ui-styled-table'
        };
        options = $.extend(defaults, options);

        return this.each(function () {
            $this = $(this);
            $this.addClass(options.css);

            $this.on('mouseover mouseout', 'tbody tr', function (event) {
                $(this).children().toggleClass("ui-state-hover", event.type == 'mouseover');
            });

            $this.find("th").addClass("ui-state-default");
            $this.find("td").addClass("ui-widget-content");
            $this.find("tr:last-child").addClass("last-child");
        });
    };
    
    
})(jQuery);

jQuery.fn.reset = function () {
  $(this).each (function() { this.reset(); });
}
