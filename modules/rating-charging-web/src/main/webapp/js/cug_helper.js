function getUpdateLink(row, updateFlag,eleID,editURL){
	if(updateFlag == "true"){
		return '<a href="' + editURL.replace('recId_value',row['cugId'])+ '">'+row['cugId']+'</a>';
	}else{
		return '<a onclick="fillServiceParameterValue(\''+row['cugId']+'\',\''+eleID+'\');" href="#">'+row['cugId']+'</a>';	
	}
}

function fillServiceParameterValue(reatingId,eleID){
	console.log('reatingId :',reatingId,'eleID : ',eleID);
	parent.window[0].jQuery('#'+eleID).val(reatingId);
	jQuery('#service-renderer').val(reatingId);
	//$('.oTableCUG-cancel-button').click();
	Liferay.Util.getWindow('listsPopup').destroy();
}


