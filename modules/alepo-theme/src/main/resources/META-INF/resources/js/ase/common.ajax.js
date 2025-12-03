Liferay = { ...Liferay,
	    Popup : {
	        close(){
	            closePopup();	
	        }
	    },
	    Portal : {
			...Liferay.Portal,
	    	ToolTip: {
	    		show(){
	    		}
	    	}
	    }
	}

var customFieldPid;
//
//var globalDateFormat = "dd-MMM-yyyy";
//var globalTimeFormat = "HH:mm:ss";
var globalServerDateTime;
//var calendarDateFormat = "dd-M-yy";
var toastTimeProperty;
function getSearchDateFormat(){
	var searchDateFormat ;
	try {
		searchDateFormat = new SimpleDateFormat(globalDateFormat + ' ' + globalTimeFormat);
	} catch (e) {
		// TODO: handle exception
		console.error(e);
	}
	return searchDateFormat; 
}

// Function to get the current theme from localStorage
function getCurrentTheme() {
    return localStorage.getItem('darkTheme') === 'true' ? 'moon' : 'sun';
}

// Function to set the theme in localStorage
function setTheme(isDark) {
    localStorage.setItem('darkTheme', isDark);
}

function applyColor(colorTheme) {
    const isLight = colorTheme !== 'moon';
    setTheme(!isLight); // Update localStorage

    function applyStylesToDocument(doc) {
        if (!doc.body) return; // Skip if body is not available

        const docBody = doc.body;
        const docRoot = doc.documentElement;

        // Apply class to body
        docBody.classList.toggle('sun', isLight);
        docBody.classList.toggle('moon', !isLight);

        // Apply styles to root element
        const colorMappings = {
            '--alepo-color50': [alepoColor50, alepoColor950],
            '--alepo-color100': [alepoColor100, alepoColor900],
            '--alepo-color200': [alepoColor200, alepoColor800],
            '--alepo-color300': [alepoColor300, alepoColor700],
            '--alepo-color400': [alepoColor400, alepoColor600],
            '--alepo-color500': [alepoColor500, alepoColor500],
            '--alepo-color600': [alepoColor600, alepoColor400],
            '--alepo-color700': [alepoColor700, alepoColor300],
            '--alepo-color800': [alepoColor800, alepoColor200],
            '--alepo-color900': [alepoColor900, alepoColor100],
            '--alepo-color950': [alepoColor950, alepoColor50],
            '--alepo-color-black': [alepoColorBlack, alepoColorWhite],
            '--alepo-color-white': [alepoColorWhite, alepoColorBlack],
            '--alepo-color0': [alepoColorWhite, alepoColorBlack],
            '--alepo-color1000': [alepoColorBlack, alepoColorWhite],
            '--nav-text-color': ['initial', '#fff'],
            '--alepo-background': [alepoColor50, 'var(--dark)']
        };

        Object.entries(colorMappings).forEach(([property, [lightValue, darkValue]]) => {
            docRoot.style.setProperty(property, isLight ? lightValue : darkValue);
        });

        // Apply specific styles
        doc.querySelector('.bg-whiteColor')?.style.setProperty('background-color', isLight ? 'var(--white)' : 'var(--dark)');
        doc.querySelector('.border-gray300Color')?.style.setProperty('border-color', isLight ? 'var(--gray-300)' : 'var(--gray-800)');
    }

    // Apply to main document
    applyStylesToDocument(document);

    // Function to apply styles to an iframe
    function applyStylesToIframe(iframe) {
        try {
            if (iframe.contentDocument) {
                applyStylesToDocument(iframe.contentDocument);
            }
        } catch (e) {
            console.error('Error applying styles to iframe:', e);
        }
    }

    // Apply to existing iframes
    document.querySelectorAll('iframe').forEach(applyStylesToIframe);

    // Set up a MutationObserver to watch for new iframes
    const observer = new MutationObserver((mutations) => {
        mutations.forEach((mutation) => {
            if (mutation.type === 'childList') {
                mutation.addedNodes.forEach((node) => {
                    if (node.tagName === 'IFRAME') {
                        applyStylesToIframe(node);
                    }
                });
            }
        });
    });

    // Start observing the document with the configured parameters
    observer.observe(document.body, { childList: true, subtree: true });
}

// Function to apply theme on page load or refresh
function applyThemeOnLoad() {
    const currentTheme = getCurrentTheme();
    applyColor(currentTheme);
}


function getDisplayDateFormat(){
	try {
		displayDateFormat = new SimpleDateFormat(globalDateFormat);
	} catch (e) {
		// TODO: handle exception
		console.error(e);
	}
	return displayDateFormat ;
}
function getServerDateTime(){
	return globalServerDateTime ? globalServerDateTime : '' ;
}
var Request = {	
	 	parameter: function(name) {
	 		return this.parameters()[name];
	 	},
	 	
	 	parameters: function() {
	 		var result = {};
	 		var url = window.location.href;
	 		var parameters = url.slice(url.indexOf('?') + 1).split('&');
	 		
	 		for(var i = 0;  i < parameters.length; i++) {
	 			var parameter = parameters[i].split('=');
	 			result[parameter[0]] = parameter[1];
	 		}
	 		return result;
	 	}
	 }

function renewSession(){

	try{
        var jqryWarn = new jQuery;
        var warnElm = jqryWarn.find('.popup-alert-notice');
        if (warnElm.length > 0) {
            if (Liferay.Language.get('warning-your-session-will-expire').indexOf(warnElm[0].firstChild.nodeValue) == 0) {
                warnElm.find('.popup-alert-close').click();
                return true;
            }
        }
        if (Liferay.Session._stateCheck) {
            window.clearTimeout(Liferay.Session._stateCheck);
            Liferay.Session._stateCheck = null;
        }
        Liferay.Session.extend();
    }
    catch(err){
    }

}

function verifyAndSearch(oTable,formId){
	var queryParams = getQueryParameters();
	// Iterate over the query parameters and populate form fields
	for (var key in queryParams) {
	  if (queryParams.hasOwnProperty(key)) {
	    var value = queryParams[key];
	    $('[searchCondition=' + key + ']', '#' + formId).val(value);
	  }
	}
 
	if($('#' + formId).valid()){
		oTable.draw(true);
	}
	return false;
} 

