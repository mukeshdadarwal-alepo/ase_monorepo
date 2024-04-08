<%@include file="../init.jsp"%>

<%
	Map<String, String> subscriptionCategoryMap = ConfUtil.getInstance().getConfiguration("admin","", "UserCategory");
%>

<alepo-datatable:datatable tableIdentifier="oTableSubscriptionsHistory"
	datatableColumns="
		table.UsersHistory.UserIndex,
		table.UsersHistory.UserId,
		table.SubscriptionsHistory.SubscriptionIndex,
		table.SubscriptionsHistory.Msisdn,
		table.SubscriptionsHistory.Imsi,
		table.SubscriptionsHistory.Sip_Uri,
		table.SubscriptionsHistory.User_Nai,
		table.SubscriptionsHistory.ParentAccountId,
		table.SubscriptionsHistory.SubscriptionCategory,
		table.SubscriptionsHistory.SubscriptionActive,
		table.SubscriptionsHistory.SubscriptionTokens,
		table.SubscriptionsHistory.RatingTokens,
		table.SubscriptionsHistory.CustomField1,
		table.SubscriptionsHistory.CustomField2,
		table.SubscriptionsHistory.CustomField3,
		table.SubscriptionsHistory.CustomField4,
		table.SubscriptionsHistory.CustomField5,
		table.SubscriptionsHistory.CustomField6,
		table.SubscriptionsHistory.CustomField7,
		table.SubscriptionsHistory.CustomField8,
		table.SubscriptionsHistory.CustomField9,
		table.SubscriptionsHistory.CustomField10,
		table.SubscriptionsHistory.CustomNumField1,
		table.SubscriptionsHistory.CustomNumField2,
		table.SubscriptionsHistory.CustomNumField3,
		table.SubscriptionsHistory.CustomNumField4,
		table.SubscriptionsHistory.CustomNumField5,
		table.SubscriptionsHistory.CustomNumField6,
		table.SubscriptionsHistory.CustomNumField7,
		table.SubscriptionsHistory.CustomNumField8,
		table.SubscriptionsHistory.CustomNumField9,
		table.SubscriptionsHistory.CustomNumField10,
		[d]table.SubscriptionsHistory.ExpiryDate,
		[d]table.SubscriptionsHistory.GracePeriodExpiration"
	searchColumns="
		table.UsersHistory.UserIndex,
		table.UsersHistory.UserId,
		table.SubscriptionsHistory.Msisdn,
		table.SubscriptionsHistory.Imsi,
		table.SubscriptionsHistory.Sip_Uri,
		table.SubscriptionsHistory.User_Nai,
		table.SubscriptionsHistory.SubscriptionCategory,
		table.SubscriptionsHistory.SubscriptionActive,
		table.SubscriptionsHistory.SubscriptionTokens,
		[d]table.SubscriptionsHistory.ExpiryDate"
	queryId="SUBSCRIPTIONSHISTORY.LIST"
	languageKeyPrefix="DELETEDUSERSUBSCRIPTIONSHISTORY"
	entityClass="<%=SubscriberHistory.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hidddenColumnsIndex="2,7,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31"
	aaSorting="[[ 1, 'asc']]"
	sortedColumnIndex="0,1,2,3,4,5,6"
	sPaginationType="full_numbers"
	addVisible="false"
	deleteVisible="false"
	showUpdateLink="false"
	addUpdateWithPopup="false"
	usePostMethod="true"
	bAutoWidth="false">

	<searchColumnCriterias columnName="table.SubscriptionsHistory.Msisdn">
        eq=Is,like=Contains
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.SubscriptionsHistory.Imsi">
        eq=Is,like=Contains
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.SubscriptionsHistory.Sip_Uri">
        eq=Is,like=Contains
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.SubscriptionsHistory.User_Nai">
        eq=Is,like=Contains
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.SubscriptionsHistory.SubscriptionCategory">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.SubscriptionsHistory.SubscriptionCategory">
    	<%=SearchCriteriasHelper.getCriteriaByMap(subscriptionCategoryMap, true)%>
    </searchColumnValues>
	<searchColumnCriterias columnName="table.SubscriptionsHistory.SubscriptionActive">
        eq=Is,like=Contains
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.SubscriptionsHistory.SubscriptionTokens">
        eq=Is,like=Contains
	</searchColumnCriterias>
	
	<fnrender columnIndex="9"> 
		return  row['SubscriptionActive'] == 1 ? "Yes" : "No";
	</fnrender>
</alepo-datatable:datatable>