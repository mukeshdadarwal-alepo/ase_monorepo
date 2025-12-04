<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.alepo.se.crm.inventory.model.InventoryType"%>
<%@page import="com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.util.ParamUtil"%>
<%@page import="com.alepo.se.crm.inventory.service.SalesOrderDetailLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.inventory.service.SalesOrderLocalServiceUtil"%>
<%@page import="java.util.Arrays"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.inventory.model.SalesOrderDetail"%>
<%@page import="java.util.List"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException"%>
<%@page import="java.text.NumberFormat"%>
<%@page import="com.alepo.se.taglib.util.LiferayExtensionHelper"%>
<%@page import="com.liferay.portal.kernel.language.LanguageUtil"%>
<%@page import="java.util.Locale"%>
<%@page import="com.alepo.se.administrator.utils.CommonUtils"%>


            <%

	Long orderIndex=0L;
	boolean isFreshOrder=true;
	boolean isMandatory = false;
	List<SalesOrderDetail> orderDetailList=new ArrayList<SalesOrderDetail>();
	String mandatoryInventories = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "InventorySaleMandatoryMSISDN");
	List<String> mandatoryInventoryList = Arrays.asList(mandatoryInventories.split(","));
	try{
		orderIndex=SalesOrderLocalServiceUtil.getUnDispatchedOrderByAffiliateAndSystemUser(LiferayExtensionHelper.getLoggedInAffiliateIndex(), LiferayExtensionHelper.getLoggedInUserId()).getSalesOrderIndex();
		orderDetailList =  SalesOrderDetailLocalServiceUtil.getSalesOrderDetailBySalesOrderIndex(orderIndex);
		isFreshOrder=false;
	}catch(NoSuchSalesOrderException e){
		orderIndex=ParamUtil.getLong(request, "orderIndex");
		orderDetailList =  SalesOrderDetailLocalServiceUtil.getSalesOrderDetailBySalesOrderIndex(orderIndex);
	    isFreshOrder=true;
	}
	
	String currencyName = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "CurrencySymbol");
	String currencyFormat = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "currencyFormat");
	NumberFormat nFormat=new DecimalFormat(currencyFormat);
	double itemTotal=0;
	double discountTotal=0;
	double discountItemTotal=0;
	double taxTotal=0;
	double orderTotal=0;
	double taxExclusiveAmount = 0;
	
	Locale locale_ = CommonUtils.getUserLocale();