function popup(title, url){
	modalPopup(title, url);
}	
function popupWithData(title, url, _height, _width, dialogId, urlData) {
    if (!dialogId) {
        dialogId = 'dialog-' + Liferay.ThemeDisplay.getPlid();
    }
    checkUserLoggedStatus();
    Liferay.Util.openWindow({
        dialog: {
            cssClass: 'container-fluid-max-sm',
            destroyOnHide: true,
            centered: true,
            //toolbars : false,
            resizable: false,
            modal: true,
            url: url + (urlData ? '?' + urlData : ''), // Append urlData if provided
            height: _height,
            width: _width
        },
        dialogIframe: {
            bodyCssClass: 'custom-css-class'
        },
        id: dialogId,
        title: Liferay.Language.get("" + title),
        uri: url
    });
}
function validateAndPopup(formId,title, url, _width=450, _height=630, dialogId){
	if($('#'+formId).valid()){
		modalPopup(title, url, _width,_height,dialogId);
	}
}
function modalPopup(_title, _url, _width=450, _height=630, dialogId) {
    if(!dialogId){
        dialogId = 'dialog-' + Liferay.ThemeDisplay.getPlid();
    }
    checkUserLoggedStatus();

    Liferay.Util.openWindow({
        dialog: {
            cssClass: 'container-fluid-max-sm',
            destroyOnHide: true,
            centered: true,
            resizable: false,
            modal: true,
            height: _height,
            width: _width,
            after: {
                render: function(event) {
                    const controlMenu = document.querySelector('.control-menu-container');
                    if (controlMenu) {
                        controlMenu.style.display = 'none';
                    }
                },
                destroy: function(event) {
                    restoreControlMenu();
                }
            }
        },
        dialogIframe: {
            bodyCssClass: 'custom-css-class'
        },
        id: dialogId,
        title: Liferay.Language.get(""+_title),
        uri: _url
    });
}

function restoreControlMenu() {
    try {
        const doc = parent.document || document;
        const controlMenu = doc.querySelector('.control-menu-container');

        if (controlMenu) {
            controlMenu.style.position = '';
            controlMenu.style.display = 'block';

            // Reset any additional styles that might have been added
            controlMenu.style.paddingRight = '';
            controlMenu.style.marginTop = '';
        }

        // Clean up body
        const body = doc.body;
        body.classList.remove('modal-open');
        body.style.paddingRight = '';

        // Remove any lingering backdrop
        const backdrop = doc.querySelector('.modal-backdrop');
        if (backdrop) {
            backdrop.remove();
        }
    } catch (e) {
        console.error('Failed to restore control menu:', e);
    }
}
/**
 * Following function is not required 
 * @param dialogId
 * @returns
 */
/*
function getModalClassByWidth(width) {
	let cssClass = '' 
	let _width = parseInt(width);
	if( _width <= 450)
		cssClass = 'alp-modal-sm-vertical';
	else if(  _width <= 750)
		cssClass = 'alp-modal-md-vertical';
	else if(  _width <= 1000)
		cssClass = 'alp-modal-lg-vertical';
	else if(  _width > 1000)
		cssClass = 'alp-modal-xl-vertical';
	return cssClass;
}*/
function closePopup(dialogId) {
	if(!dialogId){
		dialogId =  'dialog-'+Liferay.ThemeDisplay.getPlid();
	}
	try {
		Liferay.Util.getWindow(dialogId).destroy();	
	} catch (e) {
		//In expression builder the popup is not closing thats why added this code snippet to close popup on click of the iframe close button
		try {
			parent.$("button").closest(".close").click();
			parent.$("button").closest(".close").click();
		} catch (e) {
			// TODO: handle exception
		}
		
	}
	
}
function closeForm(url) {
	location.href=url;
}

function makeAjaxSubmit(formId, doFormReset, extendSuccessAction, onSuccessCallBack, onErrorCallBack, customMsgFlag ,buttonsToDisable, extendErrorAction) {
	var actionHTML;
	clearAlert();
	jQuery('#' + formId).addClass('crudform error');
	jQuery('#' + formId).ajaxForm({
		dataType : 'json',
		beforeSubmit : function() {
			clearAlert();
			if ($('#' + formId).valid()) {
                if (buttonsToDisable && Array.isArray(buttonsToDisable)) {
                    buttonsToDisable.forEach(function(buttonId) {
                        var $button = $('#' + buttonId);
                        $button.prop('disabled', true);
                        // Find existing icon and replace with spinner
                        var $icon = $button.find('i');
                        if ($icon.length > 0) {
                            $icon.data('original-class', $icon.attr('class'));
                            $icon.attr('class', 'spin-icon fa fa-spinner fa-spin');
                        } else {
                            // If no icon exists, prepend spinner
                            $button.prepend('<i class="spin-icon fa fa-spinner fa-spin"></i> ');
                        }
                    });
                }else {
				showProgressAlert($('#' + formId), "Processing request!");
                }
				return true;
			}
			return false;
		},
		success : function(data) {
			try{
				clearAlert();
				/**
				 * If extendSuccessAction is true do not show show 	
				 */
				if (isSucceeded(data.statusCode) ) {
					if(!customMsgFlag){
						showSuccessAlert($('#' + formId), data.statusText);
					}
					if(extendSuccessAction){
						
						extendSuccessActionCall(data, extendSuccessAction, onSuccessCallBack);
					}
					
					//Form should be reset in case of success
					if (doFormReset){
		    			resetForm(formId);
		    		}
				} else {
					if(extendErrorAction)
					{
						onErrorExecute(data);
					}
					else
					{
						showErrorAlert($('#' + formId), data.statusText);
					}
				}
				resetProgressAlert($('#' + formId));
			}catch(err){
				console.error('Error occurred ',err);
			} finally {
                 // Re-enable specified buttons
                 restoreButtons(buttonsToDisable);
				 if (!buttonsToDisable || !Array.isArray(buttonsToDisable)) {
					resetProgressAlert($('#' + formId));
				}
			}
		},
		error : function(error) {
			try
    		{
				clearAlert();
				showErrorAlert(formId, data.statusText);
				$('#' + formId).find('.actions').html(actionHTML);
				
    			if(onErrorCallBack){
    				onErrorCallBack(error);
    			}
    		}
    		catch(err){
    			console.error('Error occurred ',err);
    		} finally {
                  // Re-enable specified buttons
                  restoreButtons(buttonsToDisable);
				  if (!buttonsToDisable || !Array.isArray(buttonsToDisable)) {
					resetProgressAlert($('#' + formId));
				}
    		}
		}
	});
	$('#' + formId).validate();
}

