<jsp:directive.page isELIgnored="false"/>
<%@page import="com.alepo.constants.SubscriberState"%>
<jsp:directive.page import="java.util.List"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.DiscountPoliciesLocalServiceUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="javax.portlet.PortletURL"/>
<jsp:directive.page import="java.util.Map"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import="com.liferay.portal.service.LayoutLocalServiceUtil"/>
<jsp:directive.page import="com.liferay.portlet.PortletURLImpl"/>
<jsp:directive.page import="javax.portlet.WindowState"/>
<jsp:directive.page import="javax.portlet.PortletRequest"/>
<jsp:directive.page import="java.util.Date"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="java.util.Iterator"/>
<jsp:directive.page import="com.alepo.delegate.handler.DelegateContext"/>
<jsp:directive.page import="com.alepo.delegate.handler.DelegateResponse"/>
<jsp:directive.page import="com.alepo.delegate.handler.DelegateHandler"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.Subscriber"/>
<jsp:directive.page import="com.alepo.product.ase.service.BillingPolicyLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.utils.AjaxHelper"/>
<jsp:directive.page import="org.apache.commons.lang.StringUtils"/>
<jsp:directive.page import="com.alepo.security.EncoderAlgoIntf"/>

<%
	final Log logger = LogFactoryUtil.getLog("accountinformation.jsp");

	String strUserId = SubscriberLocalServiceUtil.getSubscriber(new Long(recId)).getSubscriberId();
	String planIndex = SubscriberLocalServiceUtil.getSubscriber(new Long(recId)).getProductIndex();
	
	PortletURL openPageURL = renderResponse.createRenderURL();
	openPageURL.setParameter("struts_action", "/ase/openPageOn360Action");
	openPageURL.setParameter("recId", recId);	
	openPageURL.setParameter("userId", strUserId);
	openPageURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	PortletURL refillByPhysicalVoucherURL = renderResponse.createRenderURL();
	refillByPhysicalVoucherURL.setParameter("struts_action", "/ase/openPageOn360Action");
	refillByPhysicalVoucherURL.setParameter("subscriberIndex", recId);	
	refillByPhysicalVoucherURL.setParameter("subscriberId", strUserId);
	refillByPhysicalVoucherURL.setParameter("CMD", "physicalVoucherRefill");
	refillByPhysicalVoucherURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	PortletURL vocuherRefillByOfferURL = renderResponse.createRenderURL();
	vocuherRefillByOfferURL.setParameter("struts_action", "/ase/openPageOn360Action");
	vocuherRefillByOfferURL.setParameter("subscriberIndex", recId);
	vocuherRefillByOfferURL.setParameter("planIndex", Long.parseLong(planIndex));	
	vocuherRefillByOfferURL.setParameter("subscriberId", strUserId);
	vocuherRefillByOfferURL.setParameter("CMD", "voucherRefillByOffer");
	vocuherRefillByOfferURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	PortletURL refillByDynamicBalanceURL = renderResponse.createRenderURL();
	refillByDynamicBalanceURL.setParameter("struts_action", "/ase/openPageOn360Action");
	refillByDynamicBalanceURL.setParameter("subscriberIndex", recId);
	refillByDynamicBalanceURL.setParameter("planIndex", Long.parseLong(planIndex));	
	refillByDynamicBalanceURL.setParameter("subscriberId", strUserId);
	refillByDynamicBalanceURL.setParameter("CMD", "refillByDynamicBalance");
	refillByDynamicBalanceURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	long accountIndex = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId)).getBillingPolicyIndex(); 
	boolean prePaySuspension = BillingPolicyLocalServiceUtil.getBillingPolicy(accountIndex).getIsPrepaid();			 
			  
	String prepaidMode = new Boolean(BillingPolicyLocalServiceUtil.getBillingPolicy(
            Long.valueOf(subscriber.getBillingPolicyIndex())).getIsPrepaid()).toString();
	
	Subscriber quickSubscriberObj = SubscriberLocalServiceUtil.getSubscriber(new Long(recId));
	isActive = quickSubscriberObj.hasFreezePolicy();	

	PortletURL blockUnBlockSubscriber = renderResponse.createRenderURL();
	blockUnBlockSubscriber.setParameter("struts_action","/ase/openPageOn360Action");
	blockUnBlockSubscriber.setParameter("CMD","blockUnBlockUserForm"); 
	blockUnBlockSubscriber.setParameter("recId",strUserId);
	blockUnBlockSubscriber.setParameter("userIndex",recId);
	blockUnBlockSubscriber.setParameter("mode","replace");
	blockUnBlockSubscriber.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	PortletURL freezeUnFreezeSubscriber = renderResponse.createRenderURL();
	freezeUnFreezeSubscriber.setParameter("struts_action", "/ase/openPageOn360Action");
	freezeUnFreezeSubscriber.setParameter("CMD", "freezeUnFreezeURLForm"); 
	freezeUnFreezeSubscriber.setParameter("recId", strUserId);
	freezeUnFreezeSubscriber.setParameter("userIndex", recId);
	freezeUnFreezeSubscriber.setParameter("mode", "replace");
	freezeUnFreezeSubscriber.setWindowState(LiferayWindowState.EXCLUSIVE);

	String parentSubscriberId = "";
	long parentSubscriberIndex = 0;
	if(subscriberDetail.getMbrUserIndex() > 0){
		Subscriber parentSubscriber = SubscriberLocalServiceUtil.getSubscriber((long)subscriberDetail.getMbrUserIndex());
		parentSubscriberId = parentSubscriber.getSubscriberId();
		parentSubscriberIndex = parentSubscriber.getSubscriberIndex();
	}
