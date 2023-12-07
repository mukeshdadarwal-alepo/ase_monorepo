<%@page import="com.liferay.portal.security.auth.UserObjectThreadLocal"%>
<%@page import="java.text.DateFormat"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.alepo.utils.AjaxHelper"%>
<jsp:directive.page isELIgnored="false" />
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil" />
<jsp:directive.page import="com.alepo.product.ase.model.PaymentPromotionPolicy" />
<jsp:directive.page import="com.alepo.product.ase.service.PaymentPromotionPolicyLocalServiceUtil" />
<jsp:directive.page import="com.alepo.product.ase.model.PaymentPromotionPolicyDetail" />
<jsp:directive.page import="com.alepo.product.ase.service.PaymentPromotionPolicyDetailLocalServiceUtil" />
<jsp:directive.page import="org.apache.commons.lang.StringUtils" />
<jsp:directive.page import="com.alepo.product.ase.model.impl.PaymentPromotionPolicyImpl" />
<%

	String lblForEvery=LanguageUtil.get(locale, "FOR_EVERY");
	String lblFor=LanguageUtil.get(locale, "FOR");
	String lblGive=LanguageUtil.get(locale, "GIVE");
	String lblRewardPoints=LanguageUtil.get(locale, "REWARDPOINTS");
	String lblMin=LanguageUtil.get(locale, "MIN");
	String lblMax=LanguageUtil.get(locale, "MAX");
	String lblCashBack=LanguageUtil.get(locale, "CASHBACK");
	String lblType=LanguageUtil.get(locale, "TYPE");
	//
	Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
	final String currencySymbol = constantsMap.get("CurrencySymbol");
	//
	String sd = ""; 
	String ed = "";
	DateFormat df=new SimpleDateFormat(AjaxHelper.getAlepoDateFormat());
	String strutsActionPath = "/ase/paymentpromotion_action";
	actionURL.setParameter("struts_action", strutsActionPath);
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
		paymentPromotionPolicy = new PaymentPromotionPolicyImpl();
	} 
	else
	{
		actionURL.setParameter("CMD", "updatePaymentPromotionPolicy");
		paymentPromotionPolicy = PaymentPromotionPolicyLocalServiceUtil.getPaymentPromotionPolicy(recordId);
		if(paymentPromotionPolicy.getAvailableFrom()!= null) {
			sd = df.format(paymentPromotionPolicy.getAvailableFrom());
		}
		if(paymentPromotionPolicy.getAvailableUpto() != null) {
			ed = df.format(paymentPromotionPolicy.getAvailableUpto());
		}
		List<PaymentPromotionPolicyDetail> policyDetailList = PaymentPromotionPolicyDetailLocalServiceUtil.getPaymentPromotionPolicyDetailByPromotionIndex(paymentPromotionPolicy.getPromotionIndex());
		if(paymentPromotionPolicy.getPromotionType() == 1)
		{
			for(PaymentPromotionPolicyDetail policyDetails : policyDetailList)
			{
				String selected1 =  policyDetails.getCashbackType() == 1 ? "selected" : "";
				String selected2 =  policyDetails.getCashbackType() == 2 ? "selected" : "";
				rowTemplateStr += "<tr id='newRow'>"
									+ "<td><label>For</label></td>"
									+ "<td><label>"+currencySymbol+"</label></td>"
									+ "<td><input type='text' name='minAmount' class='dynamicInput' style='width:70px' value='"+policyDetails.getMinAmount() +"'></td>"
									+ "<td><label>to &nbsp"+currencySymbol+"</label></td>"
									+ "<td><input type='text' name='maxAmount' class='dynamicInput' style='width:70px' value='"+ policyDetails.getMaxAmount()+"'></td>"
									+ "<td><label> = </label></td>"
									+ "<td><input type='text' name='cashbackAmount' class='dynamicInput' style='width:70px' value='"+ policyDetails.getCashback() +"'></td>"
									+ "<td>"
									+ "<select name='cashbackType' style='width:80px'>"
									+ "<option value='1' "+ selected1 +">Flat</option>"
									+ "<option value='2' "+ selected2 +">Percent</option>"
									+ "</select></td>"
									+ "<td><img src='/wintersky-theme/images/ase/plus.png' name='addNewRow' onclick='addnew()'></td>"
									+ "<td><img src='/wintersky-theme/images/ase/minus.png' name='removerow' onclick='removeRow(this)'><input type='hidden' name='promotionDetailIndex' value='"+ policyDetails.getPromotionDetailIndex() +"'></td>"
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
									+ "<td><input type='text' name='amountForReawardPoint' class='dynamicInput' style='width:70px' value='"+ policyDetails.getMinAmount() +"'/></td>"
									+ "<td><label style='display:block; text-align:center'>"+lblGive+"</label></td>" 
									+ "<td><input type='text' name='rewardPoint' class='dynamicInput' style='width:70px' value='"+ policyDetails.getRewardPoints() +"'/> </td> "
									+ "<td><label style='display:inline-block'>"+lblRewardPoints+"</label><input type='hidden' name='promotionDetailIndex' value='"+ policyDetails.getPromotionDetailIndex() +"'></td>" 
									+ "</tr>";
			}
		}
		
	}
	
	
	PortletURL createURL = renderResponse.createRenderURL();
	createURL.setParameter("struts_action",strutsActionPath);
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
		var rowTemplate = "<tr>" 
							+ "<td><label style='display:block; text-align:center'>"+"<%=lblForEvery%>"+" <font color='red'>*</font></label></td>"
							+ "<td><label>"+"<%=currencySymbol%>"+"</label></td>"
							+ "<td><input type='text' name='amountForReawardPoint' class='dynamicInput' style='width:70px'/></td>"
							+ "<td><label style='display:block; text-align:center'>"+"<%=lblGive%>"+" <font color='red'>*</font></label></td>" 
							+ "<td><input type='text' name='rewardPoint' class='dynamicInput' style='width:70px'/> </td> "
							+ "<td><label style='display:inline-block'>"+"<%=lblRewardPoints%>"+"</label><input type='hidden' name='promotionDetailIndex' value='0'></td>" 
							+ "</tr>";
		$("#paymentPromotionDetailTable").append(rowTemplate);
	}

	function addRowCashback() {
		var rowTemplate = "<thead><tr>"
							+ "<td></td>"
							+ "<td></td>"
							+ "<td><label style='display:block; text-align:center; width:70px'>"+"<%=lblMin%>"+" <font color='red'>*</font></label></td>"
							+ "<td></td>"
							+ "<td> <label style='display:block; text-align:center; width:70px'> "+"<%=lblMax%>"+" <font color='red'>*</font></label></td>"
							+ "<td></td>"
							+ "<td> <label style='display:block; text-align:center; width:70px'> "+"<%=lblCashBack%>"+" <font color='red'>*</font></label></td>"
							+ "<td> <label style='display:block;` text-align:center; width:70px'> "+"<%=lblType%>"+"</label></td>"
							+ "<td></td>"
							+ "</tr></thead>"
							+ "<tbody id='paymentPromotionTypeBody'><tr>"
							+ "<td><label>"+"<%=lblFor%>"+"</label></td>"
							+ "<td><label>"+"<%=currencySymbol%>"+"</label></td>"
							+ "<td><input type='text' name='minAmount' class='dynamicInput' style='width:70px'></td>"
							+ "<td><label>to &nbsp"+"<%=currencySymbol%>"+"</label></td>"
							+ "<td><input type='text' name='maxAmount' class='dynamicInput' style='width:70px'></td>"
							+ "<td><label> = </label></td>"
							+ "<td><input type='text' name='cashbackAmount' class='dynamicInput' style='width:70px'></td>"
							+ "<td>"
							+ "<select id='cashbackType' name='cashbackType' style='width:80px'>"
							+ "<option value='1'>Flat</option>"
							+ "<option value='2'>Percent</option>"
							+ "</select></td>"
							+ "<td><img src='/wintersky-theme/images/ase/plus.png' name='addNewRow' onclick='addnew()'></td>"
							+ "<input type='hidden' class='cashbackType' name='cashback' value='1'><input type='hidden' name='promotionDetailIndex' value='0'></td>"
							+ "</tr></tbody>";
		$("#paymentPromotionDetailTable").append(rowTemplate);
	}

	function addnew() {
		$("#paymentPromotionTypeBody")
				.append(
						"<tr id='newRow'>"
						+ "<td><label>"+"<%=lblFor%>"+"</label></td>"
						+ "<td><label>"+"<%=currencySymbol%>"+"</label></td>"
						+ "<td><input type='text' name='minAmount' class='dynamicInput' style='width:70px'></td>"
						+ "<td><label>to &nbsp"+"<%=currencySymbol%>"+"</label></td>"
						+ "<td><input type='text' name='maxAmount' class='dynamicInput' style='width:70px'></td>"
						+ "<td><label> = </label></td>"
						+ "<td><input type='text' name='cashbackAmount' class='dynamicInput' style='width:70px'></td>"
						+ "<td>"
						+ "<select name='cashbackType' style='width:80px'>"
						+ "<option value='1'>Flat</option>"
						+ "<option value='2'>Percent</option>"
						+ "</select></td>"
						+ "<td><img src='/wintersky-theme/images/ase/plus.png' name='addNewRow' onclick='addnew()'></td>"
						+ "<td><img src='/wintersky-theme/images/ase/minus.png' name='removerow' onclick='removeRow(this)'><input type='hidden' name='promotionDetailIndex' value='0'></td>"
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
			showOn: "both",
			changeMonth: true,
			changeYear: true,
	        buttonImage: "/wintersky-theme/images/ase/calendar.png",
	        dateFormat: "dd-MM-yy",
	        buttonImageOnly: true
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
				$(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Field is required</label>');
				return false;
			}
			else if(!pattern.test($(this).val())) {
		            $(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Invalid Value</label>');
				return false;
		      }
		});
		$('[name=maxAmount]').bind('blur', function() { 
			if(isEmpty($(this).val())){
				$(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Field is required</label>');
				return false;
			}
			else if(!pattern.test($(this).val())) {
		            $(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Invalid Value</label>');
				return false;
		      }
		});
		$('[name=cashbackAmount]').bind('blur', function() { 
			if(isEmpty($(this).val())){
				$(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Field is required</label>');
				return false;
			}
			else if(!pattern.test($(this).val())) {
		            $(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Invalid Value</label>');
				return false;
		      }
		});
		$('[name=amountForReawardPoint]').bind('blur', function() { 
			if(isEmpty($(this).val())){
		            $(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Field is required</label>');
				return false;
			}
			else if(!pattern.test($(this).val())) {
				$(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Invalid Value</label>');
				return false;
			}
		});
		$('[name=rewardPoint]').bind('blur', function() { 
			if(isEmpty($(this).val())){
		            $(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Field is required</label>');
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
					$(cashBackEle).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Field is required</label>');
					returnVal = false;
				}
				else if(!pattern.test(cashbackAmt)){
	    			$(cashBackEle).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Invalid Value</label>');
		            returnVal = false;
	    		}
		        if(isEmpty(minAmt)){
					$(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Field is required</label>');
					returnVal = false;
				}
				else if (!pattern.test(minAmt)) {
		            $(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Invalid Value</label>');
		            returnVal = false;
		        }
		        if(isEmpty(maxAmt)){
					$(maxAmtEle).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Field is required</label>');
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
					$(rewardPointEle).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Field is required</label>');
					returnVal = false;
				}
	    		else if(!rewardsPointPattern.test(rewardPoint)){
	    			$(rewardPointEle).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Invalid Value</label>');
		            returnVal = false;
	    		}
	    		if(isEmpty(amountForReawardPoint)){
					$(this).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Field is required</label>');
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
<form id="paymentPromotion-general-fm" name="<portlet:namespace/>fm" action='<%=actionURL %>' method="POST">
	<div>
		<fieldset>
			<legend>
				<alepo-core:message key="PAYMENT_PROMOTION" />
			</legend>
			<table class="taglib-search-iterator">
				<alepo-core:tr>
					<alepo-core:td align="right">
						<label><alepo-core:message key="PAYMENT_MODE" /><font color="red">*</font></label>
					</alepo-core:td>
					<alepo-core:td>	
						<input type="hidden" name="promotionIndex" value='${paymentPromotionPolicy.promotionIndex}'/>	
						<alepo-core:select style="width: 200px;" name="paymentMethod" id="paymentMethod" class="required">
							<c:forEach items="${paymentMethodMap}" var="paymentMethodEntry">
								<option value="${paymentMethodEntry.key}" <c:out value="${paymentMethodsIndex == paymentMethodEntry.key? 'selected' : ''}" /> >${paymentMethodEntry.value}</option>
					   		</c:forEach>
						</alepo-core:select> 
					</alepo-core:td>
					<alepo-core:td align="right">
						<label><alepo-core:message key="AVAILABLE_FROM" /></label>
					</alepo-core:td>
					<alepo-core:td>
						<alepo-core:input type="text" name="availableFrom" readonly="readonly"  id="availableFrom" style="width:190px;" class="datePicker " value='<%= sd %>'></alepo-core:input>
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr>
					<alepo-core:td align="right">
						<label><alepo-core:message key="PROMOTION_DESCRIPTION" /></label>
					</alepo-core:td>
					<alepo-core:td>
						<alepo-core:textarea name="Description" maxlength="512" maxchars="512" cols="10" rows="1" style="width:190px;" value='<%=paymentPromotionPolicy.getDescription() %>'><%=paymentPromotionPolicy.getDescription() %></alepo-core:textarea>
					</alepo-core:td>
					<alepo-core:td align="right">
						<label><alepo-core:message key="AVAILABLE_UNTIL" /></label>
					</alepo-core:td>
					<alepo-core:td>
						<alepo-core:input type="text" name="availableUpto" readonly="readonly" id="availableUpto" style="width:190px;" class="datePicker " value='<%= ed %>'></alepo-core:input>
					</alepo-core:td>
				</alepo-core:tr>

				<alepo-core:tr>
					<alepo-core:td align="right">
						<label><alepo-core:message key="PROMOTION_TYPE" /><font color="red">*</font></label>
					</alepo-core:td>
					<alepo-core:td>
						<alepo-core:select style="width:200px;" name="promotionType" class="required" id="promotionType" onchange="selectedOption()">
							<option value="">Select One</option>
							<option value="1" ${paymentPromotionPolicy.promotionType==1 ?'selected':'' }>Cashback</option>
							<option value="2" ${paymentPromotionPolicy.promotionType==2 ?'selected':'' }>Reward Points</option>
						</alepo-core:select>
					</alepo-core:td>
					<alepo-core:td>&nbsp;</alepo-core:td>
					<alepo-core:td>&nbsp;</alepo-core:td>
				</alepo-core:tr>
				
				
				<alepo-core:tr>
					<alepo-core:td>
						<label></label>
					</alepo-core:td>
					<alepo-core:td align="left" colspan="3" border="1">
							<table id="paymentPromotionDetailTable" class="taglib-search-iterator" style="width:30px;">
							<%
								if(recordId == 0)
								{
									%>
										<tbody id="paymentPromotionTypeBody">
										</tbody>
									<%
								}else if(paymentPromotionPolicy.getPromotionType() == 1){
									
									%>
									
										<thead>
											<tr>
												<th></th>
												<th></th>
												<th><label style='display:block; text-align:center; width:70px'> Min </label></th>
												<th></th>
												<th><label style='display:block; text-align:center; width:70px'> Max </label></th>
												<th></th>
												<th><label style='display:block; text-align:center; width:70px'> Cashback </label></th>
												<th><label style='display:block; text-align:center; width:70px'> Type </label></th>
												<th></th>
											</tr>
										</thead>
							<%
								}
							%>
								<tbody id="paymentPromotionTypeBody">
								</tbody>
							</table>
					</alepo-core:td>
				</alepo-core:tr>
				
				</table>
				
			<br />
			<hr>
			<div class="actions">
				<%
					if (recordId == 0) {
				%>
					<alepo-core:submit id="save-button" class="submitbutton" languageKey='SAVE' onclick="return validate();" dependson="save"/>
					<input id="reset-button" type="button" onclick="resetForm('paymentPromotion-general-fm');" value="<alepo-core:message key="RESET" />" />
				<%
					} else {
				%>
				<alepo-core:submit id="update-button" class="submitbutton" languageKey='UPDATE' onclick="return validate();" dependson="update" />
				<%
					}
				%>
				<alepo-core:button class="cancel-button" languageKey="CANCEL"  onclick="renderURLfun();" />
			</div>
		</fieldset>
	</div>
</form>