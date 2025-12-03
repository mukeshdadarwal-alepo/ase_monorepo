var monthlySharedData = {};
var label = "FamilyDataAllownace";
var selfKey = "Self Used";
var otherMembersKey = "Used by other members";
var remainingKey = "Remaining";

function parseSharedJSONObject(rawSharedJSON) {
	var modifiedSharedChartJSON = {};
	if (!isJSONEmpty(rawSharedJSON)) {
		$.each(rawSharedJSON, function(key, val) {
			monthlySharedData = rawSharedJSON[key];
			modifiedSharedChartJSON = {
				"monthly" : getMonthlySharedLimitArray(monthlySharedData)
			};
		});
	}
	return modifiedSharedChartJSON;
}

function getMonthlySharedLimitArray(monthlySharedData) {
	var monthlySharedArray = [];
	var monthlySharedJSON = {};
	var sharedAssetData = monthlySharedData.data;
	monthlySharedJSON["data"] = getMonthWiseSharedData(sharedAssetData);
	monthlySharedArray.push(monthlySharedJSON);
	return monthlySharedArray;
}

function getMonthWiseSharedData(sharedAssetData) {
	var monthWiseSharedJSON = {};
	$.each(sharedAssetData, function(key, barDataJSON) {
		var month = key;
		monthWiseSharedJSON[month] = getSharedUsageArray(barDataJSON);
	});
	return monthWiseSharedJSON;
}

function getSharedUsageArray(barDataJSON) {
	var sharedUsageArray = [];
	
	var totalAllocation = parseInt(barDataJSON.totalallocation);
	var totalUsage = parseInt(barDataJSON.totalusage);
	var usageDone = parseInt(barDataJSON.usagedone);
	var selfUsage = getByteToGB(usageDone);
	var membersUsage = getByteToGB((totalUsage - usageDone));
	var remaining = getByteToGB((totalAllocation - totalUsage));
	var expiryDate = barDataJSON.resetOn;
	var year = expiryDate.substring(0,4);
	var month = expiryDate.substring(4,6);
	var day = expiryDate.substring(6,8);
	var time = expiryDate.substring(8,17);
	expiryDate= year+'/'+month+'/'+day+time;
	var purchaseDate=barDataJSON.activatedOn;

	var purchaseyear = purchaseDate.substring(0,4);
	var purchasemonth = purchaseDate.substring(4,6);
	var purchaseday = purchaseDate.substring(6,8);
	var purchasetime = purchaseDate.substring(8,17);
	purchaseDate= purchaseyear+'/'+purchasemonth+'/'+purchaseday+purchasetime;
	

	sharedUsageArray.push(fetchKayValueJSON(selfKey, label, selfUsage, expiryDate,purchaseDate));
	sharedUsageArray.push(fetchKayValueJSON(otherMembersKey, label, membersUsage, expiryDate,purchaseDate));
	sharedUsageArray.push(fetchKayValueJSON(remainingKey, label, remaining, expiryDate,purchaseDate));
	
	return sharedUsageArray;
}

function fetchKayValueJSON(key, label, usage, expiryDate,purchaseDate) {
	var keySharedValue = {};
	keySharedValue = {
		"key" : key
	};
	keySharedValue["values"] = fetchValueArray(label, usage, expiryDate,purchaseDate);
	return keySharedValue;
}

function fetchValueArray(label, usage ,expiryDate,purchaseDate) {
	var valueSharedArray = [];

	var valueJSON = {
		"label" : label,
		"value" : parseFloat(usage),
		"expiryDate" : expiryDate,
		"activatedOn": purchaseDate 
	};
	valueSharedArray.push(valueJSON);
	return valueSharedArray;
}