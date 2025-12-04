var selectedDataSourceColumn;
var selectedDataSourceEntity;

function updateServiceNameListInColumn(callBack){
	processAjaxPostRequest(getServiceNameURL,'',function(error,data){
		if(error){
			console.log('error',error);
		}
		var ownServiceIndex=$('#serviceIndex').val();
		var optionHTML='<option value="">None</option>';
		if(data.additional && data.additional.Services){
			var serviceList=data.additional.Services;
			for(var index=0;index<serviceList.length;index++){
				var serviceName=serviceList[index].ServiceName;
				var serviceIndex=serviceList[index].ServiceIndex;
				if(serviceIndex!=ownServiceIndex){
					optionHTML+='<option value="'+serviceIndex+'">'+serviceName+'</option>';
				}
			}	
		}
		$('#associatedService').html(optionHTML);
		callBack();
	});
}

function showValueSelectionForService(serviceIndex,callback){
	
	var postData={'serviceIndex':serviceIndex};
	processAjaxPostRequest(getServiceParamURL,postData,function(error,data){
		if(error){
			console.log('error:',error);
		}
		var paramOptionHTML='<option value="">None</option>';
		if(data.additional && data.additional.ServiceParameters){
			var serviceParametersList=data.additional.ServiceParameters;
			for(var index=0;index<serviceParametersList.length;index++){
				var parameterName=serviceParametersList[index].ParameterName;
				var serviceParameterIndex=serviceParametersList[index].ServiceParameterIndex;
				paramOptionHTML+='<option value="'+serviceParameterIndex+'">'+parameterName+'</option>';
			}
		}
		$('#serviceParameterList').html(paramOptionHTML);
		callback();
	});
}

function updateUserOrServiceTxnInColumn(serviceParamDataSourceMap){
	var columnArray=serviceParamDataSourceMap.get($('#dataSourceEntity').val()).split(",");
	var dataSourceColumn='';
	dataSourceColumn+='<option value="">None</option>';
	for (var i = 0; i < columnArray.length; i++) {
		var tempString='@'+$('#dataSourceEntity').val()+'.'+columnArray[i]+'@';
		if(!(serviceTransactionColumns.toLowerCase().indexOf(tempString.toLowerCase())!=-1)){
			dataSourceColumn+="<option value='"+columnArray[i]+"'>"+columnArray[i]+"</option>";
		}
	}
	$("#dataSourceColumn").html(dataSourceColumn);
	showHideContentOnDataSourceEntityChange();
}


function valueInputControlClick(){
	$('#valueInputControl').change(function(){
		valueInputControlChange($(this).val());
	});
}



function valueInputControlChange(thisVal){
	selectDefaultDisplayTypeAndValidation();
	$('#defaultValue').val('');
	if(thisVal==1){
		hidePopupList();
		$('#validationRadioGroup').css('display','');
		$('#maskValidation').css('display','');
		$('#displayTypeFieldSet').css('display','');
		$('#validationFieldset').css('display','');
		$('#defaultValueTD').css('display','');
	}else if(thisVal==9){
		hidePopupList();
		$('#validationRadioGroup').css('display','none');
		$('input[type="radio"][name="validation"]').removeAttr('checked');
		$('#maskValidation').css('display','');
		$('input[type="checkbox"][value="mask"]').attr('checked','true');
		$('#displayTypeFieldSet').css('display','');
		$('#validationFieldset').css('display','');
		$('#defaultValueTD').css('display','');
	}else if(thisVal==0){
		hidePopupList();
		$('#validationRadioGroup').css('display','none');
		$('#maskValidation').css('display','none');
		$('#maskValidationCheckbox').removeAttr('checked');
		$('input[type="radio"][name="validation"]').removeAttr('checked');
		$('#displayTypeFieldSet').css('display','');
		$('#validationFieldset').css('display','');
		$('#defaultValueTD').css('display','');
	}else if(thisVal==3){
		hidePopupList();
		$('#validationFieldset').css('display','none');
		$('#maskValidationCheckbox').removeAttr('checked');
		$('#mandatoryValidationCheckbox').removeAttr('checked');
		$('#defaultValueTD').css('display','');
	}else if(thisVal==2){
		hidePopupList();
		$('#defaultValueTD').css('display','');
		$('#displayTypeFieldSet').css('display','');
	}else if(thisVal==11){
		showPopupList();
		$('#validationRadioGroup').css('display','none');
		$('#maskValidation').css('display','none');
		$('#maskValidationCheckbox').removeAttr('checked');
		$('input[type="radio"][name="validation"]').removeAttr('checked');
		$('#displayTypeFieldSet').css('display','');
		$('#validationFieldset').css('display','');
		$('#defaultValueTD').css('display','');
	}else if(thisVal==10){
		$('#validationRadioGroup').css('display','none');
		$('#maskValidation').css('display','none');
		$('#maskValidationCheckbox').removeAttr('checked');
		$('input[type=radio][name=validation]').removeAttr('checked');			
		$('#validationFieldset').css('display','');
		$('#displayTypeFieldSet').css('display','');
		$('input[name=displayType][value=3]').attr('checked','checked');
	}else{
		hidePopupList();
		$('#validationRadioGroup').css('display','none');
		$('#maskValidation').css('display','none');
		$('#maskValidationCheckbox').removeAttr('checked');
		$('input[type="radio"][name="validation"]').removeAttr('checked');			
		$('#validationFieldset').css('display','');
		$('#displayTypeFieldSet').css('display','');
	}	
}

