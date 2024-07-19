<jsp:directive.include file="../init.jsp" />

<%
    boolean disableDebit=ParamUtil.getBoolean(request, "disableDebit");
    PortletURL updateExpiryDateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	updateExpiryDateURL.setParameter("CMD", "adjustBankValidity");
	updateExpiryDateURL.setParameter("ENTITY", Subscriber.class.getName());
	updateExpiryDateURL.setParameter(ParamUtil.getString(request, "identifierName"), ParamUtil.getString(request, "identifierValue"));
	String userId = "";
	String bankName="";
    if (request.getParameter("userId") != null && !request.getParameter("userId").equals("")){
        userId = request.getParameter("userId");}
    
    if (request.getParameter("bankName") != null && !request.getParameter("bankName").equals("")){
        bankName = request.getParameter("bankName");}
%>
<script type="text/javascript">
    
    jQuery(document).ready(function() {
        makeAjaxSubmit('alepo-userAccumDays-fm', true, true);
    });
    function onSuccessExecute(data) {
        $('#reload-account-summary').click(); 
    }
    
    jQuery.validator.addMethod("notZero", function(value, element) {
    	if(value === "0")
    	{
    		$("#expireValue-error").show();
    		return false;
    	}
    	else
    	{
    		$("#expireValue-error").hide();
    		return true;
    	}
	}, '<liferay-ui:message key="ENTER_NON_ZERO_VALUE"/>');
</script>

<div class="container-fluid">
   <form id="alepo-userAccumDays-fm" name="fm" action="<%= updateExpiryDateURL %>" method="POST">
      <alepo-core:div class="row px-4">
         <alepo-core:div class="col-md-6 pb-2" >
            <alepo-core:div class="row">
            	<div class="col-3 px-0">
            		<label><liferay-ui:message key="CUSTOMER_ID" /></label>
            	</div>
            	<div class="col-9">
            		<% if (!userId.equals("")) { %>
                   		<b><%=userId%></b>
                   		<input type="hidden" name="subscriberId" value="<%=userId %>"/>
					<% } %>
            	</div>
            </alepo-core:div>
         </alepo-core:div>
         <alepo-core:div class="col-md-6 pb-2" >
            <alepo-core:div class="row">
            	<div class="col-3 px-0">
               		<label><alepo-core:message key="BANK_NAME" /></label>
               	</div>
               	<div class="col-9">
               		<% if (!bankName.equals("")) { %>
						<b><%=bankName%></b>
                    	<input type="hidden" name="bankName" value="<%=bankName %>"/> 
             		<%} %>
             	</div>
            </alepo-core:div>
         </alepo-core:div>
         <alepo-core:div class="col-md-6 pb-2" >
            <alepo-core:div class="row">
               <label><liferay-ui:message key="TRANSACTION_TYPE" /></label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <alepo-core:select name="transactionType" class="transactionType">
               		<option value="Credit">Credit</option>
					<%if(!disableDebit){%>
					<option value="Debit">Debit</option>
					<%}%>
               </alepo-core:select>
            </alepo-core:div>
         </alepo-core:div>
         <alepo-core:div class="col-md-6 pb-2" >
            <alepo-core:div class="row">
               <label><liferay-ui:message key="DURATION1" /><font color="red">*</font> </label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <alepo-core:input  id="expireValue" min="0" style="width: 51%;" name="duration" class="required digit notZero" />
               <alepo-core:select name="durationOption" style="width: 40%;">
               		<option value="Days">Days</option>
               		<option value="Months">Months</option>
               		<option value="Minutes">Minutes</option>
                </alepo-core:select>
                <label id="expireValue-error" class="error" for="expireValue"></label>
            </alepo-core:div>
         </alepo-core:div>
         <alepo-core:div class="col-md-6 pb-2" >
            <alepo-core:div class="row">
               <label><liferay-ui:message key="COMMENTS" /><font color="red">*</font> </label>
            </alepo-core:div>
            <alepo-core:div class="row">
            	<alepo-core:textarea name="operationComment" class="required" maxchars="750" />
            </alepo-core:div>
         </alepo-core:div>
      </alepo-core:div>
      <div class="actions alepo-card-footer p-3 mx-2"> 
         <alepo-core:submit class="save-button" languageKey="Save" value="Update" iconClass="fa-solid fa-floppy-disk btn-icon"/> 
         <button class="reset-button" type="reset"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET"/>
        </button>
         <alepo-core:button class="cancel-button" languageKey="Cancel" onclick="Liferay.Popup.close(this);" iconClass="fa-solid fa-xmark btn-outline-icon" />
      </div>
   </form>
</div> 
