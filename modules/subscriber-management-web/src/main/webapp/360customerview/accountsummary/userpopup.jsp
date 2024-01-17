<%@page import="com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil"%>
<%@ include file="../../init.jsp"%>
<script type="text/javascript">
<%
	Log logger = LogFactoryUtil.getLog("user_popup.jsp");
	boolean enableParentQuery = GetterUtil.getBoolean(request.getParameter("ENABLE_MBQ_QUERY"), true);
	boolean isQuickPayment = GetterUtil.getBoolean(request.getParameter("isQuickPayment"), false);
	String affiliateName = "";
	Integer affiliateIndex = 0;
	if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null)
	{
		affiliateIndex = (Integer)session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);
		affiliateName = AffiliatesLocalServiceUtil.getAffiliates(new Long(affiliateIndex)).getAffiliateName();
	    logger.info("affiliate index and affiliate name is == " + affiliateIndex + "--"+ affiliateName );
	}
	logger.info("isQuickPayment : "+isQuickPayment);
%>
	function returnJavascript( userIndex, userName)
	{
		console.log("name : "+userName + "index : " +userIndex);
		parent.window[0].setNameandIndexValue(userIndex,userName);
		//jQuery("#index").val(userIndex);
        //jQuery("#name").val(userName);
		if(paymentresponsible==0 && <%=customerHierarchyControlValue%> == "1") {
			jQuery("#payRes").prop('checked', true);
			jQuery("#payRes").prop('disabled', true);
			jQuery("#paymentResponsible").val('true');
		} else {
			jQuery("#payRes").prop('checked', false);
			jQuery("#payRes").prop('disabled', false);
			jQuery("#paymentResponsible").val('false');
		}
		closePopup('listsPopup');
		setUser(userIndex , userName );
	}
	
	function getQueryID(formId, data)
	{
		<%if (enableParentQuery && (customerHierarchyControlValue.equals("0") || customerHierarchyControlValue.equals("1"))){%>
			data['queryId']="customerMbr0_1.query";
		<%}%>
                      
        <%if (enableParentQuery && customerHierarchyControlValue.equals("2")){%>
			data['queryId']="customerMbr2.query";
		<%}else{%>
			data['queryId']="customerTroubleTicekt.query";
		<%}%>
	<%if(!isQuickPayment) if(!StringUtils.isEmpty(affiliateName)) { %>
	data['appFilter']= "table.userdetails.affiliateIndex:<%=affiliateIndex%>";							
	<%}%>
		
	}
</script>
<jsp:include page="userpopupsearch.jsp" />
         <alepo-datatable:datatable tableIdentifier="oTableCustomerDetails"
		 datatableColumns="
		  table.users.userIndex,
		  table.users.userId,
		  table.userDetails.firstName,
		  table.userDetails.lastName,
		  table.userDetails.email,
		  completeName,
		  table.userDetails.paymentresponsible"
		  searchColumns="table.users.userId,
		  table.users.customField4,
		  table.userDetails.firstName,
		  table.userDetails.lastName,
		  table.userDetails.mobile,
		  table.userDetails.email"
		    deleteVisible="false"
		    aaSorting="[[ 1, 'asc' ]]"
		    languageKeyPrefix="users"
		    entityClass="<%=Subscriber.class.getName()%>"
			processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
			addMvcPath=""
			updateMvcPath=""
		    hidddenColumnsIndex="0,2,3,4"
			addVisible="false"
			beforecallbackfunction="getQueryID"
			sortedColumnIndex="1"
			aaSorting="[[1,'asc']]">
			<fnrender columnIndex="1"> 
		      return "<a href=\"#\" onclick=\"returnJavascript(\'"+ row['userIndex'] + "\',\'" + row['userId'] +"\');\">" + row['userId'] + "</a>";
		    </fnrender>	
		    <fnrender columnIndex="5">
		     return  row['firstName'] + " " + row['lastName'];
		    </fnrender>
</alepo-datatable:datatable>	
