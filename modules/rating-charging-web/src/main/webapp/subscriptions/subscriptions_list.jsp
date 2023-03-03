<%@page import="com.alepo.product.ase.model.Subscriptions"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.se.crm.rc.utils.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@include file="../init.jsp"%>
<%
	Log logger=LogFactoryUtil.getLog(Subscriptions.class);

    String strutsPath = "/ase/subscription_action";
    actionURL.setParameter("struts_action", strutsPath);
    actionURL.setParameter("CMD", "delete");
    actionURL.setParameter("ENTITY",Subscriptions.class.getName());
	
    
	PortletURL editURL = renderResponse.createRenderURL();
    editURL.setParameter("struts_action",strutsPath);
    editURL.setParameter("CMD","modify");
    editURL.setParameter("ENTITY",Subscriptions.class.getName());
	
	Map<String, String> UserCategoryMap = ConfUtil.getInstance().getConfiguration("admin", "", "UserCategory");
	
%>
<style>
select {
	min-width: 80px;
	max-width: 15px;
}
</style>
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
		table.U.USERID=userId,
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
	languageKeyPrefix=""
	sortedColumnIndex="0,7,31"
	hidddenColumnsIndex="1,6,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30"
	addVisible="false"		
	>
	<searchColumnCriterias columnName="table.S.SUBSCRIBERID">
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
		var checkboxHtml =  '<a href="<%=editURL.toString()%>&recId='+oObj.aData[1]+'">'+oObj.aData[0]+' </a>';
            return checkboxHtml;
	</fnrender>

	<fnrender columnIndex="7"> 
		return oObj.aData[7] === "1"?'True':'False';		
	</fnrender>
	
	<fnrender columnIndex="8"> 
		return oObj.aData[8] == ""?'':UserCategoryMap[oObj.aData[8]];
	</fnrender>
</alepo-datatable:datatable>
