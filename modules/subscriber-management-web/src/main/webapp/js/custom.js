jQuery(document).ready(function() {		
	$('#event-fm').ajaxForm({
		dataType: 'json',
		beforeSubmit: function(){	
			$('.response').remove();
			if($('#event-fm').valid()){
				$('[type=submit]').attr("disabled","disabled");
				return true;
			}
			return false;
		}, 
	    success:    function(data) {  
	    	$('[type=submit]').removeAttr("disabled");
	    	if(data && data.statusCode == 0){
				$("#event-fm").before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
	    	}
	    	else{
	    		$('#event-fm').html('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
	    	}
	    	$('.response').fadeOut(10000);
		},
		error: function(data)
		{
			$('[type=submit]').removeAttr("disabled");
			$('#event-fm').html('<span class="response portlet-msg-error"> Failed to Process Request </span>');
		}
	});	
});