function externalProcessorChange(){
	$('#externalProcessor').change(function(){
		$('#msgText').remove();
		$('#inventoryTypeIndexVal').val('');
		$('#defaultValue').val('');
		$('#packageName').val('');
		$("#externalProcessor").css("border-color",'');
		if($.trim($(this).val()) == 'inventorylist'){
			showDefaultValueAndPopupButton();
			hideServiceParameterList();
			$('#displayTypeFieldSet').css('display','');
			$('#validationFieldset').css('display','');
			setValidationControls();
			showInventoryType();
			hidePackageList();
		}else if($.trim($(this).val()) == 'Services'){
			updateServiceNameListInColumn(function callBack(){});
			showServiceParameterList();
			hideDefaultValueAndPopupButton();
			$('#displayTypeFieldSet').css('display','none');
			$('#validationFieldset').css('display','none');
			$('#maskValidationCheckbox').removeAttr('checked');
			$('#mandatoryValidationCheckbox').removeAttr('checked');
			hideInventoryType();
			hidePackageList();
		}else if($.trim($(this).val()) == 'CUGLIst'){
			//$('#displayTypeFieldSet').css('display','none');
			//$('#validationFieldset').css('display','none');
			$('#maskValidationCheckbox').removeAttr('checked');
			$('#mandatoryValidationCheckbox').removeAttr('checked');
			hideInventoryType();
			hidePackageList();
			hideServiceParameterList();
		}else if($.trim($(this).val()) == 'PackageList'){
			hideServiceParameterList();
			showPackageList();
			if($('#packageName').val() != '')
			{
				showchannelList();
			}
			$('#displayTypeFieldSet').css('display','');
			$('#validationFieldset').css('display','');
			setValidationControls();
			hideInventoryType();
		}
		else{
			showDefaultValueAndPopupButton();
			hideServiceParameterList();
			$('#displayTypeFieldSet').css('display','');
			$('#validationFieldset').css('display','');
			$('#maskValidationCheckbox').removeAttr('checked');
			$('#mandatoryValidationCheckbox').removeAttr('checked');
			hideInventoryType();
			hidePackageList();
			setValidationControls();
		}
		$('#validationRadioGroup').css('display','none');
		$('#maskValidation').css('display','none');
		$('input[type="radio"][name="validation"]').removeAttr('checked');
	});
}

function serviceParamListChange(){
	$('#serviceParameterList').change(function(){
		var serviceIndex=$("#associatedService").val();
		var defaultValue='Services.'+serviceIndex+'.'+$(this).val();
		$('#defaultValue').val(defaultValue);
	});
}
//If dataSourceEntity entity is service transaction then show everything else hide.
function showHideContentOnDataSourceEntityChange(){
	if($('#dataSourceEntity').val().toLowerCase()=='ServicesTransactions'.toLowerCase()){
		showFewThing();
		hideServiceParameterList();
		//$('#valueInputControlDisplayType1').attr('checked', 'checked'); 
	}else{
		// when ever other then servicesTransaction is selected setting value to hidden in dispaly type befpre hidding it 
		$('#valueInputControlDisplayType4').attr('checked', 'checked');  		
 		hideAndResetEveryThing();
		hideServiceParameterList();
	}
}

function hideAndResetEveryThing()
{
	$('#displayTypeFieldSet').css('display','none');
	$('#validationFieldset').css('display','none');
	$('#maskValidationCheckbox').removeAttr('checked');
	$('#mandatoryValidationCheckbox').removeAttr('checked');
	$('#valueInputControl').css('display','none');
	$('#valueInputControl').parent().parent().css('display','none');
	$('#valueInputControl').val(1);
	$('#defaultValueTD').css('display','none');
	$('#defaultValue').val('');
	
}

function hideDefaultValueAndPopupButton(){
	$('#defaultValueTD').css('display','none');
	$('#defaultValue').val('');
	hideDefaultValueSearchButton();
}

function showDefaultValueAndPopupButton(){
	$('#defaultValueTD').css('display','');
	$('#defaultValue').val('');
	showDefaultValueSearchButton();
}


