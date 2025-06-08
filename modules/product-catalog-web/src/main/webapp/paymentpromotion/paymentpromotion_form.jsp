




<jsp:directive.include file="../init.jsp" />
<%@page import="java.text.DateFormat"%>
<%@page import="java.text.SimpleDateFormat"%>
 <jsp:directive.page import="com.alepo.se.crm.pc.model.PaymentPromotionPolicy" /> 
<jsp:directive.page import=" com.alepo.se.crm.pc.service.PaymentPromotionPolicyLocalServiceUtil" />
<jsp:directive.page import="com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail" />
<jsp:directive.page import="com.alepo.se.crm.pc.service.PaymentPromotionPolicyDetailLocalServiceUtil" />
<jsp:directive.page import="com.alepo.se.crm.pc.model.impl.PaymentPromotionPolicyImpl" />

<%

	String lblForEvery=LanguageUtil.get(locale, "FOR_EVERY");
	String lblFor=LanguageUtil.get(locale, "FOR");
	String lblGive=LanguageUtil.get(locale, "GIVE");
	String lblRewardPoints=LanguageUtil.get(locale, "REWARDPOINTS");
	String lblMin=LanguageUtil.get(locale, "MIN");
	String lblMax=LanguageUtil.get(locale, "MAX");
	String lblCashBack=LanguageUtil.get(locale, "CASHBACK");
	String lblType=LanguageUtil.get(locale, "TYPE");
	String lblTo=LanguageUtil.get(locale, "To");
	//
	Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
	final String currencySymbol = constantsMap.get("CurrencySymbol");
	//
	String sd = ""; 
	String ed = "";
	DateFormat df=new SimpleDateFormat(AjaxHelper.getAlepoDateFormat());
	actionURL.setParameter("mvcPath", "/paymentpromotion/paymentpromotion_form.jsp");
	actionURL.setParameter("ENTITY", PaymentPromotionPolicy.class.getName());
	PaymentPromotionPolicy paymentPromotionPolicy = null;
	PaymentPromotionPolicyDetail paymentPromotionPolicyDetail = null;
	String rowTemplateStr = "";
	Map<String, String> paymentMethodMap = ConfUtil.getInstance().getKeyValues("[paymentmethods]", "admin.conf");
	paymentMethodMap.remove("10");
	String paymentMethodsIndex = "";
	int recordId = GetterUtil.getInteger(request.getParameter("recId"));
	request.setAttribute("recordId", recordId);
	if (recordId == 0)
	{
		actionURL.setParameter("CMD", "addPaymentPromotion");
		actionURL.setParameter("generatePrimaryKey", "true");
		paymentPromotionPolicy = PaymentPromotionPolicyLocalServiceUtil.createPaymentPromotionPolicy(0L);
	} 
	else
	{
		actionURL.setParameter("CMD", "updatePaymentPromotionPolicy");
		paymentPromotionPolicy = PaymentPromotionPolicyLocalServiceUtil.getPaymentPromotionPolicy(recordId);
		if(paymentPromotionPolicy.getAvailableFrom()!= null) {
			sd = AjaxHelper.getTenantDateTime(paymentPromotionPolicy.getAvailableFrom());
		}
		if(paymentPromotionPolicy.getAvailableUpto() != null) {
			ed = AjaxHelper.getTenantDateTime(paymentPromotionPolicy.getAvailableUpto());
		}
		List<PaymentPromotionPolicyDetail> policyDetailList = PaymentPromotionPolicyDetailLocalServiceUtil.getPaymentPromotionPolicyDetailByPromotionIndex(paymentPromotionPolicy.getPromotionIndex());
		if(paymentPromotionPolicy.getPromotionType() == 1)
		{
			for(PaymentPromotionPolicyDetail policyDetails : policyDetailList)
			{
				String selected1 =  policyDetails.getCashbackType() == 1 ? "selected" : "";
				String selected2 =  policyDetails.getCashbackType() == 2 ? "selected" : "";
				rowTemplateStr += "<tr id='newRow'>"
									+ "<td><label>"+lblFor+"&nbsp"+currencySymbol+"</label></td>"
									+ "<td><input type='text' name='minAmount' class='form-control dynamicInput ' style='width:4.375rem;'  value='"+policyDetails.getMinAmount() +"'></td>"
									+ "<td><label>"+lblTo+"&nbsp"+currencySymbol+"</label></td>"
									+ "<td><input type='text' name='maxAmount' class='form-control dynamicInput ' style='width:4.375rem;'  value='"+ policyDetails.getMaxAmount()+"'></td>"
									+ "<td><label> = </label></td>"
									+ "<td><input type='text' name='cashbackAmount' class='form-control dynamicInput ' style='width:5rem;' value='"+ policyDetails.getCashback() +"'></td>"
									+ "<td>"
									+ "<select name='cashbackType' style='width:5.625rem;' class='form-control' >"
									+ "<option value='1' "+ selected1 +">Flat</option>"
									+ "<option value='2' "+ selected2 +">Percent</option>"
									+ "</select></td>"
									+ "<td><i class='fa-solid fa-circle-plus' name='addNewRow' onclick='addnew()'></i></td>"
									+ "<td><i class='fa-solid fa-circle-minus' name='removerow' onclick='removeRow(this)'></i><input type='hidden' name='promotionDetailIndex' value='"+ policyDetails.getPromotionDetailIndex() +"'></td>"
									+ "</tr>";	
			}
		}
		else
		{
		    for(PaymentPromotionPolicyDetail policyDetails : policyDetailList)
			{
				rowTemplateStr += "<tr>" 
									+ "<td><label style='display:block; text-align:center'>"+lblForEvery+"</label></td>"
									+ "<td><label>"+currencySymbol+"</label></td>"
									+ "<td><input type='text' name='amountForReawardPoint' class=' form-control dynamicInput' style='width:70px' value='"+ policyDetails.getMinAmount() +"'/></td>"
									+ "<td><label style='display:block; text-align:center'>"+lblGive+"</label></td>" 
									+ "<td><input type='text' name='rewardPoint' class='form-control dynamicInput' style='width:70px' value='"+ policyDetails.getRewardPoints() +"'/> </td> "
									+ "<td><label style='display:inline-block'>"+lblRewardPoints+"</label><input type='hidden' name='promotionDetailIndex' value='"+ policyDetails.getPromotionDetailIndex() +"'></td>" 
									+ "</tr>";
			}
		}
		
	}
	
	
	PortletURL createURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	createURL.setParameter("mvcPath","/paymentpromotion/paymentpromotion_view.jsp");
	createURL.setWindowState(WindowState.NORMAL);
	createURL.setParameter("CMD","view");
	
	paymentMethodsIndex = String.valueOf(paymentPromotionPolicy.getPaymentMethod());
	
	request.setAttribute("actionURL", actionURL);
	request.setAttribute("paymentPromotionPolicy",paymentPromotionPolicy);
	request.setAttribute("paymentMethodsIndex", paymentMethodsIndex);
	request.setAttribute("paymentMethodMap", paymentMethodMap);

	
