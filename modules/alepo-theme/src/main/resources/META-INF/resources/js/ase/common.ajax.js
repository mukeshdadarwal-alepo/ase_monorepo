console.log('Hello i common ajax js');
var searchDateFormat;
var serverDateTime;
var displayDateFormat;
var customFieldPid;
console.log('calling Liferay.Service');
Liferay.Service(
  '/ase.businessdomain/get-config-by-group',
  {
    groupName: 'Misc'
  },
  function(miscConfig) {
	  var dateFormat = miscConfig['admin.date.format']?miscConfig['admin.date.format']:"dd-MMM-yyyy";
	  var timeFormat = miscConfig['admin.time.format']?miscConfig['admin.time.format']:"HH:mm:ss";
	  console.log('dateFormat:',dateFormat,' timeFormat:',timeFormat);
	  searchDateFormat = new SimpleDateFormat(dateFormat + ' ' + timeFormat);
	  displayDateFormat = new SimpleDateFormat(dateFormat);
	  customFieldPid = '';
	  serverDateTime = miscConfig['serverDateTime ']?miscConfig['serverDateTime ']:new Date();
	  console.log('searchDateFormat:',searchDateFormat,' displayDateFormat:',displayDateFormat, ' customFieldPid:',customFieldPid,' serverDateTime :',serverDateTime );
  }
);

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

