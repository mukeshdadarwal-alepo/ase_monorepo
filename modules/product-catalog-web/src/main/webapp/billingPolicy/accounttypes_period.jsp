









<jsp:directive.include file="../init.jsp"/>
<%
	Map<String, String> GLCodes = ConfUtil.getInstance().getKeyValues( "[GLCode]","Message.properties");
	request.setAttribute("GLCodes", GLCodes);
	Map<String, String> currencySymbolMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
	String currencySymbol = currencySymbolMap.get("CurrencySymbol");
	BillingPolicy  accountType=(BillingPolicy)request.getAttribute(BillingPolicy.class.getName());	
	request.setAttribute("accountType", accountType);
	
	int billingDateWeekly=-1,billingDateMonthly=-1,billingDateSemiAnnually=-1,billingDateAnnually=-1,billingDateQuarterly=-1;
	
	if (accountType.getCycleDuration() == 2) {
	    billingDateWeekly = accountType.getCycleDate();
	} else if (accountType.getCycleDuration() == 3) {
	    billingDateMonthly = accountType.getCycleDate();
	} else if (accountType.getCycleDuration() == 4) {
	    billingDateSemiAnnually = accountType.getCycleDate();
	} else if (accountType.getCycleDuration() == 5) {
	    billingDateAnnually = accountType.getCycleDate();
	} else if (accountType.getCycleDuration() == 6) {
	    billingDateQuarterly = accountType.getCycleDate();
	}

	String flag1=(String)request.getAttribute("flag");	
%>

<script type="text/javascript">

	
function ShowNewAccountType()
{ 
	
	if (document.getElementById("billingActionId").value==2) 
	{		
		document.getElementById("newAccountIndexId").value=0;
		document.getElementById("newAccountIndexId").disabled=false;
		
	}
	else 
	{		
		document.getElementById("newAccountIndexId").value=0;
		document.getElementById("newAccountIndexId").disabled=true;
		
	}
}

function disableProrateFirstPeriod()
{
	$("#prorateFirstPeriod").attr('disabled','disabled');
	$('#prorateFirstPeriod').removeAttr('checked');
	$('[name=_accounttypes_WAR_ocsbusinessconfig5231_billRelativeFirstPeriod]').val("false");
}
	
function resetBillDateOptions(selectedOption) 
{
	const options = ["billDateWeeklyId", "billDateMonthlyId", "billDateSemiAnnuallyId", "billDateAnnuallyId", "billDateQuarterlyId"];
	options.forEach(function(option) {
		if (option === selectedOption.toString()) {
			updateCycleDateAndAnniversaryData($('#' + selectedOption.toString() + ' option:selected').val());
			document.getElementById(option).disabled = false;
		} else {
			$('#' + option + ' option:first').attr('selected', true);
       		document.getElementById(option).disabled = true;
		}
	});
}


function resetNoCycleRelatedData(cycleDuration)
{
	if(cycleDuration!=1) {
    	  $('#prorateFirstPeriod').removeAttr('disabled');
  	}
  	document.getElementById("cyclicandbonuses").style.visibility = 'visible'; 
  	$('#cyclicandbonuses').removeAttr('style');
  	$("#isPrepaid").removeAttr("checked");
  	$('[name=_BillingPolicy_WAR_productcatalog5231_isPrepaid]').val(0);
  	$("[name=isPrepaid]").val("false");
}
 
function showBillingCycleLabel(selectedDate, selectedCycle) 
{
	const options = ["billDateQuarterlyId", "billDateSemiAnnuallyId", "billDateAnnuallyId"];
	options.forEach(function(option) {
		if (option === selectedCycle.toString() && selectedDate > 0) {
			document.getElementById(option+'Label').style.display = "inline";
		} else {
       		document.getElementById(option+'Label').style.display = "none";
		}
	});
}
 
function onChangeCycleDate(dateInput) {
	
	showBillingCycleLabel(parseInt(dateInput.value), dateInput.id);
	
	updateCycleDateAndAnniversaryData(dateInput.value);
}
 
function updateCycleDateAndAnniversaryData(cycleDate) 
{
	var isAnniversary = (cycleDate == 0);
	
	$('#billOnAnniversary').val(isAnniversary);
	$('#billingDateId').val(cycleDate);
	$('#cycleDate').val(cycleDate);
}

