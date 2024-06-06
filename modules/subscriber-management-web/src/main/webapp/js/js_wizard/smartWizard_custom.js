
var validator;
var actionHTML ;
var nameSpaceExtract;

$(document).ready(function(){	
		
	$("#selMulti").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	
	makeAjaxSubmit('releaseId',true,true);
	validator = $( "#releaseId" ).validate();
	$("ul").addClass("actionTopBarUl");
	
     $('#wizard').smartWizard({
        onLeaveStep:leaveAStepCallback,
		cycleSteps: false
	
    });
	
  Liferay.Portlet.ready(
       function(portletId, node) {
		nameSpaceExtract='_'+portletId+'_';
   }
);
 
   $(".buttonFinish").click(function(){
		if(validator.valid()){
        $("a", $('#releaseId').find('.actionBar')).hide();
		$('#releaseId').find('.actionBar').append($("<div class='processingdiv'>"+'<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>'+"</div>"));
		}
    });	
	$(".stepContainer",".content").each(function(){
		$(this).css('height','auto');
		$(this).css('position','relative');	
	});

});

function onfailureExecute(data){
	$(".processingdiv",$('#releaseId').find('.actionBar')).remove(); 
	$("a", $('#releaseId').find('.actionBar')).show(); 
}

  function leaveAStepCallback(obj, context)
 {		
       
      	$selectedTab = $(">div:visible:first",$(".stepContainer.content"));	
	 var isValid =true;       

	 
	$selectedTab.find(':input:not("[type=checkbox]")').each(function (i, item) {
           
		var result = validator.check(item);
		   
		if ((result !=null && result == false) && !validator.element(item)){
                 	isValid = false;
		}
        
	});
          
     
	if(isValid ){
                
          if(context.toStep==5){   
        	  var date= $('[name=dateOfBirth]').val();
              if(date!=""){
				date = Date.parse(date);
				date = toOnlyDateFormat(date);
                                    }    
				var zip=$('[name='+nameSpaceExtract+'zip]').val();

				var city=$('[name='+nameSpaceExtract+'city]').val();
				if(zip!="" && city!=""){
				   $(".cityzip").html(city+"-"+zip);
				 }else{
				   $(".cityzip").html(city+" "+zip);
				 }
 
			$('.firstName').html($('[name='+nameSpaceExtract+'firstName]').val());
			$('.middleName').html($('[name='+nameSpaceExtract+'middleName]').val());
			$('.lastName').html($('[name='+nameSpaceExtract+'lastName]').val());
			$('.salutation').html($('[name='+nameSpaceExtract+'salutation]').val());
			$('.address1').html($('[name='+nameSpaceExtract+'address1]').val());
			$('.address2').html($('[name='+nameSpaceExtract+'address2]').val());
			 $('.companyName').html($('[name='+nameSpaceExtract+'company]').val());
			 $('.dateOfBirth').html(date);
			 $('.service').html($('[name='+nameSpaceExtract+'service]').val());
			 $('.option').html($('[name='+nameSpaceExtract+'option]').val());
			 $('.Parameter').html($('[name='+nameSpaceExtract+'Parameter]').val());
			
			 if($('[name='+nameSpaceExtract+'enableSelfCare]').val()=='true'){
			 $('.enableSelfCare').html('<img src="/subscriber-management-5.2.3.1/html/images/images_wizard/right.jpg" />');
			 }else{
			 $('.enableSelfCare').html('<img src="/subscriber-management-5.2.3.1/html/images/images_wizard/false.png" />');
			 }
			 
			 $('.isMBR').html($('[name='+nameSpaceExtract+'isMBR] option:selected').html());
			 if($('[name='+nameSpaceExtract+'isMBR] option:selected').val()==2){
			     
			 $('.mbrUserIndexlabel').css("display","block");
			 $('.mbrUserIndex').css("display","block");
			 $('.mbrUserIndex').html($('#name').val());
			 }else
			 {
			  $('.mbrUserIndexlabel').css("display","none");
			 $('.mbrUserIndex').css("display","none");
			 $('.mbrUserIndex').html();
			 }
				 
			var textToAppend = "";
			var selMulti = $('[name='+nameSpaceExtract+'discountPolicyIndex_Check]').each(function(){
			if($(this).parent().attr("class")=='checked'){
			   textToAppend += (textToAppend == "") ? "" : ",";
			   textToAppend += $(this).attr("optionval");   
			   }								   
			 });
			 $(".discountPolicyIndex").html(textToAppend);
			 $('.preferredCurrency').html($('[name='+nameSpaceExtract+'preferredCurrency]').val());
			 $('.paymentMethod').html($('[name='+nameSpaceExtract+'paymentMethod] option:selected').html());
			 $('.confirmpassword').html($('[name=confirmPassword]').val());
			 $('.gracePeriodDays').html($('[name='+nameSpaceExtract+'gracePeriodDays]').val());
			 $('.language').html($('[name='+nameSpaceExtract+'language]').val());
			 $('.referredByUser').html($('[name='+nameSpaceExtract+'referredByUserId]').val());                                                                              
		    if($('[name='+nameSpaceExtract+'promotionalCode]').val()!=null){
		        $('.promotionalCodeValue').html($('[name='+nameSpaceExtract+'promotionalCode]').val());
		       } 
			if( $('[name=country]').val()!=0){
			   $('.country').html($('[name=country] option:selected').html());
			if($('[name=state]').val()!=0){
			$('.state').html($('[name=state] option:selected').html());
		    }
		   }
		   $('.userCategory').html($('[name='+nameSpaceExtract+'userCategory] option:selected').html());
		   $('.userSubCategory').html($('[name='+nameSpaceExtract+'userSubCategory] option:selected').html());
		   $('.mobile').html($('[name='+nameSpaceExtract+'mobile]').val());
		   $('.phoneHome').html($('[name='+nameSpaceExtract+'phoneHome]').val());
		   $('.email').html($('[name='+nameSpaceExtract+'email]').val());
		   $('.phoneWork').html($('[name='+nameSpaceExtract+'phoneWork]').val());
		   $('.userId').html($('[name='+nameSpaceExtract+'subscriberId]').val());
		   $('.userIdentificationNo').html($('[name='+nameSpaceExtract+'userIdentificationNo]').val());
		   $('.password').html($('[name=password]').val());
		   var productName=$('[name='+nameSpaceExtract+'productName] option:selected').html();
		   $('.productName').html(productName);			
		   
			var customFieldsHtml='<div class="content-tab"><h2><label>Additional Details</label></h2><table class="taglib-search-iterator">';
			var counter = 1;
			customFieldsHtml +="<tr>";
			$("[name^='CUSTOMINFO']","#step-4").each(function(){
			if($.trim($(this).val())!= ""){
			$("#customInfo").css("display","block");	
			
			customFieldsHtml +="<td width='15%;'>"+($(this).parent().prev().html())+"</td><td>"+$(this).val()+"</td>";
			if(counter%2 == 0){
				customFieldsHtml +="</tr>";
					}
					counter++;
			
				}
			});
			customFieldsHtml +="</tr>";
			
			customFieldsHtml +="</table></div>";
			$("#customInfo").html(customFieldsHtml );	
			
			var currency = document.getElementById("currency").value;
			var totalPeriodFees = 0.0;
			var totalSetupFees = 0.0;
			var totalDepositFees = 0.0;
			var decimalPlaces = document.getElementById("decimalPlaces").value;
			var serviceHtml='<style>.subscriptioninfo td {border: 1px solid #CCC;} ul li, ol ul li {list-style: disc;}</style>'+
							'<br><table class="subscriptioninfo" style="width:100%;border-collapse: collapse;" name="subscriptionInfoTable">'+
							'<caption class="px-5"><b>Plan : </b><p id="productName" style="display:inline;">'+productName+'</p></caption>'+
                            '<tr style="background-color: #dddddd;"><td><label style="text-align: center;">Sr.No</label></td><td><label style="text-align: center;">Service</label></td><td><label style="text-align: center;">Service Option</label></td><td style="width:12%;"><label style="text-align: left; margin-left:35px;;">Period<br>Fees ('+currency+')</label></td><td style="width:12%;"><label style="text-align: center;">Setup<br>Fees ('+currency+')'+
                            '</label></td><td style="width:12%;"><label style="text-align: center;">Deposit<br>Fees ('+currency+')</label></td></tr>';
                            
            var counter = 1;                
            $('#service-renderer [type=radio]').each(function(){
				if($(this).is(":checked")){
				
				var serviceName=$(this).attr('optionname').split('@')[0];
				var optionName=$(this).attr('optionname').split('@')[1];
				var serviceoptionindex=$(this).attr('counterval');
				var periodfeeName=document.getElementsByClassName("PeriodFee_"+serviceoptionindex);
				var actual_periodfeeAmount=document.getElementsByClassName("Actual_PeriodFee_"+serviceoptionindex);
				var setupfeeName=document.getElementsByClassName("SetupFee_"+serviceoptionindex);
				var actual_setupfeeAmount=document.getElementsByClassName("Actual_SetupFee_"+serviceoptionindex);
				var depositfeeName=document.getElementsByClassName("DepositFee_"+serviceoptionindex);
				var actual_depositfeeAmount=document.getElementsByClassName("Actual_DepositFee_"+serviceoptionindex);
					
			    serviceHtml+='<tr><td style="text-align: center">'+counter+'</td><td><label style="text-align: left;">Name : </label><p id="serviceName_SOIndex_'+serviceoptionindex+'" style="display:inline;">'+serviceName+'<p><label style="text-align: left;">Parameters :</label></p>';
			                 
			 var optionElementName=$(this).attr('name');
			 $('#service-renderer [name=parameterName_'+optionElementName+']').each(function(){
			 	if($(this).attr('displayType')!=4){
				serviceHtml+='<p id="parameterName_SOIndex_'+serviceoptionindex+'_'+$(this).val()+'" style=display:inline;">'+$(this).val()+'</p> :<p id="parameterValue_SOIndex_'+serviceoptionindex+'_'+$(this).val()+'" style="display:inline;">'+$('[name=parameterValue_'+optionElementName+'_'+$(this).val()+']').val()+'</p><br>';
				}
			});
			 serviceHtml+='</td><td style="text-align: center" id="optionName_'+serviceoptionindex+'">'+optionName+'</td><td style="text-align: center" id="periodFee_' + serviceoptionindex + '">'+'<style>.fee_border tr td {border:hidden;}</style>'+'<table class="fee_border">';
	           
				var maxLength = Math.max(periodfeeName.length, actual_periodfeeAmount.length);
					for (var i = 0; i < maxLength; i++) {
							
					    if (i < periodfeeName.length) {

							serviceHtml += '<tr><td style="text-align: left">'+periodfeeName[i].value+'</td>';
						} 
							
						if (i < actual_periodfeeAmount.length) {

						  serviceHtml += '<td style ="vertical-align: top">'+ currencyFormater(actual_periodfeeAmount[i].value, decimalPlaces) +'</td></tr>';
						  totalPeriodFees+=parseFloat(currencyFormater(actual_periodfeeAmount[i].value, decimalPlaces));
						} 
					}

				serviceHtml+='</table></td><td style="text-align: center" id="setupFee_'+serviceoptionindex+'">'+'<style>.fee_border tr td {border:hidden;}</style>'+'<table class="fee_border">';

					 maxLength=Math.max(setupfeeName.length,  actual_setupfeeAmount.length);
						for (var i = 0; i < maxLength; i++) {
							
							if (i < setupfeeName.length) {
									serviceHtml += '<tr><td style="text-align: left">'+setupfeeName[i].value+'</td>';
							 } 
							if (i < actual_setupfeeAmount.length) {
								    var actual_setupwaiveramount = document.getElementById(serviceName+"_SetupFeeWaiverAmount_"+setupfeeName[i].value)?.value ?? 0;						
									var totalSetupAfterWaiverDeduction = actual_setupfeeAmount[i].value - actual_setupwaiveramount;
									serviceHtml += '<td style ="vertical-align: top">'+ currencyFormater(totalSetupAfterWaiverDeduction, decimalPlaces) + '</td></tr>';	
									totalSetupFees+=parseFloat(currencyFormater(totalSetupAfterWaiverDeduction, decimalPlaces));
							 } 
						}
				serviceHtml+='</table></td><td style="text-align: center" id="depositFee_'+serviceoptionindex+'">'+'<style>.fee_border tr td {border:hidden;}</style>'+'<table class="fee_border">';

					maxLength=Math.max(depositfeeName.length,  actual_depositfeeAmount.length);
					    for (var i = 0; i < maxLength; i++) {
							
					        if (i < depositfeeName.length) {
									serviceHtml += '<tr><td style="text-align: left">'+depositfeeName[i].value+ '</td>';
							} 
							
							 if (i < actual_depositfeeAmount.length) {
								    var actual_depositwaiveramount = document.getElementById(serviceName+"_DepositWaiverAmount_"+depositfeeName[i].value) ?.value ?? 0;
									var totalDepositAfterWaiverDeduction = actual_depositfeeAmount[i].value - actual_depositwaiveramount;
									serviceHtml += '<td style ="vertical-align: top">' + currencyFormater(totalDepositAfterWaiverDeduction, decimalPlaces)+'</td></tr>';
									totalDepositFees+=parseFloat(currencyFormater(totalDepositAfterWaiverDeduction, decimalPlaces));
								 } 
							}
						serviceHtml+='</table></td>';
                counter++;         
			    }
			});
			totalPeriodFees = currencyFormater(totalPeriodFees,decimalPlaces);
			totalSetupFees = currencyFormater(totalSetupFees,decimalPlaces);
			totalDepositFees = currencyFormater(totalDepositFees,decimalPlaces);
			serviceHtml+='<tr><td></td><td style="text-align: center"><label style="text-align:center;">Total</label></td><td></td><td style="text-align: center" id="totalPeriodFee">'+totalPeriodFees+'</td>'+
			'<td style="text-align: center" id="totalSetupFee">'+totalSetupFees+'</td><td style="text-align: center" id="totalDepositFee">'+totalDepositFees+'</td></tr></table>';
			serviceHtml+='<br><div style="width: 49%; float:left; height:110px; background:#dddddd; margin:0.5%; color:black;">'+
						 '<br><label style="text-align: left">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Note :</label>'+
					     '<ul><li>Displayed payable amount is exclusive of discounts, taxes and proration.</li>'+
					     '<li>One time charges will be invoiced only for first period.</li></ul> </div>'+
                         '<div style="width: 49%; float:left; height:110px; background:#dddddd; margin:0.5%;">'+
                         '<br><table style="width:100%;"><tr><td style="width:75%;text-align:right;"><label>Monthly Recurring charges ('+currency+') :</label></td><td style="text-align:center;" id="monthlyRecurringCharges">'+totalPeriodFees+'</td></tr>'+
                         '<tr><td style="text-align:right;"><label>One Time Charges ('+currency+') :</label></td><td style="text-align:center;" id="totalOneTimeCharges">'+currencyFormater(parseFloat(totalSetupFees)+parseFloat(totalDepositFees),decimalPlaces)+'</td></tr>'+
                         '<tr><td colspan="2"><hr></td></tr>'+
                         '<tr><td style="text-align:right;"><label>Total Payable ('+currency+') :</label></td><td style="text-align:center;" id="totalPayableCharges">'+currencyFormater(parseFloat(totalPeriodFees)+parseFloat(totalSetupFees)+parseFloat(totalDepositFees),decimalPlaces)+'</td></tr>'+
                         '</table>'+
                         '</div>';
			$("#serviceview").html(serviceHtml);
		
        }  
	}
	return isValid ;
}


