<%@include file="../../../init.jsp"%>
<%@include file="banktypes.js.jsp" %>
<%@page import="com.alepo.se.crm.reseller.model.*"%>
<%@page import="com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.billing.model.UserAccumulateDays"%>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil"%>

<%
	String identifierName=(String)request.getParameter("identifierName");
	String identifierVal=(String)request.getParameter("identifierVal");
	String recID=(String)request.getParameter("recId");

	// Multi-tenant: Construct ISP affiliate name from webId instead of portal-ext.properties
	// Note: 'company' variable is already available from <liferay-theme:defineObjects />
	String serviceProviderName;
	String webId = company.getWebId();
	if (webId != null) {
		StringBuilder builder = new StringBuilder();
		int dotIndex = webId.indexOf('.');
		if (dotIndex > 0) {
			builder.append(webId, 0, dotIndex);
		} else {
			builder.append(webId);
		}
		builder.append("ISP");
		serviceProviderName = builder.toString();
	} else {
		serviceProviderName = "rootISP";
	}

	Subscriber subscriber=SubscriberLocalServiceUtil.getSubscriber(GetterUtil.getLong(recID, 0));
	boolean enableBankOperations = serviceProviderName.equalsIgnoreCase(subscriber.getSubscriberId());
	
	String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "associateAffiliateWithPlan");
	boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);

	if (!isAssociateAffiliateWithPlan)
	{
		Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(subscriber.getSubscriberId());
		String affiliateIndex = String.valueOf(affiliate.getAffiliateIndex());
		request.setAttribute("affiliateIndex",affiliateIndex);
	}
	else
	{
		List<SubscriptionIdentifier>  subscriptionIdentifierList = SubscriptionIdentifierLocalServiceUtil.getBySubscriberIndex(GetterUtil.getLong(recID, 0));
		if (!subscriptionIdentifierList.isEmpty())
		{
			identifierVal=subscriptionIdentifierList.get(0).getIdentifierValue();
			identifierName=subscriptionIdentifierList.get(0).getIdentifierKey();
		}
	}
	request.setAttribute("subscriber",subscriber);
%>

<liferay-portlet:renderURL windowState="pop_up" varImpl="bankAdjustURL">
	<portlet:param name="mvcPath" value="/bankcrdb/bankcrdb_form.jsp" />
	<portlet:param name="CMD" value="form" />
	<portlet:param name="from360" value="from360" />
	<portlet:param name="userIndex" value="${subscriber.subscriberIndex}" />
</liferay-portlet:renderURL>
<liferay-portlet:renderURL var="bankValidityAdjustURL" windowState="pop_up" plid='<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"useraccumulatedays_WAR_billing")%>'  
	portletName="useraccumulatedays_WAR_billing">
	<liferay-portlet:param name="mvcPath" value="/useraccumulatedays/useraccumulatedays_form.jsp" />
	<liferay-portlet:param name="userId" value="${subscriber.subscriberId}"/>
	<liferay-portlet:param name="ENTITY" value="<%=UserAccumulateDays.class.getName()%>"/>
	<liferay-portlet:param name="from360" value="from360"/>
	<liferay-portlet:param name="CMD" value="form"/>
</liferay-portlet:renderURL >

<liferay-portlet:renderURL windowState="pop_up" varImpl="bankAdjustForAffiliateURL">
	<portlet:param name="mvcPath" value="/bankcrdb/bankcrdb_form.jsp" />
	<portlet:param name="CMD" value="form" />
	<portlet:param name="from360" value="from360" />
	<portlet:param name="userIndex" value="${subscriber.subscriberIndex}" />
</liferay-portlet:renderURL>

