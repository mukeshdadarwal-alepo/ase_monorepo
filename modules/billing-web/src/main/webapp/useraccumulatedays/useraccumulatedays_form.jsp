<jsp:directive.include file="../init.jsp" />
<%@page import="com.alepo.se.crm.subscriber.model.Subscriber" %>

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

<fieldset>
    <form id="alepo-userAccumDays-fm" name="fm" action="<%= updateExpiryDateURL %>" method="POST">
        <table class="taglib-search-iterator" width="90%">
            <alepo-core:tr>
                <alepo-core:td>
                    <label>
                        <liferay-ui:message key="USER_ID" />
                    </label>
                </alepo-core:td>
                <% if (!userId.equals("")) { %>
                    <alepo-core:td>
                        <b>
                            <%=userId%>
                        </b>
                       <input type="hidden" name="subscriberId" value="<%=userId %>"/>
                    </alepo-core:td>
				<% } %>
				   
             </alepo-core:tr>
            <alepo-core:tr>
              
              <alepo-core:td>
                    <label>
                    	<alepo-core:message key="BANK_NAME" />
                    </label>
              </alepo-core:td>
              <% if (!bankName.equals("")) { %>
              <alepo-core:td>
                      <b>
                           <%=bankName%>
                       </b>
                       <input type="hidden" name="bankName" value="<%=bankName %>"/> 
              </alepo-core:td>
             <%} %>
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
						<%if(!disableDebit){%>
							<option value="Debit">Debit</option>
						<%}%>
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
                    <alepo-core:input style="width: 100px;"  id="expireValue" min="0" name="duration" class="required digit" />
                    <alepo-core:select name="durationOption" style="width: 98px;">
                        <option value="Days">Days</option>
                        <option value="Months">Months</option>
                        <option value="Minutes">Minutes</option>
                    </alepo-core:select>
                </alepo-core:td>
            </alepo-core:tr>
            <alepo-core:tr>
                <alepo-core:td>
                    <label>
                        <liferay-ui:message key="Comments" /><font color="red">*</font> </label>
                </alepo-core:td>
                <alepo-core:td>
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