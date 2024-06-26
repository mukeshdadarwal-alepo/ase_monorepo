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
            $.ajax({
                dataType: 'json',
                type: "POST",
                url: '<%=actionURL2%>' + "&" + "subscriptionIdentifierForBanks" + "=" + $(".subscriptionIdentifierForBanks").val() + "&" + "bankCategory" + "=" + $(".bankCategory").val(),
                data: {},
                beforeSend: function(){
                    actionHTML = $('#banksfrm').find('.actions').html();
                    $('#banksfrm').find('.actions').html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
                    return true;
                },
                success: function(data) {
                    var html = '';
                    var nobanks = false;
                    if(data.statusCode == 0) {
                        var dataObject = JSON.parse(data.additional.jsonBanksList);
                        if(dataObject != ''){
                            $.each(dataObject, function(index, value) {
                                var data = dataObject[index];
                                var usedPercentage = data.usagePercentage;
                                var total = 100 - usedPercentage;
                                var totalWithUnit;
                                var validityDate = 'Upto ' + data.validityDate;
                                if(data.isUnlimitedBank == 1) {
                                    totalWithUnit = "Unlimited";
                                } else {
                                    totalWithUnit = data.totalWithUnit;
                                }
                                var usageWithUnit = data.usageWithUnit;
                                html += '<div class="banks"><div class="row pb-2">';
                                html += '<div class="col-md-12 main-text">';
                                html += '' + data.bankName + '';
                                html += '</div>';
                                html += '</div>';
                                html += '<div class="row px-3 bankpercent">';
                                html += '    <div class="col-md-3">';
                                html += '        <div class="row">';
                                html += '            <label class="font-small">Remaining Data</label>';
                                html += '        </div>';
                                html += '        <div class="row font-big">';
                                html +=              totalWithUnit;
                                html += '        </div>';
                                html += '        <div class="row">';
                                html += '            <label >Expires On :</label> ';
                                html += '        </div>';
                                html += '        <div class="row">';
                                html +=              validityDate;
                                html += '        </div>';
                                html += '    </div>';
                                html += '    <div class="col-md-3">';
                                html += '        <div class="row">';
                                html += '            <label class="font-small">Used Data</label>';
                                html += '        </div>';
                                html += '        <div class="row font-big">';
                                html +=              usageWithUnit;
                                html += '        </div>';
                                html += '    </div>';
                                html += '    <div class="col-md-3">';
                                html += '        <div class="row">';
                                html += '            <label class="font-small">Total Credit Limit</label>';
                                html += '        </div>';
                                html += '        <div class="row font-big">';
                                html +=              data.creditLimitString;
                                html += '        </div>';
                                if (data.creditLimitString && data.creditLimitString !== '$0.00') {
                                    html += '        <div class="row font-small">';
                                    html += '            <label>Valid Up to :</label>';
                                    html += '        </div>';
                                    html += '        <div class="row">';
                                    html +=              data.creditLineValidity;
                                    html += '        </div>';
                                }
                                html += '    </div>';
                                html += '    <div class="col-md-3">';
                                html += '        <div class="row">';
                                html += '            <label class="font-small">Used Credit Limit</label>';
                                html += '        </div>';
                                html += '        <div class="row font-big">';
                                html +=              data.creditLimitUsed;
                                html += '        </div>';
                                html += '    </div>';
                                html += '</div></div>';
                            });
                        } else {
                            html += '<div style="text-align:center"><label> No Banks </label></div>';
                            nobanks = true;
                        }

                        if(bankCategory == 'Wallet'){
                            $("#walletbankssection .banks").remove();
                            $('#walletbankssection').append(html);
                        }
                        if(bankCategory == 'Time'){
                            $("#timebankssection .banks").remove();
                            $('#timebankssection').append(html);
                        }
                        if(bankCategory == 'Data Volume'){
                            $("#datavolumebankssection .banks").remove();
                            $('#datavolumebankssection').append(html);
                        }
                        if(bankCategory == 'SMS'){
                            $("#smsbankssection .banks").remove();
                            $('#smsbankssection').append(html);
                        }

                        $('#banksfrm').before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
                        $('#banksfrm').find('.actions').html(actionHTML);
                    } else {
                        var msgString = '<span class="response portlet-msg-error"> '+ data.statusText + '</span>';
                        $('#banksfrm').find('.actions').html(msgString);
                    }
                },
                error: function(data) {
                    $('#banksfrm').before('<span class="response portlet-msg-error"> Unknown Error </span>');
                    $('#banksfrm').find('.actions').html(actionHTML);
                    if($('#banksfrm').parents('.ui-dialog-container').length == 0){
                        var top = $('.response').position().top;
                        $(window).scrollTop(top - 50);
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

    <div class="tab-content pt-3">
      <div class="tab-pane fade show active" id="tab1">
        <div class="alepo-block1" id="walletbankssection" width="100%"></div>
      </div>
      <div class="tab-pane fade" id="tab2">
        <div class="alepo-block1" id="timebankssection" width="100%"></div>
      </div>
      <div class="tab-pane fade" id="tab3">
        <div class="alepo-block1" id="datavolumebankssection" width="100%"></div>
      </div>
      <div class="tab-pane fade" id="tab4">
        <div class="alepo-block1" id="smsbankssection" width="100%"></div>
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
