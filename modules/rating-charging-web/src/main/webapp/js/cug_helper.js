function getUpdateLink(oObj, updateFlag,eleID){
	if(updateFlag == "true"){
		return '<a onclick="javascript:return cug_WAR_ratingcharging5231updateRecord(\''+oObj.aData[1]+'\');" href="#">'+oObj.aData[1]+'</a>';
	}else{
		return '<a onclick="fillServiceParameterValue(\''+oObj.aData[1]+'\',\''+eleID+'\');" href="#">'+oObj.aData[1]+'</a>';	
	}
}

function fillServiceParameterValue(reatingId,eleID){
	console.log('reatingId :',reatingId,'eleID : ',eleID);
	jQuery('#service-renderer #'+eleID).val(reatingId);
	$('#alepo-serviceparameters-fm #defaultValue').val(reatingId);
	$('.oTableCUG-cancel-button').click();
}



function getUpdateLinkForPLP(oObj,updateFlag){
	if(updateFlag=="false"){
		return '<a onclick="fillServiceParameterValue(\''+oObj.aData[1]+'\');" href="#">'+oObj.aData[1]+'</a>';	
	}else{
		return '<a onclick="javascript:return plp_WAR_ratingcharging5231updateRecord(\''+oObj.aData[1]+'\');" href="#">'+oObj.aData[1]+'</a>';
	}
}