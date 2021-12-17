function modalPopup(title, url) {

	console.log('modalPopup:', title, url);
	
	Liferay.Util.openWindow(
			{
				cssClass: 'aoc-pub-lightbox',
	          	align: Liferay.Util.Window.ALIGN_CENTER,
	          	toolbars: false,
	          	resizable: false,
	          	modal: true,
				title: title,
				uri: url
			}
		);

}

function makeAjaxSubmit(formId, doFormReset, extendSuccessAction) {
	console.log('In makeAjaxSubmit....',formId, doFormReset, extendSuccessAction)
	var actionHTML;
	clearAlert();
	jQuery('#' + formId).addClass('crudform');
	jQuery('.crudform select').addClass('form-control');
	jQuery('.crudform input[type="text"]').addClass('form-control');
	jQuery('.crudform textarea').addClass('form-control');
	jQuery('#' + formId).ajaxForm({
		dataType: 'json',
		beforeSubmit: function(){
			if($('#' + formId).valid()){
				actionHTML = $('#' + formId).find('.actions').html();
				showProgressAlert(formId,"Processing request!");
				return true;
			}
			return false;
		},
	    success: function(data) {
	    	clearAlert();
	    	if(data.statusCode == 0)
	    	{
	    		showSuccessAlert(formId,data.statusText);
	    	}else{
	    		showErrorAlert(formId,data.statusText);
	    	}
	    	$('#' + formId).find('.actions').html(actionHTML);
		},
		error: function(error)
		{
			clearAlert();
			showErrorAlert(formId,data.statusText);
			$('#' + formId).find('.actions').html(actionHTML);
		}
	});
	$('#' + formId).validate({
		  debug: true
	});
}
function showProgressAlert(formId,statusText){
	$('#' + formId).before('<div class="alert alert-dismissible alert-info processing" role="alert"><div class="alert-autofit-row autofit-row"><div class="autofit-col"><div class="autofit-section"><span class="alert-indicator"><svg class="lexicon-icon lexicon-icon-check-circle-full" role="presentation"><use xlink:href="/o/admin-theme/images/clay/icons.svg#check-circle-full"></use></svg></span></div></div><div class="autofit-col autofit-col-expand"><div class="autofit-section"><div><strong class="lead">Success:</strong>'+ statusText +'</div></div></div></div><button aria-label="Close" class="close" data-dismiss="liferay-alert" type="button" onClick="clearAlert()"><span class="c-inner" tabindex="-1" id="qfkd____"><svg aria-hidden="true" class="lexicon-icon lexicon-icon-times" focusable="false"><use href="/o/wintersky-theme/images/clay/icons.svg#times"></use></svg></span><span class="sr-only">Close</span></button></div>');
	$('#' + formId).find('.actions').html('<span class="processing">&nbsp;</span>');
}
function showSuccessAlert(formId,statusText){
	$('#' + formId).before('<div class="alert alert-dismissible alert-success" role="alert"><div class="alert-autofit-row autofit-row"><div class="autofit-col"><div class="autofit-section"><span class="alert-indicator"><svg class="lexicon-icon lexicon-icon-check-circle-full" role="presentation"><use xlink:href="/o/admin-theme/images/clay/icons.svg#check-circle-full"></use></svg></span></div></div><div class="autofit-col autofit-col-expand"><div class="autofit-section"><div><strong class="lead">Success:</strong>'+ statusText +'</div></div></div></div><button aria-label="Close" class="close" data-dismiss="liferay-alert" type="button" onClick="clearAlert()"><span class="c-inner" tabindex="-1" id="qfkd____"><svg aria-hidden="true" class="lexicon-icon lexicon-icon-times" focusable="false"><use href="/o/wintersky-theme/images/clay/icons.svg#times"></use></svg></span><span class="sr-only">Close</span></button></div>');
}
function showErrorAlert(formId,statusText){
	$('#' + formId).before('<div class="alert alert-dismissible alert-danger" role="alert"><div class="alert-autofit-row autofit-row"><div class="autofit-col"><div class="autofit-section"><span class="alert-indicator"><svg aria-hidden="true" class="lexicon-icon lexicon-icon-exclamation-full"><use xlink:href="/o/admin-theme/images/clay/icons.svg#exclamation-full"></use></svg></span></div></div><div class="autofit-col autofit-col-expand"><div class="autofit-section"><div><strong class="lead">Error:</strong>'+ statusText +'</div></div></div></div><button aria-label="Close" class="close" data-dismiss="liferay-alert" type="button" onClick="clearAlert()"><span class="c-inner" tabindex="-1" id="qfkd____"><svg aria-hidden="true" class="lexicon-icon lexicon-icon-times" focusable="false"><use href="/o/wintersky-theme/images/clay/icons.svg#times"></use></svg></span><span class="sr-only">Close</span></button></div>');
}
function clearAlert(){
	$('.alert').remove();
}