function restoreButtons(buttonsToDisable) {
    if (buttonsToDisable && Array.isArray(buttonsToDisable)) {
        buttonsToDisable.forEach(function(buttonId) {
            var $button = $('#' + buttonId);
            $button.prop('disabled', false);
            // Restore original icon or remove spinner
            var $icon = $button.find('i.fa-spinner');
            if ($icon.data('original-class')) {
                $icon.attr('class', $icon.data('original-class'));
            } else {
                $icon.remove();
            }
        });
    }
}

function extendSuccessActionCall(data,extendSuccessAction,onSuccessCallBack){
	try
	{
		try{
			if(data.entity != null){
				data.entity = $.parseJSON(data.entity);
			}
		}
		catch(err){	    	    			
		}
		
		if(extendSuccessAction){
			var successActionExecuted1 = false;
			try{
				if(onSuccessExecute){
					onSuccessExecute(data);
					successActionExecuted1 = true;
				}
			}catch(e){
				console.warn('Error while executing onSuccessExecute',e);
			}
			try{
				if(parent && parent.onSuccessExecute && !successActionExecuted1){
					parent.onSuccessExecute(data);	
				}
			}catch(e){
				console.error('Error while executing parent.onSuccessExecute',e);
			}
		}
		if(onSuccessCallBack){
			onSuccessCallBack(data);
		}
		
	}
	catch(err){
		console.error('Error executing the extendSuccessActionCall',err);	
	}
}

/**
 * 
 * @param formId - it is expected with jquery #  
 * @param statusText
 * @returns
 */
function showProgressAlert(formId, statusText) {
	$(formId).find('.actions').find('input').each(function() {
	  Liferay.Util.toggleDisabled(this,true);
	});
	$(formId).find('.actions').append('<span class="'+$(formId).attr('id')+'_processing_img"><i class="fa fa-spinner fa-spin"></i></span>');
}
function resetProgressAlert(formId){
	$(formId).find('.actions').find('input').each(function() {
		  Liferay.Util.toggleDisabled(this,false);
	});
	$('.'+$(formId).attr('id')+'_processing_img').hide();
}
/**
 * 
 * @param formId - it is expected with jquery #  
 * @param statusText
 * @returns
 */
function showSuccessAlert(formId, statusText, toastTime) {
	Liferay.Util.openToast({
		title: 'Success:',
		message: statusText,
		toastProps: {
			autoClose: toastTime || toastTimeProperty || 10000
		},
		type: 'success',
	});
	
}
function showSuccessAlertMessageDisappear(formId, statusText, toastTime, disableAutoClose) {
	Liferay.Util.openToast({
		title: 'Success:',
		message: statusText,
		toastProps: {
			autoClose: disableAutoClose ? false : (toastTime || toastTimeProperty || 10000)
		},
		type: 'success',
	});
}
/**
 * 
 * @param formId - it is expected with jquery #  
 * @param statusText
 * @returns
 */
function showErrorAlert(formId, statusText, toastTime) {
	Liferay.Util.openToast({
		title: 'Error:',
		message: statusText,
		toastProps: {
			autoClose: toastTime || toastTimeProperty || 10000
		},
		type: 'danger',
	});
}

function showWarningAlert(statusText, toastTime) {
	Liferay.Util.openToast({
		title: 'Warning:',
		message: statusText,
		toastProps: {
			autoClose: toastTime || toastTimeProperty || 10000
		},
		type: 'warning',
	});
}