function ShowBillingDate(i)
{
	$('#billOnAnniversary').val(false);
	$('#billingDateId').val(-1);
	$('#cycleDate').val(-1);
	$("#isBillInAdvance").removeAttr("disabled");
	
	var cycleDuration = $(i).val();
	
	if(cycleDuration==0)	//None
	{	
		resetBillDateOptions("billDateNoneId");
            
		//No Cycle implies Prepaid is mandatory
		$("#isPrepaid").attr("checked","checked");
		$('[name=_BillingPolicy_WAR_productcatalog5231_isPrepaid]').val(1);
		$("[name=isPrepaid]").val('true');
      
		//No Cycle implies Bill in advance is mandatory
		$("#isBillInAdvance").attr("checked","checked");
		$("#isBillInAdvance").attr("disabled","disabled");
		$("[name=_BillingPolicy_WAR_productcatalog5231_isBillInAdvance]").val(true);
      
		//No Cycle implies No Prorate first period applicable
		disableProrateFirstPeriod();
		
		showBillingCycleLabel(0,"billDateNoneId");
	}
	else if(cycleDuration==1)	//Daily
	{
		resetBillDateOptions("accountPeriodDaily");
		
		resetNoCycleRelatedData(1);
			
		disableProrateFirstPeriod();
		
		showBillingCycleLabel(0,"accountPeriodDaily");
	}
	else if(cycleDuration==2)	//Weekly
	{
		resetBillDateOptions("billDateWeeklyId");
		
		resetNoCycleRelatedData(2);	
		
		showBillingCycleLabel(<%=billingDateWeekly%>,"billDateWeeklyId");
	}
	else if(cycleDuration==3)	//Monthly
	{
		resetBillDateOptions("billDateMonthlyId");
		 
		resetNoCycleRelatedData(3);
		
		showBillingCycleLabel(<%=billingDateMonthly%>,"billDateMonthlyId");
	}
	else if(cycleDuration==4)	//Semi-Annually
	{
		resetBillDateOptions("billDateSemiAnnuallyId");
		
		resetNoCycleRelatedData(4);
		
		showBillingCycleLabel(<%=billingDateSemiAnnually%>,"billDateSemiAnnuallyId");
	}
	else if(cycleDuration==5)	//Annually
	{
		resetBillDateOptions("billDateAnnuallyId");
		 
		resetNoCycleRelatedData(5);
		
		showBillingCycleLabel(<%=billingDateAnnually%>,"billDateAnnuallyId");
	}
	else if(cycleDuration==6)	//Quarterly
	{
		resetBillDateOptions("billDateQuarterlyId");
		
		resetNoCycleRelatedData(6);
		
		showBillingCycleLabel(<%=billingDateQuarterly%>,"billDateQuarterlyId");
	}
}
	
function populateBillingDate(selectElementId, selectedValue) 
{
	selectedValue = selectedValue === -1 ? 0 : selectedValue;
	var selectElement = document.getElementById(selectElementId);
	
	selectElement.innerHTML = '';
	
	// Array of date options
	var dateOptions = ["Anniversary", "1st", "2nd", "3rd", "4th", "5th", "6th", "7th", "8th", "9th", "10th", 
		"11th", "12th", "13th", "14th", "15th", "16th", "17th", "18th", "19th", "20th", 
		"21st", "22nd", "23rd", "24th", "25th", "26th", "27th", "28th", "29th", "30th", "31st"];
	
	for (var i = 0; i < dateOptions.length; i++) 
	{
		var optionElement = document.createElement('option');
		optionElement.value = i.toString();
		optionElement.text = dateOptions[i];
		
		// Set selected option based on the selectedValue
		if (selectedValue === i) 
		{
			optionElement.setAttribute('selected', 'selected');
		}
		selectElement.appendChild(optionElement);
	}
}