function showFewThing(){
	$('#displayTypeFieldSet').css('display','');
	$('#validationFieldset').css('display','');
	$('#valueInputControl').css('display','');
	$('#valueInputControl').parent().parent().css('display','');
	$('#defaultValueTD').css('display','');
}

function hideFewThing(){
	$('#displayTypeFieldSet').css('display','none');
	$('#validationFieldset').css('display','none');
	$('#maskValidationCheckbox').removeAttr('checked');
	$('#mandatoryValidationCheckbox').removeAttr('checked');
	$('#defaultValueTD').css('display','none');
}

function resetDataSourceColumn(){
	$("#dataSourceColumn").html('<option value="">None</option>');	
}
function showServiceParameterList(){
	$('#serviceParamListTR').css('display','');
}		
function hideServiceParameterList(){
	$('#serviceParamListTR').css('display','none');
	$('#associatedService').val('');
	$('#serviceParameterList').val('');
}
function hideInventoryType(){
	$('#inventoryTypeIndexTR').css('display','none');
}
function showInventoryType(){
	$('#inventoryTypeIndexTR').css('display','');
}
function showPackageList(){
	$('#packageListTD').css('display','');
	$("#externalProcessor").css("width", "71%");
	//$('#defaultListTR').css('display','none');
	hideDefaultValueSearchButton();
}
function hidePackageList(){
	$('#packageListTD').css('display','none');
	$("#externalProcessor").css("width", "");
	//$('#defaultListTR').css('display','');
	showDefaultValueSearchButton();
	hidechannelList();
}
function showchannelList(){
    var parentWindow = Liferay.Util.getOpener();
    parentWindow.$('#packageListTR').removeClass('d-none').addClass('d-block');

}
function hidechannelList(){
	$('#packageListTR').removeClass('d-block').addClass('d-none')
}

function hidePopupList(){
	$("#inventoryTypeIndexVal").val(0);
	$('#externalProcessor').val('');
	$('#externalProcessorContainer').css('display','none');
	$("#inventoryTypeIndexTR").css('display','none');
	$("#inventoryTypeIndexVal").val('');
	hidePackageList();

	hideDefaultValueSearchButton();
}
function showPopupList(){
	$('#externalProcessorContainer').css('display','');
	showDefaultValueSearchButton();
}
function dataSourceEntityChange(){	
	$('#serviceTransactionColumn').val('');
	$('#storeValueIn').val('');
	if($('#dataSourceEntity').val()!=''){
		updateUserOrServiceTxnInColumn(serviceParamDataSourceMap);
	}else{
		showFewThing();
	}
	selectDefaultDisplayTypeAndValidation();
}

function dataSourceColumnChange(){
	if($("#dataSourceColumn").val()!=''){
		$('#serviceTransactionColumn').val($("#dataSourceColumn").val());
		$('#storeValueIn').val($('#dataSourceEntity').val()+'.'+$("#dataSourceColumn").val());
		if($('#dataSourceEntity').val().toLowerCase()=='ServicesTransactions'.toLowerCase()){
			
			if($('#externalProcessor').val().toLowerCase()=='Services'.toLowerCase()){
				hideFewThing();
			}else{
				const dataSourceValue = $('#dataSourceColumn').val();
				const keysToCheck = ['INPUTDATA', 'ITEM', 'TaxExemptionCode', 'TaxSitusRule', 'RegulatoryCode'];
				if (keysToCheck.some(key => dataSourceValue.indexOf(key) !== -1)) {
					showFewThing();
					if($('#externalProcessor').val()=='inventorylist'){
						$('#inventoryTypeIndexTR').css('display','');
					}
				}
				else{
					hideAndResetEveryThing();
					//set it hidden
					$('input[name=displayType][value=4]').attr('checked','checked');
					$('#inventoryTypeIndexTR').css('display','none');
					$('#inventoryTypeIndexVal').val('');
				}
			}
		}else{
			$('#serviceTransactionColumn').val('');
			hideAndResetEveryThing();
		}
	}else{
		$('#storeValueIn').val('');
	}
	selectDefaultDisplayTypeAndValidation();
}