function clearAlert() {
	$('.alert').remove();
}
function validateAndGetSearchData(searchFordId, fromField, toField, daysToRestrict){
	setDefaultSearchDate(searchFordId, fromField, toField, 0);
	var restrictionResult = setRestrictionOnDateSerach(searchFordId, fromField, toField, daysToRestrict);
	var columns='';
	var values='';
	var conditions='';
	if($('#' + searchFordId).valid() && restrictionResult)
	{
		var ssearch = getSearchCriteria(searchFordId);
		columns = ssearch['SEARCH_COLUMNS'];
		values = ssearch['SEARCH_VALUES'];
		conditions = ssearch['SEARCH_CONDITIONS'];
	}
	var output = new Object();
	//AAA-1097 - Incorrect query is executed on date search filter
	//The date parsing on line number 398 is causing the .
	//And it observerd that this back & forth conversion is not required, which is anyway causing issue.
	/*var updated_values = '';
	var formatter = new SimpleDateFormat('dd-MMM-yyyy HH:mm:ss');
	values.split(',').forEach(function(element) {
	  if(element.indexOf('[d]') === 0) {
		  var date = Date.parse(element.substring(3));
		  if(typeof date == 'number'){
			  date = new Date( date );
		  }
		  element = '[d]' + formatter.format(date);
	  }
	  updated_values = updated_values + element + ',';
	});*/
	output['SEARCH_COLUMNS'] = columns;
	output['SEARCH_VALUES'] = values;
	output['SEARCH_CONDITIONS'] = conditions;
	output['RESTRICT'] = !restrictionResult;
	return output;
}
function setDefaultSearchDate(searchFordId, fromField, toField, days){
    if(typeof days=='undefined'){
        days=0;
    }
    var dates = new Object();
    var toDate = new Date();
    var globalTimeFormatNotPresent = typeof globalTimeFormat === 'undefined' || globalTimeFormat === null || globalTimeFormat === '';
    if (globalTimeFormatNotPresent) {
        toDate.setDate(toDate.getDate() + 1);
        toDate.setHours(0, 0, 0, 0);
    } else {
        toDate.setHours(23, 59, 59, 0);
    }

    var $toFieldElement = $('[searchCondition=' + toField + ']', '#' + searchFordId);
    var toFiledDate = $toFieldElement.val();
    if (toFiledDate.length < 1){
        var formattedToDate = getSearchDateFormat().format(toDate);
        $toFieldElement.val(formattedToDate);

        if ($toFieldElement.hasClass('hasDatepicker')) {
            $toFieldElement.datepicker('setDate', toDate);
        }
    }
    var fromDate = new Date();
    fromDate.setDate((fromDate.getDate() - days));
    fromDate.setHours(0,0,0,0);
    var $fromFieldElement = $('[searchCondition=' + fromField + ']', '#' + searchFordId);
    var fromFieldDate = $fromFieldElement.val();
    if (fromFieldDate.length < 1){
        var formattedFromDate = getSearchDateFormat().format(fromDate);
        $fromFieldElement.val(formattedFromDate);
        if ($fromFieldElement.hasClass('hasDatepicker')) {
            $fromFieldElement.datepicker('setDate', fromDate);
        }
    }
}
function setRestrictionOnDateSerach(searchFordId, fromField, toField, days) {
    if(typeof days == 'undefined'){
        days = 10;
    }
    var toFiledDate = $('[searchCondition=' + toField + ']', '#' + searchFordId).val();
    var fromFieldDate = $('[searchCondition=' + fromField + ']', '#' + searchFordId).val();

    // Parse dates according to the calendarDateFormat
    var toFiledParsedDate;
    var fromFieldParsedDate;

    try {
        // Use jQuery UI's datepicker parseDate function to parse according to format
        toFiledParsedDate = $.datepicker.parseDate(calendarDateFormat, toFiledDate);
        fromFieldParsedDate = $.datepicker.parseDate(calendarDateFormat, fromFieldDate);

        // If parse was successful, calculate difference in days
        var diffTime = Math.abs(toFiledParsedDate - fromFieldParsedDate);
        var diffDays = Math.ceil(diffTime / (1000 * 60 * 60 * 24)) + 1; // +1 to include the end day
		
        if (diffDays > days) {
            alert('Date range for search should not exceed ' + days + ' days');
            return false;
        } else {
            return true;
        }
    } catch (e) {
        console.error('Error parsing dates:', e);
        alert('Error parsing dates. Please make sure they are in the correct format: ' + calendarDateFormat);
        return false;
    }
}
function validateDecimalInput(event) 
{
    const input = event.target;
    input.value = input.value.replace(/[^0-9.]/g, '').replace(/(\..*?)\..*/g, '$1');
}
function removeLastZeroOfDate(date){
	try
	{
		if (date == 0 || date == ""){
			return "--";
		}
		date = Date.parse(date);
		return toDateTimeFormat(date); 
	}
	catch(err){
		return "--";
	}

}
function toOnlyDateFormat(date){
	try
	{
		if (date == 0 || date == ""){
			return "--";
		}
		var d1=new Date(date);
		if (isNaN(d1.getTime())) {
            return date;
		}
		var dateConverted=getDisplayDateFormat().format(d1);
		return '<span style="white-space: nowrap;">' + dateConverted + '<span>';
	}
	catch(err){
		return "--";
	}
}
function toDateFormat(date){
	return toDateTimeFormat(date); 
}
function toDateTimeFormat(date){
	try
	{
		if (date == 0 || date == "" || date=='undefined' || date.length == 0){
			return "--";
		}
		var d1=new Date(date);
		if (isNaN(d1.getTime())) {
            return date;
		}
		var dateConverted=getSearchDateFormat().format(d1);
		return '<span style="white-space: nowrap;">' + dateConverted + '<span>';
	}
	catch(err){
		return "--";
	}
}
function call_ajax_search(oTableLocal){
	var oSettings = oTableLocal.settings().init();
	const dtConstant = "[d]";
	const ipConstant = "[ip]";
	const aipConstant = "[aip]";
	const cfConstant = "[cf]";
	for ( iColumn = 0; iColumn < oSettings.aoColumns.length; iColumn ++){
		{
			var ooColumn = oSettings.aoColumns[iColumn];
			var columnSname = ooColumn.sName ;
			if(!columnSname){
				continue;
			}
			if (columnSname.startsWith(dtConstant) || columnSname.startsWith(ipConstant) || columnSname.startsWith(aipConstant) || columnSname.startsWith(cfConstant))
		    {
				columnSname = columnSname.replace(dtConstant,"").replace(ipConstant,"").replace(aipConstant,"").replace(cfConstant,"");
		    }
			try{

				var search = jQuery("#"+columnSname).val();
				var reverse = jQuery("#"+columnSname+"Check").val();
				if (typeof search == 'undefined'){
					search = "";
				}
				if (reverse == "like"){
					search = "~=" + search;
				} else if(reverse == "equals"){
					search = "==" + search;
				} else if(reverse == "notequals"){
					search = "!=" + search;
				} else if(reverse == "lessthan"){
					search = "<<" + search;
				} else if(reverse == "lessthanequal"){
					search = "<=" + search;
				} else if(reverse == "greaterthan"){
					search = ">>" + search;
				} else if(reverse == "greaterthanequal"){
					search = ">=" + search;
				} else if(reverse == "isnull"){
					search = "<>" + search;
				} else if(reverse == "isnotnull"){
					search = "><" + search;
				} else {
					search = "";
				}
			}catch(error){
				
			}
			//oSettings.aoPreSearchCols[ iColumn ].sSearch = search;
			//oSettings.aoPreSearchCols[ iColumn ].bRegex = false;
			//oSettings.aoPreSearchCols[ iColumn ].bSmart = false;
		}
	}
	oTableLocal.draw(true);
}

/* Get the rows which are currently selected */
function fnGetSelected(oTableLocal) {
	var aReturn = new Array();
	var aTrs = oTableLocal.fnGetNodes();

	for ( var i = 0; i < aTrs.length; i++) {
		if ($(aTrs[i]).hasClass('row_selected')) {
			aReturn.push(aTrs[i]);
		}
	}
	return aReturn;
}

