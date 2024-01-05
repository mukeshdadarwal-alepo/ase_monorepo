<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../../../init.jsp"/>
<jsp:directive.page import="org.apache.commons.lang.StringUtils"/>
<jsp:directive.page import="com.alepo.product.ase.model.Subscriber"/>
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.SubscriberDetail"/>
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.utils.AjaxHelper"/>
<jsp:directive.page import="com.alepo.product.ase.model.DiscountPolicies"/>
<jsp:directive.page import="com.alepo.product.ase.service.DiscountPoliciesLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>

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
    PortletURL accountInforUpdateURL = renderResponse.createActionURL();
    request.setAttribute("subscriber", subscriber);
    accountInforUpdateURL.setParameter("subscriberIndex", recId);
    accountInforUpdateURL.setParameter("struts_action", "/ase/customerview_action");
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
		
			$('#reload-account-summary').click();
		
		//var url ="http://localhost:8080/group/admin/360view?p_p_id=customerview_WAR_subscribermanagement5231&p_p_lifecycle=0&p_p_state=normal&p_p_col_id=column-1&p_p_col_count=1&_customerview_WAR_subscribermanagement5231_struts_action=%2Fase%2Fcustomerview_action&_customerview_WAR_subscribermanagement5231_CMD=view&recId=MyId&refreshTime=1463121864880";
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
<form id="accountInfoEdit-fm" action="<%=accountInforUpdateURL%>" method="POST">
	<fieldset>
		
		<table class="taglib-search-iterator" width="100%">
		<!--	<alepo-core:tr dependson="subscriberId" class="cDisplay" id="subscriberId">
				<alepo-core:td><label><alepo-core:message key="USER_I_D"/></label></alepo-core:td>
				<alepo-core:td><input type="text" value="<%=subscriber.getSubscriberId()%>" class="userId"  name="newUserId"></alepo-core:td>
			</alepo-core:tr> -->
			<alepo-core:tr dependson="lockout" class="cDisplay" id="lockout">
				<alepo-core:td ><label><alepo-core:message key="UNLOCK_LABEL"/></label></alepo-core:td>
				<alepo-core:td >
				<%if (subscriber.isLockout()){%>
				<input type="checkbox"
						name="lockoutTemp" value="true" onchange="onlockoutchange(this)" 
						class="lockout"	/>
					<input type="hidden" name="lockout"  value="<%=subscriber.isLockout() ? "true" : "false"%>"/>
					<input type="hidden"  name="lockoutTime" value="<%=AjaxHelper.formatDate(subscriber.getLockoutTime())%>"/>
					<input type="hidden"  name="lockoutCount" value="<%=subscriber.getLockoutCount()%>"/>
				<%}else{%>
					Selfcare is not locked
				<%}%>
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="hotlineStatus" class="cDisplay" id="hotlineStatus">
				<alepo-core:td ><label><alepo-core:message key="HOTLINE_STATUS"/></label></alepo-core:td>
				<alepo-core:td >
				<select name="hotlineStatus" class="hotlineStatus alepo-customtag-element" >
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
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="enableSelfCare" class="cDisplay" id="enableSelfCare">
				<alepo-core:td>
				<label><alepo-core:message key="ENABLE_SELF_CARE_ACCESS" /></label>
				</alepo-core:td>
				<alepo-core:td>
				<alepo-core:check  id="enableSelfCare" dependson="enableSelfCare"  checked="${subscriber.enableSelfCare eq true}" name="enableSelfCare" />
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="discountPolicyIndex" class="cDisplay" id="discountPolicyIndex">
				<alepo-core:td>
					<label><alepo-core:message key="DISCOUNT_POLICY_INDEX" /></label>
				</alepo-core:td>
				<alepo-core:td>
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
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="startDate" class="cDisplay" id="startDate">
				<alepo-core:td ><label><alepo-core:message key="START_DATE"/></label></alepo-core:td>
				<alepo-core:td ><input type="text" name="startDate"  readonly="readonly" value="<%=AjaxHelper.formatDate(subscriber.getStartDate())%>" class="dateTime"  /></alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="expiryDate" class="cDisplay" id="expiryDate">
				<alepo-core:td ><label><alepo-core:message key="PREPAID_EXPIRY_DATE"/></label></alepo-core:td>
				<alepo-core:td ><input type="text" name="expiryDate" class="dateTime"  value="<%=AjaxHelper.formatDate(subscriber.getExpiryDate()) %>" /></alepo-core:td>				
			</alepo-core:tr>
			<alepo-core:tr dependson="gracePeriodExpiration" class="cDisplay" id="gracePeriodExpiration">
				<alepo-core:td ><label><alepo-core:message key="GRACE_PERIOD_DATE"/></label></alepo-core:td>
				<alepo-core:td ><input type="text" name="gracePeriodExpiration" class="dateTime"  value="<%=AjaxHelper.formatDate(subscriber.getGracePeriodExpiration()) %>" /></alepo-core:td>				
			</alepo-core:tr>
			<alepo-core:tr dependson="operationcomment" >
				<alepo-core:td><label><alepo-core:message key="Comments"/> <font color="red">*</font></label> </alepo-core:td>
				<alepo-core:td>
				<textarea name="operationcomment"  	class="required operationcomment" maxchars="750"></textarea>
				</alepo-core:td>
			</alepo-core:tr>
		</table>
		<br/>
		<hr/>
		<br/>
		<div class="actions">
			<alepo-core:submit id="update-button" class="submitbutton" languageKey='UPDATE'/>
			<alepo-core:button class="cancel-button"  languageKey="CANCEL" onClick="Liferay.Popup.close(this);"/> 
		</div>
	</fieldset>
</form>