<%if (isAssociateAffiliateWithPlan) {%>

 <alepo-datatable:datatable tableIdentifier="oTableServices"
	datatableColumns="
			  table.bi.bankInstanceIndex,
			  table.bt.isSharedBank,
			  table.bt.bankName,
			  table.bt.bankCategory,
			  table.bi.balance,
			  table.bi.creditLimit,
			  table.bi.accumulatedUsage,
			  [d]table.bi.validityDate,
			  table.bi.isUnlimitedBank,
			  table.bt.isExternalBank,
			  Adjust"
	pushVariables = "appFilter=table.bi.crmSystemId:${subscriber.subscriberIndex}"
	queryId="VANILLABANKINSTANCES.LIST"
    languageKeyPrefix="AFFILIATEALLOWANCES"
    entityClass="<%=BankInstances.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
    hiddenColumnsIndex="0,1,3,8,9"
	addVisible="false"
	deleteVisible="false">
	<fnrender columnIndex="2"> 
		if(row['isSharedBank'] == 1) {
			return row['bankName'] + '<img src="<%=ctxPath%>/images/group.png" /> ' ;
		} else {
			return row['bankName'];
		}
	</fnrender>
	<fnrender columnIndex="4"> 
		if(row['isUnlimitedBank'] == 1) {
			return 'Unlimited';
		}else{
			return getValueWithUnit(row['balance'],row['bankCategory']);
		}
	</fnrender>
	<fnrender columnIndex="5"> 
		if(row['isUnlimitedBank'] == 1) {
			return 'Unlimited';
		} else {
			return getValueWithUnit(row['creditLimit'],row['bankCategory']);
		}
	</fnrender>
	<fnrender columnIndex="6"> 
		if(row['isUnlimitedBank'] == 1) {
			return 'Unlimited';
		} else {
			return getValueWithUnit(row['accumulatedusage'],row['bankCategory']);
		}
	</fnrender>
	<fnrender columnIndex="10"> 
		if(row['isUnlimitedBank'] == 1) {
			return  '';
		}else{
			if(row['bankCategory']=='1' && row['isExternalBank']=='1'){
				return '';
			}else{
				return getAdjustmentvalidityURL(row['bankInstanceIndex'],row['bankName']);
			}
		}
	</fnrender>
</alepo-datatable:datatable>

<%} else{%>

<alepo-datatable:datatable tableIdentifier="oTableServices"
 datatableColumns="
	table.af.bankInstanceIndex,
	table.bt.bankName,
	table.bt.bankCategory,
	table.af.balance,
	[d]table.af.startDate,
	[d]table.af.validityDate,
	table.af.isUnlimitedBank,
	table.bt.isExternalBank,
	Adjust"
 pushVariables = "appFilter=table.af.affiliateIndex:${affiliateIndex}"
 queryId="GETAFFILIATEALLOWANCES.LIST"
 languageKeyPrefix="AFFILIATEALLOWANCES"
 entityClass="<%=AffiliateAllowances.class.getName() %>"
 processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
 hiddenColumnsIndex="0,2,5,6,7"
 addVisible="false"
 aaSorting="[[ 1, 'asc' ]]"
 deleteVisible="false">
 <fnrender columnIndex="3"> 
	if(row['isUnlimitedBank'] == 1) {
		return 'Unlimited';
	}else{
		return getValueWithUnit(row['balance'],row['bankCategory']);
	}
</fnrender>
<fnrender columnIndex="8"> 
	if(row['isUnlimitedBank'] == 1) {
		return  '';
	}else{
		if(row['bankCategory']=='1' && row['isExternalBank']=='1'){
			return '';
		}else{
			return getAdjustmentForAffiliateURL(row['bankInstanceIndex'],row['bankName']);
		}
	}
</fnrender>
</alepo-datatable:datatable>

<%}%>

 <script>
 function getAdjustmentvalidityURL(bankInstanceIndex,bankName){
	var adjustmentValidityURL = '';
	if('<%=enableBankOperations%>' === 'true')
	{
		var identifierName = '<%=identifierName%>';
		var identifierValue = '<%=identifierVal%>';
	<%if(isShowable("bankadjust") ) { %>
		adjustmentValidityURL +='<a href="javascript: void(0);" class="bank_adjust" '
		+'onclick=\'modalPopup("<liferay-ui:message key="POST_BANK_CR_DB" />", "${bankAdjustURL}&disableDebit=true&identifierName='+identifierName+'&identifierValue='+identifierValue+'&bankInstanceIndex='+bankInstanceIndex + '", "450", "470");\'>Allowance</a>';
	<% } %>
	<% if(isShowable("bankadjust") && isShowable("validityadjust")) { %>
		adjustmentValidityURL+=' | ';
	<% } %>
	<%if(isShowable("validityadjust")) { %>
		adjustmentValidityURL+='<a href="javascript: void(0);" class="bank_validity_adjust" '+'onclick=\'modalPopup("<liferay-ui:message key="ADJUST_VALIDITY" />", "${bankValidityAdjustURL }&disableDebit=true&identifierName='+identifierName+'&identifierValue='+identifierValue+'&bankName=' +bankName+ '&bankInstanceIndex='+bankInstanceIndex + '", "450", "490");\'>Validity</a> ';
	<% } %>
	}
	else
	{
		adjustmentValidityURL = '-';
	}
	return adjustmentValidityURL;
 }
 
 function getAdjustmentForAffiliateURL(bankInstanceIndex,bankName){
	var adjustmentForAffiliateURL = '';
	if('<%=enableBankOperations%>' === 'true')
	{
		<%if(isShowable("bankadjust") ) { %>
		adjustmentForAffiliateURL +='<a href="javascript: void(0);" class="bank_adjust_for_affiliate" '
		+'onclick=\'modalPopup("<liferay-ui:message key="POST_BANK_CR_DB_AFF" />", "${bankAdjustForAffiliateURL }&disableDebit=true&bankInstanceIndex='+bankInstanceIndex + '", "450", "410");\'>Allowance</a>';
		<% } %>
	}
	else
	{
		adjustmentForAffiliateURL = '-';
	}
	return adjustmentForAffiliateURL;	 
 }
 </script>