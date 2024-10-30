var isFileEmpty = false;
var testVar = 'asc';
function makeAjaxSubmitUpload(formId, doFormReset, extendSuccessAction){
	var actionHTMLUpload;
	var bar = $('.bar');
	var percent = $('.percent');
	var status = $('#status');

	$('#' + formId).ajaxForm({
		dataType: 'json',
		beforeSubmit: function(){
			$('.response').remove();
			var fileInput = $('#fileInput');
	        var file = fileInput[0].files[0];
	        if (file.size == 0 ||isFileEmpty ) {
	            showErrorAlert('#alepo-usersimport-form', 'File can not be empty', 5000);
	            return false;
	        }

			if($('#' + formId).valid()){
				$("#import-button").remove();
				actionHTMLUpload = $('#' + formId).find('.actions:first').html();
				$('#' + formId).find('.actions:first').html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
				$(".uploadProgressDiv").show();
				return true;
			}
			return false;
		},
		beforeSend: function() {
	        var percentVal = '0%';
	        bar.width(percentVal);
	        percent.html(percentVal);
	        status.html("Upload started...");
	    },
	    uploadProgress: function(event, position, total, percentComplete) {
	        if(percentComplete!=0){
		    	var percentVal = percentComplete + '%';
		        bar.width(percentVal)
		        percent.html(percentVal);
		        status.html("Upload in progress...");
	        }else{
	        	var percentVal = percentComplete + '%';
		        bar.width(percentVal)
		        percent.html(percentVal);
		        status.html("File uploaded, processing file...");
	        }
	    },
		success: function(data) {
	    	if(data.statusCode == 0)
	    	{
				var percentVal = '100%';
		        bar.width(percentVal)
		        percent.html(percentVal);
		        status.empty();
	    		$('#' + formId).find('.actions:first').html(actionHTMLUpload);
	    		// load status view window...
	    		viewStatusInfo(data.entity);
			}
			else
			{
				// if entity is not null then show import id...
				var percentVal = '100%';
		        bar.width(percentVal)
		        percent.html(percentVal);
		        showErrorAlert('#alepo-usersimport-form', data.statusText, 5000);
				$('#' + formId).find('.actions:first').html(actionHTMLUpload);
				status.empty();
			}
		},
		error: function(data)
		{
			$('#' + formId).find('.actions:first').html(actionHTMLUpload);
			var percentVal = '0%';
	        bar.width(percentVal)
	        percent.html(percentVal);
	        status.html("Upload failed.");
	        showErrorAlert('#alepo-usersimport-form', data.statusText, 5000);
		}
	});
	$('#' + formId).validate();
}

