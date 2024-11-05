<jsp:directive.include file="../../../init.jsp"/>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.alepo.se.workflow.utils.DateParserHelper"%>;
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>;
<%@page import="com.alepo.se.utils.constants.StringPoolExt"%>;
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
	    parent.$('#reload-account-summary').click();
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

<div class="container-fluid">
   <form id="accountInfoEdit-fm" action="<%=accountInforUpdateURL%>" method="POST">
      <alepo-core:div class="row px-4">
	  	 <alepo-core:div class="col-md-6 pb-2 cDisplay" dependson="lockout" id="lockout">
            <alepo-core:div class="row">
               <%if (subscriber.isLockout()){%>
					<input type="checkbox" name="lockoutTemp" value="true" onchange="onlockoutchange(this)" class="lockout"	/>
					<input type="hidden" name="lockout"  value="<%=subscriber.isLockout() ? "true" : "false"%>"/>
					<input type="hidden"  name="lockoutTime" value="<%=AjaxHelper.formatDate(subscriber.getLockoutTime())%>"/>
					<input type="hidden"  name="lockoutCount" value="<%=subscriber.getLockoutCount()%>"/>
					<label><alepo-core:message key="UNLOCK_LABEL"/></label>
				<%}else{%>
					<label class="mr-2"><alepo-core:message key="UNLOCK_LABEL"/></label>
					<alepo-core:message key="SELFCARE_NOT_LOCKED"/>
				<%}%>
            </alepo-core:div>
         </alepo-core:div>	
         <alepo-core:div class="col-md-6 pb-2 cDisplay" dependson="hotlineStatus" id="hotlineStatus">
            <alepo-core:div class="row">
               <label><alepo-core:message key="HOTLINE_STATUS"/></label>
            </alepo-core:div>
            <alepo-core:div class="row">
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
         <alepo-core:div class="col-md-6 pb-2 cDisplay" dependson="enableSelfCare" id="enableSelfCare">
            <alepo-core:div class="row">
				<alepo-core:check  id="enableSelfCare" dependson="enableSelfCare"  checked="${subscriber.enableSelfCare eq true}" name="enableSelfCare" />
               <label><alepo-core:message key="ENABLE_SELF_CARE_ACCESS" /></label>
            </alepo-core:div>
         </alepo-core:div>
         <alepo-core:div class="col-md-6 pb-2 cDisplay" dependson="discountPolicyIndex" id="discountPolicyIndex">
            <alepo-core:div class="row">
               <label><alepo-core:message key="DISCOUNT_POLICY_INDEX" /></label>
            </alepo-core:div>
            <alepo-core:div class="row">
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
						        Date currentDate = new Date();
                                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(ConfUtil.get("admin.date.format")+ " " + ConfUtil.get("admin.time.format"));
                                Date startDate=rowObj.getStartDate();
                                Date endDate=rowObj.getEndDate();
                                String startDateRange ="";
                                String endDateRange ="";
                                Date newStartDate = null;
                                Date newEndDate = null;
                                if (startDate != null) {
                                   startDateRange = simpleDateFormat.format(startDate);
                                   newStartDate = DateParserHelper.getInstance().parseDate(startDateRange, StringPoolExt.EQ ,"startDate");
                                }
                                if (endDate != null)
                                {
                                  endDateRange = simpleDateFormat.format(endDate);
                                  newEndDate =  DateParserHelper.getInstance().parseDate(endDateRange, StringPoolExt.EQ ,"endDate");
                                }
                                boolean showPolicy = false;
                                if (startDate == null && endDate == null)
                                {
                                  showPolicy = true;
                                } else if (startDate != null && endDate == null) {
                                   showPolicy = currentDate.after(newStartDate) || currentDate.equals(newStartDate);
                                } else if (startDate == null && endDate != null) {
                                  showPolicy = currentDate.before(newEndDate) || currentDate.equals(newEndDate);
                                } else {
                                  showPolicy = currentDate.after(newStartDate) && currentDate.before(newEndDate) || currentDate.equals(newEndDate) || currentDate.equals(newStartDate);
                                }
                                if (showPolicy) {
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
							   } }
						    %>
					</select>
            </alepo-core:div>
         </alepo-core:div>
         <alepo-core:div class="col-md-6 pb-2 cDisplay" dependson="startDate" id="startDate">
            <alepo-core:div class="row">
               <label><alepo-core:message key="START_DATE"/></label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <input type="text" name="startDate"  readonly="readonly" value="<%=AjaxHelper.formatDate(subscriber.getStartDate())%>" class="dateTime"  />
            </alepo-core:div>
         </alepo-core:div>
         <alepo-core:div class="col-md-6 pb-2 cDisplay" dependson="expiryDate" id="expiryDate">
            <alepo-core:div class="row">
               <label><alepo-core:message key="PREPAID_EXPIRY_DATE"/></label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <input type="text" name="expiryDate" class="dateTime"  value="<%=AjaxHelper.formatDate(subscriber.getExpiryDate()) %>" />
            </alepo-core:div>
         </alepo-core:div>
         <alepo-core:div class="col-md-6 pb-2 cDisplay" dependson="gracePeriodExpiration" id="gracePeriodExpiration">
            <alepo-core:div class="row">
               <label><alepo-core:message key="GRACE_PERIOD_DATE"/></label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <input type="text" name="gracePeriodExpiration" class="dateTime"  value="<%=AjaxHelper.formatDate(subscriber.getGracePeriodExpiration()) %>" />
            </alepo-core:div>
         </alepo-core:div>
         <alepo-core:div class="col-md-6 pb-2" dependson="operationcomment">
            <alepo-core:div class="row">
               <label><alepo-core:message key="COMMENTS"/> <font color="red">*</font></label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <textarea name="operationcomment" class="required operationcomment" maxchars="750"></textarea>
            </alepo-core:div>
         </alepo-core:div>
      </alepo-core:div>
      <div class="actions alepo-card-footer mx-2">
         <alepo-core:submit id="update-button" class="submitbutton" languageKey='UPDATE' iconClass="fa-solid fa-floppy-disk btn-icon"/>
		 <alepo-core:button class="cancel-button"  languageKey="CANCEL" onClick="Liferay.Popup.close(this);" iconClass="fa-solid fa-xmark btn-outline-icon"/> 
      </div>
   </form>
</div>