/**
 * this file contains java script method common used in service portlet 
 */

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
function enableAutoTopUpCheckBox(enable) {
	if (true === enable) {
		$('#autoTopUpId').show();
	} else {
		$('#autoTopUp').attr('checked', false);
		$('#autoTopUpId').hide();
	}
	return true;
}




function OptionvalidateFields() {
	$("#serviceOptionName").val($.trim($("#serviceOptionName").val()));	
	if($('#purchaseCount').val() == 0){
		alert("Purchase Count value is not allowed to be 0");
		return false;
	}

	if($("#serviceOptionDisplayName").val() == "" || $("#serviceOptionDisplayName").val() == null){
		$("#serviceOptionDisplayName").val($("#serviceOptionName").val());
	}
	
	if($('#requiredTokens').val()!='' && $('#disallowedTokens').val()!='')
	{
		if($('#requiredTokens').val() == $('#disallowedTokens').val())
		{
			alert("Please enter different values for Required and Disallowed tokens.");
			return false;
		}	
	}
	
	if($('.autorenewRadio').is(':checked')) {
		var inp = $(".recurringFeeCycle").val();
		if(jQuery.trim(inp).length == 0 || jQuery.trim(inp)==0)
		{
		   alert("Please enter value for Auto Renew.");
			return false;
		}
			
	}
	
	if(($('#optionStartDate').val()!='') && ($('#optionEndDate').val()!='')) {
		 
			var startDate = Math.floor(Date.parse($('#optionStartDate').val()).getTime()/1000);
			
			var endDate = Math.floor(Date.parse($('#optionEndDate').val()).getTime()/1000);
			
			if(endDate <= startDate)
			{
				alert("Withdrawal Date should be greater than Activation Date.");
				return false;
			}
		}
	
	if($('.expiresafterRadio').is(':checked')) {
		var inp1 = $(".validityDays").val();
		var inp2 = $(".expiresAfterCycles").val();
		var inp3 = $(".validityHours").val();
		if(!((jQuery.trim(inp1)!=0 && jQuery.trim(inp2)==0 && jQuery.trim(inp3)==0) || (jQuery.trim(inp1)==0 && jQuery.trim(inp2)!=0 && jQuery.trim(inp3)==0) || (jQuery.trim(inp1)==0 && jQuery.trim(inp2)==0 && jQuery.trim(inp3)!=0)))
		{
		   alert("Please enter either Expiry days or ExpiryHours or Billing Cycle.");
			return false;
		}
	}
	
	count = $("#tableBankOperations tr.bankRow").length;
	for(var i = 1; i <= count; i++) {

		selectedValue = "";
		categoryKey = "";
		categoryValue = "";
		bankCreditValue = 0;
		bankCreditLimitValue = 0;
		valueSec = "";
		creditBank = "";
		bankValue = "";
		bankValidity = 0;
		rollOverRule = 0;
		rollOverRuleValue = 0;
		rolloverpolicyindex = 0;
		bankValidityValue = "";
		selectedValue = ($("#bankType"+i).val());
		creditBank = $("#creditBank"+i).val();
		if(creditBank.length == 0){
			creditBank = 0;
		}
		
		if((selectedValue != 0) && (creditBank != null) ) {
			categoryKey = getCategoryKey(selectedValue);
			categoryValue = getCategoryValue(categoryKey);
			valueSec = $("#creditBank"+i).val();
			if((valueSec == "") || (valueSec == null)) {
				valueSec = 0;
			}
			if(valueSec == 0){
				bankCreditValue = 0;
			}else{
				bankCreditValue = convertBigUnitToSmallUnit(categoryValue, valueSec);
			}
			valueSec = $("#creditLimitBank"+i).val();
			if((valueSec == "") || (valueSec == null) || (valueSec.length == 0)) {
				valueSec = 0;
			}	
			if(valueSec == 0){
				bankCreditLimitValue = 0;
			}else{
				bankCreditLimitValue = convertBigUnitToSmallUnit(categoryValue, valueSec);
			}				
			rollOverRule = $("#rollOverRule"+i).val();			
			if(rollOverRule == 0){				
				rollOverRule = 'rolloverAmount=[' + rollOverRuleValue + ']';
			}else if(rollOverRule.toLocaleLowerCase() == 'all'){
				rollOverRule = 'rolloverAmount=[' + rollOverRule + ']';
			}else{				
				rollOverRuleValue = convertBigUnitToSmallUnit(categoryValue, rollOverRule);
				if(rollOverRuleValue > 0){
					rollOverRule = 'rolloverAmount=[' + rollOverRuleValue + ']';
				}else{
					rollOverRule = 'rolloverAmount=[' + 0 + ']';
				}
				
			}	

			rolloverpolicyindex = $("#rolloverpoliciesindex"+i).val();			
			if(rolloverpolicyindex == "" || rolloverpolicyindex == null){				
				rolloverpolicyindex=0;
			}			
			
			bankValidity = $("#bankValidity"+i).val();
			if(bankValidity =="" || bankValidity == null){
				bankValidity=0;
			}
			
			if($('input:checkbox[name=creditBank'+i+']').is(':checked')){
				chkUnlimited = 1;
			}else{
				chkUnlimited = 0;
			}
			
			if((bankValidity != "") || (bankValidity != 0)) {
				bankValidityValue = convertDdHhMmToSecond(bankValidity);
				bankValue = selectedValue + ":" + chkUnlimited + ":" + bankCreditValue + ":" + bankCreditLimitValue + ":" + bankValidityValue + ":" + rollOverRule + ":" + rolloverpolicyindex;
			}	
			else {
				bankValue = selectedValue + ":" + chkUnlimited + ":" + bankCreditValue + ":" + bankCreditLimitValue + ":" + bankValidity + ":" + rollOverRule + ":" + rolloverpolicyindex;
			}
			$("#bank"+i).val(bankValue);
		}
		if(selectedValue == 0) {
			$("#bank"+i).val("0");
		}
	}
	return true;
		
}

