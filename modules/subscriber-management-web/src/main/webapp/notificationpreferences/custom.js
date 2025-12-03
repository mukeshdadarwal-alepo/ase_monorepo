	
function loadTabs(indentifer){
	   jQuery("#"+indentifer).tabs({
			cache: true,
			ajaxOptions: {
				error: function( xhr, status, index, anchor ) {
					$( anchor.hash ).html(
						"Couldn't load this tab. We'll try to fix this as soon as possible. " );
				}
			},
			load: function(event, ui) { 
				$("#"+indentifer).append('<script type="text/javascript" src="/wintersky-theme/javascript/ase/onload.js" />');
			}
		});
   }
   
function checkAllRev(obj,eventType) {	
	var parentObj = $(obj).parents("form:first");
	var items = $("[name="+eventType+"_deleteItem]",$(parentObj)) ;
	size = items.length;	
	if(size == getCheckedCount(obj,eventType)) {
		$("[name=check]",$(parentObj)).attr("checked","checked");		
	} else {
		$("[name=check]",$(parentObj)).removeAttr("checked");		
	}	
}

function getCheckedCount(obj,eventType) {
	var parentObj = $(obj).parents("form:first");
	var items = $("[name="+eventType+"_deleteItem]",$(parentObj)) ;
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