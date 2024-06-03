

var portletNamespace;
 Liferay.Portlet.ready(
       function(portletId, node) {
		portletNamespace='_'+portletId+'_';
   }
);
function onChangeInventoryType(selectedInventoryType, defaultLabel, actionInvURL,mode) 
{
	defaultLabel = $.trim(defaultLabel).split(' ')[0];
	$.post(actionInvURL, {
		selectedInventoryType : selectedInventoryType
	},
	function(data) 
	{
		if( mode=='add'){
			$('#cost').val(data.additional.Cost);
			console.log('data.additional : ',data.additional);
			$('#totalCapacity').val(data.additional.TotalCapacity);
			$('.totalCapacity').html(data.additional.TotalCapacity);
			$('#availableCapacity').val(data.additional.TotalCapacity);
			$('.availableCapacity').html(data.additional.TotalCapacity);
			$('#quarantinePeriod').val(data.additional.QuarantinePeriod);
		}
		var labelData = "";
		var j = 1;
		for ( var i = 1; i < 30; i++) 
		{
			var index = i.toString();
			labelData = data.additional['InputDataLabel' + index];
			if (labelData != 0 && labelData != "") 
			{
				$("label[for=inputData" + j + "]").html(labelData);
			}
			else 
			{
				$("label[for=inputData" + j + "]").html(
						defaultLabel + " " + j);
			}
			j++;
		}
	}, "json");
}



// this method is used for transfering the inventory Item.
function transferInventory(url,plns) 
{
	var affiliateIndexArray = new Array();
	var deleteItemArray = new Array();
	var tempArray = new Array();
	var index = 0;
	var itemIndex = 0;
	var data = {
		'deleteItem' : [],
		'origAffiliateName' : []
	};
	var isAutoAcceptString='';
	var isDifferentAutoAccept = false;
	var items = document.getElementsByName("deleteItem");
	for (var i = 0; i < items.length; i++) 
	{
		if (items[i].checked) 
		{
			var array = items[i].value.split("-");
			
			var currentAutoAccept = $("#isAutoAccept-"+array[0]).val();
            if(isAutoAcceptString === '')
			{
				isAutoAcceptString = currentAutoAccept;
			}
			if (array[1] == "Available" || array[1] == "Paired") 
			{

				//data['deleteItem'].push(array[0]);
				deleteItemArray[itemIndex++]=array[0];
			} 
			else 
			{
				alert("The inventory should be in 'Available' state");
				return false;
			}	
			if(currentAutoAccept != isAutoAcceptString)
			{		
				isDifferentAutoAccept=true;								
			}
			if (array.length > 3)
			{
				let fromVal = items[i].value.substring(items[i].value.indexOf('-') + 1);
				fromVal = fromVal.substring(fromVal.indexOf('-') + 1);
				affiliateIndexArray[index++] = fromVal;
			}
			else
			{
			 affiliateIndexArray[index++] = array[2];
			}
		}
	}
	var tempIndex = 0;
	for (var i = 0; i < affiliateIndexArray.length; i++) 
	{
		if (i == 0) 
		{
			tempArray[tempIndex] = affiliateIndexArray[0];
			tempIndex++;
		} 
		else 
		{
			if (affiliateIndexArray[i - 1] != affiliateIndexArray[i]) 
			{
				tempArray[tempIndex] = affiliateIndexArray[i];
				tempIndex++;
			}
		}
	}
	if (tempArray.length > 1) 
	{
		alert("All selected inventory should be from same warehouse");
		return false;
	}
	//data['origAffiliateName'].push(affiliateIndexArray);
	url = url.replace("origAffiliateNameVal",affiliateIndexArray);
	url = url.replace("deleteItemVal",deleteItemArray);
	
	url = url + "&isDifferentAutoAccept=" + isDifferentAutoAccept;
	console.log(url);
	modalPopup('Transfer Inventory', url, '800','500',"transferInventoryPopup");	 
}

function checkAllInventory(obj) 
{
	
	var items = document.getElementsByName("deleteItem");
		for (var i=0; i<items.length && !items[i].disabled; i++) {
			items[i].checked = obj.checked;
		}
		checkDeleteAllInventory();
}

function checkDeleteAllInventory(statusMap) {
	
		var items = document.getElementsByName("deleteItem");
		let checkedCount=0;
		let checkedItem='',inventoryStatus='';


		for (let i=0; i< items.length; i++){
	        if(items[i].checked)
	        {
				checkedItem=items[i];
				let checkedItemValuesMap = checkedItem.value.split("-");
				let temp='';
				if(checkedItemValuesMap.length > 3){
					temp= checkedItemValuesMap[1]+'-'+checkedItemValuesMap[2];
					if(statusMap[temp]){
						inventoryStatus = statusMap[temp];
					}
				}else{
					inventoryStatus = statusMap[checkedItemValuesMap[1]];
				}
	            checkedCount += 1;
	        }
		}
       	if(checkedCount >= 1){
			if(inventoryStatus == '3'){
				showWhiteList();
				hideBlackList();
			}else if(inventoryStatus == '0' || inventoryStatus == '1'){   //for time being status = 1 i.e. Allocated is kept but as these records are freezed, it may not be needed.
				showBlackList();
				hideWhiteList();
			}
			showDelete();
       		$('#transfer-button').css('display', '');
       	}else{
			hideWhiteList();
			hideBlackList();
			hideDelete();
       		$('#transfer-button').css('display', 'none');
       	}
		return false;
	}
