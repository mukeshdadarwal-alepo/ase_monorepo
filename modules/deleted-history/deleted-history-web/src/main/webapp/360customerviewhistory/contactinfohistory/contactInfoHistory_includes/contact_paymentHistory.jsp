




<%

/*
	GET  Roles 
*/
	List<Role> userRoles = user.getRoles();
	String readOnlyAttr = "";
	for (Role userRole: userRoles){
		if  (userRole.getName().equalsIgnoreCase("customer service")){
			readOnlyAttr = "readOnly=\"readonly\"";
		}
	}
	

%>


<div id="paymentdetails<%=updatePage%>">
<fieldset>
	<legend><liferay-ui:message key="PAYMENT_DETAILS"/></legend>
	<div class="card">
    <form id="paymentdetails-fm<%=updatePage%>" name="<portlet:namespace/>fm" method="POST">
        <input type="hidden" name="<portlet:namespace/>userIndex" value="<%=usersHistoryObject.getUserIndex()%>" />
        <div class="row px-4 taglib-search-iterator">
            <div class="col-md-6 pb-2">
                <div class="row">
                    <div class="row px-4" id="bankInfoContainer">
                        <div class="col-md-6 pb-2">
                            <div class="row"><liferay-ui:message key="BANK_NAME"/></div>
                            <div class="row"><input type="text" name="<portlet:namespace/>bankName" value="<%= userDetailsHistoryObject.getBankName() %>" /></div>
                        </div>
                        
                        <div class="col-md-6 pb-2">
                            <div class="row"><liferay-ui:message key="BANK_ACCOUNT_NAME"/></div>
                            <div class="row"><input type="text" name="<portlet:namespace/>bankAccountName" value="<%= userDetailsHistoryObject.getBankAccountName()%>" /></div>
                        </div>
                        <div class="col-md-6 pb-2">
                            <div class="row"><liferay-ui:message key="BANK_ADDRESS"/></div>
                            <div class="row"><textarea name="<portlet:namespace/>bankAddress" ><%= userDetailsHistoryObject.getBankAddress()%></textarea></div>
                        </div>                    
                        <div class="col-md-6 pb-2">
                            <div class="row"><liferay-ui:message key="CREDIT_CARD_NUMBER"/> </div>
                            <div class="row"><input type="text" name="<portlet:namespace/>creditCardNumber" id="creditcardnumber" maxlength="16" class="number" onmouseover="Liferay.Portal.ToolTip.show(event,this,'<font size=1><liferay-ui:message key="TT_CREDITCARD_NUMBER"/></font>')"/></div>
                        </div>
                        <div class="col-md-6 pb-2">    
                        	<%
                        		String expiryDate="";
								Integer creditExpiration = userDetailsHistoryObject.getCreditExpiration();
							
								if(creditExpiration!=null && creditExpiration!=0)
								{
									String ccExpire=String.valueOf(userDetailsHistoryObject.getCreditExpiration());
									String month=ccExpire.substring(4);
									String year=ccExpire.substring(0,4);
									expiryDate=month+"/"+year;
								}
							%>          
                            <div class="row"><liferay-ui:message key="CREDIT_EXPIRATION"/> </div>
                            <div class="row">
                                <input <%=readOnlyAttr%> type="text" name="creditExpiration_ui" id="creditExpiration_ui" value="<%= expiryDate %>" class="number" maxlength = "7" onblur="setCreditExpiration();"/><br/><label> (Format : MM/YYYY)</label>
                                <input type="hidden" name="<portlet:namespace/>creditExpiration" id="creditExpiration" value="<%= userDetailsHistoryObject.getCreditExpiration() %>"/>
                            </div>  
                        </div>
                        <div class="col-md-6 pb-2">
                            <div class="row"><liferay-ui:message key="CREDIT_HOLDER_NAME"/></div>
                            <div class="row"><input <%=readOnlyAttr%> type="text" name="<portlet:namespace/>creditHolderName" value="<%= userDetailsHistoryObject.getCreditHolderName()%>" size="30" maxlength="75" /></div>
                        </div>
                        <div class="col-md-6 pb-2">
                            <div class="row"><liferay-ui:message key="CREDIT_HOLDER_COUNTRY" /></div>
                            <div class="row"><input <%=readOnlyAttr%> type="text" value="<%=userDetailsHistoryObject.getCreditHolderCountry()%>" /></div>
                        </div>
                    </div>
                </div>
                <div class="row">
                    <div class="row px-4" id="bankInfoContainer1">
                        <div class="col-md-6 pb-2">
                            <div class="row"><liferay-ui:message key="BANK_ACCOUNT_NUMBER"/></div>
                            <div class="row"><input type="text" name="<portlet:namespace/>bankAccountNumber" value="<%=userDetailsHistoryObject.getBankAccountNumber() %>" class="number" /></div>
                        </div>
                        <div class="col-md-6 pb-2">
                            <div class="row"><liferay-ui:message key="TRANSFER_CURRENCY_TYPE"/></div>
                            <div class="row"><input type="text" name="<portlet:namespace/>transferCurrencyType" value="<%= userDetailsHistoryObject.getTransferCurrencyType() %>" /></div>
                        </div>
                        <div class="col-md-6 pb-2">
                            <div class="row"><liferay-ui:message key="COMMENTS"/></div>
                            <div class="row"><textarea name="<portlet:namespace/>comments" ><%= userDetailsHistoryObject.getComments() %></textarea></div>
                        </div>
                    </div>
                    <div class="row px-4" id="CCInfoContainer1">
                        <div class="col-md-6 pb-2">
                            <div class="row"><liferay-ui:message key="CREDIT_HOLDER_CITY"/></div>
                            <div class="row"><input <%=readOnlyAttr%> type="text" name="<portlet:namespace/>creditHolderCity" value="<%= userDetailsHistoryObject.getCreditHolderCity() %>" size="30" maxlength="75" /></div>
                        </div>
                        <div class="col-md-6 pb-2">
                            <div class="row"><liferay-ui:message key="CREDIT_HOLDER_CITY_ZIP"/> </div>
                            <div class="row"><input <%=readOnlyAttr%> type="text" name="<portlet:namespace/>creditHolderCityZip" value="<%= userDetailsHistoryObject.getCreditHolderCityZip()%>" size="30" maxlength="75" /></div>
                        </div>
                        <div class="col-md-6 pb-2">
                            <div class="row"><liferay-ui:message key="CREDIT_HOLDER_ADDRESS"/></div>
                            <div class="row"><textarea <%=readOnlyAttr%> name="<portlet:namespace/>creditHolderAddress" maxlength="75" ><%= userDetailsHistoryObject.getCreditHolderAddress()%></textarea></div>
                        </div>
                        <div class="col-md-6 pb-2">
                            <div class="row"><liferay-ui:message key="CREDIT_HOLDER_STATE" /></div>
                            <div class="row"><input <%=readOnlyAttr%> type="text" value="<%=userDetailsHistoryObject.getCreditHolderState()%>" /></div>
                        </div>      
                    </div>
                </div>
            </div>
        </div>
    </form>