%>
                <script>


                    jQuery(document).ready(function() {
                        var decimalPlaces=("<%=currencyFormat%>".match(new RegExp("0", "g")) || []).length;
                        console.log('decimalPlaces :',decimalPlaces);
                        $('#responselabel').remove();
                        $('.makePayment').css('display','none');
                        $('.modalClose').click(function(){
                            hideModal();
                        });
                        // by default display:none
                        $("[type=checkbox]").attr("disabled", true);
                        $('#paymentMethodCash').attr("disabled", false);
                        $('#PaymentsCheque').css('display','none');
                        $('#PaymentsCredit').css('display','none');
                        $('#PaymentsDebit').css('display','none');
                        var remainingAmount='0';
                        var totalAmount=parseFloat($("#total").val());
                        $('.responseModalClose').click(function(){
                            hideResponseModal();
                        });
                        $('#paymentMethodCash').change(function() {
                            if(!$(this).is(":checked"))
                            {
                                $('#PaymentsCash').css('display','none');
                                var setZero=0;
                                $('#CashGiven').val(setZero.toFixed(decimalPlaces));
                            }
                            else
                            {
                                $('#PaymentsCash').css('display','block');
                                $('#CashGiven').val(setZero.toFixed(decimalPlaces));
                            }
                            calculateRemainingAmount();
                        });
                        $('#paymentMethodCheque').change(function() {
                            if(!$(this).is(":checked"))
                            {
                                $('#PaymentsCheque').css('display','none');
                                $('#ChequeAmount').val(0);
                                $("#ChequeNumber").val('');
                            }
                            else
                            {
                                $('#PaymentsCheque').css('display','block');
                                var setZero=0;
                                $('#ChequeAmount').val(setZero.toFixed(decimalPlaces));
                            }
                            calculateRemainingAmount();
                        });

                        $('#paymentMethodCredit').change(function() {
                            if(!$(this).is(":checked"))
                            {
                                $('#PaymentsCredit').css('display','none');
                                $('#CreditAmount').val(0);
                                $("#CreditNumber").val('');
                            }
                            else
                            {
                                $('#PaymentsCredit').css('display','block');
                                var setZero=0;
                                $('#CreditAmount').val(setZero.toFixed(decimalPlaces));
                            }
                            calculateRemainingAmount();
                        });

                        $('#paymentMethodDebit').change(function() {
                            if(!$(this).is(":checked"))
                            {
                                $('#PaymentsDebit').css('display','none');
                                $('#DebitAmount').val(0);
                                $("#DebitNumber").val('');
                            }
                            else
                            {
                                $('#PaymentsDebit').css('display','block');
                                var setZero=0;
                                $('#DebitAmount').val(setZero.toFixed(decimalPlaces));
                            }
                            calculateRemainingAmount();
                        });

                        $('#ChequeAmount').change(function(){
                            $(".error1").remove();
                            calculateRemainingAmount();
                        })
                        $('#CreditAmount').change(function(){
                            $(".error1").remove();
                            calculateRemainingAmount();
                        })
                        $('#DebitAmount').change(function(){
                            $(".error1").remove();
                            calculateRemainingAmount();
                        })
                        $('#CashGiven').change(function() {
                            $("#amt").remove();
                            $(".error1").remove();
                            calculateRemainingAmount();
                        });
                    });

                    function calculateRemainingAmount() {
                        var decimalPlaces = ("<%=currencyFormat%>".match(new RegExp("0", "g")) || []).length;
                        var setZero = 0;
                        var totalAmt = parseFloat($("#total").val());
                        var returnAmt = parseFloat($("#CashReturn").val());
                        var chashAmt =  parseFloat($("#CashGiven").val());
                        var chqAmt = parseFloat($("#ChequeAmount").val());
                        var debitAmt= parseFloat($("#DebitAmount").val());
                        var credtAmt= parseFloat($("#CreditAmount").val());
                        console.log("Amount ",totalAmt,returnAmt,chashAmt,chqAmt,debitAmt,credtAmt);
                        var  remainingAmt=parseFloat(totalAmt-((chashAmt+chqAmt+debitAmt+credtAmt)));
                        //console.log("remainingAmt:::",remainingAmt);
                        if(remainingAmt<=0){
                            var returnAmount=-remainingAmt;
                            if(returnAmount>=chashAmt)
                            {
                                returnAmount = chashAmt;
                            }
                            $("#CashReturn").val(returnAmount);
                            $("#return").html('<span >'+'<%=currencyName%>'+returnAmount.toFixed(decimalPlaces)+'</span>');
                            remainingAmt=0;
                            $("[type=checkbox]").attr("disabled", true);
                        }
                        else
                        {
                            $("#CashReturn").val(0);
                            $("#return").html('<span >'+'<%=currencyName%>'+0+'</span>');
                            $("[type=checkbox]").attr("disabled", false);
                        }
                        $("#remainingAmount").html(remainingAmt.toFixed(decimalPlaces)+'');
                    }
                </script>
                <input type="hidden" value="<%=orderIndex %>" id="orderIndex" name="orderIndex"/>
                <div style="margin: 1px;">
                    <div class="panel cart">
                        <div  class="panel-title card-header">
                            <%=LanguageUtil.get(locale_, "CART") %>
                        </div>
                        <div  class="panel-body " >
                            <%if(orderIndex!=0){%>
                                <div class='row'  >
                                    <div class="col-lg-5 col-md-5 col-xs-5 nowrap">
                                        <label><%=LanguageUtil.get(locale_, "ORDER_NO") %>:</label>
                                    </div>
                                    <div class="col-lg-5 col-md-5 col-xs-5 nowrap">
                                        &nbsp;<span><%=orderIndex %></span>
                                    </div>
                                    <div class="col-lg-2 col-md-2 col-xs-3 nowrap">
                                        <button class="btn btn-outline-primary " id="discardorderbutton" onclick="return discardOrder('<%=orderIndex %>');"><i class="fa-solid fa-trash"></i></button>
                                    </div>
                                </div>
                                <div class='row topdetail'>
                                    &nbsp;
                                </div>
                                <%} %>
                                    <%if(orderDetailList.size()>0){%>
                                        <div class='row' >
                                            <div class='col-lg-4 col-md-4 col-xs-4 nowrap '><label><%=LanguageUtil.get(locale_, "SERIAL_NO") %></label></div>
                                            <div class='col-lg-4 col-md-4 col-xs-4 nowrap '><label><%=LanguageUtil.get(locale_, "DETAILS") %></label></div>
                                            <div class='col-lg-3 col-md-3 col-xs-3 nowrap '><label><%=LanguageUtil.get(locale_, "PRICE") %></label></div>
                                        </div>
                                        <%}else{%>
                                            <div class='row' >
                                                <div class='col-lg-12 col-md-12 col-xs-12 nowrap '><label class="cartEmpty">Cart Is Empty</label></div>
                                            </div>
                                            <%} %>
                                                <%
				double percentageDiscount = 0;
				for(SalesOrderDetail salesOrderDetail : orderDetailList){
				    itemTotal=salesOrderDetail.getCost();
					taxExclusiveAmount  = salesOrderDetail.getTaxExclusiveAmount();
				    percentageDiscount=(taxExclusiveAmount*salesOrderDetail.getDiscountPercent()/100);
					discountItemTotal = percentageDiscount + salesOrderDetail.getDiscountFlat();
					discountTotal = discountItemTotal > taxExclusiveAmount ? taxExclusiveAmount : discountItemTotal ;
					 InventoryType inventoryType = InventoryTypeLocalServiceUtil.getInventoryType(salesOrderDetail.getInventoryTypeIndex());
					taxExclusiveAmount = taxExclusiveAmount - discountTotal;
					taxTotal = (taxExclusiveAmount*salesOrderDetail.getTaxPercent()/100);
					orderTotal = taxTotal + taxExclusiveAmount + orderTotal ;
					%>
                                                    <div class='' id="item_<%=salesOrderDetail.getSalesOrderDetailIndex() %>">
                                                        <div class='row topdetail'>
                                                            <input type="hidden" name="salesOrderDetailIndex" value="<%=salesOrderDetail.getSalesOrderDetailIndex() %>">
                                                        </div>
                                                        <div class='row detail' id="<%=salesOrderDetail.getSalesOrderDetailIndex() %>">
                                                            <div class='col-lg-4 col-md-4 col-xs-4 nowrap'>
                                                                <%if(StringUtils.isEmpty(salesOrderDetail.getSerialNumber())){%>
                                                                    <input class="serialNumber" name="serialNumber" type="text" size="8" value="<%=salesOrderDetail.getSerialNumber() %>" />
                                                                    <%}else{%>
                                                                        <label><%=salesOrderDetail.getSerialNumber() %></label>
                                                                        <input class="serialNumber" name="serialNumber" type="hidden" value="<%=salesOrderDetail.getSerialNumber() %>" />
                                                                        <%} %>

                                                            </div>
                                                            <div class='col-lg-4 col-md-4 col-xs-4 nowrap '>
                                                                <%=salesOrderDetail.getInventoryTypeName() %>
                                                            </div>
                                                            <div class='col-lg-3 col-md-3 col-xs-3 nowrap'>
                                                                <%=currencyName%>
                                                                    <%=nFormat.format(itemTotal) %>
                                                            </div>
                                                            <div class='col-lg-1 col-md-1 col-xs-1 nowrap'> <i class="fa fa-minus-circle" aria-hidden="true" onclick="return removeItemFromOrder('<%=salesOrderDetail.getSalesOrderIndex() %>','<%=salesOrderDetail.getSalesOrderDetailIndex() %>','<%=orderDetailList.size()%>')"></i>                                                                </div>
                                                        </div>
                                                        <%if(salesOrderDetail.getTaxExclusiveAmount() != itemTotal){%>
                                                            <div class='row detail'>
                                                                <div class='col-lg-6 col-md-6 col-xs-6 nowrap  '><%=LanguageUtil.get(locale_, "TAX_EXCLUSIVE_AMOUNT") %></div>
                                                                <div class='col-lg-3 col-md-3 col-xs-3 nowrap'>
                                                                    <%=currencyName%>
                                                                        <%=nFormat.format(salesOrderDetail.getTaxExclusiveAmount()) %>
                                                                </div>
                                                            </div>
                                                            <%}%>
                                                            <%if(inventoryType.getSubcategory() == 5){%>
                                                            	 <div class='row detail'>
                                                                    <div class='col-lg-6 col-md-6 col-xs-6 nowrap  '><%=LanguageUtil.get(locale_, "QUANTITY") %> : </div>
                                                                    <div class='col-lg-3 col-md-3 col-xs-3 nowrap'>
                                                                        <%=salesOrderDetail.getQuantity()%>
                                                                    </div>
                                                                </div>
                                                            <%}%>
                                                                <div class='row detail'>
                                                                    <div class='col-lg-6 col-md-6 col-xs-6 nowrap  '><%=LanguageUtil.get(locale_, "DISCOUNT") %>
                                                                        <%=salesOrderDetail.getDiscountPercent() %>%</div>
                                                                    <div class='col-lg-3 col-md-3 col-xs-3 nowrap'>
                                                                        <%=currencyName%>
                                                                            <%=nFormat.format(percentageDiscount) %>
                                                                    </div>
                                                                </div>
                                                                <div class='row detail'>
                                                                    <div class='col-lg-6 col-md-6 col-xs-6 nowrap  '><%=LanguageUtil.get(locale_, "DISCOUNT_FLAT") %></div>
                                                                    <div class='col-lg-3 col-md-3 col-xs-3 nowrap  '>
                                                                        <%=currencyName%>
                                                                            <%=nFormat.format(salesOrderDetail.getDiscountFlat()) %>
                                                                    </div>
                                                                </div>
                                                                <div class='row detail'>
                                                                    <div class='col-lg-6 col-md-6 col-xs-6 nowrap  '><%=LanguageUtil.get(locale_, "DISCOUNT_TOTAL") %></div>
                                                                    <div class='col-lg-3 col-md-3 col-xs-3 nowrap  '>
                                                                        <%=currencyName%>
                                                                            <%=nFormat.format(discountItemTotal) %>
                                                                    </div>
                                                                </div>
                                                                <div class='row detail'>
                                                                    <div class='col-lg-6 col-md-6 col-xs-6 nowrap '>
                                                                        <%=salesOrderDetail.getTaxPercent() %><%=LanguageUtil.get(locale_, "PERCENT_TAX") %></label>
                                                                    </div>
                                                                    <div class='col-lg-3 col-md-3 col-xs-3 nowrap'>
                                                                        <%=currencyName%>
                                                                            <%=nFormat.format(taxTotal) %>
                                                                    </div>
                                                                </div>
                                                    </div>
                                                    <%}%>
                        </div>
                        <div class="panel-footer">
                            <%if(orderDetailList.size()==0){%>
                                <div class="row nowrap ">
                                    <div class="col-lg-12 col-md-12 col-xs-12 nowrap">
                                        <label style="margin-top: 6px;"> &nbsp;</label>
                                    </div>
                                </div>
                                <%}else{%>
                                    <div class="row nowrap ">
                                        <div class="col-lg-6 col-md-6 col-xs-6 nowrap">
                                            <label style="margin-top: 6px;" class="selectpaymentdiv"><%=LanguageUtil.get(locale_, "TOTAL") %> :<span id="carttotal"><%=currencyName%><%=nFormat.format(orderTotal) %></span></label>
                                        </div>
                                        <div class="col-lg-6 col-md-6 col-xs-6 pl-1 nowrap">
                                            <button class="btn btn-primary selectpaymentdiv" id="selectpaymentbtn" onclick="return goToPayment();"><span class="mx-2"><%=LanguageUtil.get(locale_, "CONTINUE") %></span></button>
                                        </div>

                                    </div>
                                    <%}%>

                        </div>
                    </div>

                    <div class="panel makePayment">
                        <div class="panel-title card-header">
                            <%=LanguageUtil.get(locale_, "MAKE_PAYMENT") %>
                        </div>
                        <div class="panel-body">
                            <div class="row nowrap">
                                <div class="col-lg-6 col-md-6 col-xs-6 nowrap">
                                    <label><%=LanguageUtil.get(locale_, "TOTAL") %></label>
                                </div>
                                <div class="col-lg-3 col-md-3 col-xs-3 nowrap">
                                    <%=currencyName%><span><%=nFormat.format(orderTotal) %></span>
                                </div>
                            </div>
                            <div class="row nowrap">
                                <div class="col-lg-6 col-md-6 col-xs-6 nowrap">
                                    <label><%=LanguageUtil.get(locale_, "REMAINING_AMOUNT") %></label>
                                </div>
                                <div class="col-lg-3 col-md-3 col-xs-3 nowrap">
                                    <div>
                                        <%=currencyName%><span id="remainingAmount">0</span></div>
                                </div>
                            </div>


                            <div class='row'>
                                <div class='col-lg-12 col-md-12 col-xs-12 py-2 nowrap'><h5><%=LanguageUtil.get(locale_, "PAYMENT_OPTIONS") %></h5> </div>
                            </div>
                            <div class='row'>
                                <div class='col-lg-12 col-md-12 col-xs-12 py-2 nowrap'><span class="paymentMethod-radio"><input type="checkbox" id="paymentMethodCash" name="paymentMethodCash" value="0" checked> <%=LanguageUtil.get(locale_, "CASH") %></span> </div>
                                <div id='PaymentsCash'>
                                    <div class="row ">
                                        <div class="col-lg-6 col-md-6 col-xs-6 pl-5 nowrap pt-1">
                                            <%=LanguageUtil.get(locale_, "AMOUNT_PAID") %>
                                        </div>
                                        <div class="col-lg-6 col-md-6 col-xs-6 nowrap">
                                            <span><%=currencyName%></span><input class="textbox form-control disp-inline number width-80" type="text" name="CashGiven" id="CashGiven" value="<%=nFormat.format(orderTotal) %>">
                                            <input class="textbox" type="hidden" name="CashReturn" id="CashReturn" value="0">
                                            <input class="textbox" type="hidden" name="total" id="total" value="<%=orderTotal %>">

                                        </div>
                                    </div>
                                    <div class="row">
                                        <div class="col-lg-6 col-md-6 col-xs-6 pl-5 nowrap pt-1">
                                            <%=LanguageUtil.get(locale_, "CHANGE_RETURN") %>:
                                        </div>
                                        <div class="col-lg-6 col-md-6 col-xs-6 nowrap">
                                            <div id="return">
                                                <div id="amt" class="row pt-1">
                                                    <%=currencyName%><div class="px-2">0</div></div>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <div class='row topdetail'>
                            </div>
                            <div class='row'>
                                <div class='col-lg-12 col-md-12 col-xs-12 nowrap py-2'><span class="paymentMethod-radio"><input type="checkbox" id="paymentMethodCheque" name="paymentMethodCheque" value="4"> <%=LanguageUtil.get(locale_, "CHEQUE") %></span> </div>
                                <div id='PaymentsCheque'>
                                    <div class="row ">
                                        <div class="col-lg-6 col-md-6 col-xs-6 nowrap pl-5 pt-1">
                                            <%=LanguageUtil.get(locale_, "AMOUNT_PAID") %>:
                                        </div>
                                        <div class="col-lg-6 col-md-6 col-xs-6 nowrap">
                                            <span><%=currencyName%></span><input class="textbox form-control disp-inline width-80 number" type="text" name="ChequeAmount" id="ChequeAmount" value="0">
                                        </div>
                                    </div>
                                    <div class="row">
                                        <div class="col-lg-6 col-md-6 col-xs-6 nowrap pl-5">
                                            <%=LanguageUtil.get(locale_, "CHEQUE_NUMBER") %>:
                                        </div>
                                        <div class="col-lg-6 col-md-6 col-xs-6 nowrap">
                                            <div id="ChequeNumberDiv"><input class="textbox form-control disp-inline width-80 number" style="margin-left: 13px;" type="text" name="ChequeNumber" id="ChequeNumber"></div>
                                        </div>
                                    </div>
                                </div>

                            </div>
                            <div class='row topdetail'>
                            </div>
                            <div class='row'>
                                <div class='col-lg-12 col-md-12 col-xs-12 nowrap py-2'><span class="paymentMethod-radio"><input type="checkbox" id="paymentMethodCredit" name="paymentMethodCredit" value="1"> <%=LanguageUtil.get(locale_, "CREDIT_CARD") %> </span> </div>
                                <div id='PaymentsCredit'>
                                    <div class="row ">
                                        <div class="col-lg-6 col-md-6 col-xs-6 nowrap pl-5 pt-1">
                                            <%=LanguageUtil.get(locale_, "AMOUNT_PAID") %>:
                                        </div>
                                        <div class="col-lg-6 col-md-6 col-xs-6 nowrap">
                                            <span><%=currencyName%></span><input class="textbox form-control disp-inline  width-80 number" type="text" name="CreditAmount" id="CreditAmount" value="0">
                                        </div>
                                    </div>
                                    <div class="row">
                                        <div class="col-lg-6 col-md-6 col-xs-6 nowrap pl-5">
                                            <%=LanguageUtil.get(locale_, "CARD_NUMBER_LAST_4_DIGITS") %>:
                                        </div>
                                        <div class="col-lg-6 col-md-6 col-xs-6 nowrap">
                                            <div id="CreditNumberDiv"><input class="textbox form-control width-80 number" style="margin-left: 13px;" type="text" name="CreditNumber" id="CreditNumber"></div>
                                        </div>
                                    </div>
                                </div>

                            </div>
							<div class='row topdetail'>
                            </div>
                            <div class='row'>
                                <div class='col-lg-12 col-md-12 col-xs-12 nowrap py-2'><span class="paymentMethod-radio"><input type="checkbox" id="paymentMethodDebit" name="paymentMethodDebit" value="2"> <%=LanguageUtil.get(locale_, "DEBIT_CARD") %> </span> </div>
                                <div id='PaymentsDebit'>
                                    <div class="row ">
                                        <div class="col-lg-6 col-md-6 col-xs-6 nowrap pl-5 pt-1">
                                            <%=LanguageUtil.get(locale_, "AMOUNT_PAID") %>
                                        </div>
                                        <div class="col-lg-6 col-md-6 col-xs-6 nowrap">
                                            <span><%=currencyName%></span><input class="textbox form-control disp-inline width-80 number" type="text" name="DebitAmount" id="DebitAmount" value="0">
                                        </div>
                                    </div>
                                    <div class="row">
                                        <div class="col-lg-6 col-md-6 col-xs-6 nowrap pl-5">
                                            <%=LanguageUtil.get(locale_, "CARD_NUMBER_LAST_4_DIGITS") %>:
                                        </div>
                                        <div class="col-lg-6 col-md-6 col-xs-6 nowrap">
                                            <div id="DebitNumberDiv"><input class="textbox form-control width-80 number" style="margin-left: 13px;" type="text" name="DebitNumber" id="DebitNumber"></div>
                                        </div>
                                    </div>
                                </div>
                            </div>
							<div class='row topdetail'>
                            </div>
                            <div class='row'>
                                <div class='col-lg-12 col-md-12 col-xs-12 nowrap'><h5><%=LanguageUtil.get(locale_, "CUSTOMER_DETAIL") %></h5> </div>
                            </div>
                            <div class='row topdetail'>
                            </div>
                            <div class='row'>
                                <div class='col-lg-6 col-md-6 col-xs-6 nowrap pl-5'><%=LanguageUtil.get(locale_, "CUSTOMER_NAME") %></div>
                                <div class='col-lg-6 col-md-6 col-xs-6 nowrap'><input class="textbox form-control" type="text" name="customerName" id="customerName"> </div>
                            </div>
                            <div class='row'>
                                <div class='col-lg-12 col-md-12 col-xs-12 nowrap'></div>
                            </div>
                            <div class='row'>
                                <div class='col-lg-6 col-md-6 col-xs-6 nowrap pl-5'><%=LanguageUtil.get(locale_, "MOBILE_NUMBER_MSISDN") %></div>
                                <div class='col-lg-6 col-md-6 col-xs-6 nowrap'>
                                    <%
						for (SalesOrderDetail salesOrderDetail : orderDetailList) {
							String inventoriesType = salesOrderDetail.getInventoryTypeName() ;
							isMandatory = mandatoryInventoryList.contains(inventoriesType);
							if(isMandatory){
								break;
							}
						}%>
                                        <input type="hidden" id="isMSISDNMandatory" value="<%=isMandatory%>">
                                        <input class="textbox form-control phoneTenant phone-format <%= isMandatory ? " required " : " " %>" type="text" name="mobileNo" id="mobileNo" maxlength="14"></div>
                            </div>
                            <div class='row'>
                                <div class='col-lg-6 col-md-6 col-xs-6 nowrap pl-5'><%=LanguageUtil.get(locale_, "REMARK") %></div>
                                <div class='col-lg-6 col-md-6 col-xs-6 nowrap'><textarea name="remark" id="remark" class="form-control"></textarea></div>
                            </div>
                            <div class='row'>
                                <div class='col-lg-12 col-md-12 col-xs-12 nowrap' id="response"></div>
                            </div>
                        </div>
                        <div class="panel-footer">
                            <div class="row flex flex-row-reverse">
                                	<button class="btn btn-primary" id="makepaymentbtn" onclick="return placeOrder();"><span class=""><%=LanguageUtil.get(locale_, "MAKE_PAYMENT") %></span></button>
                                    <button class="btn btn-outline-primary" onclick="return goBackToCart();"><span class=""><%=LanguageUtil.get(locale_, "ARROW_BACK") %></span></button>
                            </div>
                        </div>
                    </div>
                </div>