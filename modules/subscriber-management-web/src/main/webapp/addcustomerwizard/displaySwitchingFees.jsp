<%@page import="java.util.List"%>
<%@page import="com.alepo.product.ase.service.AccountsSwitchFeesLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"%>
<%@page import="com.alepo.product.ase.model.AccountsSwitchFees"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQuery"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.alepo.delegate.handler.Operations"%>
<%@page import="com.alepo.delegate.handler.DelegateContext"%>
<%@page import="com.alepo.delegate.handler.DelegateHandler"%>
<%@page import="com.alepo.delegate.handler.DelegateResponse"%>


<%
    Map<String, Object> responseMap1 = new HashMap<String, Object>();
Map<String, String>[] accountSwitchFeesMAP = null;
Map<String, String>[] accountSwitchingChargeMAP = null;

DelegateContext contextChangePlan = new DelegateContext();
contextChangePlan.setOperationCode(Operations.IS_SWITCHING_POLICY_EXIST);
contextChangePlan.setValue("productName", productName);
contextChangePlan.setValue("adminImmediate", true);
Subscriber users1 = null;
if(!StringUtils.isEmpty(request.getParameter("userId"))){
	contextChangePlan.setValue("userId", request.getParameter("userId"));
	users1 = UsersLocalServiceUtil.getUsers(request.getParameter("userId"));
	
}

String switchingCharge="";
DelegateResponse delegateResponse1 = DelegateHandler.getInstance()
.process(contextChangePlan);
if (delegateResponse1.getStatusCode() == 0) {
	responseMap1 = delegateResponse1.getKeyparamMap();
	switchingCharge=(String)responseMap1.get("switchingFee");
%>
<table width='100%'  class='taglib-search-iterator'>
		<tr class='header'>
		<th></th>
			<th>
				Switch Charge
			</th>
			<th>
				<alepo-core:span currencyFormat="true" ><%=switchingCharge %></alepo-core:span>
			</th>
		</tr>
</table>
</br>
<% }else{%>
 <label><%=delegateResponse1.getStatusMessage()%> </label>
<%}%>

