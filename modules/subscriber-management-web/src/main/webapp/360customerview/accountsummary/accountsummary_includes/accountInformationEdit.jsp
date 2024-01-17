
<jsp:directive.include file="../../../init.jsp"/>










<% if(request.getParameter("conditional")!=null && request.getParameter("conditional").equals("true") ){ %>
	<style>
		.cDisplay{
			display:none;
		}
	</style>
	<script>
		var idVar = "<%=request.getParameter("toDisplay")%>";
		jQuery(document).ready(function(){
			$("#accountInfoEdit-fm #"+idVar).show();
		});
	</script>
<% } %>

<%
    String recId = (String) request.getParameter("recId");
    Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
    PortletURL accountInforUpdateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    request.setAttribute("subscriber", subscriber);
    accountInforUpdateURL.setParameter("subscriberIndex", recId);
    accountInforUpdateURL.setParameter("mvcPath", "/360customerview/view.jsp");
    accountInforUpdateURL.setParameter("CMD", "UpdateAccountInformation");
    accountInforUpdateURL.setParameter("ENTITY", Subscriber.class.getName());
%>
<%
    SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(new Long(recId));
%>
<script type="text/javascript">
	var userId = $("#accountInfoEdit-fm #subscriberId").val();
	
	jQuery(document).ready(function() {
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
		makeAjaxSubmit('accountInfoEdit-fm', false, true);
	});
	function onSuccessExecute(data){
		
		var newUserId = $("#accountInfoEdit-fm #subscriberId").val();
		
			parent.$('#reload-account-summary').click();
		
		//var url ="http://localhost:8080/group/admin/360view?p_p_id=customerview_WAR_subscribermanagement5231&p_p_lifecycle=0&p_p_state=normal&p_p_col_id=column-1&p_p_col_count=1&_customerview_WAR_subscribermanagement5231_mvcPath=%2Fase%2Fcustomerview_action&_customerview_WAR_subscribermanagement5231_CMD=view&recId=MyId&refreshTime=1463121864880";
		// url = url.replace("MyId","<%= request.getParameter("recId")%>");
		
		 //window.location.assign(url);
	}
	function onlockoutchange(lockout){
	if(lockout.checked){
		$('[name=lockout]', '#accountInfoEdit-fm').val('false');
		$('[name=lockoutTime]', '#accountInfoEdit-fm').val('<%=AjaxHelper.formatDate(subscriber.getLockoutTime())%>');
		$('[name=lockoutCount]', '#accountInfoEdit-fm').val('<%=subscriber.getLockoutCount()%>');
		 		
	}else{
		$('[name=lockout]', '#accountInfoEdit-fm').val('true');
		$('[name=lockoutTime]', '#accountInfoEdit-fm').val('');
		$('[name=lockoutCount]', '#accountInfoEdit-fm').val('0');
	}
	 
	}
