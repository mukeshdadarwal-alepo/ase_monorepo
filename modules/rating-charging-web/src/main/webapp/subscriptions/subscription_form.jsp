<%@include file="../init.jsp"%>

<%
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
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/custom.js">
	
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
<alepo-core:div class="card">
<form>
	<h4 class="alepo-card-header generic-text-color"><alepo-core:message key="SUBSCRIPTIONS"/></h4>
	  <alepo-core:div class="alepo-card-body border-bottom card-border-color">
		<alepo-core:div class="taglib-search-iterator row px-4">
						
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-6 pb-2">
									<label><liferay-ui:message key="msisdn" /></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<label><%=record.getMsisdn()!=null?record.getMsisdn():""%></label>  
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
						
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-6 pb-2">
									<label><liferay-ui:message key="imsi" /></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<label><%=record.getImsi()!=null?record.getImsi():""%></label>
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
						
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-6 pb-2">
									<label><liferay-ui:message key="sip_uri" /></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<label><%=record.getSip_uri()!=null?record.getSip_uri():""%></label>
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
						
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div  class="row">
								<alepo-core:div class="col-md-6 pb-2">
									<label><liferay-ui:message key="user_nai" /></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<label><%=record.getUser_nai()!=null?record.getUser_nai():"" %></label>
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
						
						
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-6 pb-2">
									<label><liferay-ui:message key="PARENT_ACCOUNT_ID" /></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<label><%=record.getParentAccountId() %></label>
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
						
						
						<alepo-core:div class="col-md-6 pb-2">			                
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-6 pb-2">
									<label><liferay-ui:message key="SUBSCRIPTIONS_EXPIRYDATE"/></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<label><%=AjaxHelper.formatDate(record.getExpiryDate()) %></label>
								</alepo-core:div>	
							</alepo-core:div>
						</alepo-core:div>
				
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-6 pb-2">
									<label><liferay-ui:message key="IS_ACTIVE" /></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<label><%=active%></label>
								</alepo-core:div>	
							</alepo-core:div>
						</alepo-core:div>
						
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-6 pb-2">
									<label><liferay-ui:message key="SUBSCRIBERID" /></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<label><%=record.getSubscriberId() %></label>	
								</alepo-core:div>	
							</alepo-core:div>
						</alepo-core:div>
						
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div width="20%" class="row">
								<alepo-core:div class="col-md-6 pb-2">
									<label><liferay-ui:message key="SUBSCRIPTIONCATEGORY" /></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<%Map<String, String> paramOption1 = ConfUtil.getInstance().getConfiguration("admin", "", "UserCategory");
									 Iterator<Map.Entry<String, String>> itr = paramOption1.entrySet().iterator();
									 while (itr.hasNext())
									 {
										 Map.Entry<String, String> e = itr.next();
									    if(e.getKey().equals(record.getSubscriptionCategory())){ %>
									    	<label><%=e.getValue()%></label>
									 <%}}%>	
								</alepo-core:div>	
							</alepo-core:div>
						</alepo-core:div>
						
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-6 pb-2">
									<label><liferay-ui:message key="SUBSCRIPTIONTOKENS" /></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<% String sTokens =record.getSubscriptionTokens(); %>
									<label><%=sTokens%></label>
								</alepo-core:div>	
							</alepo-core:div>
						</alepo-core:div>
						
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-6 pb-2">	
									<label><liferay-ui:message key="RATINGTOKENS" /></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<% String rTokens =record.getRatingTokens();
					 				rTokens= rTokens.trim(); %>
									<label><%=rTokens%></label>
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
						
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-6 pb-2">
									<label><liferay-ui:message key="UPB_CHARGE" /></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<label><%=(record.isUpbCharge()) ? "Enabled" : "Disabled" %></label>
								</alepo-core:div>	
							</alepo-core:div>
						</alepo-core:div>
			</alepo-core:div>
		
		<alepo-core:div class="taglib-search-iterator row px-4">
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-6 pb-2">
									<label><liferay-ui:message key="OCSCUSTOMFIELD1" /></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<label><%=record.getCustomField1() %></label>
								</alepo-core:div>	
							</alepo-core:div>	
						</alepo-core:div>
							
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-6 pb-2">
									<label><liferay-ui:message key="OCSCUSTOMFIELD2" /></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<label><%=record.getCustomField2() %></label>
								</alepo-core:div>	
							</alepo-core:div>
						</alepo-core:div>
						
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-6 pb-2">
									<label><liferay-ui:message key="OCSCUSTOMFIELD3" /></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<label><%=record.getCustomField3() %></label>
								</alepo-core:div>	
							</alepo-core:div>
						</alepo-core:div>
						
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-6 pb-2">
									<label><liferay-ui:message key="OCSCUSTOMFIELD4" /></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									 <label><%=record.getCustomField4() %></label>
								</alepo-core:div>	
							</alepo-core:div>
						</alepo-core:div>
						
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-6 pb-2">
									<label><liferay-ui:message key="OCSCUSTOMFIELD5" /></label>
								</alepo-core:div>	
								<alepo-core:div class="col-md-6 pb-2">
									<label><%=record.getCustomField5() %></label>
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
				
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-6 pb-2">
									<label><liferay-ui:message key="OCSCUSTOMNUMFIELD1" /></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<label><%=record.getCustomNumField1() %></label>
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>	
						
						<alepo-core:div class="col-md-6 pb-2">
								<alepo-core:div class="row">
									<alepo-core:div class="col-md-6 pb-2">
										<label><liferay-ui:message key="OCSCUSTOMNUMFIELD2" /></label>
									</alepo-core:div>
									<alepo-core:div class="col-md-6 pb-2">
										<label><%=record.getCustomNumField2() %></label>
									</alepo-core:div>
								</alepo-core:div>	
						</alepo-core:div>
						
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
									<alepo-core:div class="col-md-6 pb-2">
										<label><liferay-ui:message key="OCSCUSTOMNUMFIELD3" /></label>
									</alepo-core:div>
									<alepo-core:div class="col-md-6 pb-2">
										<label><%=record.getCustomNumField3() %></label>
									</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
						
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-6 pb-2">
									<label><liferay-ui:message key="OCSCUSTOMNUMFIELD4" /></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<label><%=record.getCustomNumField4() %></label>
								</alepo-core:div>	
							</alepo-core:div>	
						</alepo-core:div>
						
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-6 pb-2">
									<label><liferay-ui:message key="OCSCUSTOMNUMFIELD5" /></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<label><%=record.getCustomNumField5() %></label>
								</alepo-core:div>	
							</alepo-core:div>
						</alepo-core:div>
			</alepo-core:div>
	</alepo-core:div>
		<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
			<input id="cancel-button" type="button" value="Cancel"  onclick="location.href='<%=renderURL.toString()%>'" />
		</alepo-core:div>					
</form>
</alepo-core:div>
	<%@include file="subscriptionsbankinstance_list.jsp" %>