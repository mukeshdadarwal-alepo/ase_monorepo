<script type="text/javascript">
	function changeTrustedToNormalURL(iframeId, iframeURL)
	{
		var indexPosition = iframeURL.search("trusted");
		if(indexPosition > 0)
		{
			var positionOfTrusted = iframeURL.search("trusted");
    		iframeURL = iframeURL.slice(0, n) + iframeURL.slice(positionOfTrusted + 32 + 1);
		}
		$("#"+iframeId).attr('src', iframeURL);
	}
	
	
	function setResponseMsg(message, status)
	{
		var caseStatus = status.toLowerCase();
		$("responseMessage").attr('class', '');
		switch(caseStatus) {
		    case 'info':
		        $("#responseMessage").addClass("infoTL");
		        break;
		    case 'success':
		        $("#responseMessage").addClass('successTL');
		        break;
	        case 'warning':
	        	$("#responseMessage").addClass('warningTL');
	        	break;
	        case 'error':
	        	$("#responseMessage").addClass('errorTL');
	        	break;
		    default:
		        $("#responseMessage").addClass('defaultTL');
		}
		$("#responseMessage").html(message);
	}
	
	function urlExists(url, callback){
	  $.ajax({
		type: 'HEAD',
		url: url,
		success: function(){
			alert("Success call");
		  callback(true);
		},
		error: function() {
			alert("Error call");
		  callback(false);
		}
	  });
	}
</script>