/* Add a click handler for the delete row */
function deleteSelectedRecords(oTableLocal){
	var anSelected = fnGetSelected(oTableLocal);
 	if (anSelected.length > 0){
		if (oTableLocal.fnGetNodes().length < 2){
			alert ("cannot be deleted");
		}
		else if (confirm("Delete Selected record ?")){
			oTableLocal.fnDeleteRow(anSelected[0]);
		}
		else{
			$(anSelected[0]).removeClass('row_selected');
		}
	}
	else{
		alert ("No records to be deteleted");
	}
}

function confirmAction(message, url){
	if (confirm(message))
	{
		submitForm(document.hrefFm, url);
		return true;
	}
	return false;
}
function checkAll(obj,elementName, buttonIdToHideShow) {
    
    var x=obj.form.getElementsByTagName('input');
    var len= x.length;
    for(var i=0; i<len; i++ )
    {
    	if(x[i].type == "checkbox")
    	{
    		if(x[i].name != "check")
    		{
    			elementName=x[i].name;
           }
                	
    	}
    }           	
    var items = document.getElementsByName(elementName);
    if(obj){
		var tableId = $(obj).closest('table')[0].id;
		items = $('#'+tableId+' > tbody > tr > td > [name='+elementName+']');
	}
    for (var i=0; i<items.length && !items[i].disabled; i++) 
    {
    	items[i].checked = obj.checked;
    }
    checkDeleteAll(elementName,buttonIdToHideShow,obj);
}

function confirmDel(param,url,elementName) {
	if (typeof(elementName) == "undefined"){
		elementName = "deleteItem";
	}
	msg = "Are you sure you want to delete record(s)?";
	if(param == "delmultiple") {
		if(getCheckedCount(elementName)==0){
			alert("No Items are selected !");
		} else {
			msg = "Are you sure you want to delete record(s)?";
			if(confirm(msg)) {
				document.fm.submit();
			}
		}
	} else if (param == "del") {
		if(confirm(msg)) {
			document.fm.submit();
		}
	} else {
		if(confirm(msg)) {
			document.fm.action = document.fm.action + "&"+elementName+"=" + param;
			document.fm.submit();
		}
	}
}

function confirmAndDeleteMultiple(url, oTable) {
	confirmDelRecords("delmultiple", url, oTable, '', '', 'json');
}


function confirmDelRecords(param, url, oTable, resultId, message, type,elementName, checkBoxName, extendSuccessAction, onSuccessCallBack ) {
	if (typeof(elementName) == "undefined"){
		elementName = "deleteItem";
	}
	if (typeof(checkBoxName) == "undefined"){
		checkBoxName = "check";
	}
	//alert("elementName: "+elementName+", checkBoxName: "+checkBoxName)
	if (typeof message != "undefined" && message.length > 0){
		msg = message;
	}
	else{
		msg = "Are you sure you want to delete records?";
	}
	var responseType = 'html'
	if (typeof type != "undefined" && type.length > 0){
		responseType = type;
	}
	if(param == "delmultiple") {
		var checkCount=getCheckedCount(elementName);
		if(checkCount==0){
			alert("No Items are selected !");
		} 
		else 
		{
			if (typeof message != "undefined" && message.length > 0){
				msg = message;
			}
			else{
				msg = checkCount + " Record(s) selected. Are you sure to delete?";
			}
			if(confirm(msg)) {
				document.getElementsByName(checkBoxName)[0].checked = false;
				//alert(elementName);
				var postData ={};
				postData.operationIdentifer = 'processMultiple';
				postData.processParamName = elementName;
				postData[elementName] = [];
				var items = document.getElementsByName(elementName);
				for (i=0; i< items.length;i++)
				{
			        if(items[i].checked)
			        {
			        	//url = url + "&deleteItem=" + items[i].value;
						postData[elementName].push(items[i].value);	
			        }
				}
				if (responseType=='json'){
					var actionHTML;
					var boundary = resultId;
					var customMsg = message;
					var msg;
					$.ajax({
						url:  url,
						type: 'POST',
						dataType: 'json',
						data:postData,
						beforeSend: function(){
							clearAlert();
							actionHTML = $(boundary).find('.actions').html();
							showProgressAlert(boundary, "Processing request!");
							return true;
						},
						success:    function(data) {
							clearAlert();
							if (isSucceeded(data.statusCode)) {
								if(extendSuccessAction){
									try
						    		{
						    			onSuccessExecute(data);
						    		}
						    		catch(err){
						    		}
								}else if(onSuccessCallBack){
									onSuccessCallBack(data);
								}
								else{
								    var blockMessage = Liferay.Language.get('BLOCK_VOICERATE');
								    var unblockMessage= Liferay.Language.get('UNBLOCK_VOICERATE');
								    var recordCount = getCheckedCount(elementName);
								    if(customMsg == blockMessage)
								    {
                                     msg = recordCount + " record(s) of Zone Rates blocked successfully.";
                                     showSuccessAlert(boundary,msg);
                                    }
                                    else if(customMsg == unblockMessage)
                                    {
                                     msg = recordCount + " record(s) of Zone Rates unblocked successfully.";
                                     showSuccessAlert(boundary,msg);
                                    }
                                    else
                                    {
									showSuccessAlert(boundary, data.statusText);
									}
								}
								
							} else {
								showErrorAlert(boundary, data.statusText);
							}
							oTable.draw(true);
							$(boundary).find('.actions').html(actionHTML);
							$('#delete-button').css('display', 'none');
				   	   		$('.delete-button').css('display', 'none');
						},
						error: function(data)
						{
							showErrorAlert(boundary, data.statusText);
							$(boundary).find('.actions').html(actionHTML);
							if(typeof(onfailureExecute) == "function"){
								onfailureExecute();
							}
						}
						
					});
				}
				else{
					$.ajax({
						url:  url,
						type: 'POST',
						dataType: 'html',
						data:postData,
						beforeSend: function(){
							$('.response').remove();
							$.blockUI({ message: '<h3><i class="fa fa-spinner fa-spin"></i> Processing...</h3>' });
							return true;
						},
						success: function(result){
							$(resultId).before(result);
							try{
								var onsuccess =  $(resultId).attr("onsuccess");
								if(onsuccess!=null && onsuccess!=undefined && onsuccess!=""){
				    			  parent[onsuccess](result);
				    			
				    			}
							}catch(err){
								// do nothing
							}
							oTable.draw(false);
							$.unblockUI();
						},error:function(){
							if(typeof(onfailureExecute) == "function"){
								onfailureExecute();
							}
						}
					});
				}
			}
		}
	} else if (param == "del") {
		if(confirm(msg)) {
			submitForm(document.hrefFm, url);
		}
	} else {
		if(confirm(msg)) {
			url = url + "&"+elementName+"=" + param;
			submitForm(document.hrefFm, url);
		}
	}
}
function checkAllRev(elementName, checkBoxName, buttonIdToHideShow,tableId) {
	if (typeof(elementName) == "undefined" || typeof(elementName) != "string"){
		elementName = "deleteItem";
		}
	if(typeof(checkBoxName) == "undefined"){
			checkBoxName = "check";
	}
	
	var items = document.getElementsByName(elementName);
	size = items.length;
	
	if(size == getCheckedCount(elementName)) 
	{
		$('#'+tableId).find('[name="'+checkBoxName+'"]').prop('checked', true);
	} 
	else 
	{    
		$('#'+tableId).find('[name="'+checkBoxName+'"]').prop('checked', false);
	}
	
	checkDeleteAll(elementName,buttonIdToHideShow);
}
function getCheckedCount(elementName) {
	if (typeof(elementName) == "undefined"){
		elementName = "deleteItem";
	}
	var items = document.getElementsByName(elementName);
	checkedCount=0;
	for (i=0; i< items.length; i++)
	{
        if(items[i].checked)
        {
        	checkedCount += 1;
        }
	}
	return checkedCount;
}

