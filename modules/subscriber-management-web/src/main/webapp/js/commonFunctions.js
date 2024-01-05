var dataByteConversionMultiplier = document.getElementById('dataByteConversionMultiplier').value;

function isJSONEmpty(obj){
	// if(Object.keys(objToCheck).length > 0)
	if(JSON.stringify(obj) === JSON.stringify({}) && Object.keys(obj).length > 0)
		return true;
	return false;
}

function getByteToGB(byteValue)
{	
	var gbValue = parseFloat(byteValue / (dataByteConversionMultiplier * dataByteConversionMultiplier * dataByteConversionMultiplier));
	var roundValue = gbValue.toFixed(4);
	return roundValue;
}

function getByteToMB(byteValue)
{	
	if (!isNaN(byteValue)) 
	{
		var gbValue = parseFloat(byteValue / (dataByteConversionMultiplier * dataByteConversionMultiplier));
		var roundValue = gbValue.toFixed(4);
		return roundValue;
	}
	else
	{
		return "Unlimited";
	}
}

function getGBToMB(gbValue)
{
	if (!isNaN(gbValue)) 
	{
		var mbValue = parseFloat(gbValue * dataByteConversionMultiplier );
		var roundValue = mbValue.toFixed(4);
		return roundValue;
	}
	else
	{
		return "Unlimited";
	}
	
}
function getKayValueJSON(key, labelArray, percentageArray,passIdArray,assetNameArray,remainderArray,expiryDateArray,availableByte,usedByte,activatedOn,cyclicFairUsage)
{
	var keyValue = {};
	keyValue = {"key" : key};
       if(cyclicFairUsage){
		keyValue["values"] = getValueArray(labelArray, percentageArray,passIdArray,assetNameArray,remainderArray,expiryDateArray,availableByte,usedByte,activatedOn,cyclicFairUsage);
	}else{
		keyValue["values"] = getValueArray(labelArray, percentageArray,passIdArray,assetNameArray,remainderArray,expiryDateArray,availableByte,usedByte,activatedOn);

        }
	return keyValue;
}

function getValueArray(labelArray, percentageArray,passIdArray,assetNameArray,remainderArray,expiryDateArray,availableByte,usedByte,activatedOn,cyclicFairUsage)
{
	var valueArray = [];
	for(var j = 0; j < labelArray.length; j++)
	{
	       if(cyclicFairUsage){
			var valueJSON = {"label":labelArray[j], "value": parseFloat(percentageArray[j]),"passId":passIdArray[j],"assetName":assetNameArray[j],"remainder":remainderArray[j],"expiryDate": expiryDateArray[j],"availableByte": availableByte[j],"usedByte": usedByte[j],"activatedOn":activatedOn[j],"cyclicFairUsage":cyclicFairUsage[j]};
              }else{
		      var valueJSON = {"label":labelArray[j], "value": parseFloat(percentageArray[j]),"passId":passIdArray[j],"assetName":assetNameArray[j],"remainder":remainderArray[j],"expiryDate": expiryDateArray[j],"availableByte": availableByte[j],"usedByte": usedByte[j],"activatedOn":activatedOn[j]};		
		}
		valueArray.push(valueJSON);
	}
	return valueArray;
}

function sortResults(array, key) 
{
    return array.sort(function(a, b) {
        var x = parseInt(a[key]); 
		var y = parseInt(b[key]);
		return ((x < y) ? -1 : ((x > y) ? 1 : 0));
    });
}