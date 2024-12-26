<%@include file="../init.jsp"%>

<%
    Map<String, String> glcodeMap = ConfUtil.getInstance().getKeyValues("[GLCode]", "Message.properties");
%>

<script type="text/javascript">
    var glCodeMap = 
    {
        <% for (Map.Entry<String, String> entry : glcodeMap.entrySet()) { %>
            '<%= entry.getKey() %>': '<%= StringEscapeUtils.escapeJavaScript(entry.getValue()) %>',
        <% } %>
    };

    function getGLCodeName(index)
    {
        return glCodeMap[index];
    }
</script>

<alepo-datatable:datatable tableIdentifier="oTableBalanceCrDbHistoryDetails"
    datatableColumns="
			  [d]table.ManualBillingHistory.HistoryDate,
		      table.UsersHistory.UserId,
			  [d]table.ManualBillingHistory.CreateDate,
			  table.ManualBillingHistory.Charge,
			  table.ManualBillingHistory.Type,
			  table.User_.ScreenName,
			  table.ManualBillingHistory.ChargeGLCode,
			  table.UserDetailsHistory.FirstName,
			  table.UserDetailsHistory.LastName,
			  table.ManualBillingHistory.Remark,
			  table.UsersHistory.UserIndex"			  
	searchColumns="
	        table.UsersHistory.UserId,
	        table.User_.ScreenName,
	        table.ManualBillingHistory.Charge,
			[d]table.ManualBillingHistory.CreateDate"
    queryId="deletedhistory_balancecdr_user"
	deleteVisible="false"
    languageKeyPrefix="BalanceCrDbHistory"
    entityClass="<%=Subscriber.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
    hiddenColumnsIndex="6,7,8,9,10"
	sortedColumnIndex="0,1,2,3,4,10"
	addVisible="false">
	
	<searchColumnCriterias columnName="table.ManualBillingHistory.Charge">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.UsersHistory.UserIndex">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.User_.ScreenName">
            eq=Is
	</searchColumnCriterias>
	
	<fnrender columnIndex="0"> 
        return toDateTimeFormat(row['HistoryDate']);
    </fnrender>	
	<fnrender columnIndex="2"> 
        return toDateTimeFormat(row['CreateDate']);				
    </fnrender>	
	<fnrender columnIndex="4"> 	
		if(parseFloat(row['Charge'])>= 0) { return "Debit"; } else { return "Credit"; }
    </fnrender>	
	<fnrender columnIndex="6">
	    return getGLCodeName(row['ChargeGLCode']);
    </fnrender>
</alepo-datatable:datatable>