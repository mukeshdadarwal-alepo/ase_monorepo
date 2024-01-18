


<link rel="stylesheet" type="text/css" href="/wintersky-theme/css/ase/jprogress.css">
<script src="/wintersky-theme/javascript/ase/jprogress.js"></script>
<style>
.alepo-block table{
	font: 12px "Open Sans",sans-serif
}
#block4{
	margin-top:30px;
}
.banks-info{
	padding-bottom:5px;
}
.Credit-Limit-Icon2{
	width:23px;
	height:23px;
}
.tooltip {
    position: relative;
    display: inline-block;
    border-bottom: 0px;
    opacity: 1;
}

.tooltip .tooltiptext {
    visibility: hidden;
    width: 140px;
    background-color: #555;
    color: #fff;
    text-align: center;
    border-radius: 6px;
    padding: 5px 0;
    position: absolute;
    z-index: 1;
    bottom: 125%;
    left: 50%;
    margin-left: -60px;
    opacity: 0;
    transition: opacity 1s;
}

.tooltip .tooltiptext::after {
    content: "";
    position: absolute;
    top: 100%;
    left: 50%;
    margin-left: -5px;
    border-width: 5px;
    border-style: solid;
    border-color: #555 transparent transparent transparent;
}

.tooltip:hover .tooltiptext {
    visibility: visible;
    opacity: 1;
}
.progressbarsone1{
	position: relative;  
	text-align: right;
	height: 25px;    
    border-style: solid;
    border-color: #ebebe0;
    color:#0000;
	font-weight: bold;
	background-color: #cbdaf9;
	padding-right: 20px;
	line-height: 22px;
}

.progressbarsone2{
	position: relative;  
	text-align: right;
	height: 25px;    
    border-style: solid;
    border-color: #ebebe0;
    color:#0000;
	font-weight: bold;
	background-color: #5f8ff0;
	padding-right: 20px;
	line-height: 22px;
}

.mybar{
	position: absolute;    
    height: 100%;
	text-align: right;
    background-color: #5f8ff0;
	padding-right: 20px;
	line-height: 22px;
}

.accordian1{
    text-align: center;
    width: 100%;
    padding-top: 3px;
    padding-bottom: 3px;
    border-style: solid;
    border-color: #ebebe0 ;
    color:#ffffff ;
	border-radius: 9px; 
	-moz-border-radius: 9px; 
	-webkit-border-radius: 9px; 
	border: 2px solid #ebebe0;
}

.bank-block{
display:none;
}

.service-block {	
	display:none;
}
.alepo-block tr td:last-child {
	padding-left:4px;
}

.alepo-block1 tr td {
	padding: 0px;
	vertical-align: top;
}

</style>
<%
	
	actionURL2.setParameter("mvcPath", "/360customerview/view.jsp");
	actionURL2.setParameter("CMD","getBanksBySubscriberIdentiferAndCategory");	
	actionURL2.setParameter("subscriberIndex",String.valueOf(subscriberIndex));	
	
%>

