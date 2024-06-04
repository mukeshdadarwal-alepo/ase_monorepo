<%
	actionURL2.setParameter("mvcPath", "/360customerview/view.jsp");
	actionURL2.setParameter("CMD","getBanksBySubscriberIdentiferAndCategory");	
	actionURL2.setParameter("subscriberIndex",String.valueOf(subscriberIndex));
	
	long currentTime=new Date().getTime();
%>

<link href="<%=ctxPath %>/360customerview/css/custom.css?t=<%=currentTime %>" rel="stylesheet">
<script type="text/javascript">
	jQuery(document).ready(function(){
		var categories = ['Time', 'Data Volume', 'SMS'];
		for(var i = 0; i < categories.length; i ++){
			var category = categories[i];
			getBanksByCategory(category);
		}
		getBanksByCategory('Wallet');
	});
	
	function getBanksByCategory(bankCategory){		
		$(".subscriptionIdentifierForBanks").val($("#block3_identifier option:selected").val());
		var identifierName = $(".subscriptionIdentifierForBanks").val().split("-")[1];
		var identifierValue = $(".subscriptionIdentifierForBanks").val().split("-")[0];
		$(".bankCategory").val(bankCategory);	
		var actionHTML;
			$.ajax( {				
				"dataType": 'json',
				"type": "POST",
				"url": '<%=actionURL2%>' + "&" + "subscriptionIdentifierForBanks" + "=" + $(".subscriptionIdentifierForBanks").val() + "&" + "bankCategory" + "=" + $(".bankCategory").val(),
				"data": {},
				beforeSend: function(){
					actionHTML = $('#banksfrm').find('.actions').html();
					$('#banksfrm').find('.actions').html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
					return true;


				},
				success:    function(data) {
					var html = '';
					var nobanks = false;
					if(data.statusCode == 0)
					{
						var dataObject = JSON.parse(data.additional.jsonBanksList);
						if(dataObject != ''){

							$.each(dataObject, function(index, value) {
								var data = dataObject[index];
								var usedPercentage = data.usagePercentage;
								var total = 100-usedPercentage;
								var totalWithUnit;
								var validityDate = 'Upto ' + data.validityDate;
								 if(data.isUnlimitedBank == 1){
									 totalWithUnit = "Unlimited";
								 }else{
									 totalWithUnit = data.totalWithUnit;
								 }
								var usageWithUnit = data.usageWithUnit;
								html += '<tr style="text-align:center">'
									 + '<td class="td-wrapper" style="text-align: left;padding-left: 3px;"> <b>'
									 + data.bankName
									 + ' </b> </td>';
								if(data.isUnlimitedBank == 1 ){
								html += '<td> '
										 + '</td>';
								}else{
									if(${cusPojo.subscriber.isPrepaid}){
										<%if(isShowable("bankadjust")) { %>
											html += '<td>Adjust ';
											<%if(isShowable("bankadjust")) { %>
												html += '<a href="javascript: void(0);"    class="bank_adjust" '
												 + ' onclick=\'modalPopup("<liferay-ui:message key="POST_BANK_CR_DB" />", "<%=bankAdjustURL%>&identifierName='+identifierName+'&identifierValue='+identifierValue+'&bankInstanceIndex='+data.bankInstanceIndex + '", 450, 490);\'>Allowance</a> ';
												<% } %>
												//SER-8470 Validity adjustment link is not visible in CRM 360 view for any bank
											<%if(isShowable("bankadjust") && isShowable("validityadjust")) { %>
												html += ' | ';
											<% } %>
											<%if(isShowable("validityadjust")) { %>
												html += '<a href="javascript: void(0);"  style="color:#0080C0"  class="bank_validity_adjust" '
												 + ' onclick=\'modalPopup("<liferay-ui:message key="ADJUST_VALIDITY" />", "<%=bankValidityAdjustURL%>&identifierName='+identifierName+'&identifierValue='+identifierValue+'&bankName=' +data.bankName + '&bankInstanceIndex='+data.bankInstanceIndex + '", 450, 490);\'>Validity</a> ';
											<%}%>
											html += '</td>';
										<%}%>
									}
									else{
										<%if(isShowable("bankadjust")) { %>
										html += '<td> '
											 + '<a href="javascript: void(0);"    class="bank_adjust float-right" '
											 + ' onclick=\'modalPopup("<liferay-ui:message key="POST_BANK_CR_DB" />", "<%=bankAdjustURL%>&identifierName='+identifierName+'&identifierValue='+identifierValue+'&bankInstanceIndex='+data.bankInstanceIndex + '", 450, 490);\'>Adjust Allowance</a> '
											 + '</td>';
										<%}%>
									}
								}
								html += '</tr>'
									 +'<tr  class="bankPercent">'
									 + '<td colspan="2">';
									if(data.isCreditLimitUsed == 'false')
									{
										if(usedPercentage == 0){
											html += '<div class="progressbarsone2">' +  totalWithUnit + '</div>' ;
										}
										else if(usedPercentage <= 20){
											html += '<div class="progressbarsone1">' +  '<div class="mybar" style="width:75%">' + totalWithUnit + '</div>' + usageWithUnit +      '</div>' ;
										}
										else{
											html += '<div class="progressbarsone1">' +  '<div class="mybar" style="width: ' + total + '%">' + totalWithUnit + '</div>' + usageWithUnit + '</div>' ;
										}
										html += '<div style="text-align:right;margin-top:4px;" class="banks-info"> ' +  validityDate + '</div>'
									}
									if(data.isCreditLimitUsed == 'true')
									{
										html += '<div class="progressbarsone1" style="background-color:#fde78e">' +  '<div class="mybar" style="width: ' + total + '%; background-color:#f99e22">' + totalWithUnit + '</div>' + usageWithUnit +      '</div>' ;
										html += '<div style="text-align:right" class="banks-info"> ' + '<font color="red" size="2"> <b> (Credit Limit in use) </b></font>  ' +   validityDate + '</div> </div>'
									}
								html += '</td>'
									 + '<td> </td>'
									 + '<td>'
									 + '<div class="tooltip">'
									 + 	'<i class="fa-solid fa-wallet ml-1"></i>'
									 +		'<span class="tooltiptext">'
									 + 			'Total Credit Limit : ' + data.creditLimitString +'<br>'
									 +			'Valid Up to : ' + data.creditLineValidity + '<br>'
									 +			'Used Credit Limit : ' +  data.creditLimitUsed
									 +		'</span>	'
									 + '</div>'
									 + '</td>'
									 +'</tr>'
									 ;
							});
						}else{
							html += '<tr style="text-align:center"> <td><label> No Banks </label></td> </tr>';
							nobanks = true;
						}


						if(bankCategory == 'Wallet'){
							if($('#walletbankssection tr').length > 0){
								$("#walletbankssection tr").remove();
							}else{
								$("#datavolumebankssection tr").remove();
								$("#smsbankssection tr").remove();
								$("#timebankssection tr").remove();
								$('#walletbankssection').append(html);

							}
						}
						if(bankCategory == 'Time'){
							if($('#timebankssection tr').length > 0){
								$("#timebankssection tr").remove();
							}else{
								$("#walletbankssection tr").remove();
								$("#datavolumebankssection tr").remove();
								$("#smsbankssection tr").remove();
								$('#timebankssection').append(html);
							}
						}
						if(bankCategory == 'Data Volume'){
							if($('#datavolumebankssection tr').length > 0){
								$("#datavolumebankssection tr").remove();
							}else{
								$("#timebankssection tr").remove();
								$("#smsbankssection tr").remove();
								$("#walletbankssection tr").remove();
								$('#datavolumebankssection').append(html);

							}
						}
						if(bankCategory == 'SMS'){
							if($('#smsbankssection tr').length > 0){
								$("#smsbankssection tr").remove();
							}else{
								$("#timebankssection tr").remove();
								$("#walletbankssection tr").remove();
								$("#datavolumebankssection tr").remove();
								$('#smsbankssection').append(html);

							}
						}

						$('#banksfrm').parent('<fieldset>').before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
						$('#banksfrm').find('.actions').html(actionHTML);
					}
					else
					{
						var msgString='<span class="response portlet-msg-error"> '+ data.statusText;
						$('#banksfrm').find('.actions').html(msgString);
					}
				},
				error: function(data)
				{
					$('#banksfrm').parent('<fieldset>').before('<span class="response portlet-msg-error"> Unkown Error </span>');
					$('#banksfrm').find('.actions').html(actionHTML);
					if($('#banksfrm').parents('.ui-dialog-container').length == 0){
						var top = $('.response').position().top;
						$(window).scrollTop( top -50);
					}
				}
			});
	}


	function getAllowanceValidityLink(bankName, bankInstacneIndex){
		var html = "";
	}

	function onSuccessExecute(data)
	{
		 if(data.statusCode == 0)
	    	{
				var dataObject = JSON.parse(data.additional.additionalAttributes);
				//showMakePaymentForm(dataObject);
				$('.response').fadeOut(10000);
			}else{
				var msgString='<span class="response portlet-msg-error"> '+ data.statusText;
				$('#banksfrm').find('.actions').html(msgString);
			}
	}