function setValuesInUpdate(serviceParametersEntity){
	
	if(serviceParametersEntity && serviceParametersEntity!='null'){
		if('OVERRIDE'==mode){
			$('input[name=_services_WAR_productcatalog_serviceParameterIndex]').val(0);
		}
		$('input[name=_services_WAR_productcatalog_serviceIndex]').val($('#serviceIndex').val());
		$('input[name=_services_WAR_productcatalog_serviceOptionIndex]').val($('#serviceOptionIndex').val());
		
		var jsonObject=$.parseJSON(serviceParametersEntity);
		var storeValueIn=jsonObject.StoreValueIn.split('.');
		if(jsonObject.ValueInputControl){
			$('#valueInputControl').val(jsonObject.ValueInputControl);
			$('#externalProcessor').val(jsonObject.ExternalProcessor);
			valueInputControlChange(jsonObject.ValueInputControl);
		}
		if( storeValueIn.length==2){
			$('#dataSourceEntity').val(storeValueIn[0]);
			dataSourceEntityChangeWhileLoadingUPdate();
			$('#dataSourceColumn').val(storeValueIn[1]);
			dataSourceColumnChangeWhileLoadingUPdate();
		}
		if(jsonObject.DefaultValue){
			$('#defaultValue').val(jsonObject.DefaultValue);
		}
		
		if(jsonObject.ExternalProcessor && jsonObject.ExternalProcessor=='inventorylist'){
			$('#inventoryTypeIndexVal').val(jsonObject.InventoryTypeIndex);
			showInventoryType();
		}else if(jsonObject.ExternalProcessor && jsonObject.ExternalProcessor=='Services'){
			if(jsonObject.DefaultValue && jsonObject.DefaultValue.indexOf('Services.')>-1){
				hideDefaultValueAndPopupButton();
				$('#displayTypeFieldSet').css('display','none');
				$('#validationFieldset').css('display','none');
				$('#maskValidationCheckbox').removeAttr('checked');
				$('#mandatoryValidationCheckbox').removeAttr('checked');
				$('#serviceParamListTR').css('display','');
				var defaultValue=jsonObject.DefaultValue.split('.');
				updateServiceNameListInColumn(function callBack(){
					if(defaultValue && defaultValue[1]){
						$('#associatedService').val(defaultValue[1]);
						showValueSelectionForService(defaultValue[1],function callBack(){
							if(defaultValue && defaultValue[2]){
								$('#serviceParameterList').val(defaultValue[2]);
							}	
						});
					}	
				});
			}	
		}
		else if(jsonObject.ExternalProcessor && jsonObject.ExternalProcessor=='PackageList'){
			$('#packageName').val(jsonObject.packageName);
			showPackageList();
		}
		if(jsonObject.DefaultValue){
			$('#defaultValue').val(jsonObject.DefaultValue);
		}
		$('#accessMode').val(jsonObject.AccessMode);
		$('input[name=displayType][value='+jsonObject.DisplayType+']').attr('checked','checked');
	}
}

function serviceListChange(){
	$('#associatedService').change(function(){
		showValueSelectionForService($(this).val(),function callBack(){});
	});
}

function selectDefaultDisplayTypeAndValidation(){
	if($('#dataSourceEntity').val()=='ServicesTransactions' && $('#dataSourceColumn').val().indexOf('INPUTDATA')<0 && $('#dataSourceColumn').val()!=''){
		
	}else if($('#dataSourceEntity').val()!='ServicesTransactions'){
		
	}else{
		setValidationControls();
	}
}
function setValidationControls(){
	//$('input[name=displayType][value=1]').attr('checked','checked');
	
}

function dataSourceEntityChangeWhileLoadingUPdate(){
	if($('#dataSourceEntity').val()!=''){
		updateUserOrServiceTxnInColumn(serviceParamDataSourceMap);
	}else{
		showFewThing();
	}
	selectDefaultDisplayTypeAndValidation();
}
function dataSourceColumnChangeWhileLoadingUPdate(){
	if($("#dataSourceColumn").val()!=''){
		if($('#dataSourceEntity').val().toLowerCase()=='ServicesTransactions'.toLowerCase()){
			
			if($('#externalProcessor').val().toLowerCase()=='Services'.toLowerCase()){
				hideFewThing();
			}else{
				if($('#dataSourceColumn').val().indexOf('INPUTDATA')!=-1 || $('#dataSourceColumn').val().indexOf('ITEM')!=-1){
					showFewThing();
					if($('#externalProcessor').val()=='inventorylist'){
						$('#inventoryTypeIndexTR').css('display','');
					}
					else if($('#externalProcessor').val()=='PackageList'){
						$('#packageListTD').css('display','');
						$("#externalProcessor").css("width", "71%");
						$('#packageListTR').removeClass('d-none').addClass('d-block');
					}
				}else{
					hideAndResetEveryThing();
					$('#inventoryTypeIndexTR').css('display','none');
					$('#inventoryTypeIndexVal').val('');
					$('#packageName').val('');
				}
			}
		}else{
			$('#serviceTransactionColumn').val('');
			hideAndResetEveryThing();
		}
	}else{
		$('#storeValueIn').val('');
	}
	selectDefaultDisplayTypeAndValidation();
}

function showDefaultValueSearchButton()
{
	$("#defaultValue").css("width", "80%");
	$('#externalSystemListPopupButtonDiv').css('display','');
}

function hideDefaultValueSearchButton()
{
	$("#defaultValue").css("width", "");
	$('#externalSystemListPopupButtonDiv').css('display','none');
}