</div>
</fieldset>
</div>



<script>
<% if(!updatePage.equals("")){%>
$(document).ready(function() {
	makeAjaxSubmit('paymentdetails-fm<%=updatePage%>', false, true);
	var paymentMethod =  $("#paymentdetails-fm<%=updatePage%> #paymentMethod option:selected").val();
	togglePaymentMethod(paymentMethod,'paymentdetails-fm<%=updatePage%>');
	$("#paymentdetails-fm<%=updatePage%> #paymentMethod").change(function () {	   
	    $("#paymentdetails-fm<%=updatePage%> #paymentMethod option:selected").each(function () {	       
	        togglePaymentMethod($(this).val(),'paymentdetails-fm<%=updatePage%>');
	      });
	});
	$('#paymentdetails-fm<%=updatePage%> [name=<portlet:namespace/>creditHolderCountry]').val('<%=userDetailsHistoryObject.getCreditHolderCountry()%>');
		$('#paymentdetails-fm<%=updatePage%> [name=<portlet:namespace/>creditHolderCountry]').change(function(){
			loadState($(this).val(), $('#paymentdetails-fm<%=updatePage%> [name=<portlet:namespace/>creditHolderCountry]').attr('stateElementName'));		
		});;		

		loadState('<%=userDetailsHistoryObject.getCreditHolderCountry()%>',$('#paymentdetails-fm<%=updatePage%> [name=<portlet:namespace/>creditHolderCountry]').attr('stateElementName'),'<%=userDetailsHistoryObject.getCreditHolderState()%>');
	
});
function onSuccessExecute(data){	
	$("#paymentdetails-fm<%=updatePage%> input,#paymentdetails-fm<%=updatePage%> textarea").each(function(){
		$("#paymentdetails-fm [name="+jQuery(this).attr('name')+"]").val(jQuery(this).val());			
	});	
	$("#paymentdetails-fm<%=updatePage%> select").each(function(){
		var val = jQuery(":selected",this).text();
		if(val =='-- Select --')val="";
		$("#paymentdetails-fm [name="+jQuery(this).attr('name')+"]").hide().next().html("<input type='text' readonly='readonly' value='"+val+"' />");
	});
	
	var paymentMethod =  $("#paymentdetails-fm<%=updatePage%> #paymentMethod option:selected").val();
	togglePaymentMethod(paymentMethod,'paymentdetails-fm');
}	

<% }else{%>
$(document).ready(function() {
	jQuery(".changeBut3").click(function(){
		modalPopup('<liferay-ui:message key="PAYMENT_DETAILS"/>','<%=updateUrl%>');		
	});
	$('#paymentdetails-fm<%=updatePage%> [name=<portlet:namespace/>creditHolderCountry]').val('<%=userDetailsHistoryObject.getCreditHolderCountry()%>');
		$('#paymentdetails-fm<%=updatePage%> [name=<portlet:namespace/>creditHolderCountry]').change(function(){
			loadState($(this).val(), $('#paymentdetails-fm<%=updatePage%> [name=<portlet:namespace/>creditHolderCountry]').attr('stateElementName'));		
		});;		

		loadState('<%=userDetailsHistoryObject.getCreditHolderCountry()%>',$('#paymentdetails-fm<%=updatePage%> [name=<portlet:namespace/>creditHolderCountry]').attr('stateElementName'),'<%=userDetailsHistoryObject.getCreditHolderState()%>');
	var paymentMethod =  $("#paymentdetails-fm<%=updatePage%> #paymentMethod option:selected").val();	
	togglePaymentMethod(paymentMethod,'paymentdetails-fm<%=updatePage%>');
	
	$("#paymentdetails-fm<%=updatePage%> input,#paymentdetails-fm<%=updatePage%> textarea").each(function(){
		jQuery(this).attr('readonly','readonly');			
	});	
	$("#paymentdetails-fm<%=updatePage%> select").each(function(){
		var val = jQuery(":selected",this).text();
		if(val =='-- Select --')val="";
		$("#paymentdetails-fm [name="+jQuery(this).attr('name')+"]").hide().next().html("<input type='text' readonly='readonly' value='"+val+"' />");	
	});	
	
});	
<% }%>
function setCreditExpiration(){
	var creditExpiration_ui = $("#paymentdetails-fm<%=updatePage%> #creditExpiration_ui").val();
	var creditExpiration_split = creditExpiration_ui.split("/")
	$("#paymentdetails-fm<%=updatePage%> #creditExpiration").attr('value', creditExpiration_split[1]+creditExpiration_split[0]);
}
function togglePaymentMethod(paymentMethod, frmid){
	if(paymentMethod=="5"){
		$("#"+frmid+" #bankInfoContainer").show();
		$("#"+frmid+" #CCInfoContainer").hide();
		$("#"+frmid+" #bankInfoContainer1").show();
		$("#"+frmid+" #CCInfoContainer1").hide();
	}
	else if(paymentMethod=="1"){
		$("#"+frmid+" #CCInfoContainer").show();
		$("#"+frmid+" #bankInfoContainer").hide();
		$("#"+frmid+" #CCInfoContainer1").show();
		$("#"+frmid+" #bankInfoContainer1").hide();
	}
	else{
		$("#"+frmid+" #CCInfoContainer").hide();
		$("#"+frmid+" #bankInfoContainer").hide();
		$("#"+frmid+" #CCInfoContainer1").hide();
		$("#"+frmid+" #bankInfoContainer1").hide();
	}
}
</script>