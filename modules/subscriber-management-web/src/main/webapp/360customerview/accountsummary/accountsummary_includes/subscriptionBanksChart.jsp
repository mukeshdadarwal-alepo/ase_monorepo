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
		setupDropdowns();
	});
	
function getBanksByCategory(bankCategory) {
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
        beforeSend: function() {
            actionHTML = $('#banksfrm').find('.actions').html();
            $('#banksfrm').find('.actions').html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
            return true;
        },
        success: function(data) {
            var html = '';
            var nobanks = false;
            if (data.statusCode == 0) {
                var dataObject = JSON.parse(data.additional.jsonBanksList);
                if (dataObject != '') {
                    $.each(dataObject, function(index, value) {
                        var data = dataObject[index];
                        var usedPercentage = data.usagePercentage;
                        var total = 100 - usedPercentage;
                        var validityDate = '' + data.validityDate;
                        var totalWithUnit = data.totalWithUnit;
                        var usageWithUnit = data.usageWithUnit;
                        var creditLimitStringWithSpace =data.creditLimitString;
                        var creditLimitUsedWithSpace = data.creditLimitUsed;
                        if(bankCategory == "Time")
                        {
                        totalWithUnit = convertToLargestTimeUnit(data.totalWithUnit);
                        usageWithUnit = convertToLargestTimeUnit(data.usageWithUnit);
                        creditLimitStringWithSpace =convertToLargestTimeUnit(data.creditLimitString);
                        creditLimitUsedWithSpace = convertToLargestTimeUnit(data.creditLimitUsed);
                        }
                        else if(bankCategory=="Data Volume")
                        {
                        totalWithUnit = convertToLargestUnit(data.totalWithUnit);
                        usageWithUnit = convertToLargestUnit(data.usageWithUnit);
                        creditLimitStringWithSpace =convertToLargestUnit(data.creditLimitString);
                        creditLimitUsedWithSpace = convertToLargestUnit(data.creditLimitUsed);
                        }
                        html += '<div class="banks"><div class="row pb-2">';
                        html += '<div class="col-md-12 main-text">';
                        html += '' + data.bankName + '';
                        if(data.isUnlimitedBank == 1 ){
                        }else{
                        html += '<div class="custom-dropdown">';
                        html += '<i class="fa-solid fa-sliders dropdown-toggle px-3 ml-2 py-2"></i>';
                        html += '<div class="dropdown-menu">';
                        if(${cusPojo.subscriber.isPrepaid}){
                        <%if(isShowable("bankadjust")) { %>
                        html += '<a href="javascript: void(0);"    class="bank_adjust" '
                       	+ ' onclick=\'modalPopup("<liferay-ui:message key="POST_BANK_CR_DB" />", "<%=bankAdjustURL%>&identifierName='+identifierName+'&identifierValue='+identifierValue+'&bankInstanceIndex='+data.bankInstanceIndex + '", 450, 490);\'>Adjust Allowance</a> ';
                        <% } %>
                        <%if(isShowable("validityadjust")) { %>
                        html += '<a href="javascript: void(0);" class="bank_validity_adjust" '
                        + ' onclick=\'modalPopup("<liferay-ui:message key="ADJUST_VALIDITY" />", "<%=bankValidityAdjustURL%>&identifierName='+identifierName+'&identifierValue='+identifierValue+'&bankName=' +data.bankName + '&bankInstanceIndex='+data.bankInstanceIndex + '", 450, 490);\'>Adjust Validity</a> ';
                        <% } %>
                        }else{
                        <%if(isShowable("bankadjust")) { %>
                        html += '<a href="javascript: void(0);"    class="bank_adjust" '
                        + ' onclick=\'modalPopup("<liferay-ui:message key="POST_BANK_CR_DB" />", "<%=bankAdjustURL%>&identifierName='+identifierName+'&identifierValue='+identifierValue+'&bankInstanceIndex='+data.bankInstanceIndex + '", 450, 490);\'>Adjust Allowance</a>';
                        <% } %>
                        }
                        }
                        html += '</div>';
                        html += '</div>';
                        html += '</div>';
                        html += '</div>';
                        html += '<div class="row px-3 bankpercent">';
                        html += '    <div class="col-lg-3 col-6 mb-2">';
                        html += '<div class="row">';
                        if(bankCategory == "Data Volume")
                        {
                        html += '<label class="font-small gray-text">Remaining Data</label>';
                        }
                        else
                        {
                        html += '<label class="font-small gray-text">Remaining Balance</label>';
                        }
                        html += '</div>';
                        html += '        <div class="row font-small pl-1">';
                        html +=              totalWithUnit;
                        html += '        </div>';
                        html += '        <div class="row">';
                        html += '            <label class="gray-text">Expires On :</label> ';
                        html += '        <div class="gray-text text-pad pl-1">';
                        html +=              validityDate;
                        html += '        </div>';
                        html += '        </div>';
                        html += '    </div>';
                        html += '    <div class="col-lg-3 col-6">';
                        html += '        <div class="row">';
                        if(bankCategory =="Data Volume")
                        {
                        html += '<label class="font-small gray-text">Used Data</label>';
                        }
                        else
                        {
                        html += '<label class="font-small gray-text">Used Balance</label>';
                        }
                        html += '        </div>';
                        html += '        <div class="row font-small pl-1">';
                        html +=              usageWithUnit;
                        html += '        </div>';
                        html += '    </div>';
                        html += '    <div class="col-lg-3 col-6">';
                        html += '        <div class="row">';
                        html += '            <label class="font-small gray-text">Total Credit Limit</label>';
                        html += '        </div>';
                        html += '        <div class="row font-small pl-1">';
                        html +=              creditLimitStringWithSpace;
                        html += '        </div>';
                        if (data.creditLimitString && data.creditLimitString !== '$0.00' && data.creditLimitString !== '0 KB' && data.creditLimitString !== '0' && data.creditLimitString !== '0S' && data.creditLineValidity && data.creditLineValidity.trim() !== '') {
                            html += '        <div class="row">';
                            html += '            <label class="gray-text">Valid Up to :</label>';
                            html += '        <div class="gray-text text-pad pl-1">';
                            html +=              data.creditLineValidity;
                            html += '        </div>';
                            html += '        </div>';
                        }
                        html += '    </div>';
                        html += '    <div class="col-lg-3 col-6">';
                        html += '        <div class="row">';
                        html += '            <label class="font-small gray-text">Used Credit Limit</label>';
                        html += '        </div>';
                        html += '        <div class="row font-small pl-1">';
                        html +=              creditLimitUsedWithSpace;
                        html += '        </div>';
                        html += '    </div>';
                        html += '</div></div>';
                    });
                } else {
                    html += '<div style="text-align:center"><label> No Banks </label></div>';
                    nobanks = true;
                }

                // Clear the existing content in the respective section before appending new content
                if (bankCategory == 'Wallet') {
                    $('#walletbankssection').empty().append(html);
                    setupDropdowns();
                }
                if (bankCategory == 'Time') {
                    $('#timebankssection').empty().append(html);
                    setupDropdowns();
                }
                if (bankCategory == 'Data Volume') {
                    $('#datavolumebankssection').empty().append(html);
                    setupDropdowns();
                }
                if (bankCategory == 'SMS') {
                    $('#smsbankssection').empty().append(html);
                    setupDropdowns();
                }

                $('#banksfrm').before('<span class="response portlet-msg-success"> ' + data.statusText + ' </span>');
                $('#banksfrm').find('.actions').html(actionHTML);
            } else {
                var msgString = '<span class="response portlet-msg-error"> ' + data.statusText + '</span>';
                $('#banksfrm').find('.actions').html(msgString);
            }
        },
        error: function(data) {
            $('#banksfrm').before('<span class="response portlet-msg-error"> Unknown Error </span>');
            $('#banksfrm').find('.actions').html(actionHTML);
            if ($('#banksfrm').parents('.ui-dialog-container').length == 0) {
                var top = $('.response').position().top;
                $(window).scrollTop(top - 50);
            }
        }
    });
}
function convertToLargestUnit(value) {
    if (typeof value !== 'string' || $.trim(value) === '') {
        return '0 KB';
    }
    var parts = value.toLowerCase().replace(/,/g, '').split(/\s+|:/);
    var totalBytes = 0;

    var units = {
        'b': 1,
        'kb': 1024,
        'mb': 1024 * 1024,
        'gb': 1024 * 1024 * 1024,
        'tb': 1024 * 1024 * 1024 * 1024
    };

    for (var i = 0; i < parts.length; i += 2) {
        var num = parseFloat(parts[i]);
        var unit = parts[i + 1] || 'kb';  // Default to KB if no unit is specified

        if (!isNaN(num) && units.hasOwnProperty(unit)) {
            totalBytes += num * units[unit];
        }
    }

    var tb = totalBytes / (1024 * 1024 * 1024 * 1024);
    var gb = totalBytes / (1024 * 1024 * 1024);
    var mb = totalBytes / (1024 * 1024);
    var kb = totalBytes / 1024;

    if (tb >= 1) {
        return tb.toFixed(2).replace(/\.?0+$/, '') + ' TB';
    } else if (gb >= 1) {
        return gb.toFixed(2).replace(/\.?0+$/, '') + ' GB';
    } else if (mb >= 1) {
        return mb.toFixed(2).replace(/\.?0+$/, '') + ' MB';
    } else {
        // Ensure we don't lose precision for small KB values
        return (Math.round(kb * 1000) / 1000).toFixed(2).replace(/\.?0+$/, '') + ' KB';
    }
}
function convertToLargestTimeUnit(value) {
    if (typeof value !== 'string' || $.trim(value) === '') {
        return '0s'; // Return a default value for invalid input
    }

    var parts = value.match(/(\d+)\s*([dhms])/gi) || [];
    var result = [];

    var unitMap = {
        'd': 'd',
        'h': 'hrs',
        'm': 'mins',
        's': 's'
    };

    for (var i = 0; i < parts.length; i++) {
        var match = parts[i].match(/(\d+)\s*([dhms])/i);
        if (match) {
            var num = parseInt(match[1], 10);
            var unit = match[2].toLowerCase();
            if (unitMap.hasOwnProperty(unit)) {
                result.push(num + unitMap[unit]);
            }
        }
    }
    return result.join(' ');
}

