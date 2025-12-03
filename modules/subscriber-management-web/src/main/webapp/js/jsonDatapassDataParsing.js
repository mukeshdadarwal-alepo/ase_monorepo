var passesAssetData = {};

function parseDataPassJSONObject(rawJSON)
{
	var modifiedChartJSON = {};
	if(!isJSONEmpty(rawJSON)) 
	{
		if(typeof rawJSON.data !== 'undefined' && !isJSONEmpty(rawJSON.data))
		{
			passesAssetData = rawJSON.data;
			modifiedChartJSON = getDataPassJSON(passesAssetData);
		}
	}
	return modifiedChartJSON;
}

function getDataPassJSON(passesAssetData)
{
	var modifiedPassJSON = {};
	modifiedPassJSON = getPassWiseData(passesAssetData);
	return modifiedPassJSON;
}

function getPassWiseData(assetData)
{
	var passWiseJSON = {};
	var passJSON = {};
	var barDataJSON = getDataPassBarData(assetData);
	passJSON = getPassArray(barDataJSON);
	passWiseJSON = {"passes" : getActivePassArray(passJSON)};
	passWiseJSON["deactivepasses"] = getDeActivePassArray(passJSON);
	return passWiseJSON;
}

function getActivePassArray(passJSON)
{
	var activeDataPassJSON = {};
	activeDataPassJSON = {"records" : passJSON.activePassesRecord};
	activeDataPassJSON["data"] = getPassesObj(passJSON.activePasses);
	return activeDataPassJSON;
}

function getPassesObj(passJSONObj)
{
	var passObj = {};
	passObj = {"passes" : passJSONObj};
	return passObj;
}

function getDeActivePassArray(passJSON)
{
	var deActiveDataPassJSON = {};
	deActiveDataPassJSON = {"records" : passJSON.deActivePassesRecord};
	deActiveDataPassJSON["data"] = getPassesObj(passJSON.deActivePasses);
	return deActiveDataPassJSON;
}

function getDataPassBarData(assetData)
{
	var passData = {};
	var allotment = []; var discountedUsage = []; var label = []; var passStatus = []; var expiresOn = [];var passId = [];
	var remainder = [];
	var cyclicFairUsage=[];
	var activatedOn=[];	
	if(assetData.passes != undefined){
		for(var i = 0; i < assetData.passes.length; i++)
		{
			if(isNaN(assetData.passes[i].allotment))
			{
				allotment.push("Unlimited");
			}
			else if(assetData.passes[i].creditRecovery != null && assetData.passes[i].creditRecovery > 0)
			{
				allotment.push(assetData.passes[i].allotment - assetData.passes[i].creditRecovery); 
			}
			else
			{
				allotment.push(assetData.passes[i].allotment); 
			}	
			discountedUsage.push(assetData.passes[i].discountedUsage);
			label.push(assetData.passes[i].productCatalogueOffer); 
			passStatus.push(assetData.passes[i].status); 
			expiresOn.push(assetData.passes[i].expiresOn);
			passId.push(assetData.passes[i].id);
			remainder.push(assetData.passes[i].remainder);
			cyclicFairUsage.push(assetData.passes[i].cyclicFairUsage);
			activatedOn.push(assetData.passes[i].activatedOn);
		       
		}
	}
	else if (assetData.creditlinedata != undefined){
		for(var i = 0; i < assetData.creditlinedata.length; i++)
		{
			allotment.push(assetData.creditlinedata[i].allotment); 
			discountedUsage.push(assetData.creditlinedata[i].discountedUsage);
			label.push("CreditLineData" + " " + modifyDate(assetData.creditlinedata[i].expiresOn)); 
			passStatus.push(1); 
			expiresOn.push(assetData.creditlinedata[i].expiresOn);
			passId.push(assetData.creditlinedata[i].id);
			remainder.push(assetData.creditlinedata[i].remainder);
			activatedOn.push(assetData.creditlinedata[i].activatedOn);
		}
	}
	passData = {"allotmentArray" : allotment};
	passData["discountedUsageArray"] = discountedUsage;
	passData["labelArray"] = label;
	passData["passStatusArray"] = passStatus;
	passData["passStatusArray"] = passStatus;
	passData["expiresOnArray"] = expiresOn;
	passData["passIdArray"] = passId;
	passData["remainderArray"] = remainder;
	passData["cyclicFairUsage"]	=cyclicFairUsage;
	passData["activatedOn"]	=activatedOn;
	return passData;
}
function modifyDate(expiry)
{
		var year = expiry.substring(0,4);
		var month = expiry.substring(4,6);
		var day = expiry.substring(6,8);
		var time = expiry.substring(8,17);
		return searchDateFormat.format(new Date(year+'/'+month+'/'+day+time));	
}
//fetch server date
function getServerTime() 
{
  return $.ajax({async: false}).getResponseHeader( 'Date' );
}