function checkDeleteAll(elementName,buttonIdToHideShow,obj) {
	if (typeof(elementName) == "undefined"){
		elementName = "deleteItem";
	}
	var items = document.getElementsByName(elementName);
	if(obj){
		var tableId = $(obj).closest('table')[0].id;
		items = $('#'+tableId+' > tbody > tr > td > [name='+elementName+']');
	}
	
	checkedCount=0;
	for (i=0; i< items.length; i++)
	{
        if(items[i].checked)
        {
            checkedCount += 1;
        }
	}
   	if(checkedCount >= 1){
   		if(typeof(buttonIdToHideShow) == "undefined"){
   			$('#delete-button').css('display', '');
   	   		$('.delete-button').css('display', '');
   	   		if($(".import-button").length!=0){
   	   			$(".export-button").show();
   	   			$(".import-button").hide();
   	   		}
   			
   		}else{
   			$("#"+buttonIdToHideShow).show();
   			$("."+buttonIdToHideShow).show();
   			if($(".import-button").length!=0){
   				$(".import-button").show();
	   			$(".export-button").hide();
   			}
   		}
   		
   	}else{
   		if(typeof(buttonIdToHideShow) == "undefined"){
   			$('#delete-button').css('display', 'none');
   	   		$('.delete-button').css('display', 'none');
   	   		
   		}else{
   			$("#"+buttonIdToHideShow).hide();
   			$("."+buttonIdToHideShow).hide();
   		}
   		$(".export-button").hide();
   		$(".import-button").show();
   	}
	
	return false;
}


function submitAjaxAction(actionURL, formId, extendSuccessAction, onSuccessCallBack){
	var actionHTML;
	$.ajax( {
		"dataType": 'json',
		"type": "POST",
		"url": actionURL,
		"data": {},
		beforeSubmit: function(){
			if($('#' + formId).valid()){
				clearAlert();
				actionHTML = $(boundary).find('.actions').html();
				showProgressAlert(boundary, "Processing request!");
				return true;;
			}
			return false;
		},
	    success:    function(data) {
	    		clearAlert();
				if (isSucceeded(data.statusCode)) {
					showSuccessAlert($('#' + formId), data.statusText);
				} else {
					showErrorAlert($('#' + formId), data.statusText);
				}
				$('.dataTable').find('input[type="checkbox"]').prop('checked',false);
				$('#' + formId).find('.actions').html(actionHTML);
				
				try{
					var onsuccess = $('#' + formId).attr("onsuccess");
					if(onsuccess!=null && onsuccess!=undefined && onsuccess!=""){
						parent[onsuccess](data);
					}
					
				}catch(err){
					console.log('err :',err)
				}

				try
				{
					try{
						if(data.entity != null){
							data.entity = $.parseJSON(data.entity);
						}
					}
					catch(err){
						console.log('err :',err)
		    		}
					
					if(extendSuccessAction){
						var successActionExecuted = false;
						try{
							if(onSuccessExecute){
								onSuccessExecute(data);
								successActionExecuted = true;
							}
						}catch(err){
							console.log('err :',err)
						}
						try{
							if(parent.onSuccessExecute && !successActionExecuted){
								parent.onSuccessExecute(data);	
							}
						}catch(err){
							console.log('err :',err)
						}
					}
					if(onSuccessCallBack){
						onSuccessCallBack(data);
					}
					
				}
				catch(err){
					console.log('err :',err)
				}
		    	//TODO: Fix this code if required
				/*if($('#' + formId).parents('.ui-dialog-container').length == 0){
		    		var top = $('.response').position().top;
		    		$(window).scrollTop( top -50);
		    	}*/
		},
		error: function(data)
		{
			clearAlert();
			showErrorAlert($('#' + formId), data.statusText);
			$('#' + formId).find('.actions').html(actionHTML);
			
			try
    		{
    			if(onErrorCallBack){
    				onErrorCallBack(error);
    			}
    		}
    		catch(err){
    			
    		}
		}
	});
}

