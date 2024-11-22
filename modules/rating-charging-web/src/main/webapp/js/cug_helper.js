function getUpdateLink(row, updateFlag,eleID,editURL){
	if(updateFlag == "true"){
		return '<a href="' + editURL.replace('recId_value',row['cugId'])+ '">'+row['cugId']+'</a>';
	}else{
		return '<a onclick="fillServiceParameterValue(\''+row['cugId']+'\',\''+eleID+'\');" href="#">'+row['cugId']+'</a>';	
	}
}

function fillServiceParameterValue(ratingId, eleID) {
    var parentWindow = Liferay.Util.getOpener();
    if (parentWindow) {
        try {
            parentWindow.$('#' + eleID).val(ratingId);
            parentWindow.jQuery('#service-renderer #' + eleID).val(ratingId);
            parentWindow.$('#alepo-serviceparameters-fm #defaultValue').val(ratingId);
            parentWindow.jQuery('#service-renderer').val(ratingId);
        } catch (e) {
            console.error("Error accessing parent window:", e);
        }
    } else {
        console.error("Parent window not available");
    }

    // Close the popup
    closePopup('listsPopup');
}