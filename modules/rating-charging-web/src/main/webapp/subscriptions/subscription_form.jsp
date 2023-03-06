<%@page import="com.alepo.se.workflow.utils.AjaxHelper"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.util.PortalUtil"%>

<%@page import="com.alepo.se.crm.rc.service.SubscriptionsLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.rc.model.Subscriptions"%>

<%@page import="org.apache.commons.lang.StringUtils"%>
<%@include file="../init.jsp"%>

<%
	String strutsActionPath = "/ase/subscription_action";
	PortletURL listURL = renderResponse.createRenderURL();
	listURL.setParameter("struts_action",strutsActionPath);
	listURL.setParameter("CMD","view");
	listURL.setParameter("ENTITY",Subscriptions.class.getName());
	
	Subscriptions record = null;
	long recId = GetterUtil.getLong(request.getParameter("recId"));
	if(recId != 0L)
	{
	    record = SubscriptionsLocalServiceUtil.getSubscriptions(recId);
	    actionURL.setParameter("CMD", "edit");
	}
	else
	{
	    record = SubscriptionsLocalServiceUtil.createSubscriptions(recId);
	    actionURL.setParameter("CMD", "process");
	}
	String active="true";
%>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/html/js/custom.js">
	
</script>

<script type="text/javascript">
	function setSubscription(obj){
	if(obj.checked){
	$('[name=<portlet:namespace/>subscriptionActive]').val("true");
	}else{
	$('[name=<portlet:namespace/>subscriptionActive]').val("false");
	}
}	
</script>


	<fieldset>
		<legend>
		<liferay-ui:message key="SUBSCRIPTIONS"/></legend>
		<table class="taglib-search-iterator">
			<tr valign="top">
				<td width="50%">
					<table width="100%">
						<tr >
							<td width="31%">
								<label><liferay-ui:message key="msisdn" /></label>
							</td>
							<td width="70%">
							  <label><%=record.getMsisdn()!=null?record.getMsisdn():""%></label>  
							 </td>
						</tr>
						<tr >
							<td width="20%">
								<label><liferay-ui:message key="imsi" /></label>
							</td>
							<td width="70%">
							
								<label><%=record.getImsi()!=null?record.getImsi():""%></label>
							</td>
						</tr>
						<tr >
							<td width="20%">
								<label><liferay-ui:message key="sip_uri" /></label>
							</td>
							<td width="70%">
								
							    <label><%=record.getSip_uri()!=null?record.getSip_uri():""%></label>
							</td>
						</tr>
						<tr >
							<td width="20%">
								<label><liferay-ui:message key="user_nai" /></label>
							</td>
							<td width="70%">
						      
								<label><%=record.getUser_nai()!=null?record.getUser_nai():"" %></label>
							</td>
						</tr>
						<tr >
							<td width="20%">
								<label><liferay-ui:message key="PARENT_ACCOUNT_ID" /></label>
							</td>
							<td width="70%">
								
								<label><%=record.getParentAccountId() %></label>
							</td>
						</tr>
						<tr >			                
							<td>
								<label><liferay-ui:message key="SUBSCRIPTIONS_EXPIRYDATE"/></label>
							</td>
							<td>
								
								<label><%=AjaxHelper.formatDate(record.getExpiryDate()) %></label>
							</td>
						</tr>
					</table>
				</td>
				<td width="50%">
					<table class="taglib-search-iterator">
						<tr >
							<td width="20%">
								<label><liferay-ui:message key="IS_ACTIVE" /></label>
							</td>
							<td>
							 <label><%=active%></label>
							</td>
						</tr>
						<tr >
							<td width="20%">
								<label><liferay-ui:message key="SUBSCRIBERID" /></label>
							</td>
							<td width="70%">
								
							   <label><%=record.getSubscriberId() %></label>	
						  </td>
						</tr>
						<tr >
							<td width="20%">
								<label><liferay-ui:message key="SUBSCRIPTIONCATEGORY" /></label>
							</td>
							<td width="70%">
								<%Map<String, String> paramOption1 = ConfUtil.getInstance().getConfiguration("admin", "", "UserCategory");
								 Iterator<Map.Entry<String, String>> itr = paramOption1.entrySet().iterator();
								 while (itr.hasNext())
								 {
									 Map.Entry<String, String> e = itr.next();
								    if(e.getKey().equals(record.getSubscriptionCategory())){ %>
								    	<label><%=e.getValue()%></label>
								 <%}}%>	
							</td>
						</tr>
						<tr >
							<td width="20%">
								<label><liferay-ui:message key="SUBSCRIPTIONTOKENS" /></label>
							</td>
							<td width="70%">
								<% String sTokens =record.getSubscriptionTokens(); %>
							<label><%=sTokens%></label>
							</td>
						</tr>
						<tr >
							<td width="20%">
							<label><liferay-ui:message key="RATINGTOKENS" /></label>
							</td>
							<td>
                                   <% String rTokens =record.getRatingTokens();
					 				rTokens= rTokens.trim(); %>
							<label><%=rTokens%></label>
							</td>
						</tr>
						<tr>
						<td>
						<label><liferay-ui:message key="UPB_CHARGE" /></label>
							</td>
							<td>
						<label><%=(record.isUpbCharge()) ? "Enabled" : "Disabled" %></label>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
		<hr>
		<table class="taglib-search-iterator">
			<tr valign="top">
				<td width="50%">
					<table width="100%">
						<tr >
							<td width="20%">
								<label><liferay-ui:message key="OCSCUSTOMFIELD1" /></label>
							</td>
							<td width="70%">
								
							    <label><%=record.getCustomField1() %></label>
							</td>	
						</tr>	
						<tr >
							<td width="20%">
								<label><liferay-ui:message key="OCSCUSTOMFIELD2" /></label>
							</td>
							<td width="70%">
								
								 <label><%=record.getCustomField2() %></label>
							</td>	
						</tr>
						<tr >
							<td width="20%">
								<label><liferay-ui:message key="OCSCUSTOMFIELD3" /></label>
							</td>
							<td width="70%">
								
								 <label><%=record.getCustomField3() %></label>
							</td>	
						</tr>
						<tr >
							<td width="20%">
								<label><liferay-ui:message key="OCSCUSTOMFIELD4" /></label>
							</td>
							<td width="70%">
								
								 <label><%=record.getCustomField4() %></label>
							</td>	
						</tr>
						<tr >
							<td width="20%">
								<label><liferay-ui:message key="OCSCUSTOMFIELD5" /></label>
							</td>
							<td width="70%">
								
								 <label><%=record.getCustomField5() %></label>
							</td>	
						</tr>
					</table>
				</td>
				<td width="50%">
					<table width="100%">
						<tr >
							<td width="20%">
								<label><liferay-ui:message key="OCSCUSTOMNUMFIELD1" /></label>
							</td>
							<td width="70%">
								
								 <label><%=record.getCustomNumField1() %></label>
							</td>	
						</tr>	
							<tr >
								<td width="20%">
									<label><liferay-ui:message key="OCSCUSTOMNUMFIELD2" /></label>
								</td>
							<td width="70%">
								
								<label><%=record.getCustomNumField2() %></label>
							</td>	
						</tr>
						<tr >
							<td width="20%">
								<label><liferay-ui:message key="OCSCUSTOMNUMFIELD3" /></label>
							</td>
							<td width="70%">
								
								<label><%=record.getCustomNumField3() %></label>
							</td>	
						</tr>
						<tr >
							<td width="20%">
								<label><liferay-ui:message key="OCSCUSTOMNUMFIELD4" /></label>
							</td>
							<td width="70%">
								
								<label><%=record.getCustomNumField4() %></label>
							</td>	
						</tr>
						<tr >
							<td width="20%">
								<label><liferay-ui:message key="OCSCUSTOMNUMFIELD5" /></label>
							</td>
							<td width="70%">
								
								<label><%=record.getCustomNumField5() %></label>
							</td>	
						</tr>
					</table>
				</td>
			</tr>
		</table>
		<br>
		<input id="cancel-button" type="button" value="Cancel"  onclick="location.href='<%=listURL.toString()%>'" />					
	</fieldset>
	<%@include file="subscriptionsbankinstance_list.jsp" %>