function makeAjaxSubmitUpload(formId, doFormReset, extendSuccessAction){
	var actionHTMLUpload;
	var bar = jqnew('.bar');
	var percent = jqnew('.percent');
	var status = jqnew('#status');
	
	jqnew('#' + formId).ajaxForm({
		dataType: 'json',	
		beforeSubmit: function(){
			$('.response').remove();
			$("#bulk-transfer-submit").remove();
			if($('#' + formId).valid()){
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
		    	$('#' + formId).parent('<filedset>').before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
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
	    	$('#' + formId).parent('<filedset>').before('<span class="response portlet-msg-error"> Unkown Error </span>');			
		}
	});
	$('#' + formId).validate();
}

