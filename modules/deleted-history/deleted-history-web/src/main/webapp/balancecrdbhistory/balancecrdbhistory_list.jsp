
<%@ include file="../init.jsp" %>
<style>
#B_USERID,#A_CHARGE,#USER__SCREENNAME{
	width: 50px;
}
input[name=table.b.userid]{
	width: 120px;
}
</style>
<alepo-datatable:datatable tableIdentifier="oTableBalanceCrDbHistoryDetails"
    datatableColumns="
			  [d]table.a.historydate,
		      table.b.userid,
			  [d]table.a.createDate,
			  table.a.charge,
			  TRANSACTION_TYPE,
			  table.USER_.SCREENNAME,
			  table.a.CHARGEGLCODE,
			  table.ud.FIRSTNAME,
			  table.ud.LASTNAME,
			  table.a.remark,
			  table.b.userIndex"			  
	searchColumns="
	        table.b.userid,
	        table.USER_.SCREENNAME,
	        table.a.charge,
			[d]table.a.createDate"
    queryId="deletedhistory_balancecdr_user"
	deleteVisible="false"
    languageKeyPrefix="BalanceCrDbHistory"
    entityClass="<%=Subscriber.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
    hidddenColumnsIndex="6,7,8,9,10"
	sortedColumnIndex="0,1,2,3,4,10"
	addVisible="false">
	
	<searchColumnCriterias columnName="table.a.charge">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
	<searchColumnCriterias columnName="table.b.userIndex">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
	<searchColumnCriterias columnName="table.USER_.SCREENNAME">
            eq=Is
	</searchColumnCriterias>
	
	<fnrender columnIndex="0"> 
        return toDateTimeFormat(row['historydate']);
    </fnrender>	
		
	<fnrender columnIndex="2"> 
        return toDateTimeFormat(row['createDate']);				
    </fnrender>	
		
	<fnrender columnIndex="4"> 
        if(parseInt(row['TRANSACTION_TYPE'])==1)
		{
			return "Credit";
		}
			return "Debit";
    </fnrender>	
	
	 <fnrender columnIndex="5">
	    return GLCodeName(row['SCREENNAME']);
    </fnrender>
	
	<fnrender columnIndex="7"> 
       if(parseInt(row['FIRSTNAME'])==0)
	   {
			return "Sysop";
		}
			return "unknown";
									
    </fnrender>	
	
</alepo-datatable:datatable>