function checkAllRevInventory(statusMap) {
		var items = document.getElementsByName("deleteItem");
		
		size = items.length;

		if(size == getCheckedCountInventory()) {  
			document.getElementsByName("check")[0].checked = true;
			
		} else {
			document.getElementsByName("check")[0].checked = false;
		}
		checkDeleteAllInventory(statusMap);
	}
	function getCheckedCountInventory() {
		var items = document.getElementsByName("deleteItem");
		checkedCount = 0;
		for (var i=0; i< items.length; i++)
		{
	        if(items[i].checked)
	        {
	        	checkedCount += 1;
	        }
		}
		return checkedCount;
	}

function confirmDelRecordsInventory(param, url, oTable, resultId) 
{
		
		msg = "Are you sure you want to delete record(s)?";
		if(param == "multipleBlackList" || param == "delmultiple" | param == "multipleWhiteList" ) 
		{
			if(getCheckedCountInventory()==0)
			{
				alert("No Items are selected !");
			} 
			else {
			    if(param == "multipleBlackList"){
					msg = "Are you sure? to blacklist the record(s)?";
				}
			    else if(param == "multipleWhiteList"){
					msg = "Are you sure you want to whitelist record(s)?";
				}
			    else{
					msg = "Are you sure you want to delete record(s)?";
				}
				var postData = {'operationIdentifer':'processMultiple','processParamName':'deleteItem', 'deleteItem' : []};
				if(confirm(msg)) {
					var items = document.getElementsByName("deleteItem");
					for (i=0; i< items.length; i++)
					{
				        if(items[i].checked)
				        {
				        	var array=items[i].value.split("-");
							postData['deleteItem'].push(array[0]);	
				        }
					}
					var actionHTML;
					var boundary = $(oTable).parent().parent();
					$.ajax({
						url:  url,
						type: 'POST',
						dataType: 'json',
						data : postData,
						beforeSend: function(){
							$('.response').remove();
							actionHTML = $(boundary).find('.actions').html();
							$(boundary).find('.actions').html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
							return true;
						},
						success:    function(data) {
							if(data.statusCode == 0)
							{
								//$(boundary).before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
								showSuccessAlert('', data.statusText);
								oTableInventory.draw(true);
							}
							else
							{
								//$(boundary).before('<span class="response portlet-msg-error"> '+ getResponseMessageWithCovertedCode(data) +' </span>');
								showErrorAlert('', data.statusText);
							}
							//$(boundary).find('.actions').html(actionHTML);
							$(".response").fadeOut(10000);
							$('#whiteList-button').css('display', 'none');
							$('#blackList-button').css('display', 'none');
							$('#delete-button').css('display', 'none');
							$('#transfer-button').css('display', 'none');
							$(':input').removeAttr( 'checked');
						},
						error: function(data)
						{
							/*$(boundary).before('<span class="response portlet-msg-error"> Unkown Error </span>');
							$(boundary).find('.actions').html(actionHTML);*/
							showErrorAlert('', data.statusText);
						}
						
					});
				}
			}
		}  else {
			if(confirm(msg)) {				
				url = url + "&deleteItem=" + param; 
				submitForm(document.hrefFm, url);
			}
		}
	}

	function showWhiteList(){
		if(document.getElementById("whiteList-button")!=undefined)
		document.getElementById("whiteList-button").style.display = '';
	}
	function hideWhiteList(){
		if(document.getElementById("whiteList-button")!=undefined)
		document.getElementById("whiteList-button").style.display = 'none';
	}
	function showBlackList(){
		if(document.getElementById("blackList-button")!=undefined)
		document.getElementById("blackList-button").style.display = '';
	}
	function hideBlackList(){
		if(document.getElementById("blackList-button")!=undefined)
		document.getElementById("blackList-button").style.display = 'none';
	}
	function showDelete(){
		if(document.getElementById("delete-button")!=undefined)
		document.getElementById("delete-button").style.display = '';
	}
	function hideDelete(){
		if(document.getElementById("delete-button")!=undefined)
		document.getElementById("delete-button").style.display = 'none';
	}
	
	function capitalize(text)
	{    	 
		return text.charAt(0).toUpperCase() + text.slice(1);
	}
	
function loadTabs(indentifer){
	jQuery("#"+indentifer).tabs({
		beforeLoad: function(event, ui) {
			   if (ui.panel.html() === "") {
				 return true;
			   } else {
				 return false;
			   }
		 }
	 });
}