%>
<%!public String getCommaSeperatedValues(String[] strings)
    {
        try
        {
            if (strings == null)
            {
                return "";
            }
            String returnString = "";
            boolean isFirst = true;
            for (String str : strings)
            {
            	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(str);
                str = "<a href='#' onclick=getURL('" + str + "','" + subscriber.getSubscriberIndex() + "')>" + str + "</a>";
                if (isFirst)
                {
                    returnString = returnString + str;
                    isFirst = false;
                }
                else
                {
                    returnString = returnString + ", " + str;
                }
            }
            return returnString;
        }
        catch (Throwable th)
        {
            th.printStackTrace();
        }
        return "";
    }%>



<script type="text/javascript">

	function openPopUp(type){
		 var blockUnBlockSubscriberURL="<%=blockUnBlockSubscriber%>";
		 blockUnBlockSubscriberURL=blockUnBlockSubscriberURL.replace('replace',type);
		 modalPopup( type+" User Account",blockUnBlockSubscriberURL);
	}

	function freezeUnFreezePopUp(type)
	{
		var freezeUnFreezeSubscriberURL = "<%=freezeUnFreezeSubscriber%>";
		freezeUnFreezeSubscriberURL = freezeUnFreezeSubscriberURL.replace('replace', type);
		modalPopup(type + "  Account ", freezeUnFreezeSubscriberURL);
	}
	
	function getURL(userId, userIndex){
		<%
			String pName = "customerview_WAR_subscribermanagement5231";
			PortletURL pURL = renderResponse.createRenderURL();
			pURL.setWindowState(WindowState.NORMAL);
			pURL.setParameter("struts_action", "/ase/customerview_action");
			pURL.setParameter("CMD", "view");
			%>
			var url = '<%=pURL%>'+ '&userIndex=' +  userIndex + '&_' + '<%=pName%>' + '_recId=' + userIndex + '&userId=' + userId ;
			window.location=url;
	}
</script>	