function checkDriveAccountVisibility(){
    var days = parseInt($("#validityDays").val());
    var hours = parseInt($("#validityHours").val());
		if(days > 0 || hours >0)
		{
			$("#isDriveAccountValidityRow").attr("style","display:block");
			$("input[name=_services_WAR_productcatalog_DriveAccountValidity]").val("true");
		}
		else
		{
			$("input[name=_services_WAR_productcatalog_DriveAccountValidity]").val("false");
			$("#DriveAccountValidity").attr("checked","");
			$("#isDriveAccountValidityRow").attr("style","display:none");
      
		}
	}

function enableExpiryDays(skipeValueSet) {
	if(typeof skipeValueSet=='undefined')
	{
		skipeValueSet=true;
	 } 
	
	if($('.expiresafterRadio').is(':checked')) {
		$(".recurringFeeCycle").val('0');
		$(".recurringFeeCycle").attr("readonly","readonly");
		$(".validityDays").removeAttr("readonly");
		$(".validityHours").removeAttr("readonly");
		$(".expiresAfterCycles").removeAttr("readonly");
		if(skipeValueSet){
		$(".validityDays").val('1');
		}
		$(".perpetual").removeAttr("checked");
		$('[name=_services_WAR_productcatalog_perpetual]').val("false");
		$(".perpetual").attr("disabled","disabled");
		$(".expiresafterRadio").val("false");
		$(".autorenewRadio").val("false");
		$(".perpetualRadio").val("false");
	} 
	if($('.autorenewRadio').is(':checked')) {
		$(".validityDays").val('0');
		$(".validityHours").val('0');
		$(".expiresAfterCycles").val('0');
		$(".validityDays").attr("readonly","readonly");
		$(".validityHours").attr("readonly","readonly");
		$(".expiresAfterCycles").attr("readonly","readonly");
		$(".recurringFeeCycle").removeAttr("readonly");
		if(skipeValueSet){
		$(".recurringFeeCycle").val('1');
		}
		$(".perpetual").removeAttr("checked");
		$('[name=_services_WAR_productcatalog_perpetual]').val("false");
		$(".perpetual").attr("disabled","disabled");
		$(".expiresafterRadio").val("false");
		$(".autorenewRadio").val("true");
		$(".perpetualRadio").val("false");
	} 
	if($('.perpetualRadio').is(':checked'))
	{
		$(".perpetual").removeAttr("disabled");
		$(".perpetual").attr("checked","checked");
		$('[name=_services_WAR_productcatalog_perpetual]').val("true");
		$(".recurringFeeCycle").val('0');
		$(".recurringFeeCycle").attr("readonly","readonly");
		
		$(".validityDays").val('0');
		$(".validityHours").val('0');
		$(".expiresAfterCycles").val('0');
		$(".validityDays").attr("readonly","readonly");
		$(".validityHours").attr("readonly","readonly");
		$(".expiresAfterCycles").attr("readonly","readonly");
		$(".expiresafterRadio").val("false");
		$(".autorenewRadio").val("false");
		$(".perpetualRadio").val("false");
	}
   checkDriveAccountVisibility();
}