function popup(title, url){
	modalPopup(title, url);
}	
function modalPopup(_title, _url, dialogId, _width=450, _height=600) {
	if(!dialogId){
		dialogId =  'dialog-'+Liferay.ThemeDisplay.getPlid();
	}
	Liferay.Util.openWindow({
		cssClass : 'alp-modal-sm-vertical',
		align : Liferay.Util.Window.ALIGN_CENTER,
		toolbars : false,
		resizable : false,
		modal : true,
		height : _height,
		width : _width,
		id : dialogId,
		title : Liferay.Language.get(_title),
		destroyOnHide : true,
		uri : _url
	});
	jQuery('.modal-open .modal').addClass(getModalClassByWidth(_width));
	jQuery('.alp-modal-sm-vertical').addClass('container-fluid container-fluid-max-sm');
	jQuery('.alp-modal-md-vertical').addClass('container-fluid container-fluid-max-md');
	jQuery('.alp-modal-lg-vertical').addClass('container-fluid container-fluid-max-lg');
	jQuery('.alp-modal-xl-vertical').addClass('container-fluid container-fluid-max-xl');
}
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
}
function closePopup(dialogId) {
	if(!dialogId){
		dialogId =  'dialog-'+Liferay.ThemeDisplay.getPlid();
	}
	Liferay.Util.getWindow(dialogId).destroy();
}
function makeAjaxSubmit(formId, doFormReset, extendSuccessAction) {
	var actionHTML;
	clearAlert();
	jQuery('#' + formId).addClass('crudform error');
	jQuery('#' + formId).ajaxForm({
		dataType : 'json',
		beforeSubmit : function() {
			clearAlert();
			if ($('#' + formId).valid()) {
				actionHTML = $('#' + formId).find('.actions').html();
				showProgressAlert(formId, "Processing request!");
				return true;
			}
			return false;
		},
		success : function(data) {
			clearAlert();
			if (data.statusCode == 0) {
				showSuccessAlert(formId, data.statusText);
			} else {
				showErrorAlert(formId, data.statusText);
			}
			$('#' + formId).find('.actions').html(actionHTML);
		},
		error : function(error) {
			clearAlert();
			showErrorAlert(formId, data.statusText);
			$('#' + formId).find('.actions').html(actionHTML);
		}
	});
	$('#' + formId).validate();
}
function showProgressAlert(formId, statusText) {
	$('#' + formId)
			.before(
					'<div class="alert alert-dismissible alert-info processing" role="alert"><div class="alert-autofit-row autofit-row"><div class="autofit-col"><div class="autofit-section"><span class="alert-indicator"><svg class="lexicon-icon lexicon-icon-check-circle-full" role="presentation"><use xlink:href="/o/admin-theme/images/clay/icons.svg#check-circle-full"></use></svg></span></div></div><div class="autofit-col autofit-col-expand"><div class="autofit-section"><div><strong class="lead">Info:</strong>'
							+ statusText
							+ '</div></div></div></div><button aria-label="Close" class="close" data-dismiss="liferay-alert" type="button" onClick="clearAlert()"><span class="c-inner" tabindex="-1" id="qfkd____"><svg aria-hidden="true" class="lexicon-icon lexicon-icon-times" focusable="false"><use href="/o/wintersky-theme/images/clay/icons.svg#times"></use></svg></span><span class="sr-only">Close</span></button></div>');
	$('#' + formId).find('.actions').html(
			'<span class="processing">&nbsp;</span>');
}
function showSuccessAlert(formId, statusText) {
	$('#' + formId)
			.before(
					'<div class="alert alert-dismissible alert-success" role="alert"><div class="alert-autofit-row autofit-row"><div class="autofit-col"><div class="autofit-section"><span class="alert-indicator"><svg class="lexicon-icon lexicon-icon-check-circle-full" role="presentation"><use xlink:href="/o/admin-theme/images/clay/icons.svg#check-circle-full"></use></svg></span></div></div><div class="autofit-col autofit-col-expand"><div class="autofit-section"><div><strong class="lead">Success:</strong>'
							+ statusText
							+ '</div></div></div></div><button aria-label="Close" class="close" data-dismiss="liferay-alert" type="button" onClick="clearAlert()"><span class="c-inner" tabindex="-1" id="qfkd____"><svg aria-hidden="true" class="lexicon-icon lexicon-icon-times" focusable="false"><use href="/o/wintersky-theme/images/clay/icons.svg#times"></use></svg></span><span class="sr-only">Close</span></button></div>');
}
function showErrorAlert(formId, statusText) {
	$('#' + formId)
			.before(
					'<div class="alert alert-dismissible alert-danger" role="alert"><div class="alert-autofit-row autofit-row"><div class="autofit-col"><div class="autofit-section"><span class="alert-indicator"><svg aria-hidden="true" class="lexicon-icon lexicon-icon-exclamation-full"><use xlink:href="/o/admin-theme/images/clay/icons.svg#exclamation-full"></use></svg></span></div></div><div class="autofit-col autofit-col-expand"><div class="autofit-section"><div><strong class="lead">Error:</strong>'
							+ statusText
							+ '</div></div></div></div><button aria-label="Close" class="close" data-dismiss="liferay-alert" type="button" onClick="clearAlert()"><span class="c-inner" tabindex="-1" id="qfkd____"><svg aria-hidden="true" class="lexicon-icon lexicon-icon-times" focusable="false"><use href="/o/wintersky-theme/images/clay/icons.svg#times"></use></svg></span><span class="sr-only">Close</span></button></div>');
}
function clearAlert() {
	$('.alert').remove();
}
function validateAndGetSearchData(searchFordId, fromField, toField, daysToRestrict)
{
	//setDefaultSearchDate(searchFordId, fromField, toField, 0);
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
	var updated_values = '';
	var formatter = new SimpleDateFormat('dd-MMM-yyyy HH:mm:ss');
	values.split(',').forEach(function(element) {
	  if(element.indexOf('[d]') === 0) {
		  element = '[d]' + formatter.format(Date.parse(element.substring(3)));
	  }
	  updated_values = updated_values + element + ',';
	});
	console.log('updated_values: ' + updated_values);
	output['SEARCH_COLUMNS'] = columns;
	output['SEARCH_VALUES'] = updated_values;
	output['SEARCH_CONDITIONS'] = conditions;
	return output;
}
function setDefaultSearchDate(searchFordId, fromField, toField,days){
	if(typeof days=='undefined'){
	     days=0;
	 }
	var dates = new Object(); 
	var toDate = new Date();
	toDate.setHours(23, 59, 59, 0);
	var toFiledDate = $('[searchCondition=' + toField + ']', '#' + searchFordId).val();
	if (toFiledDate.length < 1){
		$('[searchCondition=' + toField + ']', '#' + searchFordId).val(searchDateFormat.format(toDate));
	}
	var fromDate = new Date();
	fromDate.setDate(fromDate.getDate() - days);
	fromDate.setHours(0,0,0,0);
	var toFiledDate = $('[searchCondition=' + fromField + ']', '#' + searchFordId).val();
	if (toFiledDate.length < 1){
		$('[searchCondition=' + fromField + ']', '#' + searchFordId).val(searchDateFormat.format(fromDate));
	}
}
function setRestrictionOnDateSerach(searchFordId,fromField,toField,days){
	if(typeof days=='undefined'){
	     days=10;
	 }
	var toFiledDate = $('[searchCondition=' + toField + ']', '#' + searchFordId).val();
	var toFiledParseDate = Date.parse(toFiledDate);
	var fromFieldDate = $('[searchCondition=' + fromField + ']', '#' + searchFordId).val();
	var formFieldParesDate=Date.parse(fromFieldDate);
	var diffDays=Math.floor((toFiledParseDate-formFieldParesDate)/86400000);
	 //skip the year diff 
	 if(diffDays>=335)
      {
        	diffDays=diffDays-335;
      }
	if(diffDays>days){
		alert('Date range for search should not exceed '+days + ' days');
		return false;
	}else{
	  return true;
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
		var dateConverted=searchDateFormat.format(d1);
		return '<span style="white-space: nowrap;">' + dateConverted + '<span>';
	}
	catch(err){
		return "--";
	}
}