</script>
<form id="banksfrm" name="<portlet:namespace/>fm" action="<%=actionURL2 %>" method="POST">
  <div id="usage-tab" class="container-fluid px-0 alepo-bootstrap-tab">
    <ul class="nav nav-tabs">
      <li class="nav-item">
        <a class="nav-link active" data-toggle="tab" href="#tab1" id="accor1" onClick="getBanksByCategory('Wallet');">
          <i class="fa-solid fa-wallet pr-2"></i> <b><liferay-ui:message key="WALLET_BANK_ACCORDIAN"/></b>
        </a>
      </li>
      <li class="nav-item">
        <a class="nav-link" data-toggle="tab" href="#tab2" id="accor2" onClick="getBanksByCategory('Time');">
          <i class="fa-solid fa-phone-volume pr-2"></i> <b><liferay-ui:message key="TIME_BANK_ACCORDIAN"/></b>
        </a>
      </li>
      <li class="nav-item">
        <a class="nav-link" data-toggle="tab" href="#tab3" id="accor3" onClick="getBanksByCategory('Data Volume');">
          <i class="fa-solid fa-globe pr-2"></i> <b><liferay-ui:message key="DATA_BANK_ACCORDIAN"/></b>
        </a>
      </li>
      <li class="nav-item">
        <a class="nav-link" data-toggle="tab" href="#tab4" id="accor4" onClick="getBanksByCategory('SMS');">
          <i class="fa-solid fa-comment-sms pr-2"></i> <b><liferay-ui:message key="SMS_BANK_ACCORDIAN"/></b>
        </a>
      </li>
    </ul>

    <div class="tab-content">
      <div class="tab-pane fade show active" id="tab1">
        <table class="alepo-block1" id="walletbankssection" width="100%"></table>
      </div>
      <div class="tab-pane fade" id="tab2">
        <table class="alepo-block1" id="timebankssection" width="100%"></table>
      </div>
      <div class="tab-pane fade" id="tab3">
        <table class="alepo-block1" id="datavolumebankssection" width="100%"></table>
      </div>
      <div class="tab-pane fade" id="tab4">
        <table class="alepo-block1" id="smsbankssection" width="100%"></table>
      </div>
    </div>

    <table>
      <tr>
        <td><input type="hidden" name="subscriptionIdentifierForBanks" class="subscriptionIdentifierForBanks" /></td>
        <td><input type="hidden" name="bankCategory" class="bankCategory"/></td>
      </tr>
    </table>
    <input type="submit" style="display: none;" class="save1-button"/>
  </div>
</form>