$('#reset-button').click(function() 
{
	  var billingPolicyIndex = <%= accountType.getBillingPolicyIndex().intValue() %>;
	  var cycleDate = '<%= accountType.getCycleDate() %>';
	  var cycleDuration = '<%= accountType.getCycleDuration() %>';

	  var billingCycles = [
	    "billDateNoneId",
	    "accountPeriodDaily",
	    "billDateWeeklyId",
	    "billDateMonthlyId",
	    "billDateSemiAnnuallyId",
	    "billDateAnnuallyId",
	    "billDateQuarterlyId"
	  ];

	  if (billingPolicyIndex === 0) 
	  {
	    resetBillDateOptions("accountPeriodDaily");
	    showBillingCycleLabel(0, "accountPeriodDaily");
	    updateCycleDateAndAnniversaryData(0);
	  } 
	  else 
	  {
	    var selectedCycle = billingCycles[cycleDuration];

	    if (cycleDuration > 1) {
	      populateBillingDate(selectedCycle, parseInt(cycleDate));
	    } else {
	      updateCycleDateAndAnniversaryData(-1);
	    }

	    resetBillDateOptions(selectedCycle);
	    showBillingCycleLabel(parseInt(cycleDate), selectedCycle);
	  }
});

	
jQuery(document).ready(function() 
{
	populateBillingDate('billDateMonthlyId', <%=billingDateMonthly%>);
	populateBillingDate('billDateSemiAnnuallyId', <%=billingDateSemiAnnually%>);
	populateBillingDate('billDateAnnuallyId', <%=billingDateAnnually%>);
	populateBillingDate('billDateQuarterlyId', <%=billingDateQuarterly%>);

	if ($("#billingActionId").val() < 2) 
	{		
		$("#newAccountIndexId").attr("disabled","disabled");
	}
	else 
	{		
		$("#newAccountIndexId").removeAttr('disabled');
	}

	$("#isPrepaid").change(function() {
 		updateCycleDateAndAnniversaryData(-1);
		if($(this).is(":checked")){
			$("#billNoCycleId").attr("checked","checked");
			
			resetBillDateOptions("billDateNoneId");
			showBillingCycleLabel(0,"billDateNoneId");
      
			//$('[name=isBillInAdvance]').val(false);
			// $('[name=prorateFirstPeriod]').val(false);
                      $('#prorateFirstPeriod').removeAttr('checked'); 
                       $('#prorateFirstPeriod').attr('disabled','disabled');
			$('[name=_accounttypes_WAR_ocsbusinessconfig5231_billRelativeFirstPeriod]').val("false");		
			//$('#cyclicandbonuses').hide();
			$('[name=isPrepaid]').val(true);
			$("#isBillInAdvance").attr("checked","checked");
			$("#isBillInAdvance").attr("disabled","disabled");
			$("[name=_BillingPolicy_WAR_productcatalog5231_isBillInAdvance]").val(true);
			
		}
		else{
			$("#isBillInAdvance").removeAttr("checked");
			$("#isBillInAdvance").removeAttr("disabled");
			$("[name=_BillingPolicy_WAR_productcatalog5231_isBillInAdvance]").val(false);
			$("#billNoCycleId").removeAttr("checked");
			$('#accountPeriodDaily').attr('checked','checked');
			$('[name=isPrepaid]').val(false);
			//$('#cyclicandbonuses').removeAttr('style');
			//$('#isBillInAdvance').removeAttr("checked");
		}
	});
	$("#billNoCycleId").change(function() {
		if($(this).is(":checked"))
			$("#isPrepaid").attr("checked","checked");
	});
	
	ShowBillingDate($("[name=cycleDuration]:checked"));	
	 
	 <%if(flag1.equals("true")){%>
 			$("#isPrepaid").attr("disabled",true);
 			$('[name=isPrepaid]').attr("readonly",true);
		   // $('#checkForCyclesBeforeInvoicing').attr("readonly",true);
		    $('#_accounttypes_WAR_ocsbusinessconfig5231_billRelativeFirstPeriod').attr("disabled",true);
		
			$('[name=cycleDuration]').each(function() {
					 if($(this).is(':checked')){
						 $(this).attr('disabled',false);
							if($(this).val()==2 || $(this).val()==3){
								var my_condition = true;
								$("#billDateMonthlyId").mousedown(function(e){
								if(my_condition){
									e.preventDefault();
							}
						});
						$("#billDateWeeklyId").mousedown(function(e){
							if(my_condition){
								e.preventDefault();
							}
						});
						$("#billDateSemiAnnuallyId").mousedown(function(e){
							if(my_condition){
								e.preventDefault();
							}
						});
						$("#billDateAnnuallyId").mousedown(function(e){
							if(my_condition){
								e.preventDefault();
							}
						});
						$("#billDateQuarterlyId").mousedown(function(e){
							if(my_condition){
								e.preventDefault();
							}
						});
					 }					   
			}else{
			     $(this).attr('disabled',true); 
				}
		    });
		   
	<%}else{%>
			$("#isPrepaid").attr("disabled",false);
 			$('[name=isPrepaid]').attr("readonly",false);
	 		//$('#checkForCyclesBeforeInvoicing').attr("readonly",false);
			$('[name=cycleDuration]').attr('disabled',false); 
	<%}%>

    
});

