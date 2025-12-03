<jsp:directive.include file="../init.jsp" />

<%
    Map<String, String> glcodeMap = ConfUtil.getInstance().getKeyValues("[GLCode]", "Message.properties");
	String pName = "customerview_WAR_subscribermanagement"; 
	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pName);
	PortletURL pUsersURL = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.RENDER_PHASE);
    pUsersURL.setWindowState(WindowState.NORMAL);
    pUsersURL.setParameter("mvcPath", "/360customerview/customer_view.jsp");
    pUsersURL.setParameter("CMD", "view");
    String currentTime = String.valueOf(System.currentTimeMillis());
%>
<script type="text/javascript" src="<%=ctxPath%>/js/base64Utils.js?t=<%=currentTime%>">
</script>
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
        var encodedUserIndex = base64EncodeUTF8(userIndex);
		var encodedUserId = base64EncodeUTF8(userId);
        var url = '<%=pUsersURL%>' +
            '&userIndex=' + encodedUserIndex +
            '&_' + '<%=pName%>' +
            '_recId=' + encodedUserIndex +
            '&userId=' + encodedUserId +
            '&refreshTime=<%=currentTime%>';
            console.log("url is : " + url);
        return '<a href="' + url + '">' + userId + '</a>'
    }
</script>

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
		 processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	     addMvcPath="/balanceadjustment/balanceadjustment_form.jsp"
	     updateMvcPath="/balanceadjustment/balanceadjustment_form.jsp" 
   		 hiddenColumnsIndex="5,6,7,8,9" 
   		 addVisible="true" 
   		 defaultDate="1"
   		 sortedColumnIndex="1"
		 aaSorting="[[1,'asc']]"
   		 popupWidthHeight = "550,550" 
   		 dataColumnToAddDefaultDateSearch="table.MANUALBILLING.CREATEDATE">

    <searchColumnCriterias columnName="table.USERCATEGORY.CONFIGVALUE">
        eq=Is
    </searchColumnCriterias>
    <searchColumnValues columnName="table.USERCATEGORY.CONFIGVALUE">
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
        return renderURL(row['USERID'], row['USERINDEX']);
    </fnrender>
    <fnrender columnIndex="3">
        if(parseFloat(row['CHARGE'])>= 0) { return "Debit"; } else { return "Credit"; }
    </fnrender>
    <fnrender columnIndex=5 ">
	    return GLCodeName(row['CONFIGVALUE']);
    </fnrender>
</alepo-datatable:datatable>