</script>
<alepo-core:div class="container-fluid">
<form id="accountInfoEdit-fm" action="<%=accountInforUpdateURL%>" method="POST">
		
		<alepo-core:div class="taglib-search-iterator">
		<!--	<alepo-core:tr dependson="subscriberId" class="cDisplay" id="subscriberId">
				<alepo-core:td><label><alepo-core:message key="USER_I_D"/></label></alepo-core:td>
				<alepo-core:td><input type="text" value="<%=subscriber.getSubscriberId()%>" class="userId"  name="newUserId"></alepo-core:td>
			</alepo-core:tr> -->
			<alepo-core:div class="row px-4 cDisplay" dependson="lockout" id="lockout">
				<alepo-core:div class="col-md-6 pb-2" ><label><alepo-core:message key="LOCKOUT"/></label></alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2">
				<%if (subscriber.isLockout()){%>
				<input type="checkbox"
						name="lockoutTemp" value="true" onchange="onlockoutchange(this)" 
						class="lockout"	/>
						<label><alepo-core:message key="UNLOCK" /></label>
					<input type="hidden" name="lockout"  value="<%=subscriber.isLockout() ? "true" : "false"%>"/>
					<input type="hidden"  name="lockoutTime" value="<%=AjaxHelper.formatDate(subscriber.getLockoutTime())%>"/>
					<input type="hidden"  name="lockoutCount" value="<%=subscriber.getLockoutCount()%>"/>
				<%}else{%>
					<alepo-core:message key="SELFCARE_NOT_LOCKED"/>
				<%}%>
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="row px-4 cDisplay" dependson="hotlineStatus" id="hotlineStatus">
				<alepo-core:div class="col-md-6 pb-2"><label><alepo-core:message key="HOTLINE_STATUS"/></label></alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2">
				<select name="hotlineStatus" class="hotlineStatus" >
				<%	
					String hotlineStatus=String.valueOf(subscriber.getHotLineStatus());
					System.out.println("hotlineStatus from subscriber is:----"+hotlineStatus);
					%>
					<option value="<%=hotlineStatus %>">--Select--</option>
					<%
				   	Map<String, String> objMapHotlineStatus = ConfUtil.getConfiguration("admin","","DunnedStatus");
						if(null!=objMapHotlineStatus){				                
				        for(String val:objMapHotlineStatus.keySet())
				        {
					%>
					<option	value="<%=val%>" <%=(val.equals(hotlineStatus)) ? "selected" : "" %>><%=objMapHotlineStatus.get(val)%></option>
					<%}} %>
				</select>
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="row px-4 cDisplay" dependson="enableSelfCare" id="enableSelfCare">
				<alepo-core:div class="col-md-6 pb-2">
				<label><alepo-core:message key="ENABLE_SELF_CARE_ACCESS" /></label>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2">
				<alepo-core:check  id="enableSelfCare" dependson="enableSelfCare"  checked="${subscriber.enableSelfCare eq true}" name="enableSelfCare" />
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="row px-4 cDisplay" dependson="discountPolicyIndex" id="discountPolicyIndex">
				<alepo-core:div class="col-md-6 pb-2">
					<label><alepo-core:message key="DISCOUNT_POLICY_INDEX" /></label>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2">
						<select name="discountPolicyIndex" class="discountPolicyIndex" multiple="multiple">
						<%
						    String discountPolicyIndex = "";
							if(subscriber.getDiscountPolicyIndex() != null){
								discountPolicyIndex = subscriber.getDiscountPolicyIndex();	
							}
							List<DiscountPolicies> discountPoliciesList = DiscountPoliciesLocalServiceUtil.getDiscountPolicieses(0, DiscountPoliciesLocalServiceUtil.getDiscountPoliciesesCount());
						    System.out.println("discountPoliciesList------------" + discountPoliciesList);
						    for (DiscountPolicies rowObj : discountPoliciesList)
						    {
								
						        String name = rowObj.getDiscountPolicyName();
						        Long index = rowObj.getDiscountPolicyIndex();
						%>
						<%
						if(rowObj.getType()!=3)//this condition will not list out 'Advance Payment Promotion' at the time of updating.
						{
						if(!StringUtils.isEmpty(discountPolicyIndex) &&  discountPolicyIndex != null ){
							%>
							<option <%=(discountPolicyIndex.contains(String.valueOf(index.intValue())))? "selected" : "" %> value="<%=index.intValue() %>"><%=name %></option>
						<%}else{%>
							<option value="<%=index.intValue() %>"><%=name %></option>
							<%} %>
						<%}
							}
						%>
					</select>
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="row px-4 cDisplay" dependson="startDate" id="startDate">
				<alepo-core:div class="col-md-6 pb-2"><label><alepo-core:message key="START_DATE"/></label></alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2"><input type="text" name="startDate"  readonly="readonly" value="<%=AjaxHelper.formatDate(subscriber.getStartDate())%>" class="dateTime"  /></alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="row px-4 cDisplay" dependson="expiryDate" id="expiryDate">
				<alepo-core:div class="col-md-6 pb-2"><label><alepo-core:message key="PREPAID_EXPIRY_DATE"/></label></alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2"><input type="text" name="expiryDate" class="dateTime"  value="<%=AjaxHelper.formatDate(subscriber.getExpiryDate()) %>" /></alepo-core:div>				
			</alepo-core:div>
			<alepo-core:div class="row px-4 cDisplay" dependson="gracePeriodExpiration" id="gracePeriodExpiration">
				<alepo-core:div class="col-md-6 pb-2"><label><alepo-core:message key="GRACE_PERIOD_DATE"/></label></alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2"><input type="text" name="gracePeriodExpiration" class="dateTime"  value="<%=AjaxHelper.formatDate(subscriber.getGracePeriodExpiration()) %>" /></alepo-core:div>				
			</alepo-core:div>
			<alepo-core:div class="row px-4" dependson="operationcomment" >
				<alepo-core:div class="col-md-6 pb-2"><label><alepo-core:message key="Comments"/> <font color="red">*</font></label> </alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2">
				<textarea name="operationcomment"  	class="required operationcomment" maxchars="750"></textarea>
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
			<alepo-core:submit id="update-button" class="submitbutton" languageKey='UPDATE'/>
			<alepo-core:button class="cancel-button"  languageKey="CANCEL" onClick="Liferay.Popup.close(this);"/> 
		</alepo-core:div>
</form>
</alepo-core:div>