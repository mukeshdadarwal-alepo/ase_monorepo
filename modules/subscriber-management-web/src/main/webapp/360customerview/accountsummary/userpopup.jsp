<%@page import="com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil"%>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil" %>
<%@page import="com.alepo.se.extension.constants.RoleBasedAccessConstants" %>
<%@ include file="../../init.jsp"%>
<script type="text/javascript">
<%
	Log logger = LogFactoryUtil.getLog("user_popup.jsp");
	String customerHierarchyControlValue = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc","CustomerHierarchyControl");
	boolean enableParentQuery = GetterUtil.getBoolean(request.getParameter("ENABLE_MBQ_QUERY"), true);
	boolean isQuickPayment = GetterUtil.getBoolean(request.getParameter("isQuickPayment"), false);
	String affiliateName = "";
	Long affiliateIndex = 0L;
	boolean isViewEnabled = GetterUtil.getBoolean(ConfUtil.getInstance().getKeyValue("ViewAllSubscriber", "ViewAllSubscriber", "Message.properties"));
	if(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null && !isViewEnabled)
	{
		affiliateIndex = (Long) sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);
		affiliateName = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex).getAffiliateName();
	    logger.info("affiliate index and affiliate name is == " + affiliateIndex + "--"+ affiliateName );
	}
	logger.info("isQuickPayment : "+isQuickPayment);
%>
	function returnJavascript( userIndex, userName, paymentresponsible)
	{
		parent.window[0].setNameAndIndexValue(userIndex,userName);
		if(paymentresponsible==0 && <%=customerHierarchyControlValue%> == "1") {
			parent.window[0].jQuery("#payRes").prop('checked', true);
			parent.window[0].jQuery("#payRes").prop('disabled', true);
			parent.window[0].jQuery("#paymentResponsible").val('true');
		} else {
			parent.window[0].jQuery("#payRes").prop('checked', false);
			parent.window[0].jQuery("#payRes").prop('disabled', false);
			parent.window[0].jQuery("#paymentResponsible").val('false');
		}
		closePopup('listsPopup');
	}
	
	function getQueryID(formId, data)
	{
		<%if (enableParentQuery && (customerHierarchyControlValue.equals("0") || customerHierarchyControlValue.equals("1"))){%>
			data['queryId']="customerMbr0_1.query";
		<%}else if (enableParentQuery && customerHierarchyControlValue.equals("2")){%>
			data['queryId']="customerMbr2.query";
		<%}else{%>
			data['queryId']="customerTroubleTicekt.query";
		<%}%>
	<%if(!isQuickPayment) if(!StringUtils.isEmpty(affiliateName)) { %>
	data['appFilter']= "table.userdetails.affiliateIndex:<%=affiliateIndex%>";							
	<%}%>
		
	}
</script>

<div class="container-fluid">
<alepo-datatable:datatable tableIdentifier="oTableCustomerDetails"
	datatableColumns="
		table.users.UserIndex,
		table.users.UserId,
		table.userDetails.firstName,
		table.userDetails.lastName,
		table.userDetails.email,
		completeName,
		table.userDetails.paymentresponsible"
	searchColumns="table.users.userId,
		table.users.customField4,
		table.userDetails.firstName,
		table.userDetails.lastName,
		table.UserDetails.mobile,
		table.userDetails.email"
	deleteVisible="false"
	aaSorting="[[ 1, 'asc' ]]"
	languageKeyPrefix="USERS"
	entityClass="<%=Subscriber.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hidddenColumnsIndex="0,2,3,4,6"
	addVisible="false"
	beforecallbackfunction="getQueryID"
	sortedColumnIndex="1"
	sAjaxSource="<%=cleanResourceURL.toString() %>">
	
	<fnrender columnIndex="1"> 
		return "<a href=\"#\" onclick=\"returnJavascript(\'"+ row['UserIndex'] + "\',\'" + row['UserId'] +"\',\'" + row['paymentresponsible'] +"\');\">" + row['UserId'] + "</a>";
	</fnrender>	
	<fnrender columnIndex="5">
		return  row['firstName'] + " " + row['lastName'];
	</fnrender>
</alepo-datatable:datatable>	
</div>