function makeMonthYearPicker(className,fieldId){
	$( "."+className ).datepicker({
		changeMonth: true,
		changeYear: true,
		showButtonPanel: true,
		buttonImage: "/o/alepo-theme/images/ase/calendar.png",
		showOn: "both",
		dateFormat: 'mm/yy',
		onClose: function() {
			var month = $("#ui-datepicker-div .ui-datepicker-month :selected").val();
			var year = $("#ui-datepicker-div .ui-datepicker-year :selected").val();						
			var monthval = (parseInt(month)<9)?"0"+(parseInt(month)+1):""+(parseInt(month)+1);				
			if(fieldId!=null && fieldId!=""){
				$("#"+fieldId).val(year+""+monthval);
			}
			$(this).val($.datepicker.formatDate('mm/yy', new Date(year, month, 1)));		
			$(".ui-datepicker-calendar").show();
			$(".ui-datepicker-current").show();
		},
	
		beforeShow: function() {
			if ((selDate = $(this).val()).length > 0) 
			{			 
				iYear = parseInt(selDate.substring(selDate.length - 4, selDate.length));				
				iMonth = parseInt(selDate.substring(0, 2))-1;
				var date = new Date();		  
				date.setFullYear(parseInt(iYear), iMonth, 1);		 
				$(this).datepicker('option', 'defaultDate', date);
				$(this).datepicker('setDate', date);
			}
		}
	});

	$("."+className).focus(function () {
		$(".ui-datepicker-calendar").hide();	
		$(".ui-datepicker-buttonpane").css("clear","both");	
		$(".ui-datepicker-current").hide();	
	});
}

jQuery.fn.sort = function()
{
    return this.pushStack([].sort.apply(this, arguments), []);
};
jQuery.fn.sortOptions = function(sortCallback)
{
    jQuery('option', this)
        .sort(sortCallback)
        .appendTo(this);
    return this;
};
jQuery.fn.sortOptionsBy = function(getValueCallback)
{
    var sortCallback = function(x, y)
    {
    	var xValue = getValueCallback(x);
    	var yValue = getValueCallback(y);
    	return (xValue < yValue) ? -1 : (xValue > yValue) ? 1 : 0;
    };
};
jQuery.fn.sortOptionsByText = function()
{
    return this.sortOptionsBy(function(opt)
    {
        return jQuery(opt).text().toUpperCase();
    });
};
jQuery.fn.sortOptionsByValue = function()
{
    return this.sortOptionsBy(function(opt)
    {
        return jQuery(opt).val();
    });
};
jQuery.fn.sortOptionsByParsedValue = function()
{
    return this.sortOptionsBy(function(opt)
    {
        return parseFloat(jQuery(opt).val());
    });
};

function loadCustomFileds(entityName, recordId, divIdToPopulate){
	var customFieldsURL = Liferay.PortletURL.createRenderURL();
	customFieldsURL.setParameter("struts_action","/ase/customfields_action");
	customFieldsURL.setParameter("CMD","helper");
	customFieldsURL.setParameter("entity",entityName);
	customFieldsURL.setParameter("recId",recordId);
	customFieldsURL.setWindowState("exclusive");
	customFieldsURL.setPlid(customFieldPid);
	customFieldsURL.setPortletId("customfields_WAR_alepoutils");
	$.ajaxq('ajaxQueue', {
		mode:'queue',
		type: "get",
		url: customFieldsURL,
		success: function(data)
		{
			$('#' + divIdToPopulate).html(data);
		}
	});
}

function displayPage(url, divToReplace, extendSuccessAction, actionDiv){
	checkUserLoggedStatus();
	if ( typeof(divToReplace) !="undefined"){
		divToReplace = "#" + divToReplace;
	}
	else{
		divToReplace = '#content-panel';
	}
	if ( typeof(actionDiv) !="undefined"){
		actionDiv = "#"+ actionDiv;
	}else{
		actionDiv = divToReplace;
	}
	var actionHTML;
	$.ajax({
		type: "get",
		url: url,
		beforeSend: function()
		{
			actionHTML = $(actionDiv).find('.actions').html();
			$(actionDiv).find('.actions').html('<span class="processing ml-8"><i class="fa fa-spinner fa-spin"></i></span>');
			$('.response').remove();
			return true;
		},
		success: function(data)
		{
			$(actionDiv).find('.actions').html(actionHTML);
			var currectDate1 = new Date();
			var currentTime1 = currectDate1.getTime();
			$(divToReplace).html(data);
			$(document).ajaxStop(
					function(){
						setTimeout(function(){
							$(divToReplace).append('<script type="text/javascript" 	src="/o/alepo-theme/js/ase/onload.js?t=' + currentTime1 + '"></script>');
						},10);				
						$(document).unbind('ajaxStop');
					}
				);
			if (typeof(extendSuccessAction)!="undefined"){
				parent[extendSuccessAction](data);
			}
		},
		error: function(data)
		{
			$(actionDiv).find('.actions').html(actionHTML);
			$(actionDiv).before('<span class="response portlet-msg-error"> Error while loading page. Please contact System Admistrator </span>');
		}
});
}
jQuery.ajaxq = function (queue, options)
{
	// Initialize storage for request queues if it's not initialized yet
	if (typeof document.ajaxq == "undefined") document.ajaxq = {q:{}, r:null};

	// Initialize current queue if it's not initialized yet
	if (typeof document.ajaxq.q[queue] == "undefined") document.ajaxq.q[queue] = [];
	
	if (typeof options != "undefined") // Request settings are given, enqueue the new request
	{
		// Copy the original options, because options.complete is going to be overridden

		var optionsCopy = {};
		for (var o in options) optionsCopy[o] = options[o];
		options = optionsCopy;
		
		// Override the original callback

		var originalCompleteCallback = options.complete;

		options.complete = function (request, status)
		{
			// Dequeue the current request
			document.ajaxq.q[queue].shift ();
			document.ajaxq.r = null;
			
			// Run the original callback
			if (originalCompleteCallback) originalCompleteCallback (request, status);

			// Run the next request from the queue
			if (document.ajaxq.q[queue].length > 0) document.ajaxq.r = jQuery.ajax (document.ajaxq.q[queue][0]);
		};

		// Enqueue the request
		document.ajaxq.q[queue].push (options);

		// Also, if no request is currently running, start it
		if (document.ajaxq.q[queue].length == 1) document.ajaxq.r = jQuery.ajax (options);
	}
	else // No request settings are given, stop current request and clear the queue
	{
		if (document.ajaxq.r)
		{
			document.ajaxq.r.abort ();
			document.ajaxq.r = null;
		}

		document.ajaxq.q[queue] = [];
	}
}

