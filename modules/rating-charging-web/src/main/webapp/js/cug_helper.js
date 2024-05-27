function getUpdateLink(row, updateFlag,eleID,editURL){
	if(updateFlag == "true"){
		return '<a href="' + editURL.replace('recId_value',row['cugId'])+ '"><i class="fa-solid fa-pen pr-1"></i>'+row['cugId']+'</a>';
	}else{
		return '<a onclick="fillServiceParameterValue(\''+row['cugId']+'\',\''+eleID+'\');" href="#">'+row['cugId']+'</a>';	
	}
}

function fillServiceParameterValue(reatingId,eleID){
	console.log('reatingId :',reatingId,'eleID : ',eleID);
	parent.window[0].jQuery('#'+eleID).val(reatingId);
	parent.jQuery('#service-renderer #'+eleID).val(reatingId);
    parent.window[0].$('#alepo-serviceparameters-fm #defaultValue').val(reatingId);
	jQuery('#service-renderer').val(reatingId);
	closePopup('listsPopup');
}