<div class="content-tab">
	<h2><liferay-ui:message key="ACCOUNT_INFORMATION"/></h2>
	<table class="taglib-search-iterator" width="100%">
		<alepo-core:tr>
			<alepo-core:td width="5%"><label><liferay-ui:message key="NAME"/></label></alepo-core:td>
			<alepo-core:td> <span class="firstnameofuser"><%=subscriberDetail.getFirstName() %> </span>  <span class="lastnameofuser"><%= subscriberDetail.getLastName()%>  </span> </alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td><label ><liferay-ui:message key="USER_INDEX" /> </label></alepo-core:td>
			<td class="<portlet:namespace/>userIndex"><%=subscriber.getSubscriberIndex()%></td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td><label ><liferay-ui:message key="USER_I_D" /></label></alepo-core:td>
			<td class="<portlet:namespace/>userId"><%=subscriber.getSubscriberId()%></td>
		</alepo-core:tr>
		<%
		if(subscriberDetail.isIsMbr()){
		String[] childUsers= SubscriberLocalServiceUtil.getChildSubscribersForParentSubscriber((subscriberDetail.getUserIndex()).intValue());
		if(null!=childUsers && childUsers.length>0 ){ %>
		<alepo-core:tr>					
			<alepo-core:td ><label><liferay-ui:message key="CHILD_MBR_USER"/></label></alepo-core:td>
			<alepo-core:td class="childMbrUsers"><%=getCommaSeperatedValues(childUsers)%> </alepo-core:td>
		</alepo-core:tr>
		<%} }%>
		<%if(!parentSubscriberId.isEmpty()){%>
		<alepo-core:tr>							
			<alepo-core:td><label><liferay-ui:message key="PARENT_MBR_USER"/></label></alepo-core:td>
			<alepo-core:td><a href="javascript: void(0);" class="parentMbrUsers" onClick="getURL('<%=parentSubscriberId%>', '<%=parentSubscriberIndex%>');"> <%=parentSubscriberId %>  
			</a></alepo-core:td>
		</alepo-core:tr>
		<%}%>
		
		<alepo-core:tr>
			<alepo-core:td><label><liferay-ui:message key="PASSWORD"/></label>	</alepo-core:td>
			<alepo-core:td>
				<a href="javascript: void(0);" class="password" onClick="modalPopup('<liferay-ui:message key="PASSWORD" />','<%=openPageURL + "&CMD=viewPassword"%>');"><liferay-ui:message key="VIEW" /></a>
				<%if(currentState != SubscriberState.FINALIZED){%>/
						<a href="javascript: void(0);" class="changePassword" onClick="modalPopup('<liferay-ui:message key="CHANGE" />','<%=openPageURL + "&CMD=changePassword"%>' );"><liferay-ui:message key="CHANGE_PASSWORD" /></a>/
					<%if(GetterUtil.getInteger(EncoderAlgoIntf.MD5_ALGO)==subscriber.getPasswordEncryptionMethod()){%>
						<a href="javascript: void(0);" class="resetPassword" onClick="modalPopup('<liferay-ui:message key="RESET_PASSWORD" />','<%=openPageURL + "&CMD=smspassword"%>');"><liferay-ui:message key="RESET" /></a>/
					<%}else{ %>
						<a href="javascript: void(0);" class="sendSms" onClick="modalPopup('<liferay-ui:message key="SEND_SMS" />','<%=openPageURL + "&CMD=smspassword"%>');"><liferay-ui:message key="SEND_SMS_PASSWORD" /></a>
					<%} %>
				<%} %>
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td><label><liferay-ui:message key="CUSTOMER_TYPE" /></label></alepo-core:td>
			<alepo-core:td class="userCategory"><%String optionIdpi12= subscriberDetail.getUserCategory(); %> 
				<%
					String category = "";
				    Map<String, String> paramOption1 = ConfUtil.getConfiguration("admin","", "UserCategory");
					Iterator<Map.Entry<String, String>> itr = paramOption1.entrySet().iterator();
				        while (itr.hasNext())
				        {
				            Map.Entry<String, String> e = itr.next();
				            if(optionIdpi12.equals(e.getKey())){
				            	category = e.getValue();
				            }
				        }
				%>
				<%=category%>
				
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td ><label><liferay-ui:message key="ENABLE_SELF_CARE_ACCESS"/></label></alepo-core:td>
			<alepo-core:td class="<portlet:namespace/>enableSelfCare"><%=(subscriber.getEnableSelfCare()) ? "Enabled" : "Disabled" %></alepo-core:td>
		</alepo-core:tr>	
		<alepo-core:tr>
			<alepo-core:td ><label><liferay-ui:message key="LOCKOUT"/></label></alepo-core:td>
			<alepo-core:td class="lockout"><%=(subscriber.isLockout())?"Yes":"No" %></alepo-core:td>
		</alepo-core:tr>
		<%if(subscriber.isLockout()==true){ %>
		<alepo-core:tr>
			<alepo-core:td ><label><liferay-ui:message key="LOCKOUT_TIME"/></label></alepo-core:td>
			<alepo-core:td class="lockoutTime"><%=AjaxHelper.formatDate(subscriber.getLockoutTime()) %></alepo-core:td>
		</alepo-core:tr>
		<%} %>
		<alepo-core:tr>
			
			 <alepo-core:td><label><liferay-ui:message key="USE_MANUAL_EXPIRATION_ACCOUNT" /></label></alepo-core:td>
			  <alepo-core:td class="expirationAccount">
			  	<%if(prePaySuspension){ %> <liferay-ui:message key="PREPAID_CONTRACT_TYPE" /><%}else{%> <liferay-ui:message key="POSTPAID_CONTRACT_TYPE" /><%} %>
			  </alepo-core:td>			  
		</alepo-core:tr>
		<%if(currentState != SubscriberState.FINALIZED && currentState != SubscriberState.UNAPPROVED && currentState != SubscriberState.NOT_STARTED && currentState != SubscriberState.BLOCKED  ){%>
		<alepo-core:tr>
			 <alepo-core:td><label><liferay-ui:message key="REFILL_ACCOUNT" /></label></alepo-core:td>
			  <alepo-core:td class="link">
				  <a href="javascript: void(0);" onClick="modalPopup('<liferay-ui:message key="REFILL_BY_PHYSICAL_VOUCHER" />','<%=refillByPhysicalVoucherURL%>');"><liferay-ui:message key="REFILL_BY_PHYSICAL_VOUCHER" /></a>/
				  <a href="javascript: void(0);" onClick="modalPopup('<liferay-ui:message key="REFILL_BY_OFFER" />','<%=vocuherRefillByOfferURL%>');"><liferay-ui:message key="REFILL_BY_OFFER" /></a>
				<!--  <a href="javascript: void(0);" onClick="modalPopup('<liferay-ui:message key="REFILL_DYNAMIC_BALANCE" />','<%=refillByDynamicBalanceURL%>');"><liferay-ui:message key="REFILL_DYNAMIC_BALANCE" /></a> -->
			  </alepo-core:td>			  
		</alepo-core:tr>
		<%} %>
		<alepo-core:tr> 
			<alepo-core:td >
			<%if(prePaySuspension){ %>
			       <label><liferay-ui:message key="PREPAID_EXPIRY_DATE" /></label> <%}else{%>  <label><liferay-ui:message key="POSTPAID_EXPIRY_DATE" /></label><%} %>
			 </alepo-core:td>
			<alepo-core:td ><%=AjaxHelper.formatDate(subscriber.getExpiryDate()) %></alepo-core:td>
		</alepo-core:tr>
		
	<%if(prePaySuspension && currentState != SubscriberState.FINALIZED && currentState != SubscriberState.UNAPPROVED && currentState != SubscriberState.NOT_STARTED && currentState != SubscriberState.BLOCKED){ %>
		<alepo-core:tr>
		   <alepo-core:td>
		      <label><liferay-ui:message key="ADJUST_VALIDITY" /></label>
		   </alepo-core:td>
		    <alepo-core:td>
		        <a href="javascript: void(0);"  id="extendValidity" onClick="modalPopup('<liferay-ui:message key="ADJUST_VALIDITY" />','<%=openPageURL + "&CMD=extendValidity"%>');"  ><liferay-ui:message key="ADJUST_VALIDITY" /></a>/
		        <a href="javascript: void(0);"  id="statement" onClick="modalPopup('<liferay-ui:message key="VIEWMANUALEXPIRATION" />','<%=openPageURL + "&CMD=satement"%>');"  ><liferay-ui:message key="VIEWMANUALEXPIRATION" /></a>
		    </alepo-core:td>
		</alepo-core:tr>
	  <%}%>
			<%if(currentState != SubscriberState.FINALIZED){%>
		<alepo-core:tr>
			<td></td>
			<alepo-core:td class="link">		 
		 	<%	if(subscriber.getSuspendDate() == null && (!prePaySuspension)) { %>
					<a href="javascript: void(0);" onClick="modalPopup('<liferay-ui:message key="MANUAL_RENEW" />','<%=openPageURL + "&CMD=manualrenew&autoRenew=1"%>');"><liferay-ui:message key="MANUAL_RENEW" /></a>/
			<% 	} %>	
			<%  if(!prePaySuspension){ %>
			
				<liferay-ui:message key="FINALISE_USER" />
				(
					<a href="javascript: void(0);"  id="finalizeUser" class="finalize" onClick="modalPopup('<liferay-ui:message key="FINALISE_USER" />','<%=openPageURL + "&CMD=finalizeUser"%>');"><liferay-ui:message key="NOW" /></a>
				<%if(currentState !=SubscriberState.EXPIRED  && currentState != SubscriberState.BLOCKED && currentState != SubscriberState.UNAPPROVED && currentState != SubscriberState.INACTIVE){%>
					/
		  	 	<a href="javascript: void(0);"  id="finalizeUserEndOfPeriod" onClick="modalPopup('<liferay-ui:message key="FINALISE_USER" />','<%=openPageURL + "&CMD=finalizeUser&endPeriod=true"%>');"  ><liferay-ui:message key="END_OF_PERIOD" /></a>
				 <%} %>	
				 )
		<%}%>
			</alepo-core:td>
		
		</alepo-core:tr>
<%}%>
		<alepo-core:tr> 
			<alepo-core:td ><label><liferay-ui:message key="ACTIVATION_DATE"/></label>	</alepo-core:td>
			<alepo-core:td class="activationDate"> <%=AjaxHelper.formatDate(subscriberDetail.getCreateDate())%> </alepo-core:td>
		</alepo-core:tr> 
		<alepo-core:tr> 
			<alepo-core:td ><label><liferay-ui:message key="LAST_MODIFIED" /></label></alepo-core:td>
			<alepo-core:td class="lastModified"><%
				long usersTime = 0;
				long usersDetailTime = 0;
				String displayDate = "";
				if(null != subscriber.getLastModify() ){
				    usersTime = subscriber.getLastModify().getTime();
				}
				if (null != subscriberDetail.getLastModify()){
				    usersDetailTime = subscriberDetail.getLastModify().getTime();
				}
				if (usersTime >= usersDetailTime ){
				    displayDate = AjaxHelper.formatDate(subscriber.getLastModify());
				}
				else if (usersDetailTime >= usersTime){
				    displayDate = AjaxHelper.formatDate(subscriberDetail.getLastModify());	
				}
				%>
				<%=displayDate%>				
			</alepo-core:td>
		</alepo-core:tr> 
		<tr>
			<td > <label><liferay-ui:message key="DSL_STATE"/></label></td>
			<td class="<portlet:namespace/>userActive"> 				
			<%
				
				boolean suspendDateFlagToShowSupendDate=false;
				boolean accountStatusDateFlagToShowDate=false;
				if(subscriber.getSuspendDate()!=null && subscriber.getAccountStatus()!=5){
					suspendDateFlagToShowSupendDate=true;
				}
				if(subscriber.getAccountStatusDate()!=null && subscriber.getAccountStatus()==6 ){
					suspendDateFlagToShowSupendDate=true;
				}
			%>
			<%
				SubscriberState	subscriberState = subscriber.getState();
			%>
				<liferay-ui:message key="<%=subscriberState.toString()%>"/>
				 	<%if(currentState != SubscriberState.FINALIZED && currentState != SubscriberState.UNAPPROVED){%>
						<% if(subscriber.getAccountStatusDate()!=null && subscriber.getAccountStatus()==6 ){%>
							<b>	<a href="javascript: void(0);" onclick='openPopUp("UnBlock")'>UnBlock</a> </b>
						<%}else{%>
							<b>	<a href="javascript: void(0);" onclick='openPopUp("Block")' >Block</a> </b>
						<%}%>	
					<%}%>	
			</td>
		</tr>
		<tr>
			<liferay-ui:message key="<%=subscriberState.toString()%>"/>
		 	<%if(isActive && currentState != SubscriberState.FINALIZED && currentState != SubscriberState.UNAPPROVED){%>
				<% if(subscriber.getAccountStatusDate()!=null && subscriber.getAccountStatus()==8 ){%>
					<b>	<a href="javascript: void(0);" onclick='freezeUnFreezePopUp("Unfreeze")'>Unfreeze</a> </b>
				<%}else{%>
					<b>	<a href="javascript: void(0);" onclick='freezeUnFreezePopUp("Freeze")'>Freeze</a> </b>
				<%}%>	
			<%}%>
		</tr>
		<%if(suspendDateFlagToShowSupendDate){%>
		<alepo-core:tr>
			<alepo-core:td ><label><liferay-ui:message key="SUSPEND_DATE"/></label>	</alepo-core:td>
			<alepo-core:td class="suspendDate"> <%=AjaxHelper.formatDate(subscriber.getSuspendDate())%> </alepo-core:td>
	    </alepo-core:tr>
	    <%}%>
	    <%if(accountStatusDateFlagToShowDate){%>
		<alepo-core:tr>
			<alepo-core:td ><label><liferay-ui:message key="Blocked Date"/></label>	</alepo-core:td>
			<alepo-core:td class="accountStatusDate"> <%=AjaxHelper.formatDate(subscriber.getAccountStatusDate())%> </alepo-core:td>
	    </alepo-core:tr>
	    <%}%>
		<alepo-core:tr>
			<alepo-core:td>
				<label>
					<liferay-ui:message key="DISCOUNT_POLICY_INDEX" />
				</label>
			</alepo-core:td>
			<alepo-core:td class="discountPolicyIndex">
				<% 
					String disPoliInedx = subscriber.getDiscountPolicyIndex();
					if(disPoliInedx!= null && !StringUtils.isEmpty(disPoliInedx)){
					String[] indexList = disPoliInedx.split(",");
					String nameList="";
					for(String index : indexList){
						if(!index.equals("0")){
							if(StringUtils.isEmpty(nameList)){
								nameList = DiscountPoliciesLocalServiceUtil.getDiscountPolicies(Long.parseLong(index)).getDiscountPolicyName();
							}else{
								nameList = nameList + "," + DiscountPoliciesLocalServiceUtil.getDiscountPolicies(Long.parseLong(index)).getDiscountPolicyName();
							}
						}
					}					
					%>
				<%=nameList %>
				<%}else{%>
					None
				<%}%>
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td><label><liferay-ui:message key="GRACE_PERIOD_DATE"/></label></alepo-core:td>
			<alepo-core:td class="gracePeriodDate"><%=AjaxHelper.formatDate(subscriber.getGracePeriodExpiration()) %></alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td ><label><liferay-ui:message key="USER_ACCOUNT_TYPE"/></label></alepo-core:td>
			<alepo-core:td class="accountType">
				 
				<%if(subscriberDetail.isIsMbr()){%>
				    <liferay-ui:message key="PARENT_ACCOUNT" />
				<%}else{
				    if(subscriberDetail.getMbrUserIndex()==0){%>
				    	<liferay-ui:message key="INDIVIDUAL_ACCOUNT" />    
				    <%}else{%>
				        <liferay-ui:message key="CHILD_ACCOUNT" />
				    <%}
				}%>&nbsp;&nbsp;
				 <br>
			</alepo-core:td>
		</alepo-core:tr>
		<%if(currentState != SubscriberState.FINALIZED){%>
			<alepo-core:tr>
				<alepo-core:td >&nbsp;</alepo-core:td>
				<alepo-core:td>
					 <a href="javascript: void(0);" class="editAccountType" onClick="modalPopup('<liferay-ui:message key="UPDATE_USER_ACCOUNT_TYPE" />','<%=openPageURL + "&CMD=accountTypeEdit"%>');" ><liferay-ui:message key="UPDATE_USER_ACCOUNT_TYPE"/></a> 
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>
				<alepo-core:td colspan="2" class="summary-action" align="right">
					<label style="text-decoration: underline"><a href="javascript: void(0);" class="accountInformationChange" onclick="modalPopup('<liferay-ui:message key="UPDATE_ACCOUNTS"/>', '<%=openPageURL + "&CMD=AccountInformationEdit"%>');"><liferay-ui:message key="UPDATE_ACCOUNT_INFORMATION"/></a></label>
				</alepo-core:td>
			</alepo-core:tr>
		<%}%>
	</table> 
</div>