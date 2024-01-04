<%@page import="com.liferay.portal.util.PropsUtil"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="javax.portlet.WindowState"%>
<script type="text/javascript" src="<%=ctxPath%>/html/js/custom.js"></script>
<%
WindowState state = renderRequest.getWindowState();
if (state != null && state.toString().equals(LiferayWindowState.POP_UP.toString())){%>
    

<script type="text/javascript" language="javascript" src="/wintersky-theme/javascript/ase/common.js?t=<%=request.getSession().getCreationTime()%>"></script>
    <style type="text/css">
            @import "/wintersky-theme/css/ase/common.css";
    </style>
<%
}else if(state != null && state.toString().equals(LiferayWindowState.EXCLUSIVE.toString())){
%>
<script type="text/javascript" language="javascript" src="/wintersky-theme/javascript/ase/onload.js?t=<%=request.getSession().getCreationTime()%>"></script>
<% } %>

<script type="text/javascript">
	function checkAll(obj,id) {
		var items = document.getElementsByName("deleteItem");
		for (var i=0; i<items.length && !items[i].disabled; i++) {
			items[i].checked = obj.checked;
		}
		checkDeleteAll(id);
	}
	function checkAllRev(id) {
		var items = document.getElementsByName("deleteItem");
		size = items.length;
		if(size == getCheckedCount()) {
			document.getElementsByName("check")[0].checked = true;

		} else {
			document.getElementsByName("check")[0].checked = false;
		}
		checkDeleteAll(id);
	}
	function checkDeleteAll(id) {
		var items = document.getElementsByName("deleteItem");
		checkedCount=0;
		for (i=0; i< items.length; i++)
		{
	        if(items[i].checked)
	        {
	            checkedCount += 1;
	        }
		}
       	if(checkedCount >= 1){
       		$('#delete-template-button').css("display","");
			$('.delete-button').css("display","");
       	}else{
       		$('#delete-template-button').css("display","none");
       		$('.delete-button').css("display","none");
       	}
		return false;
	}
	
	function getAutoPromoCode(){
		if($('#autoPromoCode').is(':checked')){
			$.ajax({
				url:  '<%=ctxPath%>/html/voucherpromotions/getAutoPromoCode.jsp',
				type: 'POST', 
				dataType: 'json',
				beforeSend: function(){
					return true;
				}, 
				success: function(data) {
					if(data.AUTO_USER_ID.length > 1){
						$('input[name=<portlet:namespace/>promotioncode]').val(data.AUTO_USER_ID);
						$('input[name=<portlet:namespace/>promotioncode]').attr('readonly','readonly');
					}
					else{
						$('input[name=<portlet:namespace/>promotioncode]').val('');
						$('input[name=<portlet:namespace/>promotioncode]').removeAttr('readonly');
					}
					
				},
				error: function(error, data){
					$('input[name=<portlet:namespace/>promotioncode]').val('');
					$('input[name=<portlet:namespace/>promotioncode]').removeAttr('readonly');
				}
			});
		}
		else
		{
			$('input[name=<portlet:namespace/>promotioncode]').val('');
			$('input[name=<portlet:namespace/>promotioncode]').removeAttr('readonly');
		}
	}

	function checkRequired()
		{
			var selectedValue = "";
			var categoryKey = "";
			var categoryValue = "";
			var bankCreditValue = 0;
			var bankCreditLimitValue = 0;
			var valueSec = "";
			var bankValue = "";
			var bankValidityValue = "";
			var bankValidity = "";
					
			for(var i = 1; i <= 6; i++) {

				selectedValue = "";
				categoryKey = "";
				categoryValue = "";
				bankCreditValue = 0;
				bankCreditLimitValue = 0;
				valueSec = "";
				creditPercentage = "";
				bankValue = "";
				bankValidity = "";
				bankValidityValue = "";
				
				selectedValue = parseFloat($("#bankType"+i).val());
				creditPercentage = $("#creditPercentage"+i).val();
				if(creditPercentage.length == 0){
					creditPercentage = 0;
				}
				
				if((selectedValue != 0) && (creditPercentage != null) ) {
					categoryKey = getCategoryKey(selectedValue);
					categoryValue = getCategoryValue(categoryKey);
					valueSec = $("#creditPercentage"+i).val();
					if((valueSec == "") || (valueSec == null)) {
						valueSec = 0;
					}
					if(valueSec == 0){
						bankCreditValue = 0;
					}else{
						//as of now not converting the values
						//bankCreditValue = convertBigUnitToSmallUnit(categoryValue, valueSec);
						bankCreditValue = valueSec;
					}
					
					
					valueSec = $("#creditFixed"+i).val();
					if((valueSec == "") || (valueSec == null) || (valueSec.length == 0)) {
						valueSec = 0;
					}	
					//as of now not converting the values
					bankCreditLimitValue = convertBigUnitToSmallUnit(categoryValue, valueSec);
					//bankCreditLimitValue = valueSec;
					
					bankValidity = $("#bankValidity"+i).val();
							
					if((bankValidity != "") || (bankValidity != 0)) {
						bankValidityValue = convertDdHhMmToSecond(bankValidity);
						bankValue = selectedValue + ":" + bankCreditValue + ":" + bankCreditLimitValue + ":" + bankValidityValue;
					}	
					else {
						bankValue = selectedValue + ":" + bankCreditValue + ":" + bankCreditLimitValue;
					}
					$("#bank"+i).val(bankValue);
				}
				if(selectedValue == 0) {
					$("#bank"+i).val("0");
				}
			}	
			
			return true;
		}
	/*function getCategoryUnitValue(selectedCategoryValue) {

		var categoryKey = "";
		var categoryValue = "";
		
		var unitValueArray = [];
		categoryKey = getCategoryKey(selectedCategoryValue);
		categoryValue = getCategoryValue(categoryKey);
		unitValueArray = getBankTypeUnitAndValue(categoryValue);

		return unitValueArray;
	}*/
	
	function onChangeBankTypeForVoucher(selectedClass, creditPercentage, creditFixed, bankValidity) {
               
		var selectedValue = "";
		var unitValue = [];
		selectedValue = $("."+selectedClass).val();
		$("#"+bankValidity).val("");
		if(selectedValue != 0) {
			unitValue = getCategoryUnitValue(selectedValue);
			//$("label[for="+lblBankName+"]").html(unitValue[0]);
			//$("#"+creditPercentage).val(unitValue[1]);
			$("#"+creditFixed).val(unitValue[1]);
			$("#"+bankValidity).val(unitValue[1]);
			
		} else {
			//$("label[for="+lblBankName+"]").html("");
			$("#"+creditPercentage).val("");
			$("#"+creditFixed).val("");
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

	function upDateServiceBankForUpdatePage() {
			var selectedValue = "";
			var creditValue = parseFloat("0");
			var creditLimit =  parseFloat("0");
			var categoryValue = "";
			var categoryKey = "";
			var bankArray = [];
			var bankValidity = "";
			var bankValidityValue = "";
			var unitValue = [];
			
			for(var j = 1; j <= 6; j++) {
				
				selectedValue = "";
				creditValue = parseFloat("0");
				creditLimit =  parseFloat("0");
				bankValidity = "";
				bankValidityValue = "";
				
				bankValue = $("#bank"+j).val();
				if(bankValue.length > 0) {
					bankArray = bankValue.split(":");
					selectedValue = bankArray[0];
					//code added to check credit value. if credit value is o the check box will be shown chekced.
									
					if(bankArray.length > 1) {
						creditValue = parseFloat(bankArray[1]);
						creditLimit = parseFloat(bankArray[2]);
					}
					if(bankArray.length > 3 ) {
						bankValidity = bankArray[3];
						if(bankValidity != undefined){
							bankValidityValue = convertSecondToDdHhMm(bankValidity);						
						}else{
							bankValidityValue="";						
						}
					}
					
					$("#bankType"+j).val(selectedValue);

					//$("label[for=lblBankName"+j+"]").html("");
					$("#creditPercentage"+j).val("");
					$("#creditFixed"+j).val("");
					$("#bankValidity"+j).val("");
					
					if(bankArray.length > 1) {
						categoryKey = getCategoryKey(selectedValue);
						categoryValue = getCategoryValue(categoryKey);
						//creditValue = convertSmallUnitToBigUnit(categoryValue, creditValue);				
						unitValue = getCategoryUnitValue(selectedValue);
						//$("label[for=lblBankName"+j+"]").html(unitValue[0]);
						$("#creditPercentage"+j).val(creditValue);
						creditLimit = convertSmallUnitToBigUnit(categoryValue, creditLimit);
						$("#creditFixed"+j).val(creditLimit);
						$("#bankValidity"+j).val(bankValidityValue);
					}				
				}
			}
		}


	function upDateServiceBankForList(bankValue) {
		var selectedValue = "";
		var creditValue = parseFloat("0");
		var creditLimit =  parseFloat("0");
		var categoryValue = "";
		var categoryKey = "";
		var bankArray = [];
		var bankValidity = "";
		var bankValidityValue = "";
		var unitValue = [];
		
			selectedValue = "";
			creditValue = parseFloat("0");
			creditLimit =  parseFloat("0");
			bankValidity = "";
			bankValidityValue = "";
			
			if(bankValue.length > 0) {
				bankArray = bankValue.split(":");
				selectedValue = bankArray[0];
				//code added to check credit value. if credit value is o the check box will be shown chekced.
				
				if(bankArray.length > 1) {
					creditValue = parseFloat(bankArray[1]);
					creditLimit = parseFloat(bankArray[2]);
				}
				if(bankArray.length > 3 ) {
					bankValidity = bankArray[3];
					if(bankValidity != undefined){
						bankValidityValue = convertSecondToDdHhMm(bankValidity);						
					}else{
						bankValidityValue="";						
					}
				}
				
				if(bankArray.length > 1) {
					categoryKey = getCategoryKey(selectedValue);
					categoryValue = getCategoryValue(categoryKey);
					
					//creditValue = convertSmallUnitToBigUnit(categoryValue, creditValue);				
					unitValue = getCategoryUnitValue(selectedValue);
					//$("label[for=lblBankName"+j+"]").html(unitValue[0]);
					
					//creditLimit = convertSmallUnitToBigUnit(categoryValue, creditLimit);
				}				
			}
			if(categoryValue==''){
				return '<span>No Banks</span>';
			}else{
				return '<span><label>Bank:</label>'+categoryValue+'<br><label>Credit(%):</label>'+creditValue+'<br><label>Credit(Fixed):</label>'+creditLimit+'<br><label>Bank Validity (DD:HH:MM):</label>'+bankValidityValue+'</span>';
			}
	}
	function getBankTypeLabelIWithUnit(bankTypeIndex, bankTypeName) {

		var bankTypeNameLabel = bankTypeName;
		var unitValueArray = "";
		if(bankTypeIndex != '0') {
			unitValueArray = getCategoryUnitValue(bankTypeIndex)[0];
		}

		bankTypeNameLabel = bankTypeNameLabel + " " +unitValueArray;
		return bankTypeNameLabel;
	}
	
</script>