function getResponseMessageWithCovertedCode(response){
	var statusCode=padZeros(response.statusCode);
    var _statusCode = ("" + statusCode).replace(/(\d)(?=(\d\d\d)+(?!\d))/g, "$1-");
    return response.statusText + " [Error code " + _statusCode + "]";
}
function padZeros(num) {
    var s = "000000000" + num;
	return s.substr(s.length-9);
}


function processAjaxPostRequest(restAPIURL,postData, callBackFunction, isSync)
{

	$.ajax({
		"dataType": 'json',
		"type" : 'post',
		"url" : restAPIURL,
		'data' : postData,
		'async': (isSync === true) ? false : true,
		success: function(data)
		{
		   callBackFunction(null,data);	
		},
		error: function(erordata)
		{
			callBackFunction(erordata);
		}
	});
		
}

/*
* Functions to import 
*/

function openPopUpForImport(tplFileName,url,tableIdentifier){
	modalPopup('Import',url);
}

function confirmExport(deleteMultiple,url,tableIdentifier,formId){
	 var isInitial =true;
	 var indices = "";
     $("[name='deleteItem']:checked").each(function() {
         if(isInitial){
        	 indices = this.value;
        	 isInitial = false;
         }else{
        	 indices = indices+","+this.value;
         }
     });
	url = url.replace("INDEX_HOLDER",indices);
	window.location =url;
	
}

function currencyFormater(amount,decimalPlaces){
	var decimals=decimalPlaces.split(".")[1].length;
	return parseFloat(amount).toFixed(decimals);			 
}

function isSucceeded(statusCode){
	return statusCode == 0 || statusCode == 200 
}

function setHiddenFiledValue(fieldName) {
	var hiddenFieldName = fieldName + '_checkBox';

	if ($("input[name='" + hiddenFieldName + "']").is(':checked')) {
		$("input[name='" + fieldName + "']").val("true");
	} else {
		$("input[name='" + fieldName + "']").val("false");

	}
}

function openPoponLogin(){
	
	var basePortletURL1 = "/group/admin/home?p_p_id=standardportlet_WAR_administrator&mvcPath=/loginpopup/popup.jsp";

	var loginPopupURL1 = Liferay.Util.PortletURL.createRenderURL(basePortletURL1,{
	      portletId: 'standardportlet_WAR_administrator',
	      p_p_state: 'pop_up'
	    });
	
	Liferay.Util.openWindow(
		{
			dialog: {
				cssClass: 'container-fluid-max-sm',
				destroyOnHide: true,
				centered: true,
				resizable : false,
				modal : true,
				height: 270,
				width: 500
			},
			dialogIframe: {
				bodyCssClass: 'custom-css-class'
			},
			id : 'loginDialog',
			title: Liferay.Language.get("LoginPopup"),
			uri: loginPopupURL1.toString()
		}
	);
}

//Function to parse query parameters from the URL
function getQueryParameters() {
  var queryParams = {};
  var queryString = window.location.search.substring(1);
  var params = queryString.split('&');
  
  for (var i = 0; i < params.length; i++) {
    var param = params[i].split('=');
    if(param[0] && param[1]){
    var key = decodeURIComponent(param[0]);
    var value = decodeURIComponent(param[1]);
    queryParams[key] = value;
    }
  }
  
  return queryParams;
}


function syncAccordionIcon() {
    $('.alepo-list-search').each(function() {
        const accordionToggle = $(this).find('.accordion-toggle');
        const collapseElement = $($(this).data('target'));

        // Check if the collapse is actually shown
        if (collapseElement.hasClass('show')) {
            // Accordion is open
            accordionToggle.removeClass('collapsed');
            $(this).attr('aria-expanded', 'true');
        } else {
            // Accordion is closed
            accordionToggle.addClass('collapsed');
            $(this).attr('aria-expanded', 'false');
        }
    });
}

function removeFile()
 {
   $('#fileName').text('');
 }

// Function to Destroy and Recreate datePicker
function datepickerDestroyandRecreate(){
	 $('input.datepicker').datepicker('destroy').datepicker();
    $('#ui-datepicker-div').remove();
}
document.addEventListener('DOMContentLoaded', function() {
  const fileInputs = document.getElementsByClassName('dataInputFile');
  const fileNameDisplays = $('#fileName');

  // Convert HTMLCollection to Array for easier manipulation
  Array.from(fileInputs).forEach((fileInput, index) => {
    fileInput.addEventListener('change', function(event) {
      const file = event.target.files[0];
      const fileNameDisplay = fileNameDisplays[index];

      if (file) {
        fileNameDisplay.textContent = file.name;
      } else {
        fileNameDisplay.textContent = 'No file chosen';
      }
    });
  });
});
function checkUserLoggedStatus(){
	Liferay.Service(
			  '/user/get-current-user',
			  {},
			  function(response) {
			    if (response && response.userId) {
			      console.log("User is still logged in.");
			    } else {
					showErrorAlert(null, "User is not logged in or session has expired.",10000);
					//console.log("User is not logged in or session has expired.");
			      	window.location='/c/portal/logout';
			    }
			  },
			  function(error) {
			    showErrorAlert(null, "User is not logged in or session has expired.",10000);
				//console.log("Error checking user status:", error);
			    window.location='/c/portal/logout';
			  }
			);
}
(function(open) {
    XMLHttpRequest.prototype.open = function(method, url, async, user, pass) {
        //console.log("request is being intercepted for URL:", url);  // Intercepting request before it's made
		
        this.addEventListener("readystatechange", function() {
            if (this.readyState == 4) {  // When request is complete
                //console.log("Request completed to URL:", url);
				//console.log("Request completed this response:", this);
				if(this.responseURL.indexOf("/c/portal/logout")!=-1){
					checkUserLoggedStatus();
				}
                // You can inspect 'this.responseText' if you want to see the content.
            }
        }, false);
        open.call(this, method, url, async, user, pass);
    };
})(XMLHttpRequest.prototype.open);