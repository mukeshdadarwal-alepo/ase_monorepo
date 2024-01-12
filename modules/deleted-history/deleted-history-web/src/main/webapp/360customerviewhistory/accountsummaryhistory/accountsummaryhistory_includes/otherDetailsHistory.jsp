<%@page import="com.alepo.product.ase.service.BillingPolicyLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.BillingPolicy"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="java.util.Map"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQuery"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil"%>
<%@page import="java.util.List"%>
<%
	String userId = usersHistoryObject.getUserId();
	
%>
<%
		Map<String, String> objMap1 = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
		String currencySymbol = objMap1.get("CurrencySymbol");
		
		
		
		// max debt 
		BillingPolicy accTypesObject =  BillingPolicyLocalServiceUtil.getBillingPolicy(Long.valueOf(usersHistoryObject.getBillingPolicyIndex()));
		long maxDebt = accTypesObject.getMaxPaymentDebt();
		
	 // code to get userbalance
	 String formatter = "%.2f";
       
        PortletURL databaseInfoURL = renderResponse.createRenderURL();
        databaseInfoURL.setParameter("struts_action", "/history/extendexpirydatehistoryaction");
        databaseInfoURL.setParameter("CMD", "databaseshow"); 
        databaseInfoURL.setWindowState(LiferayWindowState.POP_UP);
        databaseInfoURL.setParameter("recId", recId);
    	
%>


<div class="content-tab">
	<h2><liferay-ui:message key="ADDITIONAL_INFORMATION"/></h2>
			<table  class="taglib-search-iterator">
			<tr>
				<td >
					<table class="taglib-search-iterator">
						<tr>
							<td width="5%"><label><liferay-ui:message key="DATABASE_INFO"/></label></td>
							<td ><a href="#" onClick="modalPopup('Database Info', '<%=databaseInfoURL.toString()%>');  return false;">(<liferay-ui:message key="Show" />)</a>						
							</td>
						</tr>
				</table>
				</td>
			</tr>
		</table>
</div>
