<%@include file="../init.jsp"%>
<%@page import="com.alepo.se.taglib.datatable.SearchCriteriasHelper"%>
<%
	PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    editURL.setParameter("mvcPath","/subscriptions/subscription_form.jsp");
    editURL.setParameter("CMD","modify");
    editURL.setParameter("ENTITY",Subscriptions.class.getName());
	
	Map<String, String> UserCategoryMap = ConfUtil.getInstance().getConfiguration("admin", "", "UserCategory");
	
%>
<script type="text/javascript">
      var UserCategoryMap = new Object(); 
  <%  for(Map.Entry<String, String> entry :UserCategoryMap.entrySet())  
  {%>
   
       UserCategoryMap['<%=entry.getKey()%>'] = '<%=entry.getValue()%>';
   
  <%}%>
</script>

<alepo-datatable:datatable tableIdentifier="oTableAnnouncement"
	datatableColumns="
		table.U.USERID,
		table.S.SUBSCRIPTIONINDEX,
		table.S.MSISDN,
		table.S.IMSI,
		table.S.SIP_URI,
		table.S.USER_NAI,
		table.S.PARENTACCOUNTID,
		table.S.SUBSCRIPTIONACTIVE,
		table.S.SUBSCRIPTIONCATEGORY,
		table.S.SUBSCRIPTIONTOKENS,
		table.S.RATINGTOKENS,
		table.S.CUSTOMFIELD1,
		table.S.CUSTOMFIELD2,
		table.S.CUSTOMFIELD3,
		table.S.CUSTOMFIELD4,
		table.S.CUSTOMFIELD5,
		table.S.CUSTOMFIELD6,
		table.S.CUSTOMFIELD7,
		table.S.CUSTOMFIELD8,
		table.S.CUSTOMFIELD9,
		table.S.CUSTOMFIELD10,
		table.S.CUSTOMNUMFIELD1,
		table.S.CUSTOMNUMFIELD2,
		table.S.CUSTOMNUMFIELD3,
		table.S.CUSTOMNUMFIELD4,
		table.S.CUSTOMNUMFIELD5,
		table.S.CUSTOMNUMFIELD6,
		table.S.CUSTOMNUMFIELD7,
		table.S.CUSTOMNUMFIELD8,
		table.S.CUSTOMNUMFIELD9,
		table.S.CUSTOMNUMFIELD10,
		[d]table.S.EXPIRYDATE"	
	searchColumns="
		table.U.USERID,
		table.S.MSISDN,
		table.S.SUBSCRIPTIONCATEGORY,
		table.S.IMSI,
		table.S.SUBSCRIPTIONTOKENS,
		table.S.SIP_URI,
		table.S.SUBSCRIPTIONACTIVE,
		table.S.USER_NAI,
		[d]table.S.EXPIRYDATE"
	queryId="SUBSCRIPTIONS.LIST"
	entityClass="<%=Subscriptions.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	languageKeyPrefix=""
	sortedColumnIndex="0,1,7,31"
	hidddenColumnsIndex="1,6,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30"
	addVisible="false"
	usePostMethod="true"
	aaSorting="[[1,'asc']]">
	<searchColumnCriterias columnName="table.U.USERID">
        eq=Is,like=Contains
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.S.MSISDN">
        eq=Is,like=Contains
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.S.IMSI">
        eq=Is,like=Contains
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.S.SUBSCRIPTIONACTIVE">    
	</searchColumnCriterias>
	<searchColumnValues columnName="table.S.SUBSCRIPTIONACTIVE"> 
		1=True,0=False	
	</searchColumnValues>
	<searchColumnCriterias columnName="table.S.SUBSCRIPTIONCATEGORY">
        eq=Is,like=Contains
	</searchColumnCriterias>
	<searchColumnValues columnName="table.S.SUBSCRIPTIONCATEGORY">
        <%=SearchCriteriasHelper.getCriteriaByMap(UserCategoryMap, true) %>
	</searchColumnValues>
		<searchColumnCriterias columnName="table.S.SUBSCRIPTIONTOKENS">
        eq=Is,like=Contains
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.S.USER_NAI">
        eq=Is,like=Contains
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.S.SIP_URI">
        eq=Is,like=Contains
	</searchColumnCriterias>
	
	<fnrender columnIndex="0"> 
		var checkboxHtml ='<a href="<%=editURL.toString()%>&recId='+row['SUBSCRIPTIONINDEX']+'">'+row['USERID']+' </a>';
        return checkboxHtml;
	</fnrender>
	<fnrender columnIndex="7"> 
		return row['SUBSCRIPTIONACTIVE'] === "1"?'True':'False';		
	</fnrender>
	
	<fnrender columnIndex="8">
		return row['SUBSCRIPTIONCATEGORY'] == ""?'':UserCategoryMap[row['SUBSCRIPTIONCATEGORY']];
	</fnrender>
</alepo-datatable:datatable>