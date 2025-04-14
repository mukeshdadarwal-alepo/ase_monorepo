<script type="text/javascript">
$(document).ready(function() {
	var flag=true;
	jQuery.validator.addMethod("waiverDepositAmount", function(value,element){
		var items = document.getElementsByClassName("waiverDepositAmount");
		for (var i=0; i<items.length; i++) 
		{
			var waiverAmount = parseFloat($(items[i]).val());
			var eleId = $(element).attr("id");
			var itemId = $(items[i]).attr("id");
			if(eleId === itemId)
			{
				var actualDepositeItems = document.getElementsByClassName("actualDepositAmount");
				if(waiverAmount !== "NaN")
				{
					var depositAmount = parseFloat($(actualDepositeItems[i]).val());
					if(waiverAmount > depositAmount) 
						flag=false;
					else 
						flag=true;
				}
			}
		}
		return flag;
	}, "Amount cannot exceed the actual deposit fee.");
});

function base64EncodeUTF8(str) {
    return btoa(unescape(encodeURIComponent(str)));
}
</script>