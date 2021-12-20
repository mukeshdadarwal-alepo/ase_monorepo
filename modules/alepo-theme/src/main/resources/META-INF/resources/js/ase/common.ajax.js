function modalPopup(_title, _url, _width=450 , _height=600, dialogId) {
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
	jQuery('.crudform select').addClass('form-control');
	jQuery('.crudform input[type="text"]').addClass('form-control');
	jQuery('.crudform textarea').addClass('form-control');
	jQuery('.crudform button').addClass('btn').addClass('btn-secondary');
	jQuery('.crudform input[type="button"]').addClass('btn').addClass('btn-secondary');
	jQuery('.crudform input[type="submit"]').addClass('btn').addClass('btn-secondary');
	jQuery('.crudform input[type="reset"]').addClass('btn').addClass('btn-secondary');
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