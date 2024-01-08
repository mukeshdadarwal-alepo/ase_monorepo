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
</script>


<div class="card">
    <form id="alepo-userAccumDays-fm" name="fm" action="<%= updateExpiryDateURL %>" method="POST">
    <div class="alepo-card-body border-bottom card-border-color">
        <div class="taglib-search-iterator row px-4">
            <alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row">
                  <alepo-core:div class="col-md-3 pb-2">
                    <label>
                        <liferay-ui:message key="USER_ID" />
                    </label>
                </alepo-core:div>
                <alepo-core:div class="col-md-3 pb-2">
                <% if (!userId.equals("")) { %>
                        <b>
                            <%=userId%>
                        </b>
                       <input type="hidden" name="subscriberId" value="<%=userId %>"/>
				<% } %>
            </alepo-core:div>   
             </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="col-md-6 pb-2">
              
              <alepo-core:div class="row">
                <alepo-core:div class="col-md-3 pb-2">
                    <label>
                    	<alepo-core:message key="BANK_NAME" />
                    </label>
                </alepo-core:div>
                <alepo-core:div class="col-md-3 pb-2">
              <% if (!bankName.equals("")) { %>
                      <b>
                           <%=bankName%>
                       </b>
                       <input type="hidden" name="bankName" value="<%=bankName %>"/> 
             <%} %>
            </alepo-core:div>
            </alepo-core:div>
        </alepo-core:div>
            <alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row">
                    <label>
                        <liferay-ui:message key="TRANSACTION_TYPE" />
                    </label>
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
            <alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row">
                    <label>
                        <liferay-ui:message key="DURATION1" /><span style="color: red">*</span>
                    </label>
                </alepo-core:div>
                <alepo-core:div class="row" nowrap="nowrap">
                    <alepo-core:input  id="expireValue" min="0" style="width: 30%;" name="duration" class="required digit" />
                    <alepo-core:select name="durationOption" style="width: 30%;">
                        <option value="Days">Days</option>
                        <option value="Months">Months</option>
                        <option value="Minutes">Minutes</option>
                    </alepo-core:select>
                </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row">
                    <label>
                        <liferay-ui:message key="Comments" /><font color="red">*</font> </label>
                </alepo-core:div>
                <alepo-core:div class="row">
                    <alepo-core:textarea name="operationComment" class="required" maxchars="750" />
                </alepo-core:div>
            </alepo-core:div>
        </div>
    </div>
        
    <div class="actions alepo-card-footer p-3 mx-2">
           <alepo-core:submit class="save-button" languageKey="Save" value="Update" /> 
            <input class="reset-button" type="reset" />
            <alepo-core:button class="cancel-button" languageKey="Cancel" onclick="Liferay.Popup.close(this);" />
    </div>
    </form>
</div> 