function addDescription(Op,Src,Dst) 
{
	SrcValue = document.getElementById(Src).value;
	DstValue = $('#'+Dst+" option:selected").text();
	document.getElementById("desc").value=document.getElementById("desc").value.trim();
	var desc=document.getElementById("desc").value;
	var val = SrcValue+"="+DstValue;
	var mySplitResult = desc.split(",");   
	var i=0;
    var flag=true;
    for(i=0;i<mySplitResult.length;i++)
    {
    	if(mySplitResult[i].toString() == val)
        {   
        	flag=false;
          	alert("Duplicate value not allowed");
          	break;
        }
    } 
	if(flag==true)
 	{
		if(desc==""){
			document.getElementById("desc").value=SrcValue+"="+DstValue;
		}
		else
		{
			document.getElementById("desc").value=desc+","+SrcValue+"="+DstValue;
		}
	}
	
}
function removeDescription(Op,Src,Dst) 
{
	SrcValue = document.getElementById(Src).value;
	DstValue = $('#'+Dst+" option:selected").text();
	var val = SrcValue+"="+DstValue;
	document.getElementById("desc").value=document.getElementById("desc").value.trim();
	var desc=document.getElementById("desc").value;
	var mySplitResult = desc.split(",");
    var i=0;
    var result="";
    for(i=0;i<mySplitResult.length;i++)
     {
        if(mySplitResult[i].toString() != val)
        {
		    if(result == ""){
				result = mySplitResult[i].toString();	 
			}
      		else{
			    result = result + "," + mySplitResult[i].toString(); 					
			}
        }
     }
     var remove = confirm("Are you sure you want to remove all occurences of '"+val+"' from your list?");
     document.getElementById("desc").value=result;
     return remove;
  }


function enablePerPeriodFeeFormula(){
	var selectedFeeType=$("#fixedPerPeriodFee").val();
	if(selectedFeeType=='false')
	{
		$('#perPeriodFee').val("0");
		$('#perPeriodFee').attr("readOnly","readOnly");
		$('#perPeriodFee').hide();
		document.getElementById('perPeriodFee').style.display = 'none';
	    document.getElementById('perPeriodFeecurrencyName').style.display = 'none';
	    $('#perPeriodFeeFormula').removeAttr("readOnly");
	    $('#perPeriodFeeFormula').show();
	   
	}else{
		$('#perPeriodFeeFormula').val("0");
		$('#perPeriodFeeFormula').attr("readOnly","readOnly");
		document.getElementById('perPeriodFeeFormula').style.display = 'none';
	    $('#perPeriodFeecurrencyName').show();
	    $('#perPeriodFee').removeAttr("readOnly");
	    $('#perPeriodFee').show();
	}
	  
}


function enablesetUpFeeFormula()
{
	var selectedFeeType=$("#fixedSetupFee").val();
	if(selectedFeeType=='false'){
		$('#setupFee').val("0");
		$('#setupFee').attr("readOnly","readOnly");
	    document.getElementById('setupFee').style.display = 'none';
	    document.getElementById('setupFeecurrencyName').style.display = 'none';
	    $('#setupFeeFormula').removeAttr("readOnly");
	    $('#setupFeeFormula').show();
	    
	}else{
		$('#setupFeeFormula').val("0");
		$('#setupFeeFormula').attr("readOnly","readOnly");
		document.getElementById('setupFeeFormula').style.display = 'none';
	    $('#setupFeecurrencyName').show();
	    $('#setupFee').removeAttr("readOnly");
	    $('#setupFee').show();
	}
}


function validateOptionFee(isRatecutter,serviceName)
{
	var usageRatingTotalColumnsCount = parseInt($("#serviceUsageRatingConfigurationBase").children().length);
	if(validateUniqueOptionsFees())
	{
		if(isRatecutter === "true")
		{
		    return createRateCutterJSON(serviceName);
		}
		var ratingTokenText='';
		for(var rateplan=1;rateplan <= usageRatingTotalColumnsCount ;rateplan++)
		{
			
			var eventChargeLabelValue=$('select#eventChargeLabel-'+rateplan+" option:selected").val();
			var ratePlanValue=$('select#ratePlanId-'+rateplan+" option:selected").val();
			if(eventChargeLabelValue!='' && ratePlanValue!='')
			{
				if(rateplan==1){
					ratingTokenText=$('select#eventChargeLabel-'+rateplan+" option:selected").text()+"="+$('select#ratePlanId-'+rateplan+" option:selected").text();
					}
				else{
					ratingTokenText=ratingTokenText+","+$('select#eventChargeLabel-'+rateplan+" option:selected").text()+"="+$('select#ratePlanId-'+rateplan+" option:selected").text();
					}
			}
		}
		$('#desc').val(ratingTokenText);
	    return true;	     
	}
	else
	{
		return false;
	}
}

