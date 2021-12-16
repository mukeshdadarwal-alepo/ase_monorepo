console.log('Hello i am common.ajax.js');
function makeAjaxSubmit(formId, doFormReset, extendSuccessAction) {
	console.log('In makeAjaxSubmit....',formId, doFormReset, extendSuccessAction)
	var actionHTML;
	jQuery('#' + formId).addClass('crudform');
	jQuery('#' + formId).ajaxForm({
		dataType: 'json',
		beforeSubmit: function(){
			clearAlert();
			console.log('in beforeSubmit');
			showProcessingAlert(formId,"Processing request!");
			return true;
		},
	    success: function(data) {
	    	if(data.statusCode == 0)
	    	{
	    		showSuccessAlert(formId,data.statusText);
	    	}else{
	    		showErrorAlert(formId,data.statusText);
	    	}
		},
		error: function(error)
		{
			showErrorAlert(formId,data.statusText);
		}
	});
}
function showProcessingAlert(formId,statusText){
	$('#' + formId).before('<div class="alert alert-dismissible alert-info" role="alert"><div class="alert-autofit-row autofit-row"><div class="autofit-col"><div class="autofit-section"><span class="alert-indicator"><svg class="lexicon-icon lexicon-icon-check-circle-full" role="presentation"><use xlink:href="/o/admin-theme/images/clay/icons.svg#check-circle-full"></use></svg></span></div></div><div class="autofit-col autofit-col-expand"><div class="autofit-section"><div><strong class="lead">Success:</strong>'+ statusText +'</div></div></div></div></div>');
}
function showSuccessAlert(formId,statusText){
	$('#' + formId).before('<div class="alert alert-dismissible alert-success" role="alert"><div class="alert-autofit-row autofit-row"><div class="autofit-col"><div class="autofit-section"><span class="alert-indicator"><svg class="lexicon-icon lexicon-icon-check-circle-full" role="presentation"><use xlink:href="/o/admin-theme/images/clay/icons.svg#check-circle-full"></use></svg></span></div></div><div class="autofit-col autofit-col-expand"><div class="autofit-section"><div><strong class="lead">Success:</strong>'+ statusText +'</div></div></div></div></div>');
}
function showErrorAlert(formId,statusText){
	$('#' + formId).before('<div class="alert alert-dismissible alert-danger" role="alert"><div class="alert-autofit-row autofit-row"><div class="autofit-col"><div class="autofit-section"><span class="alert-indicator"><svg aria-hidden="true" class="lexicon-icon lexicon-icon-exclamation-full"><use xlink:href="/o/admin-theme/images/clay/icons.svg#exclamation-full"></use></svg></span></div></div><div class="autofit-col autofit-col-expand"><div class="autofit-section"><div><strong class="lead">Error:</strong>'+ statusText +'</div></div></div></div></div>');
}
function clearAlert(){
	$('.alert').remove();
}