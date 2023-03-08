<jsp:directive.include file="../init.jsp" />
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import= "com.alepo.product.ase.model.BankInstances"/>
<jsp:directive.page import= "org.apache.commons.lang.StringEscapeUtils"/>
<jsp:directive.page import= "com.liferay.portlet.PortletURLImpl"/>
<jsp:directive.page import= "com.liferay.portal.kernel.service.LayoutLocalServiceUtil"/>
<jsp:directive.page import= "com.alepo.se.administrator.conf.ConfUtil"/>
<jsp:directive.page import= "com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor"/>
<jsp:directive.page import= "com.alepo.se.crm.billing.model.ManualBilling"/>
<jsp:directive.page import="com.alepo.se.workflow.helper.datatable.SearchCriteriasHelper" />
<alepo-core:help name="balanceAdjustment-guide"/>
<%
    Map<String, String> glcodeMap = ConfUtil.getInstance().getKeyValues("[GLCode]", "Message.properties");
    String pName = "customerview_WAR_subscribermanagement5231";
    long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "customerview_WAR_subscribermanagement5231");
%>
 <script type="text/javascript">
    function GLCodeName(index) {
        var map = new Object(); 
	<% 	Iterator < Map.Entry < String, String >> itr1 = glcodeMap.entrySet().iterator();
        while (itr1.hasNext()) {
            Map.Entry < String, String > entry = itr1.next(); %>
            map['<%=entry.getKey()%>'] = ('<%=StringEscapeUtils.escapeJavaScript(entry.getValue())%>'); 
	<%	} %>
        return map[index];
    }

    function renderURL(userId, userIndex) { 
    <% PortletURL pUsersURL = new PortletURLImpl(request, pName, plidVal, PortletRequest.RENDER_PHASE);
        pUsersURL.setWindowState(WindowState.NORMAL);
        pUsersURL.setParameter("struts_action", "/ase/customerview_action");
        pUsersURL.setParameter("CMD", "view");
        String currentTime = String.valueOf(System.currentTimeMillis()); %>
        var url = '<%=pUsersURL%>' +
            '&userIndex=' + userIndex +
            '&_' + '<%=pName%>' +
            '_recId=' + userIndex +
            '&userId=' + userId +
            '&refreshTime=<%=currentTime%>';
        return '<a href="' + url + '">' + userId + '</a>'
    }
</script>

<style type="text/css">

	input[name="table.USER_.SCREENNAME"]{
		max-width:235px;
		width:214px;
	}
	
	select {	
		width:60px;
	}
	
</style>


<alepo-datatable:datatable tableIdentifier="oTableMB" 
		datatableColumns="
	    	  table.USERS.USERID,
		      [d]table.MANUALBILLING.CREATEDATE,
		      [cf]table.MANUALBILLING.CHARGE,
		      TRANSACTION_TYPE,
			  table.USER_.SCREENNAME,
			  table.SYSTEMCONFIGURATIONS.CONFIGVALUE,
			  table.USERDETAILS.FIRSTNAME,
			  table.USERDETAILS.LASTNAME,
			  table.MANUALBILLING.remark,
			  table.USERS.USERINDEX" 
		searchColumns="
	         table.USERS.USERID,
        	 table.MANUALBILLING.CHARGE,
        	 table.USER_.SCREENNAME,
    		 [d]table.MANUALBILLING.CREATEDATE" 
   		 queryId="MANUALBILLING" 
   		 languageKeyPrefix="MANUAL_BILLING" 
   		 entityClass="<%=ManualBilling.class.getName() %>" 
   		 hidddenColumnsIndex="5,6,7,8,9" 
   		 addVisible="true" 
   		 defaultDate="1" 
   		 dataColumnToAddDefaultDateSerach="table.MANUALBILLING.CREATEDATE">

    <searchColumnCriterias columnName="table.USERCATEGORY.CONFIGVALUE">
        eq=Is
    </searchColumnCriterias>
    <searchColumnValues columnName="table.USERCATEGORY.CONFIGVALUE"> // Change
      =All,
        <%=SearchCriteriasHelper.getCriteriaByMap(ConfUtil.getInstance().getKeyValues("[UserCategory]", "admin.conf"), true) %>
    </searchColumnValues>
    <searchColumnCriterias columnName="table.MANUALBILLING.CHARGE">
        eq=Is,ge=Greater Than Equals,le=Less Than Equals
    </searchColumnCriterias>
    <searchColumnCriterias columnName="table.USERS.USERINDEX">
        eq=Is,ge=Greater Than Equals,le=Less Than Equals
    </searchColumnCriterias>
    <searchColumnCriterias columnName="table.USER_.SCREENNAME">
    </searchColumnCriterias>
    <fnrender columnIndex="0">
        return renderURL(oObj.aData[0], oObj.aData[9]);
    </fnrender>
    <fnrender columnIndex="3">
        if(parseFloat(oObj.aData[2])>= 0) { return "Debit"; } else { return "Credit"; }
    </fnrender>
    <fnrender columnIndex=5 ">
	    return GLCodeName(oObj.aData[5]);
    </fnrender>
</alepo-datatable:datatable>