//this method changet the text input with the bank type unit. on selection of particular Bank for ex: TimeBank(00:00::)--text input value will become as 00:00:00.
function onChangeBankType(selectedClass, creditBank) {
	var selectedValue = "";
	var unitValue = [];

	selectedValue = $("." + selectedClass).val();

	if (selectedValue != 0) {
		unitValue = getCategoryUnitValue(selectedValue);
		$("#" + creditBank).val(unitValue[1]);

	} else {
		$("#" + creditBank).val("");
	}
}

function getCategoryUnitValue(selectedCategoryValue) {
	var categoryKey = "";
	var categoryValue = "";

	var unitValueArray = [];
	categoryKey = getCategoryKey(selectedCategoryValue);
	categoryValue = getCategoryValue(categoryKey);
	unitValueArray = getBankTypeUnitAndValue(categoryValue);

	return unitValueArray;
}

//This function  show the label of bank type with its corresponding Unit. for ex:
function getBankTypeLabelIWithUnit(bankTypeIndex, bankTypeName) {

	var bankTypeNameLabel = bankTypeName;
	var unitValueArray = "";
	if (bankTypeIndex != '0') {
		unitValueArray = getCategoryUnitValue(bankTypeIndex)[0];
	}

	bankTypeNameLabel = bankTypeNameLabel + " " + unitValueArray;

	return bankTypeNameLabel;
}