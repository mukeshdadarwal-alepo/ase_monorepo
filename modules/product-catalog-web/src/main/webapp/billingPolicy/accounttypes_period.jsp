<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="java.util.Iterator"/>
<jsp:directive.page import="java.util.Map"/>
<jsp:directive.page import="com.alepo.product.ase.service.PlanLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.Plan"/>
<jsp:directive.page import="com.alepo.product.ase.service.AccountsSwitchFeesLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.AccountsSwitchFees"/>
<jsp:directive.page import="com.alepo.product.ase.model.BillingPolicy"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"/>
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
	<table class="taglib-search-iterator" >
	<alepo-core:tr>
		<alepo-core:td valign="top" width="36%">
		<table>
			<input type="hidden" id="checkForCyclesBeforeInvoicing"  name="cyclesBeforeInvoicing" value="1"></input>
			<!--<alepo-core:tr dependson="cyclesBeforeInvoicing">
				<alepo-core:td><label><alepo-core:message key="CYCLESBEFOREINVOICING" /></label></alepo-core:td>
				<alepo-core:td><alepo-core:input type="text" maxchars="6"   id="checkForCyclesBeforeInvoicing"  min="1" name="cyclesBeforeInvoicing" class="digits"   value="<=accountType.getCyclesBeforeInvoicing()%>"></alepo-core:input>
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="billingActionId"> 
				<alepo-core:td>
				<label>
					<alepo-core:message key="THEN"/>
				</label>
				</alepo-core:td>
				<alepo-core:td>
				<select name="billingAction" class=""  id="billingActionId" onchange="javascript:ShowNewAccountType();">
				<option value="0" <=0==accountType.getBillingAction()? "selected" : "" %> >Renew</option>
				<option value="1" <=1==accountType.getBillingAction()? "selected" : "" %> >Expire</option>
				<option value="2" <=2==accountType.getBillingAction()? "selected" : "" %> >Switch Product</option>
				</select>
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>
				<alepo-core:td>
				</alepo-core:td>
				<alepo-core:td valign="top" colspan="2" ><label><alep-core:message key="NEW_ACCOUNT_INDEX_ACCOUNT"/></label>		
					<alepo-core:select name="newAccountIndex"  class=""  id="newAccountIndexId"  >
					<option value="0" <=0==accountType.getNewAccountIndex()? "selected" : "" %>>None</option>
				<   List<Long> destAccountIndexList=new ArrayList<Long>();						
					 List<Object> accountsSwitchFeesList= AccountsSwitchFeesLocalServiceUtil.dynamicQuery(DynamicQueryFactoryUtil.forClass(AccountsSwitchFees.class).
					add(PropertyFactoryUtil.forName("adminPeriodEnd").eq(true)).setProjection(ProjectionFactoryUtil.distinct(ProjectionFactoryUtil.property("destAccountIndex"))));
					  System.out.println("accountsSwitchFeesList------------"+accountsSwitchFeesList);	
					 for(Object rowObj : accountsSwitchFeesList)
					 {
					 	int index=(Integer) rowObj;
					 	destAccountIndexList.add(new Long(index));
					 }
					 System.out.println("destAccountIndexList----------------"+destAccountIndexList);
					 DynamicQuery dq=null;
					 if(destAccountIndexList.size()>0) {
					 	if(destAccountIndexList.contains((long)0)){
					 		dq = DynamicQueryFactoryUtil.forClass(Plan.class).setProjection(ProjectionFactoryUtil.projectionList().add(ProjectionFactoryUtil.property("planIndex")).add(ProjectionFactoryUtil.property("planName")));
					 	}else{
					 		dq = DynamicQueryFactoryUtil.forClass(Plan.class).
							  add(PropertyFactoryUtil.forName("planIndex").in(destAccountIndexList)).setProjection(ProjectionFactoryUtil.projectionList(). add(ProjectionFactoryUtil.property("planIndex")).add(ProjectionFactoryUtil.property("planName")));
					 	}
					  
					  List<Object> autoRegAccountList= PlanLocalServiceUtil.dynamicQuery(dq);
					 System.out.println("autoRegAccountList------------"+autoRegAccountList+"---"+autoRegAccountList.size());
					 if(autoRegAccountList.size()!=0){
					  for(Object rowObj : autoRegAccountList)
					 {
					     System.out.println("printing onject");
					    Object[] rowObj1=(Object[])rowObj;
					 	Long index=(Long) rowObj1[0];
					    String accountName=(String) rowObj1[1];
					 
				 %>
				 	<option value="<=index.intValue() %>" <=index.intValue()==accountType.getNewAccountIndex()? "selected" : "" %> ><=accountName %></option>
				 <} }} %>
					</alepo-core:select>
				</alepo-core:td>
			</alepo-core:tr>-->
	     	<alepo-core:tr dependson="isPrepaid">
				<alepo-core:td >
				<label><alepo-core:message key="ISPREPAID"/></label>
				</alepo-core:td>
				<alepo-core:td>
				<alepo-core:check  id="isPrepaid" dependson="isPrepaid"  checked="${accountType.isPrepaid eq true}" name="isPrepaid" />
				</alepo-core:td>
			</alepo-core:tr>	
			<alepo-core:tr> 
				<span  id="cyclicandbonuses">
					<alepo-core:tr dependson="isBillInAdvance">
						<alepo-core:td>
						<label><alepo-core:message key="billingPolicies_isBillInAdvance"/></label>
						</alepo-core:td>
						<alepo-core:td>
						<alepo-core:check  id="isBillInAdvance" dependson="isBillInAdvance"  checked="${accountType.isBillInAdvance eq true}" name="isBillInAdvance" />
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr dependson="prorateFirstPeriod">
						<alepo-core:td>
						<label><alepo-core:message key="PRORATE_FIRST_PERIOD"/></label>
						</alepo-core:td>
						<alepo-core:td>
						<alepo-core:check  id="prorateFirstPeriod" dependson="prorateFirstPeriod"  checked="${accountType.prorateFirstPeriod eq true}" name="prorateFirstPeriod" />
						</alepo-core:td>
					</alepo-core:tr>
				</span>
			</alepo-core:tr>
