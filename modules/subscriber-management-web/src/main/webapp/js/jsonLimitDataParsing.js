var monthlyAssetData = {};
var dailyAssetData = {};

function parseJSONObject(rawJSON)
{
	var modifiedChartJSON = {};
	if(!isJSONEmpty(rawJSON)) 
	{
		if(typeof rawJSON.monthly !== 'undefined' && !isJSONEmpty(rawJSON.monthly))
		{
			monthlyAssetData = rawJSON.monthly;
			modifiedChartJSON = {"monthly":getMonthlyArray(monthlyAssetData)};
		}
		if(typeof rawJSON.daily !== 'undefined' && !isJSONEmpty(rawJSON.daily))
		{
			dailyAssetData = rawJSON.daily;
			modifiedChartJSON["daily"] = getDailyArray(dailyAssetData);
		}
	}
	return modifiedChartJSON;
}

function getMonthlyArray(monthlyAssetData)
{
	var monthlyArray = [];
	var monthlyJSON = {};
	var assetData = monthlyAssetData.data;
	monthlyJSON = {"currentCycle": monthlyAssetData.currentCycle};
	monthlyJSON["data"] = getLimitWiseData(assetData);
	monthlyJSON["monthsAssetInfo"] = getMonthsInformation(assetData);
	monthlyArray.push(monthlyJSON);
	return monthlyArray;
}

function getDailyArray(dailyAssetData)
{
	var dailyArray = [];
	var dailyJSON = {};
	var dailyAsset = dailyAssetData.data;
	dailyJSON = {"currentDate": dailyAssetData.currentDate};
	dailyJSON["data"] = getLimitWiseData(dailyAsset);
	dailyJSON["dailyAssetInfo"] = getDailyInformation(dailyAsset);
	dailyArray.push(dailyJSON);
	return dailyArray;
}

function getMonthsInformation(assetData)
{
	
}

function getDailyInformation(assetData)
{
	
}

function getLimitWiseData(assetData)
{
	var monthWiseJSON = {};
	$.each(assetData, function(key, value) {
		var month = key;
		var barDataLimitJSON = getBarData(key, value);
		monthWiseJSON[month] = getLimitUsageArray(barDataLimitJSON);
	});
	
	return monthWiseJSON;
}

function getLimitUsageArray(barDataLimitJSON)
{
	var usageArray = [];
	var actualUserArray = [];
	var remainder = barDataLimitJSON.remainderArray;
	var allotment = barDataLimitJSON.allotmentArray;
	var labelArray = barDataLimitJSON.labelArray;
	var assetNameArray= barDataLimitJSON.assetNameArray;
	var expiryDateArray= barDataLimitJSON.expiryDateArray;
	var activatedOnArray=barDataLimitJSON.activatedOn;	
	var usagePercentageArray = [];
	var remainPercentageArray = [];
	var activeUsedByte = [];
	var activeAvailavbleByte = [];
	
	for(var i = 0; i < barDataLimitJSON.remainderArray.length; i++)
	{
		var allotmentInGB = getByteToGB(allotment[i]);
		var remainderInGB = getByteToGB(remainder[i]);
		var actualUsageInGb = allotmentInGB - remainderInGB;
		
		usagePercentageArray.push(actualUsageInGb.toFixed(4));
		remainPercentageArray.push(remainderInGB);
		activeUsedByte.push(allotment[i] - remainder[i]);
		activeAvailavbleByte.push(remainder[i]);
		
		
	}
	usageArray.push(getKayValueJSON("Used", labelArray, usagePercentageArray,'',assetNameArray,remainder,expiryDateArray,activeAvailavbleByte,activeUsedByte,activatedOnArray));
	usageArray.push(getKayValueJSON("Remaining", labelArray, remainPercentageArray,'',assetNameArray,remainder,expiryDateArray,activeAvailavbleByte,activeUsedByte,activatedOnArray));
	return usageArray;
}

function getBarData(key, value)
{
	var limitData = {};
	var remainder = []; var allotment = []; var label = [];
	var limit = []; var rolloverBalance = []; var assetName = [];
	var expiryDate = [];
	var activatedOn=[];
	sortResults(value.limits, "limit");
	
	for(var i = 0; i < value.limits.length; i++)
	{
		remainder.push(value.limits[i].remainder);
		allotment.push(value.limits[i].allotment); 
		label.push(value.limits[i].label); 
		limit.push(value.limits[i].limit); 
		rolloverBalance.push(value.limits[i].rolloverBalance);
		assetName.push(value.limits[i].assetName);
		var year = value.resetOn.substring(0,4);
		var month = value.resetOn.substring(4,6);
		var day = value.resetOn.substring(6,8);
		var time = value.resetOn.substring(8,17);
		var expiryDates= year+'/'+month+'/'+day+time;
		expiryDate.push(expiryDates);

		
		var purchaseyear = value.activatedOn.substring(0,4);
		var purchasemonth = value.activatedOn.substring(4,6);
		var purchaseday = value.activatedOn.substring(6,8);
		var purchasetime = value.activatedOn.substring(8,17);
		var purchaseDate= purchaseyear+'/'+purchasemonth+'/'+purchaseday+purchasetime;
		activatedOn.push(purchaseDate)
	
	}
	limitData = {"remainderArray" : remainder};
	limitData["allotmentArray"] = allotment;
	limitData["labelArray"] = label;
	limitData["limitArray"] = limit;
	limitData["rolloverBalanceArray"] = rolloverBalance;
	limitData["assetNameArray"] = assetName;
	limitData["expiryDateArray"] = expiryDate;
	limitData["activatedOn"] = activatedOn;
	return limitData;
}