</script>
<fieldset>
	<div class="taglib-search-iterator row px-4" >
	<alepo-core:div class="col-md-6 pb-2">
		<alepo-core:div valign="top" width="36%" class="row">
		<div>
			<input type="hidden" id="checkForCyclesBeforeInvoicing"  name="cyclesBeforeInvoicing" value="1"></input>
	     	<alepo-core:div dependson="isPrepaid" class="col-md-6 pb-2">
				<alepo-core:div class="row">
				<label><alepo-core:message key="ISPREPAID"/></label>
				</alepo-core:div>
				<alepo-core:div class="row">
				<alepo-core:check  id="isPrepaid" dependson="isPrepaid"  checked="${accountType.isPrepaid eq true}" name="isPrepaid" />
				</alepo-core:div>
			</alepo-core:div>	
			<alepo-core:div class="col-md-6 pb-2"> 
				<span  id="cyclicandbonuses">
					<alepo-core:div dependson="isBillInAdvance" class="col-md-6 pb-2">
						<alepo-core:div class="row">
						<label><alepo-core:message key="billingPolicies_isBillInAdvance"/></label>
						</alepo-core:div>
						<alepo-core:div class="row">
						<alepo-core:check  id="isBillInAdvance" dependson="isBillInAdvance"  checked="${accountType.isBillInAdvance eq true}" name="isBillInAdvance" />
						</alepo-core:div>
					</alepo-core:div>
					<alepo-core:div dependson="prorateFirstPeriod" class="col-md-6 pb-2">
						<alepo-core:div class="row">
						<label><alepo-core:message key="PRORATE_FIRST_PERIOD"/></label>
						</alepo-core:div>
						<alepo-core:div class="row">
						<alepo-core:check  id="prorateFirstPeriod" dependson="prorateFirstPeriod"  checked="${accountType.prorateFirstPeriod eq true}" name="prorateFirstPeriod" />
						</alepo-core:div>
					</alepo-core:div>
				</span>
			</alepo-core:div>