</table>
</alepo-core:td>
		<alepo-core:td valign="top" width="64%">		
			<table class="check">
				<alepo-core:tr><alepo-core:td colspan="2"><label><u><alepo-core:message key="billingPolicies_cycleDuration" /></u></label> </alepo-core:td></alepo-core:tr>	
				<alepo-core:tr dependson="billNoCycleId">
					<alepo-core:td align="left">
					<label><alepo-core:message key="NO_CYCLE"/></label>
					</alepo-core:td>
					<alepo-core:td>
					<input type="radio" id="billNoCycleId" name="cycleDuration" class=""  value="0"  onClick="javascript:ShowBillingDate(this)" <%=(0==accountType.getCycleDuration())? "checked" : "" %>/>
					</alepo-core:td>
				</alepo-core:tr>	
				<alepo-core:tr dependson="accountPeriodDaily">
					<alepo-core:td align="left">
						<label><alepo-core:message key="DAILY"/></label>	
					</alepo-core:td>
					<alepo-core:td>
						<input type="radio" id="accountPeriodDaily" name="cycleDuration" class=""  value="1" onClick="javascript:ShowBillingDate(this)" <%=(1==accountType.getCycleDuration())? "checked" : "" %>/>
					</alepo-core:td>
				</alepo-core:tr>	
				<alepo-core:tr dependson="billDateWeeklyId">
					<alepo-core:td>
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
					</alepo-core:td>
					<alepo-core:td>
					<input type="radio" name="cycleDuration" value="2" onClick="javascript:ShowBillingDate(this)" <%=(2==accountType.getCycleDuration())? "checked" : "" %>/>	
					</alepo-core:td>
				</alepo-core:tr>	
				<alepo-core:tr dependson="billDateMonthlyId">
					<alepo-core:td>
						<label>
							<alepo-core:message key="MONTHLY_ON"/>
							<select name="billDateMonthly" id="billDateMonthlyId" onChange="javascript:onChangeCycleDate(this)" disabled="disabled"></select>
						</label>
					</alepo-core:td>
					<alepo-core:td>
						<input type="radio" name="cycleDuration" onClick="javascript:ShowBillingDate(this)" value="3" <%=(3==accountType.getCycleDuration())? "checked" : "" %>/>
					</alepo-core:td>				
				</alepo-core:tr>	
				<alepo-core:tr dependson="billDateQuarterlyId">
					<alepo-core:td>
						<label>
							<alepo-core:message key="QUARTERLY_ON"/>
							<select name="billDateQuarterly" id="billDateQuarterlyId" onChange="javascript:onChangeCycleDate(this)" disabled="disabled"></select>
						</label>					
					</alepo-core:td>
					<alepo-core:td>
						<input type="radio" name="cycleDuration" onClick="javascript:ShowBillingDate(this)" value="6" <%=(6==accountType.getCycleDuration())? "checked" : "" %>/>
					</alepo-core:td>
					<alepo-core:td>
						<span style="display: none;" id="billDateQuarterlyIdLabel"><i>Renewal month fixed as first month of the quarter: <b>Jan, Apr, Jul and Oct.</b></i></span>
                    </alepo-core:td>
				</alepo-core:tr>				
				<alepo-core:tr dependson="billDateSemiAnnuallyId">
					<alepo-core:td>
						<label>
							<alepo-core:message key="SEMI_ANNUALLY_ON"/>
							<select name="billDateSemiAnnually" id="billDateSemiAnnuallyId" onChange="javascript:onChangeCycleDate(this)" disabled="disabled"></select>
						</label>
					</alepo-core:td>
					<alepo-core:td>
						<input type="radio" name="cycleDuration" onClick="javascript:ShowBillingDate(this)" value="4" <%=(4==accountType.getCycleDuration())? "checked" : "" %>/>
					</alepo-core:td>
					<alepo-core:td>
						<span style="display: none;" id="billDateSemiAnnuallyIdLabel"><i>Renewal month fixed as <b>Jan and Jul.</b></i></span>
                    </alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr dependson="billDateAnnuallyId">
					<alepo-core:td>		
						<label>
							<alepo-core:message key="ANNUALLY_ON"/>
							<select name="billDateAnnually" id="billDateAnnuallyId" onChange="javascript:onChangeCycleDate(this)" disabled="disabled"></select>
						</label>
					</alepo-core:td>
					<alepo-core:td>
						<input type="radio" name="cycleDuration" onClick="javascript:ShowBillingDate(this)" value="5" <%=(5==accountType.getCycleDuration())? "checked" : "" %>/>
					</alepo-core:td>
					<alepo-core:td>
						<span style="display: none;" id="billDateAnnuallyIdLabel"><i>Renewal month fixed as <b>Jan.</b></i></span>
                    </alepo-core:td>
				</alepo-core:tr>

				<alepo-core:tr>
					<input type="hidden" id="cycleDate" name="cycleDate" value="<%=accountType.getCycleDate()%>" >
					<input type="hidden" id="billOnAnniversary" name="billOnAnniversary" value="<%=accountType.getBillOnAnniversary()%>">
					<input type="hidden" id="billingDateId" value="-1">
				</alepo-core:tr>
				
			</table>
		</alepo-core:td>
		</alepo-core:tr>
				
		</table>
</fieldset>