function createRateCutterJSON(serviceName) {
   var ratingTokenJsonArray = {};
   var chargeLabelArray = new Array();
   var usageRatingTotalColumnsCount = parseInt($("#serviceUsageRatingConfigurationBase").children().length);
   for (var rateplan = 1; rateplan <= usageRatingTotalColumnsCount; rateplan++) {

      var eventChargeLabelValue = $('select#eventChargeLabel-' + rateplan + " option:selected").val();
      var ratePlanValue = $('select#ratePlanId-' + rateplan + " option:selected").val();
      var ratePlanStr = $('select#ratePlanId-' + rateplan + " option:selected").text();
      if (eventChargeLabelValue != '' && ratePlanValue != '') {

         var priority = parseInt($('#priority-' + rateplan).val());
         if (isNaN(priority) || priority == 0) {
            alert('Priority value must be greater than or equal to 1');
            return false;
         }
         if (!validateChargeLabel(chargeLabelArray, eventChargeLabelValue, priority)) {
            return false;
         }
         if (ratingTokenJsonArray[eventChargeLabelValue] === undefined) {
            ratingTokenJsonArray[eventChargeLabelValue] = {};
            ratingTokenJsonArray[eventChargeLabelValue][serviceName] = {
               "RatePlan": [{
                  "Name": ratePlanStr,
                  "Priority": priority
               }]
            };

         } else {
            var JSONrecord = ratingTokenJsonArray[eventChargeLabelValue];
            var RatePlanArr = JSONrecord[serviceName]["RatePlan"];
            RatePlanArr[RatePlanArr.length] = {
               "Name": ratePlanStr,
               "Priority": priority
            }
         }

      }
   }
   $('#desc').val(JSON.stringify(ratingTokenJsonArray));
   return true;
}


function validateChargeLabel(chargeLabelArray,eventChargeLabelValue,priority)
{	
	var label = chargeLabelArray[eventChargeLabelValue];
	var zero=0;
	if(label === undefined)
	{
		var priorityArr = new Array();
		priorityArr['"'+priority+'"']  = priority;
		chargeLabelArray[eventChargeLabelValue] = priorityArr;
	}
	else
	{
		var priorityArr = chargeLabelArray[eventChargeLabelValue];				
		if(priorityArr['"'+priority+'"'] === undefined && priorityArr['"'+zero+'"'] === undefined && priority != 0)
		{
			priorityArr['"'+priority+'"'] = priority;
			chargeLabelArray[eventChargeLabelValue] = priorityArr;
		}
		else
		{
			alert('Cannot give same/zero/blank priority to congiurations having same charge labels');
			return false;
		}
	}	
	return true;
}

function validateUniqueOptionsFees()
{
	var flagFee = true;
	var selectorOptionFee = document.getElementsByClassName("optionFeeType");
	var selectedFeeOptionArray = [];
	var feeResult = [];
	for(var f = 0; f < selectorOptionFee.length; f++)
	{
		var feeElementVal = $(selectorOptionFee[f]).val();
		selectedFeeOptionArray.push(feeElementVal);
	}
	
	$.each(selectedFeeOptionArray, function(i, e) {
		if ($.inArray(e, feeResult) == -1) feeResult.push(e);
	});
	
	if(feeResult.length != selectedFeeOptionArray.length)
	{
		alert("Configure Unique fee type.");
		flagFee = false;
	}
	return flagFee;
}


function setRatingTokens(isRatecutter)
{	
	var ratingTokenText=$('#desc').val();
	if(ratingTokenText!='')
	{
		if(isRatecutter === "true")
		{
			setRateCutterTokens();
			return;
		}
		var ratingTokens = ratingTokenText.split(",");
		for(var rateplan=0;rateplan < ratingTokens.length;)
		{
			var ratingTokenArray=ratingTokens[rateplan].split("=");
			rateplan++;
			$("#eventChargeLabel-" + rateplan + " option").filter(function() {
				return $(this).text() == ratingTokenArray[0];
			}).prop("selected", true);

			$("#ratePlanId-" + rateplan + " option").filter(function() {
				return $(this).text() == ratingTokenArray[1];
			}).prop("selected", true);
		}
	}
}

function setRateCutterTokens() {
   var ratingTokenJsonArray = JSON.parse($('#desc').val());
   var rateplan = 1;
   for (var chargeLabel in ratingTokenJsonArray) {     
      var servicesObj = ratingTokenJsonArray[chargeLabel];
      for (var service in servicesObj) {
         var RatePlanObj = servicesObj[service].RatePlan;
         for (var i in RatePlanObj) {
			$("#eventChargeLabel-" + rateplan + " option").filter(function() {
				return $(this).text() == chargeLabel;
			}).prop("selected", true);

			$("#ratePlanId-" + rateplan + " option").filter(function() {
				return $(this).text() == RatePlanObj[i].Name;
			}).prop("selected", true);

            $("#priority-" + rateplan).val(RatePlanObj[i].Priority);
            rateplan++;
         }


      }
   }
}

function cloneServiceOptions(title,url)
{
   if(OptionvalidateFields())
   {
		modalPopup(title,url,'400','400');
   }	
}