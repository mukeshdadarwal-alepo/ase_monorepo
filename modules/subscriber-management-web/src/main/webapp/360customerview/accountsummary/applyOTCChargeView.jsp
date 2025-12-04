<%@ include file="../../init.jsp"%>

<%
 String subscriberId=request.getParameter("subscriberId");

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
      document.getElementById("tax").innerHTML ='<%=currencySymbol%>&nbsp;0';
      document.getElementById("amount").innerHTML ='<%=currencySymbol%>&nbsp;0';
     
      $("#alepo-raiseotccharges-fm").on("submit", function() {
          if ($("#charge").hasClass("error") || $("#charge-error").is(":visible")) {
              $("#charge-error").addClass("mr-8");
          }
      });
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
     document.getElementById("tax").innerHTML = '<%=currencySymbol%>&nbsp;'+totalTax.toFixed(2);
     document.getElementById("amount").innerHTML ='<%=currencySymbol%>&nbsp;'+ (Number(charge[index][0])+Number(totalTax)).toFixed(2);
  }

  function CalculateTax(){
     var chargeType = $('#chargeType').val();
     var index = ChargeListMap.get(chargeType);
     var amount =	$('#charge').val();
     if(amount >= 0 ){
      var totalTax = (amount*charge[index][2]/100 ) + (amount*charge[index][3]/100 ) +(amount*charge[index][4]/100 );
     document.getElementById("tax").innerHTML = '<%=currencySymbol%>&nbsp;'+totalTax.toFixed(2);
     document.getElementById("amount").innerHTML ='<%=currencySymbol%>&nbsp;'+(Number(amount)+Number(totalTax)).toFixed(2);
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

<div id="OTCform">
<div class="container-fluid">
    <form id="alepo-raiseotccharges-fm" name="alepo-raiseotccharges-fm" action="<%=actionURL%>" method="POST">
        <input type="hidden" id="UserId" name="subscriberId" value="<%=subscriberId%>"/>
        <input type="hidden" id="Glcode" name="glcode" value=""/>
            <div class="row px-4 taglib-search-iterator">
                <alepo-core:div dependson="chargeName" class="col-12 col-sm-6 pb-2 px-4">
                    <alepo-core:div class="row">
                        <alepo-core:span class="chargeName">
                            <label><alepo-core:message key="OTC_chargeType" dependson="chargeName" /><font color="red">*</font></label>
                        </alepo-core:span>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <alepo-core:select Onchange="CalculateCharge()" class="w-100 alepo-customtag-element required" name="ChargePolicyName" id="chargeType">
                            <option value="">--Select ChargeType--</option>
                            <c:forEach items="${ChargeListMap}" var="Charge">
                                <option value="${Charge.key}">${Charge.key}</option>
                            </c:forEach>
                        </alepo-core:select>
                    </alepo-core:div>
                </alepo-core:div>

                <alepo-core:div dependson="charge" class="col-12 col-sm-6 pb-2 px-4">
                    <alepo-core:div class="row">
                        <alepo-core:span>
                            <label><alepo-core:message key="OTC_charge" dependson="charge" /><font color="red">*</font></label>
                        </alepo-core:span>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                     <div class="input-group w-100">
                           <div class="input-group-prepend">
                             <span class="input-group-text input-group-left"><%=currencySymbol%></span>
                           </div>
                           <input id="charge" Onchange="CalculateTax()" type="text" class="form-control required prepend-left" name="Charge">
                     </div>
                    </alepo-core:div>
                </alepo-core:div>
                <div id="chargeRow" class="col-12 px-4"></div>

                <alepo-core:div dependson="otcTax" class="col-12 col-sm-6 pb-2 px-4">
                    <alepo-core:div class="row">
                        <alepo-core:span class="col-6 col-md-4 px-0">
                            <label><alepo-core:message key="OTC_Tax" dependson="otcTax" />&nbsp;&nbsp;</label>
                        </alepo-core:span>
                        <alepo-core:div class="col-6" id="tax">
                        </alepo-core:div>
                    </alepo-core:div>
                </alepo-core:div>

                <alepo-core:div dependson="otcAmount" class="col-12 col-sm-6 pb-2 px-4">
                    <alepo-core:div class="row">
                        <alepo-core:span class="col-6 col-md-4 px-0">
                            <label><alepo-core:message key="OTC_Total" dependson="otcAmount" />&nbsp;&nbsp;</label>
                        </alepo-core:span>
                        <alepo-core:div class="col-6" id="amount">
                        </alepo-core:div>
                    </alepo-core:div>
                </alepo-core:div>

                <alepo-core:div dependson="otcRemark" class="col-12 pb-2 px-4">
                    <alepo-core:div class="row">
                        <alepo-core:span>
                            <label><alepo-core:message key="OTC_Remark" dependson="OTCRemark" /><font color="red">*</font></label>
                        </alepo-core:span>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <div class="col-12 px-0">
                            <textarea id="chargeRemark" name="Remarks" class="required w-100" maxchars="750"></textarea>
                        </div>
                    </alepo-core:div>
                </alepo-core:div>
            </div>

        <div class="actions alepo-card-footer px-4 mx-2 d-flex flex-wrap">
            <button id="update-button" type="submit" class="btn btn-primary me-2 mb-2" iconClass="fa-solid fa-circle-check btn-icon">
                <liferay-ui:message key="APPLY_OTC_CHARGE"/>
            </button>
            <button type="button" class="btn btn-outline-secondary mb-2 cancel-button" onclick="Liferay.Popup.close(this);">
                <i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
            </button>
        </div>
    </form>
</div>
</div>