%>
<script type="text/javascript"> 
var pattern = new RegExp('^(0*[1-9][0-9]*(\.[0-9]+)?|0+\.[0-9]*[1-9][0-9]*)$');
var rewardsPointPattern = new RegExp('^(0*[1-9][0-9]*)$');
var cashBackEle;
	function selectedOption() {
		var promotionType = document.getElementById("promotionType").value;
		document.getElementById("paymentPromotionDetailTable").innerHTML = "";
		if (promotionType == "1") 
		{
			addRowCashback();
		} 
		else if (promotionType == "2") {
			addRowRewardPoints();
		} 
	}

	function addRowRewardPoints() {
		var rowTemplate = "<tr style='height:14px;'></tr><tr>"
							+ "<td><label class='mr-1 pt-1' >"+"<%=lblForEvery%>"+" <font color='red'>*</font></label></td>"
							+ "<td><label class='mr-2 pt-1'>"+"<%=currencySymbol%>"+"</label></td>"
							+ "<td><input type='text' name='amountForReawardPoint' class='mr-3 mt-1 form-control dynamicInput custom-width-70'/></td>"
							+ "<td><label class='mr-2 pt-1'>"+"<%=lblGive%>"+" <font color='red'>*</font></label></td>" 
							+ "<td><input type='text' name='rewardPoint' class='mr-3 mt-1 form-control dynamicInput custom-width-70' /> </td> "
							+ "<td><label class='mr-2 pt-1'>"+"<%=lblRewardPoints%>"+"</label><input type='hidden' name='promotionDetailIndex' value='0'></td>" 
							+ "</tr>";
		$("#paymentPromotionDetailTable").append(rowTemplate);
	}

	function addRowCashback() {
		var rowTemplate = "<table class='table-responsive'><thead style='text-align-last: center;' ><tr>"
							+ "<td></td>"
							+ "<td><label >"+"<%=lblMin%>"+" <font color='red'>*</font></label></td>"
							+ "<td></td>"
							+ "<td> <label> "+"<%=lblMax%>"+" <font color='red'>*</font></label></td>"
							+ "<td></td>"
							+ "<td> <label > "+"<%=lblCashBack%>"+" <font color='red'>*</font></label></td>"
							+ "<td> <label  > "+"<%=lblType%>"+"</label></td>"
							+ "<td></td>"
							+ "</tr></thead>"
							+ "<tbody id='paymentPromotionTypeBody'><tr>"
							+ "<td><label>"+"<%=lblFor%>"+"&nbsp"+"<%=currencySymbol%>"+"</label></td>"
							+ "<td><input type='text' name='minAmount' class='form-control  dynamicInput' style='width:4.375rem;'></td>"
							+ "<td><label>"+"<%=lblTo%>"+"&nbsp"+"<%=currencySymbol%>"+"</label></td>"
							+ "<td><input type='text' name='maxAmount' class='form-control dynamicInput' style='width:4.375rem;'></td>"
							+ "<td><label> = </label></td>"
							+ "<td><input type='text' name='cashbackAmount' class='form-control  dynamicInput' style='width:5rem;' ></td>"
							+ "<td style='display:flex;'>"
							+ "<select id='cashbackType' name='cashbackType' class='form-control' style='width:5.625rem;'>"
							+ "<option value='1'>Flat</option>"
							+ "<option value='2'>Percent</option>"
							+ "</select></td>"
							+ "<td><i class='fa-solid fa-circle-plus' name='addNewRow' onclick='addnew()'></i></td>"
							+ "<input type='hidden' class='cashbackType' name='cashback' value='1'><input type='hidden' name='promotionDetailIndex' value='0'></td>"
							+ "</tr></tbody></table>";
		$("#paymentPromotionDetailTable").append(rowTemplate);
	}

	function addnew() {
		$("#paymentPromotionTypeBody")
				.append(
						"<tr id='newRow'>"
						+ "<td><label>"+"<%=lblFor%>"+"&nbsp"+"<%=currencySymbol%>"+"</label></td>"
						+ "<td><input type='text' name='minAmount'  class='dynamicInput form-control' style='width:4.375rem;' ></td>"
						+ "<td><label>"+"<%=lblTo%>"+"&nbsp"+"<%=currencySymbol%>"+"</label></td>"
						+ "<td><input type='text' name='maxAmount' class='dynamicInput form-control' style='width:4.375rem;' ></td>"
						+ "<td><label> = </label></td>"
						+ "<td><input type='text' name='cashbackAmount' class='dynamicInput form-control ' style='width:5rem;' ></td>"
						+ "<td>"
						+ "<select name='cashbackType' class='form-control' style='width:5.625rem;' >"
						+ "<option value='1'>Flat</option>"
						+ "<option value='2'>Percent</option>"
						+ "</select></td>"
						+ "<td><i class='fa-solid fa-circle-plus' name='addNewRow' onclick='addnew()' ></i></td>"
						+ "<td><i class='fa-solid fa-circle-minus' name='removerow' onclick='removeRow(this)'></i><input type='hidden' name='promotionDetailIndex' value='0'></td>"
						+ "</tr>");
	}

	function removeRow(row){
		$(row).parent("td").parent("tr").remove();
		//$("#newRow").remove();
	}
	
	jQuery(document).ready(function(){
		var recordId = "${recordId}";
		if (recordId != 0) {
				<%if(!StringUtils.isEmpty(rowTemplateStr)){%>
				
					$("#paymentPromotionTypeBody").append("<%=rowTemplateStr%>");
				
				<%}%>
		}
		makeAjaxSubmit('paymentPromotion-general-fm', false, true);
		
		$( ".datePicker" ).datepicker({
			showButtonPanel: true,
			changeMonth: true,
			changeYear: true,
	        dateFormat: "dd-MM-yy"
		});
		jQuery('#paymentPromotionDetailTable').dataTable(
	    {
	    	"sPaginationType": "full_numbers",
			"iDisplayLength": 1000000,
			"sDom": '',
			"bSort": false
		});
		$('.dataTables_empty').remove();
		$('.dynamicInput').blur(function(){
			$('.manualCheck').remove();
		});
		
		$('[name=minAmount]').bind('blur', function() { 
			if($(this).val()){
				$(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>This field is required.</label>');
				return false;
			}
			else if(!pattern.test($(this).val())) {
		            $(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Invalid Value</label>');
				return false;
		      }
		});
		$('[name=maxAmount]').bind('blur', function() { 
			if(isEmpty($(this).val())){
				$(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>This field is required.</label>');
				return false;
			}
			else if(!pattern.test($(this).val())) {
		            $(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Invalid Value</label>');
				return false;
		      }
		});
		$('[name=cashbackAmount]').bind('blur', function() { 
			if(isEmpty($(this).val())){
				$(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>This field is required.</label>');
				return false;
			}
			else if(!pattern.test($(this).val())) {
		            $(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Invalid Value</label>');
				return false;
		      }
		});
		$('[name=amountForReawardPoint]').bind('blur', function() { 
			if(isEmpty($(this).val())){
		            $(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>This field is required.</label>');
				return false;
			}
			else if(!pattern.test($(this).val())) {
				$(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Invalid Value</label>');
				return false;
			}
		});
		$('[name=rewardPoint]').bind('blur', function() { 
			if(isEmpty($(this).val())){
		            $(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>This field is required.</label>');
				return false;
			}
			else if (!rewardsPointPattern.test($(this).val())) {
		            $(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Invalid Value</label>');
				return false;
		      }
		});
		
	});
	function onSuccessExecute(data){
		$('.submitbutton').hide();
	}
	function renderURLfun(){
		var url ='<%= createURL%>';
		console.log(url);
		return location.href=url
	}
	
	function validate() 
	{
		
	    var returnVal = true;
	    $('.manualCheck').remove();
	    if($('#promotionType').val()==1){
	    	$('[name=minAmount]').each(function() {
	    		var minAmt=$(this).val();
	    		var maxAmtEle=$(this).parent().parent().find('[name=maxAmount]');
	    		var maxAmt=maxAmtEle.val();
	    		var cashBackEle=$(this).parent().parent().find('[name=cashbackAmount]');
	    		var cashbackAmt=cashBackEle.val();
	    		console.log('cashbackAmt:',cashbackAmt);
	    		console.log('test:',pattern.test(cashbackAmt),pattern);
	    		if(isEmpty(cashbackAmt)){
					$(cashBackEle).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>This field is required.</label>');
					returnVal = false;
				}
				else if(!pattern.test(cashbackAmt)){
	    			$(cashBackEle).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Invalid Value</label>');
		            returnVal = false;
	    		}
		        if(isEmpty(minAmt)){
					$(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>This field is required.</label>');
					returnVal = false;
				}
				else if (!pattern.test(minAmt)) {
		            $(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Invalid Value</label>');
		            returnVal = false;
		        }
		        if(isEmpty(maxAmt)){
					$(maxAmtEle).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>This field is required.</label>');
					returnVal = false;
				}
				else if (!pattern.test(maxAmt)) {
		            $(maxAmtEle).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Invalid Value</label>');
		            returnVal = false;
		        }
		        if(pattern.test(minAmt) && pattern.test(maxAmt) && minAmt>maxAmt){
		            $(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Min Value is greater</label>');
		            returnVal = false;
		        }
		    });	
	    }else if($('#promotionType').val()==2){
	    	$('[name=amountForReawardPoint]').each(function() {
	    		var amountForReawardPoint=$(this).val();
	    		var rewardPointEle=$(this).parent().parent().find('[name=rewardPoint]');
	    		var rewardPoint=rewardPointEle.val();
				if(isEmpty(rewardPoint)){
					$(rewardPointEle).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>This field is required.</label>');
					returnVal = false;
				}
	    		else if(!rewardsPointPattern.test(rewardPoint)){
	    			$(rewardPointEle).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Invalid Value</label>');
		            returnVal = false;
	    		}
	    		if(isEmpty(amountForReawardPoint)){
					$(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>This field is required.</label>');
					returnVal = false;
				}
	    		else if(!pattern.test(amountForReawardPoint)){
	    			$(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Invalid Value</label>');
		            returnVal = false;
	    		}
	    	});
	    }
	   
	    return returnVal;
	}
	function isEmpty(val){
		return (val === undefined || val == null || val.length <= 0) ? true : false;
	}
</script>
<style>
.moon table.dataTable tbody tr{
 background-color: var(--alepo-dark1000) !important;
}

.inline-container {
    display: inline-block;
}

.h100{
	height: 100px !important;
}

</style>

<alepo-core:div class="card">
<form id="paymentPromotion-general-fm" name="<portlet:namespace/>fm" action='<%=actionURL %>' method="POST">
        	<h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="PAYMENT_PROMOTION"/></h4>
				<alepo-core:div class="alepo-card-body border-bottom card-border-color">
					<alepo-core:div class="taglib-search-iterator row px-4">
					
						<alepo-core:div class="col-md-6 pb-2 ">
							<input type="hidden" name="promotionIndex" value='${paymentPromotionPolicy.promotionIndex}'/>	
							<alepo-core:div class="row pb-2">
								<label><alepo-core:message key="PAYMENT_MODE" /><font color="red">*</font></label>
							</alepo-core:div>
							
							<alepo-core:div class="row pb-2">
							
								<alepo-core:select  name="paymentMethod" id="paymentMethod" class="required">
									<c:forEach items="${paymentMethodMap}" var="paymentMethodEntry">
										<option value="${paymentMethodEntry.key}" <c:out value="${paymentMethodsIndex == paymentMethodEntry.key? 'selected' : ''}" /> >${paymentMethodEntry.value}</option>
									</c:forEach>
								</alepo-core:select> 
								
							</alepo-core:div>
							<alepo-core:div class="container row px-0 inline-container">
								<alepo-core:div class="row pb-2">
									<alepo-core:div class="col-6">
									<label><alepo-core:message key="AVAILABLE_FROM" /></label>
									</alepo-core:div>
									<alepo-core:div class="col-6">
									<label><alepo-core:message key="AVAILABLE_UNTIL" /></label>
									</alepo-core:div>
								</alepo-core:div>
								<alepo-core:div class="row pb-2">
									<alepo-core:div class="col-6">
									<alepo-core:input type="text" name="availableFrom" readonly="readonly" id="availableFrom" class="datePicker form-control" value='<%= sd %>'></alepo-core:input>
									</alepo-core:div>
									<alepo-core:div class="col-6">
									<alepo-core:input type="text" name="availableUpto" readonly="readonly" id="availableUpto" class="datePicker form-control" value='<%= ed %>'></alepo-core:input>
									</alepo-core:div>
								</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="row pb-2" >
							<label><alepo-core:message key="PROMOTION_TYPE" /><font color="red">*</font></label>
						</alepo-core:div>
						
						<alepo-core:div class="row pb-4">
							<alepo-core:select  name="promotionType" class="required" id="promotionType" onchange="selectedOption()">
								<option value="">Select One</option>
								<option value="1" ${paymentPromotionPolicy.promotionType==1 ?'selected':'' }>Cashback</option>
								<option value="2" ${paymentPromotionPolicy.promotionType==2 ?'selected':'' }>Reward Points</option>
							</alepo-core:select>
						</alepo-core:div>
						
						</alepo-core:div>
						
						<alepo-core:div class="col-md-6 pb-2">
						   	<alepo-core:div class="row pb-2">
                           		<label><alepo-core:message key="PROMOTION_DESCRIPTION" /></label>
                           	</alepo-core:div>
                           	<alepo-core:div class="row pb-2">
                           		<alepo-core:textarea name="Description" class="h100" maxlength="512" maxchars="512"  value='<%=paymentPromotionPolicy.getDescription() %>'><%=paymentPromotionPolicy.getDescription() %></alepo-core:textarea>
                           	</alepo-core:div>
							<alepo-core:div class="row pb-2" >
						</alepo-core:div>
						<alepo-core:div class="row pt-2">
						
						<%-- <alepo-core:div class="col-md-6 pb-2"> --%>
								<alepo-core:div class="taglib-search-iterator">
									<table id="paymentPromotionDetailTable"  class="taglib-search-iterator">
								<%
									if(recordId == 0)
									{
										%>
										<tbody id="paymentPromotionTypeBody">
										</tbody>
										<%
									}else if(paymentPromotionPolicy.getPromotionType() == 1){
										
										%>
										
													<theadstyle='text-align-last: center;'>
														<tr>
															<td></td>
															<td><label><%=lblMin%><font color="red">*</font></label></td>
															<td></td>
															<td> <label> <%=lblMax%> <font color="red">*</font></label></td>
															<td></td>
															<td> <label> <%=lblCashBack%> <font color="red">*</font></label></td>
															<td> <label> <%=lblType%></label></td>
															<td></td>
														</tr>
													</thead>
												
								<%
									}
								%>
								<tbody id="paymentPromotionTypeBody">
								</tbody>
								</table>
						</alepo-core:div>
					</alepo-core:div>
						</alepo-core:div>
					</alepo-core:div>
					
				
			</alepo-core:div>
		
			<alepo-core:div class="actions alepo-card-footer mx-2">
				<%
					if (recordId == 0) {
				%>
				<alepo-core:submit id="save-button" class="submitbutton" languageKey='SAVE' onclick="return validate();" dependson="save" iconClass="fa-solid fa-floppy-disk btn-icon"/>
					<button type="button" id="reset-button" onclick="resetForm('paymentPromotion-general-fm');">
                      <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <alepo-core:message key="RESET" />
                    </button>
				<%
					} else {
				%>
				<alepo-core:submit id="update-button" class="submitbutton" languageKey='UPDATE' onclick="return validate();" dependson="update" iconClass="fa-solid fa-floppy-disk btn-icon"/>
				<%
					}
				%>
				<alepo-core:button class="cancel-button" languageKey="CANCEL"  onclick="renderURLfun();" iconClass="fa-solid fa-xmark btn-outline-icon"/>
			</alepo-core:div>

	
</form>
</alepo-core:div>