function addSpaceToCurrency(value) {
    var currencySymbol = value.match(/[^\d.]/g)?.join('') || '';
    var numericValue = value.replace(/[^\d.]/g, '');
    return currencySymbol + ' ' + numericValue;
}

function formatCreditLimitUsed(currencySymbol, creditLimitUsed) {
    var creditLimitUsedWithUnit = currencySymbol + ' ' + creditLimitUsed;
    // Add .00 if no decimals are present
    if (!creditLimitUsed.includes('.')) {
        creditLimitUsedWithUnit += '.00';
    }
    return creditLimitUsedWithUnit;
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

    function setupDropdowns() {
        document.querySelectorAll('.custom-dropdown .dropdown-toggle').forEach(function(dropdownToggle) {
            dropdownToggle.addEventListener('click', function(e) {
                e.stopPropagation();
                let dropdown = this.parentNode;
                dropdown.classList.toggle('show');
            });
        });

        document.addEventListener('click', function(e) {
            if (!e.target.matches('.dropdown-toggle')) {
                document.querySelectorAll('.custom-dropdown.show').forEach(function(openDropdown) {
                    openDropdown.classList.remove('show');
                });
            }
        });
    }
</script>
<form id="banksfrm" name="<portlet:namespace/>fm" action="<%=actionURL2 %>" method="POST">
  <div id="usage-tab" class="container-fluid px-0 alepo-bootstrap-tab pb-1">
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
