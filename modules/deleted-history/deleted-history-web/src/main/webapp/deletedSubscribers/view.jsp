<%@include file="../init.jsp"%>
<%@page import="com.alepo.product.ase.model.Subscriptions"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%
	Log logger=LogFactoryUtil.getLog(Subscriptions.class);

    String strutsPath = "/history/subscribers_action";
    actionURL.setParameter("struts_action", strutsPath);
    actionURL.setParameter("CMD", "delete");
    actionURL.setParameter("ENTITY",Subscriptions.class.getName());
	String checkBox1 = "<input type='checkbox' name='check' onClick='checkAll(this);'/>";
    
	PortletURL editURL = renderResponse.createRenderURL();
    editURL.setParameter("struts_action",strutsPath);
    editURL.setParameter("CMD","modify");
    editURL.setParameter("ENTITY",Subscriptions.class.getName());
	
%>
<style>
.searchCustomerDetails select[name=table.userDetails.userCategory] {
 min-width: 192px;
 width: 225px;
 max-width: 225px;
}
</style>
<alepo-datatable:datatable tableIdentifier="oTableAnnouncement"
	datatableColumns="
		table.S.SUBSCRIBERID,
		table.U.USERID,
		table.S.SUBSCRIPTIONINDEX,
		table.S.MSISDN,
		table.S.IMSI,
		table.S.SIP_URI,
		table.S.USER_NAI,
		table.S.PARENTACCOUNTID,
		table.S.SUBSCRIPTIONCATEGORY,
		table.S.SUBSCRIPTIONACTIVE,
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
		[d]table.S.EXPIRYDATE,
		[d]table.S.GRACEPERIODEXPIRATION"
	searchColumns="
		table.S.SUBSCRIBERID,
		table.U.USERID=userId,
		table.S.MSISDN,
		table.S.IMSI,
		table.S.SIP_URI,
		table.S.USER_NAI,
		table.S.SUBSCRIPTIONCATEGORY,
		table.S.SUBSCRIPTIONACTIVE,
		table.S.SUBSCRIPTIONTOKENS,
		[d]table.S.EXPIRYDATE"
	queryId="SUBSCRIPTIONSHISTORY_LIST"
	entityClass="<%=Subscriptions.class.getName()%>"
	languageKeyPrefix=""
	hidddenColumnsIndex="2,7,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31"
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
        eq=Is,like=Contains
	</searchColumnCriterias>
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

	
	<fnrender columnIndex="9"> 
		var checkboxHtml ='No';
			if(oObj.aData[9]=="1"){
				checkboxHtml = 'Yes';
			}
			return checkboxHtml;
	</fnrender>
</alepo-datatable:datatable>