function getPassArray(barDataJSON)
{
	var passJSONObj = {};
	var activePassArray = [];
	var deActivePassArray = [];
	
	var allotment = barDataJSON.allotmentArray;
	var discountedUsage = barDataJSON.discountedUsageArray;
	var label = barDataJSON.labelArray;
	var passStatus = barDataJSON.passStatusArray;
	var expiresOn = barDataJSON.expiresOnArray;
	var passId = barDataJSON.passIdArray;
	var remainder = barDataJSON.remainderArray;
	var activatedOn =barDataJSON.activatedOn;	
	var cyclicFairUsage=barDataJSON.cyclicFairUsage?barDataJSON.cyclicFairUsage:[];	
	var labelActiveArray = [];
       var cyclicFairActiveUsage=[];
	var usageActiveArray = [];
	var remainActiveArray = [];
	var passIdActiveArray = [];
	var remainderActiveArray = [];
	var activeExpiryRecord =[];
	var labelDeActiveArray = [];
	var usageDeActiveArray = [];
	var remainDeActiveArray = [];
	var passIdDeActiveArray = [];
	var remainderDeActiveArray = [];
	var InactiveExpiryRecord =[];
	var activateRecord = 0;
	var deActivateRecord = 0;
	var expiredUsedByte = [];
	var activeUsedByte = [];
	var expiredAvailableByte = [];
	var activeAvailableByte = [];
	var activePurchaseOn=[];	
	var expirePassPurchaseOn=[];
	for(var i = 0; i < barDataJSON.allotmentArray.length; i++)
	{
		var currentDate = new Date(getServerTime());
		//console.log("current date" + currentDate);
		if(currentDate==null || currentDate === '' || typeof currentDate == 'undefined')
		{
			currentDate = new Date();
			//console.log("current browser date" + currentDate);
		}
		var allotmentInGB = "";
		var discountedUsageInGB = getByteToGB(discountedUsage[i]);
		var remainderInGB = "Unlimited";	
		//console.log('expiresOn : ',expiresOn);
		var year = expiresOn[i].substring(0,4);
		var month = expiresOn[i].substring(4,6);
		var day = expiresOn[i].substring(6,8);
		var time = expiresOn[i].substring(8,17);
		var expiryDate= year+'/'+month+'/'+day+time;
		expiresOn[i] = expiryDate;

		var purchaseYear=activatedOn[i].substring(0,4);
              var purchaseMonth=activatedOn[i].substring(4,6);
              var purchaseDay=activatedOn[i].substring(6,8);
 		var purchaseTime=activatedOn[i].substring(8,17);
		var purchaseDate= purchaseYear+'/'+purchaseMonth+'/'+purchaseDay+purchaseTime;
		activatedOn[i] = purchaseDate;
			        	 
		
		var oneDay = 24 * 60 * 60 * 1000; 	// hours*minutes*seconds*milliseconds
		var diffDays = Math.round(Math.abs((currentDate.getTime() - new Date(expiryDate).getTime())/(oneDay)));
		if(!isNaN(getByteToGB(allotment[i])))
		{
			remainderInGB = getByteToGB(remainder[i]);
		}	
		if ((new Date(expiryDate) > new Date(currentDate)) && passStatus[i] == "1") 	
		{
			usageActiveArray.push(discountedUsageInGB);
			remainActiveArray.push(remainderInGB);
			passIdActiveArray.push(passId[i]);
			remainderActiveArray.push(remainder[i]);
			activeExpiryRecord.push(expiryDate);
			activePurchaseOn.push(purchaseDate);
			activateRecord++;
			labelActiveArray.push(label[i] + "( " + (activateRecord) + " )");
			if(remainderInGB == "Unlimited")
				activeAvailableByte.push("Unlimited");
			else
				activeAvailableByte.push(remainder[i]);
			activeUsedByte.push(discountedUsage[i]);

			// Calculate ThrottleSpeed speed. Jira Id SER-7299
			if(cyclicFairUsage[i][i] != null && cyclicFairUsage[i][i].Limits != null && cyclicFairUsage[i][i].Limits.length > 0) 
			{
				var limit = cyclicFairUsage[i][i].Limits;
				limit = limit.sort(function(a, b){return a.FUPCap - b.FUPCap});
				var limits = [];
				limits.push(limit[limit.length - 1]);
				for (var j=0 ; j < limit.length ; j++)
				{
					if(Number(activeUsedByte) <= Number(limit[j].FUPCap)){
						limits = [];
						fupCap = Number(limit[j].FUPCap);
						limits.push(limit[j]);
						break;
					}
				}	
				cyclicFairUsage[i][i].Limits = limits;
			}
			
			cyclicFairActiveUsage.push(cyclicFairUsage[i]);
		}
		if(((new Date(expiryDate) < new Date(currentDate)) && (diffDays < 30)) || passStatus[i] == "0")
		{
			
			usageDeActiveArray.push(discountedUsageInGB);
			remainDeActiveArray.push(remainderInGB);
			passIdDeActiveArray.push(passId[i]);
			remainderDeActiveArray.push(remainder[i]);
			InactiveExpiryRecord.push(expiryDate);
			expirePassPurchaseOn.push(purchaseDate);
			deActivateRecord++;
			labelDeActiveArray.push(label[i] + "( " + (deActivateRecord) + " )");
			if(remainderInGB == "Unlimited")
				expiredAvailableByte.push("Unlimited");
			else
				expiredAvailableByte.push(remainder[i]);
			expiredUsedByte.push(discountedUsage[i]);
		}
	}
	activePassArray.push(getKayValueJSON("Used", labelActiveArray, usageActiveArray,passIdActiveArray,'',remainderActiveArray,activeExpiryRecord,activeAvailableByte,activeUsedByte,activePurchaseOn,cyclicFairActiveUsage));
	activePassArray.push(getKayValueJSON("Remaining", labelActiveArray, remainActiveArray,passIdActiveArray,'',remainderActiveArray,activeExpiryRecord,activeAvailableByte,activeUsedByte,activePurchaseOn,cyclicFairActiveUsage));
	
	deActivePassArray.push(getKayValueJSON("Used", labelDeActiveArray, usageDeActiveArray,passIdDeActiveArray,'',remainderDeActiveArray,InactiveExpiryRecord,expiredAvailableByte,expiredUsedByte,expirePassPurchaseOn,cyclicFairActiveUsage));
	deActivePassArray.push(getKayValueJSON("Remaining", labelDeActiveArray, remainDeActiveArray,passIdDeActiveArray,'',remainderDeActiveArray,InactiveExpiryRecord,expiredAvailableByte,expiredUsedByte,expirePassPurchaseOn,cyclicFairActiveUsage));
	passJSONObj = {"activePasses" : activePassArray};
	passJSONObj["activePassesRecord"] = activateRecord;
	passJSONObj["deActivePasses"] = deActivePassArray;
	passJSONObj["deActivePassesRecord"] = deActivateRecord;	
	return passJSONObj;
}