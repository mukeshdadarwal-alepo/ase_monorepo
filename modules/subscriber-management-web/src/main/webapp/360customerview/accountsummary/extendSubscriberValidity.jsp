
<jsp:directive.include file="../../init.jsp" />

<%

	PortletURL updateExpiryDateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	updateExpiryDateURL.setParameter("mvcPath", "/ase/customerview_action");
	updateExpiryDateURL.setParameter("CMD", "extendValidity");
	updateExpiryDateURL.setParameter("ENTITY", Subscriber.class.getName());
	String userId = "";
	
    if (request.getParameter("userId") != null && !request.getParameter("userId").equals(""))
    {
        userId = request.getParameter("userId");
     }
    Subscriber subscriber=SubscriberLocalServiceUtil.getSubscriber(userId);
    Map<String, String> subscriptionIdentifierMap = SubscriptionIdentifierLocalServiceUtil.fetchUnqiueSubscriptionIdentifierKeyValueMap(
                    subscriber.getSubscriberIndex());
   
    request.setAttribute("idMap", subscriptionIdentifierMap);
    
  
%>
<script type="text/javascript">
    
    jQuery(document).ready(function() {
        makeAjaxSubmit('alepo-userAccumDays-fm', true, true);
        
   	 $('#subscriptionIdentifier').change(function(){
 		 if($(this).val() && $(this).val()!=''){
 			console.log('selected value : '+$(this).val());
 			var identifier=$(this).val().split("-");
	 		$('#identifier').attr("name",identifier[1]);
	 		$('#identifier').val(identifier[0]);
 		 }else{
 			console.log('selected value in else : '+$(this).val());
 		 }
 	 });
        
    });
    function onSuccessExecute(data) {
        $('#reload-account-summary').click(); 
    }
</script>

<fieldset>
    <legend> <big><liferay-ui:message key="ADJUST_VALIDITY"/> </big> </legend>
    <form id="alepo-userAccumDays-fm" name="fm" action="<%= updateExpiryDateURL %>" method="POST">
        <table class="taglib-search-iterator" width="90%">
        		<input type="hidden" id="identifier" name="" value=""/>
            <alepo-core:tr>
                <alepo-core:td>
                    <label>
                        <liferay-ui:message key="USER_ID" />
                    </label>
                </alepo-core:td>
                <% if (!userId.equals("")) { %>
                    <alepo-core:td>
                        <label>
                            <%=userId%>
                        </label>
                       <input type="hidden" name="subscriberId" value="<%=userId %>"/>
                    </alepo-core:td>
				<% } %>
				   
             </alepo-core:tr>
             <alepo-core:tr dependson="subscriptionIdentifier">
								<alepo-core:td>
										<label><alepo-core:message key="SELECT_SUBSCRIPTION" dependson="subscriptionIdentifier"/><font color="red">*</font></label>
								</alepo-core:td>
								<alepo-core:td>
									<alepo-core:select style="width: 140px;" name="subscriptionIdentifier" class="required">
											<option value="">--Select Subscription--</option>
											<c:forEach items="${idMap}" var="identifier">
												<option value="${identifier.key}">${identifier.value}</option>
											</c:forEach>
									</alepo-core:select>		
								</alepo-core:td>
			 </alepo-core:tr>
            <alepo-core:tr>
                <alepo-core:td>
                    <label>
                        <liferay-ui:message key="TRANSACTION_TYPE" />
                    </label>
                </alepo-core:td>
                <alepo-core:td>
                    <alepo-core:select name="transactionType" class="transactionType">
                        <option value="Credit">Credit</option>
                        <option value="Debit">Debit</option>
                    </alepo-core:select>
                </alepo-core:td>
            </alepo-core:tr>
            <alepo-core:tr>
                <alepo-core:td>
                    <label>
                        <liferay-ui:message key="DURATION1" /><span style="color: red">*</span>
                    </label>
                </alepo-core:td>
                <alepo-core:td nowrap="nowrap">
                    <alepo-core:input style="width: 90px;"  id="expireValue" min="0" name="validity" class="required digit" />
                    <alepo-core:select name="validityUnit" style="width: 60px;">
                        <option value="Days">Days</option>
                        <option value="Months">Months</option>
                        <option value="Minutes">Minutes</option>
                    </alepo-core:select>
                </alepo-core:td>
            </alepo-core:tr>
            <alepo-core:tr>
                <alepo-core:td colspan="2">
                    <label>
                        <liferay-ui:message key="Comments" /><font color="red">*</font> </label>
                    <br/>
                    <alepo-core:textarea name="operationComment" class="required" maxchars="750" />
                </alepo-core:td>
            </alepo-core:tr>
        </table>

        <br/>
        <hr/>
        <br/>
        <div class="actions">
           <alepo-core:submit class="save-button" languageKey="Save" value="Update" /> 
            <input class="reset-button" type="reset" />
            <alepo-core:button class="cancel-button" languageKey="Cancel" onclick="Liferay.Popup.close(this);" />
        </div>
    </form>
</fieldset>