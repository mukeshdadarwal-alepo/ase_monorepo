
<%@ include file="../../init.jsp"%>






<%
	String subscriberId=request.getParameter("subscriberId");
	String strutsPath = "/ase/openPageOn360Action";
	
	actionURL.setParameter("CMD", "postCharge");
	actionURL.setParameter("ENTITY", Subscriber.class.getName());
	actionURL.setParameter("subscriberId",subscriberId);
	Map<String, String> currencySymbolMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "Constants");
    String currencySymbol = currencySymbolMap.get("CurrencySymbol");
 	
%>
<script type="text/javascript">
		var ChargeListMap = new Map();
		var charge=[];
		var index=0;
		<%
			
			List<ChargePolicy> ChargeList = ChargePolicyLocalServiceUtil.getChargePolicies(0, ChargePolicyLocalServiceUtil.getChargePoliciesCount());
			Map<String,String> ChargeListMap=new TreeMap<String,String>();
			for(ChargePolicy charge: ChargeList){
				   if(charge.getActive())	{	
				ChargeListMap.put(charge.getChargePolicyName(), charge.getChargePolicyName());
				TaxTypes taxtypes = TaxTypesLocalServiceUtil.getTaxTypes(Long.parseLong(String.valueOf(charge.getTaxPolicy())));
				
				%>	
							  charge[index]=new Array();
							  charge[index].push(<%=charge.getCharge()%>);
							  charge[index].push(<%=charge.getGlcode()%>);
							  charge[index].push(<%=taxtypes.getTaxOneRate()%>);
							  charge[index].push(<%=taxtypes.getTaxTwoRate()%>);
							  charge[index].push(<%=taxtypes.getTaxThreeRate()%>);
				ChargeListMap.set('<%=HtmlUtil.escape(charge.getChargePolicyName()) %>',index);
							index++;
			<%}}
			request.setAttribute("ChargeListMap", ChargeListMap);
		%>
		 jQuery(document).ready(function() {
			 makeAjaxSubmit('alepo-raiseotccharges-fm', true, true);
					console.log(charge);

				 document.getElementById("tax").innerHTML ='0&nbsp;<%=currencySymbol%>';	
				  document.getElementById("amount").innerHTML ='0&nbsp;<%=currencySymbol%>';
					 });
		function onSuccessExecute(data){
			$('#update-button').css('display','none');
		}	
	
		function CalculateCharge(){
					 var chargeType = $('#chargeType').val();
					 var index = ChargeListMap.get(chargeType);
					 var totalTax = (charge[index][0]*charge[index][2]/100 ) + (charge[index][0]*charge[index][3]/100 ) +(charge[index][0]*charge[index][4]/100 );	
					 $('#Glcode').val(charge[index][1]);
					 $('#charge').val(charge[index][0]);
					document.getElementById("tax").innerHTML = totalTax.toFixed(2)+'&nbsp;<%=currencySymbol%>';
					document.getElementById("amount").innerHTML = (Number(charge[index][0])+Number(totalTax)).toFixed(2)+'&nbsp;<%=currencySymbol%>';
		}
	
		function CalculateTax(){
					var chargeType = $('#chargeType').val();
					var index = ChargeListMap.get(chargeType);
					var amount =	$('#charge').val();
					if(amount >= 0 ){
					 var totalTax = (amount*charge[index][2]/100 ) + (amount*charge[index][3]/100 ) +(amount*charge[index][4]/100 );
					document.getElementById("tax").innerHTML = totalTax.toFixed(2)+'&nbsp;<%=currencySymbol%>';	
					document.getElementById("amount").innerHTML =(Number(amount)+Number(totalTax)).toFixed(2)+'&nbsp;<%=currencySymbol%>';	
			}
			else{
						CalculateCharge();				
					$('#chargeRow').append( '<font id="ErrorMessege" color="red">The charge must not be less than zero</font>');			        
					    setTimeout(function() {
        					$('#ErrorMessege').remove();
    						}, 3000);
					
			}
		}
			
</script>

<style>
#OTCform{
	margin:30px;
	margin-top:20px;
}
textarea{
	height:60px!important;
}
#charge{
	width:60px;
	height:20px;
}
</style>

<fieldset>
<div id="OTCform" >
<div class="card">
    <form id="alepo-raiseotccharges-fm" name="alepo-raiseotccharges-fm" action="<%=actionURL%>" method="POST">
        <input type="hidden" id="UserId" name="subscriberId" value="<%=subscriberId%>"/>
        <input type="hidden" id="Glcode" name="glcode" value=""/>
        <div class="alepo-card-body">
            <div class="row px-4 taglib-search-iterator">
                <alepo-core:div dependson="chargeName" class="col-md-6 pb-2">
                    <alepo-core:div class="row">
                        <alepo-core:span class="chargeName">
                            <label><alepo-core:message key="OTC_chargeType" dependson="chargeName" /><font color="red">*</font></label>
                        </alepo-core:span>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <alepo-core:select Onchange="CalculateCharge()" class="alepo-customtag-element required" name="ChargePolicyName" id="chargeType">
                            <option value="">--Select ChargeType--</option>
                            <c:forEach items="${ChargeListMap}" var="Charge">
                                <option value="${Charge.key}">${Charge.key}</option>
                            </c:forEach>
                        </alepo-core:select>
                    </alepo-core:div>
                </alepo-core:div>
                
                <alepo-core:div dependson="charge" class="col-md-6 pb-2">
                    <alepo-core:div class="row">
                        <alepo-core:span>
                            <label><alepo-core:message key="OTC_charge" dependson="charge" /><font color="red">*</font></label>
                        </alepo-core:span>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input id="charge" Onchange="CalculateTax()" type="textbox" class="required" name="Charge"></input>&nbsp;<%=currencySymbol%>
                    </alepo-core:div>
                </alepo-core:div>
                <span id="chargeRow"></span>

                <alepo-core:div dependson="otcTax" class="col-md-6 pb-2">
                    <alepo-core:div class="row">
                        <alepo-core:span>
                            <label><alepo-core:message key="OTC_Tax" dependson="otcTax" />&nbsp;&nbsp;</label>
                        </alepo-core:span>
                    </alepo-core:div>
                    <alepo-core:div class="row" id="tax">
                    </alepo-core:div>
                </alepo-core:div>
                
                <alepo-core:div dependson="otcAmount" class="col-md-6 pb-2">
                    <alepo-core:div class="row">
                        <alepo-core:span>
                            <label><alepo-core:message key="OTC_Total" dependson="otcAmount" />&nbsp;&nbsp;</label>
                        </alepo-core:span>
                    </alepo-core:div>
                    <alepo-core:div class="row" id="amount">
                    </alepo-core:div>
                </alepo-core:div>
                
                <alepo-core:div dependson="otcRemark" class="col-md-6 pb-2">
                    <alepo-core:div class="row">
                        <alepo-core:span>
                            <label><alepo-core:message key="OTC_Remark" dependson="OTCRemark" /><font color="red">*</font></label> 
                        </alepo-core:span>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <textarea id="chargeRemark" name="Remarks" class="required" maxchars="750"></textarea>
                    </alepo-core:div>
                </alepo-core:div>
            </div>
        </div>
        <br>
        <hr>
        <br>
        <div class="actions alepo-card-footer p-3 mx-2"> 
            <input id="update-button" type="submit" value="<liferay-ui:message key="APPLY_OTC_CHARGE"/>">
            <input type="button" class="cancel-button" onclick="Liferay.Popup.close(this);" value="<liferay-ui:message key="CANCEL"/>" />
        </div>
    </form>
</div>
</div>
</fieldset>