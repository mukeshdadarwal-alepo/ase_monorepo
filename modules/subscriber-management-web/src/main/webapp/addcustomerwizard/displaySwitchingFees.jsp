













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