</div>
</alepo-core:div>
		<alepo-core:div valign="top" width="64%" class="row">		
			<div class="check row px-4">
				<alepo-core:div class="col-md-6 pb-2"><alepo-core:div colspan="2" class="row"><label><u><alepo-core:message key="billingPolicies_cycleDuration" /></u></label> </alepo-core:div></alepo-core:div>	
				<alepo-core:div dependson="billNoCycleId" class="col-md-6 pb-2">
					<alepo-core:div align="left" class="row">
					<label><alepo-core:message key="NO_CYCLE"/></label>
					</alepo-core:div>
					<alepo-core:div class="row">
					<input type="radio" id="billNoCycleId" name="cycleDuration" class=""  value="0"  onClick="javascript:ShowBillingDate(this)" <%=(0==accountType.getCycleDuration())? "checked" : "" %>/>
					</alepo-core:div>
				</alepo-core:div>	
				<alepo-core:div dependson="accountPeriodDaily" class="col-md-6 pb-2">
					<alepo-core:div align="left" class="row">
						<label><alepo-core:message key="DAILY"/></label>	
					</alepo-core:div>
					<alepo-core:div class="row">
						<input type="radio" id="accountPeriodDaily" name="cycleDuration" class=""  value="1" onClick="javascript:ShowBillingDate(this)" <%=(1==accountType.getCycleDuration())? "checked" : "" %>/>
					</alepo-core:div>
				</alepo-core:div>	
				<alepo-core:div dependson="billDateWeeklyId" class="col-md-6 pb-2">
					<alepo-core:div class="row">
					<label><alepo-core:message key="WEEKLY_ON"/>
						<select name="billingDateWeekly" id="billDateWeeklyId" onChange="javascript:onChangeCycleDate(this)" disabled="disabled">
						<option <%= billingDateWeekly==0?"selected":"" %> value="0">Anniversary</option>
						<option <%= billingDateWeekly==2?"selected":"" %> value="2">Monday</option>
						<option <%= billingDateWeekly==3?"selected":"" %> value="3">Tuesday</option>
						<option <%= billingDateWeekly==4?"selected":"" %> value="4">Wednesday</option>
						<option <%= billingDateWeekly==5?"selected":"" %> value="5">Thursday</option>
						<option <%= billingDateWeekly==6?"selected":"" %> value="6">Friday</option>
						<option <%= billingDateWeekly==7?"selected":"" %> value="7">Saturday</option>
						<option <%= billingDateWeekly==1?"selected":"" %> value="1">Sunday</option>
						</select>
					</label>
					</alepo-core:div>
					<alepo-core:div class="row">
					<input type="radio" name="cycleDuration" value="2" onClick="javascript:ShowBillingDate(this)" <%=(2==accountType.getCycleDuration())? "checked" : "" %>/>	
					</alepo-core:div>
				</alepo-core:div>	
				<alepo-core:div dependson="billDateMonthlyId" class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label>
							<alepo-core:message key="MONTHLY_ON"/>
							<select name="billDateMonthly" id="billDateMonthlyId" onChange="javascript:onChangeCycleDate(this)" disabled="disabled"></select>
						</label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<input type="radio" name="cycleDuration" onClick="javascript:ShowBillingDate(this)" value="3" <%=(3==accountType.getCycleDuration())? "checked" : "" %>/>
					</alepo-core:div>				
				</alepo-core:div>	
				<alepo-core:div dependson="billDateQuarterlyId" class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label>
							<alepo-core:message key="QUARTERLY_ON"/>
							<select name="billDateQuarterly" id="billDateQuarterlyId" onChange="javascript:onChangeCycleDate(this)" disabled="disabled"></select>
						</label>					
					</alepo-core:div>
					<alepo-core:div class="row">
						<input type="radio" name="cycleDuration" onClick="javascript:ShowBillingDate(this)" value="6" <%=(6==accountType.getCycleDuration())? "checked" : "" %>/>
					</alepo-core:div>
					<alepo-core:div class="row">
						<span style="display: none;" id="billDateQuarterlyIdLabel"><i>Renewal month fixed as first month of the quarter: <b>Jan, Apr, Jul and Oct.</b></i></span>
                    </alepo-core:div>
				</alepo-core:div>				
				<alepo-core:div dependson="billDateSemiAnnuallyId" class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label>
							<alepo-core:message key="SEMI_ANNUALLY_ON"/>
							<select name="billDateSemiAnnually" id="billDateSemiAnnuallyId" onChange="javascript:onChangeCycleDate(this)" disabled="disabled"></select>
						</label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<input type="radio" name="cycleDuration" onClick="javascript:ShowBillingDate(this)" value="4" <%=(4==accountType.getCycleDuration())? "checked" : "" %>/>
					</alepo-core:div>
					<alepo-core:div class="row">
						<span style="display: none;" id="billDateSemiAnnuallyIdLabel"><i>Renewal month fixed as <b>Jan and Jul.</b></i></span>
                    </alepo-core:div>
				</alepo-core:div>
				<alepo-core:div dependson="billDateAnnuallyId" class="col-md-6 pb-2">
					<alepo-core:div class="row">		
						<label>
							<alepo-core:message key="ANNUALLY_ON"/>
							<select name="billDateAnnually" id="billDateAnnuallyId" onChange="javascript:onChangeCycleDate(this)" disabled="disabled"></select>
						</label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<input type="radio" name="cycleDuration" onClick="javascript:ShowBillingDate(this)" value="5" <%=(5==accountType.getCycleDuration())? "checked" : "" %>/>
					</alepo-core:div>
					<alepo-core:div class="row">
						<span style="display: none;" id="billDateAnnuallyIdLabel"><i>Renewal month fixed as <b>Jan.</b></i></span>
                    </alepo-core:div>
				</alepo-core:div>

				<alepo-core:div class="col-md-6 pb-2">
					<input type="hidden" id="cycleDate" name="cycleDate" value="<%=accountType.getCycleDate()%>" >
					<input type="hidden" id="billOnAnniversary" name="billOnAnniversary" value="<%=accountType.getBillOnAnniversary()%>">
					<input type="hidden" id="billingDateId" value="-1">
				</alepo-core:div>
				
			</div>
		</alepo-core:div>
		</alepo-core:div>
				
		</div>
</fieldset>