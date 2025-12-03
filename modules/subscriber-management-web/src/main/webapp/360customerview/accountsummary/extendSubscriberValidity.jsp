
<jsp:directive.include file="../../init.jsp" />

<%

	PortletURL updateExpiryDateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	updateExpiryDateURL.setParameter("mvcPath", "/360customerview/view.jsp");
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
    	parent.$('#reload-account-summary').click(); 
    }
</script>
<alepo-core:div class="container-fluid">
    <legend> <label><liferay-ui:message key="ADJUST_VALIDITY"/> </label> </legend>
    <form id="alepo-userAccumDays-fm" name="fm" action="<%= updateExpiryDateURL %>" method="POST">
        <alepo-core:div class="row px-4 taglib-search-iterator">
        	<input type="hidden" id="identifier" name="" value=""/>

			    <alepo-core:div class="col-md-6 pb-2">
			        <alepo-core:div class="row">
			        	<alepo-core:div class="col-md-6 pb-2 px-0">
			            <label>
			                <liferay-ui:message key="USER_ID" />
			            </label>
			        </alepo-core:div>
			        <% if (!userId.equals("")) { %>
			            <alepo-core:div class="col-md-6 pb-2 px-0">
			                <label>
			                    <%=userId%>
			                </label>
			                <input type="hidden" name="subscriberId" value="<%=userId %>"/>
			            </alepo-core:div>
			        <% } %>
			    	</alepo-core:div>
			    </alepo-core:div>
			
			    <alepo-core:div class="col-md-6 pb-2" dependson="subscriptionIdentifier">
			        <alepo-core:div class="row">
			            <label>
			                <alepo-core:message key="SELECT_SUBSCRIPTION" dependson="subscriptionIdentifier"/><font color="red">*</font>
			            </label>
			        </alepo-core:div>
			        <alepo-core:div class="row">
			            <alepo-core:select name="subscriptionIdentifier" class="required">
			                <option value="">--Select Subscription--</option>
			                <c:forEach items="${idMap}" var="identifier">
			                    <option value="${identifier.key}">${identifier.value}</option>
			                </c:forEach>
			            </alepo-core:select>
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
				                <option value="Debit">Debit</option>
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
			        	 <alepo-core:div class="col-md-6 pb-2 px-0">
			            	<alepo-core:input style="width: 90px;"  id="expireValue" min="0" name="validity" class="required digit" />
			            </alepo-core:div>
			             <alepo-core:div class="col-md-6 pb-2 px-0">	
				            <alepo-core:select name="validityUnit">
				                <option value="Days">Days</option>
								<option value="Months">Months</option>
                        		<option value="Minutes">Minutes</option>
				            </alepo-core:select>
			            </alepo-core:div>
			        </alepo-core:div>
			    </alepo-core:div>
			    
			    <alepo-core:div class="col-md-6 pb-2">
			        <alepo-core:div class="row">
			            <label>
			                <liferay-ui:message key="Comments" /><font color="red">*</font>
			            </label>
			        </alepo-core:div>
			        <alepo-core:div class="row">
			            <alepo-core:textarea name="operationComment" class="required" maxchars="750" />
			        </alepo-core:div>
			    </alepo-core:div>
			   
        </alepo-core:div>

       
        <alepo-core:div class="actions alepo-card-footer p-3 mx-2">
           <alepo-core:submit class="save-button" languageKey="Save" value="Update" iconClass="fa-solid fa-floppy-disk btn-icon" /> 
			<button class="reset-button" type="reset"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET"/>
			</button>
            <alepo-core:button class="cancel-button" languageKey="Cancel"  iconClass="fa-solid fa-xmark btn-outline-icon" onclick="Liferay.Popup.close(this);" />
        </alepo-core:div>
    </form>
</alepo-core:div>