<script type="text/javascript">
	jQuery(document).ready(function(){
		var categories = ['Time', 'Data Volume', 'SMS'];
		for(var i = 0; i < categories.length; i ++){
			var category = categories[i];
			getBanksByCategory(category);
		}
		$("#accor1").click();		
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
					$('#banksfrm').find('.actions').html('<span class="processing">&nbsp;</span>');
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
												 + ' onclick=\'modalPopup("<liferay-ui:message key="POST_BANK_CR_DB" />", "${bankAdjustURL }&identifierName='+identifierName+'&identifierValue='+identifierValue+'&bankInstanceIndex='+data.bankInstanceIndex + '" );\'>Allowance</a> ';
												<% } %>
												//SER-8470 Validity adjustment link is not visible in CRM 360 view for any bank
											<%if(isShowable("bankadjust") && isShowable("validityadjust")) { %>
												html += ' | ';
											<% } %>
											<%if(isShowable("validityadjust")) { %>
												html += '<a href="javascript: void(0);"  style="color:#0080C0"  class="bank_validity_adjust" '
												 + ' onclick=\'modalPopup("<liferay-ui:message key="ADJUST_VALIDITY" />", "${bankValidityAdjustURL }&identifierName='+identifierName+'&identifierValue='+identifierValue+'&bankName=' +data.bankName + '&bankInstanceIndex='+data.bankInstanceIndex + '" );\'>Validity</a> ';
											<%}%>
											html += '</td>';
										<%}%>
									}
									else{
										<%if(isShowable("bankadjust")) { %>
								html += '<td> Adjust '
										 + '<a href="javascript: void(0);"    class="bank_adjust" '
										 + ' onclick=\'modalPopup("<liferay-ui:message key="POST_BANK_CR_DB" />", "${bankAdjustURL }&identifierName='+identifierName+'&identifierValue='+identifierValue+'&bankInstanceIndex='+data.bankInstanceIndex + '" );\'>Allowance</a> '
										 + '</td>';
										<%}%>
									}
								}									 								
								html += '</tr>'
									 +'<tr  class="bankPercent">'
									 + '<td colspan="2">';
									if(data.isCreditLimitUsed == 'false'){
										if(usedPercentage == 0){
											html += '<div class="progressbarsone2">' +  totalWithUnit + '</div>' ;		
												}else{
													if(usedPercentage <= 20){
											html += '<div class="progressbarsone1">' +  '<div class="mybar" style="width:75%">' + totalWithUnit + '</div>' + usageWithUnit +      '</div>' ;	
												}else{
											html += '<div class="progressbarsone1">' +  '<div class="mybar" style="width: ' + total + '%">' + totalWithUnit + '</div>' + usageWithUnit +      '</div>' ;
										}}}
									if(data.isCreditLimitUsed == 'true'){
								html += '<div class="progressbarsone1" style="background-color:#fde78e">' +  '<div class="mybar" style="width: ' + total + '%; background-color:#f99e22">' + totalWithUnit + '</div>' + usageWithUnit +      '</div>' ;								
									 }	
								if(data.isCreditLimitUsed == 'true'){	 
								html += '<div style="text-align:right" class="banks-info"> ' + '<font color="red" size="1"> <b> (Credit Limit in use) </b></font>  ' +   validityDate + '</div> </div>'
								}else{
									html += '<div style="text-align:right" class="banks-info"> ' +  validityDate + '</div>'
								}
								html += '</td>' 	
									 + '<td> </td>'
									 + '<td>' 									
									 + '<div class="tooltip">'			    													
									 + 	'<img src="/wintersky-theme/images/ase/Credit-Limit-Icon2.png" class="Credit-Limit-Icon2" />'
									 +		'<span class="tooltiptext">'
									 + 			'"Total Credit Limit "' + data.creditLimitString +'<br/>'
									 +			'"Valid Up to "' + data.creditLineValidity + '<br/>'
									 +			 '"Used Credit Limit "' +  data.creditLimitUsed		
									 +		'</span>	'									 
									 + '</div>'		
									 + '</td>'
									 +'</tr>'
									 ;								
							});
						}else{
							html += '<tr style="text-align:center"> <td> No Banks </td> </tr>';	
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
							/*if(nobanks){
								$("#accor1").hide();
								$('#walletbankssection').hide();
							}else{
								$("#accor1").show();
								$('#walletbankssection').show();
								
							}*/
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
							/*if(nobanks){
								$("#accor2").hide();
								$('#timebankssection').hide();
							}else{
								$("#accor2").show();
								$('#timebankssection').show();
								
							}*/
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
							/*if(nobanks){
								$("#accor3").hide();
								$('#datavolumebankssection').hide();
							}else{
								$("#accor3").show();
								$('#datavolumebankssection').show();
								
							}*/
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
							/*if(nobanks){
								$("#accor4").hide();
								$('#smsbankssection').hide();
							}else{
								$("#accor4").show();
								$('#smsbankssection').show();
								
							}*/
						}
						
						$('#banksfrm').parent('<filedset>').before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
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
					$('#banksfrm').parent('<filedset>').before('<span class="response portlet-msg-error"> Unkown Error </span>');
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
<form id="banksfrm"  name="<portlet:namespace/>fm" action="<%=actionURL2 %>" method="POST">
<filedset width="100%">
	<div style="background-color:#EFEFEF"> 
	<a href="javascript:void(0)"> <div class="accordian1" id="accor1" onClick="getBanksByCategory('Wallet');" style="background-color:#616378"> <b><liferay-ui:message key="WALLET_BANK_ACCORDIAN"/> </b> </div> </a>		
		<table class="alepo-block1" id="walletbankssection" width="100%" style="background-color:#EFEFEF"> </table> 
	<a href="javascript:void(0)"> <div class="accordian1" id="accor2" onClick="getBanksByCategory('Time');" style="background-color:#616378 "> <b> <liferay-ui:message key="TIME_BANK_ACCORDIAN"/>	</b></div> </a>	
		<table class="alepo-block1" id="timebankssection" width="100%"> </table>
	<a href="javascript:void(0)"> <div class="accordian1" id="accor3" onClick="getBanksByCategory('Data Volume');" style="background-color:#616378 "><b>  <liferay-ui:message key="DATA_BANK_ACCORDIAN"/>  </b>	</div> </a>	
		<table class="alepo-block1" id="datavolumebankssection" width="100%"> </table>
	<a href="javascript:void(0)"><div class="accordian1" id="accor4" onClick="getBanksByCategory('SMS');" style="background-color:#616378 "> <b> <liferay-ui:message key="SMS_BANK_ACCORDIAN"/> </b> </div> </a>	
		<table class="alepo-block1" id="smsbankssection" width="100%"> </table>		
	 <table>
		<tr> 
			<td > <input type="hidden" name="subscriptionIdentifierForBanks" class="subscriptionIdentifierForBanks" /> </td>
			<td > <input type="hidden" name="bankCategory" class="bankCategory"/> </td>
		</tr>		
	</table>
	<input type="submit" style="display: none;" class="save1-button"/>		
</div>
</filedset>
</form>